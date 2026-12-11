package de.qualityofmine.pocketpals.mixin;

import java.util.List;
import net.minecraft.client.gui.components.AbstractContainerWidget;
import net.minecraft.client.gui.components.inventory.SlotGroup;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

/**
 * Seit 26.4 fasst der Bildschirm die Slots je Sektion zu einer Gruppe zusammen. Mausrad und Klicks gehen an die erste
 * Gruppe, deren umschließendes Rechteck die Maus enthält. Die Plätze des Gürtels liegen unter der Item-Leiste in
 * {@code CONTAINER}. In der Truhe spannt diese Gruppe dadurch über das ganze Spielerinventar und fing etwa das Mausrad
 * über einem Bündel ab. Darum zählt eine Gruppe nur dort als getroffen, wo einer ihrer aktiven Slots liegt.
 */
@Mixin(SlotGroup.class)
abstract class SlotGroupMixin extends AbstractContainerWidget {
	private SlotGroupMixin(final int x, final int y, final int width, final int height, final Component message) {
		super(x, y, width, height, message);
	}

	@Shadow
	public abstract List<SlotWidget> children();

	@Override
	public boolean isMouseOver(final double mouseX, final double mouseY) {
		return super.isMouseOver(mouseX, mouseY) && this.children().stream().anyMatch(slot -> slot.isMouseOver(mouseX, mouseY));
	}
}
