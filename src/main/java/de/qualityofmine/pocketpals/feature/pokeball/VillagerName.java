package de.qualityofmine.pocketpals.feature.pokeball;

import java.util.Optional;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

/**
 * Beruf und Stufe eines gefangenen Dorfbewohners für den Namen des Balls, zum Beispiel „Bibliothekar, Meister“.
 * Gelesen wird direkt aus den gespeicherten Entity-Daten, damit es auch auf dem Client ohne Welt funktioniert.
 */
public final class VillagerName {
	static final String VILLAGER_DATA = "VillagerData";
	static final Identifier NONE = Identifier.withDefaultNamespace("none");
	static final Identifier NITWIT = Identifier.withDefaultNamespace("nitwit");

	private VillagerName() {
	}

	/** Leer bei einem Dorfbewohner ohne Beruf, dann reicht der normale Name „Dorfbewohner“. */
	public static Optional<Component> describe(final CompoundTag data) {
		CompoundTag villagerData = data.getCompoundOrEmpty(VILLAGER_DATA);
		Identifier profession = villagerData.getString("profession").map(Identifier::tryParse).orElse(NONE);
		if (profession.equals(NONE)) {
			return Optional.empty();
		}
		// Gleicher Schlüssel, den das Spiel für den Beruf verwendet
		Component name = Component.translatable("entity." + profession.getNamespace() + ".villager." + profession.getPath());
		if (profession.equals(NITWIT)) {
			// Der Nitwit lernt nie dazu, eine Stufe sagt bei ihm nichts
			return Optional.of(name);
		}
		int level = villagerData.getIntOr("level", 1);
		return Optional.of(Component.translatable("item.qualityofmine.trader_ball.villager", name,
			Component.translatable("merchant.level." + level)));
	}
}
