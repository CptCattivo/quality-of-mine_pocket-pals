package de.qualityofmine.pocketpals.feature.pokeball;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ambient.AmbientCreature;
import net.minecraft.world.entity.animal.AgeableWaterCreature;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.allay.Allay;
import net.minecraft.world.entity.animal.fish.WaterAnimal;
import net.minecraft.world.entity.animal.golem.AbstractGolem;
import net.minecraft.world.entity.animal.nautilus.ZombieNautilus;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.npc.villager.Villager;

/**
 * Welche Lebewesen sich mit welchem Ball fangen lassen. Die Regel steht nur hier, Werfen und Rechtsklick fragen beide hier nach.
 * <p>
 * Pokéball, Superball und Hyperball fangen diese Zweige des Spiels:
 * <ul>
 * <li>Landtiere samt Nautilus und Axolotl ({@link Animal})</li>
 * <li>Delfine und Tintenfische ({@link AgeableWaterCreature})</li>
 * <li>Fische und Kaulquappen ({@link WaterAnimal})</li>
 * <li>Fledermäuse ({@link AmbientCreature})</li>
 * <li>Eisen-, Schnee- und Kupfergolem ({@link AbstractGolem})</li>
 * <li>der Hilfsgeist ({@link Allay})</li>
 * </ul>
 * Feinde sind nie fangbar, auch wenn das Spiel sie in einem dieser Zweige führt, etwa Hoglin (Tier) und Shulker (Golem).
 * <p>
 * Der Händlerball fängt nur Dorfbewohner ({@link Villager}), mit und ohne Beruf. Der wandernde Händler ist kein
 * {@link Villager} und bleibt deshalb außen vor, der Zombie-Dorfbewohner ebenso.
 */
public final class Catchables {
	private Catchables() {
	}

	public static boolean isCatchable(final Entity entity, final BallType ball) {
		return switch (ball.prey()) {
			case ANIMALS -> isAnimal(entity);
			case VILLAGERS -> entity instanceof Villager;
		};
	}

	private static boolean isAnimal(final Entity entity) {
		// Der Zombie-Nautilus ist ein Feind, ist im Spiel aber nicht als solcher markiert
		if (entity instanceof Enemy || entity instanceof ZombieNautilus) {
			return false;
		}
		return entity instanceof Animal || entity instanceof AgeableWaterCreature || entity instanceof WaterAnimal
			|| entity instanceof AmbientCreature || entity instanceof AbstractGolem || entity instanceof Allay;
	}
}
