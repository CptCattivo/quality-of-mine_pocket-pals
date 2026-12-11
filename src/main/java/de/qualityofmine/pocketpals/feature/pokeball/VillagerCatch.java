package de.qualityofmine.pocketpals.feature.pokeball;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.ai.gossip.GossipContainer;
import net.minecraft.world.entity.ai.gossip.GossipType;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;

/**
 * Was beim Fang eines Dorfbewohners mit dem Händlerball zusätzlich geschieht. Beruf, Stufe und Handelsangebote bleiben
 * erhalten, die Bindung an Orte und der schlechte Ruf nicht.
 */
public final class VillagerCatch {
	/** So weit sieht ein Eisengolem einen Fang, gleich der Reichweite, in der er Dorfbewohner verteidigt. */
	static final double WITNESS_RANGE = 16.0;

	private VillagerCatch() {
	}

	/**
	 * Löst den Dorfbewohner aus seinem Dorf, bevor er in den Ball geht: Er steht aus dem Bett auf, beendet einen Handel
	 * und gibt Arbeitsplatz, Bett und Treffpunkt frei. So können andere Dorfbewohner sie nutzen, und er sucht sich nach
	 * dem Freilassen neue. Schlechter Ruf ist danach vergessen, er ist allen Spielern gegenüber wieder neutral.
	 */
	public static void detach(final Villager villager) {
		if (villager.isSleeping()) {
			villager.stopSleeping();
		}
		villager.setTradingPlayer(null);
		// releasePoi gibt nur den Ort frei, die Erinnerung daran löschen wir selbst
		Villager.POI_MEMORIES.keySet().forEach(memory -> {
			villager.releasePoi(memory);
			villager.getBrain().eraseMemory(memory);
		});
		GossipContainer gossips = villager.getGossips();
		gossips.remove(GossipType.MINOR_NEGATIVE);
		gossips.remove(GossipType.MAJOR_NEGATIVE);
	}

	/**
	 * Eisengolems in der Nähe, die den Fang sehen, greifen den Fänger an wie nach einem Schlag auf den Dorfbewohner.
	 * Golems, die ein Spieler gebaut hat, schauen wie im Spiel weg. Spieler im Kreativmodus greift kein Golem an.
	 */
	public static void alertWitnesses(final ServerLevel level, final Villager villager, final Player catcher) {
		for (IronGolem golem : level.getEntitiesOfClass(IronGolem.class, villager.getBoundingBox().inflate(WITNESS_RANGE))) {
			if (golem.isPlayerCreated() || !golem.canAttack(catcher)
				|| !(golem.hasLineOfSight(villager) || golem.hasLineOfSight(catcher))) {
				continue;
			}
			golem.setPersistentAngerTarget(EntityReference.of(catcher));
			golem.startPersistentAngerTimer();
			golem.setTarget(catcher);
		}
	}
}
