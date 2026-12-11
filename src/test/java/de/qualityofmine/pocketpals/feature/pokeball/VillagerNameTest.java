package de.qualityofmine.pocketpals.feature.pokeball;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Optional;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import org.junit.jupiter.api.Test;

class VillagerNameTest {
	private static CompoundTag villager(final String profession, final int level) {
		CompoundTag villagerData = new CompoundTag();
		villagerData.putString("type", "minecraft:plains");
		villagerData.putString("profession", profession);
		villagerData.putInt("level", level);
		CompoundTag data = new CompoundTag();
		data.put(VillagerName.VILLAGER_DATA, villagerData);
		return data;
	}

	private static TranslatableContents contents(final Object component) {
		return (TranslatableContents) ((Component) component).getContents();
	}

	@Test
	void professionAndLevel() {
		Optional<Component> name = VillagerName.describe(villager("minecraft:librarian", 5));
		assertTrue(name.isPresent());
		TranslatableContents outer = contents(name.get());
		assertEquals("item.qualityofmine.trader_ball.villager", outer.getKey());
		assertEquals("entity.minecraft.villager.librarian", contents(outer.getArgs()[0]).getKey());
		assertEquals("merchant.level.5", contents(outer.getArgs()[1]).getKey());
	}

	@Test
	void withoutProfessionUsesNormalName() {
		assertTrue(VillagerName.describe(villager("minecraft:none", 1)).isEmpty());
		assertTrue(VillagerName.describe(new CompoundTag()).isEmpty(), "Fehlende Daten gelten als ohne Beruf");
	}

	@Test
	void nitwitHasNoLevel() {
		Optional<Component> name = VillagerName.describe(villager("minecraft:nitwit", 1));
		assertTrue(name.isPresent());
		assertEquals("entity.minecraft.villager.nitwit", contents(name.get()).getKey());
	}

	@Test
	void brokenProfessionCountsAsNone() {
		assertTrue(VillagerName.describe(villager("Kein gültiger Name!", 3)).isEmpty());
	}
}
