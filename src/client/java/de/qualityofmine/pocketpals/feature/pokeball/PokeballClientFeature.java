package de.qualityofmine.pocketpals.feature.pokeball;

import de.qualityofmine.pocketpals.Feature;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;

/** Der geworfene Ball wird wie ein Ei als sein Item gezeichnet, mit dem Modell von leerem oder vollem Ball. */
public final class PokeballClientFeature implements Feature {
	@Override
	public void initialize() {
		// Seit 26.4 liegen die Renderer in einer Registry des Clients, die Fabric API öffnet dafür EntityRenderers.register
		EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, Pokeballs.THROWN_POKEBALL, ThrownItemRenderer::new);
	}
}
