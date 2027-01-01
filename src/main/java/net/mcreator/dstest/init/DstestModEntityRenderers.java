/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.dstest.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.dstest.client.renderer.XxCreationOfElytraXxRenderer;
import net.mcreator.dstest.client.renderer.VoiderRenderer;
import net.mcreator.dstest.client.renderer.ErikLoverMining7008Renderer;

@EventBusSubscriber(Dist.CLIENT)
public class DstestModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(DstestModEntities.VOIDER.get(), VoiderRenderer::new);
		event.registerEntityRenderer(DstestModEntities.ERIK_LOVER_MINING_7008.get(), ErikLoverMining7008Renderer::new);
		event.registerEntityRenderer(DstestModEntities.XX_CREATION_OF_ELYTRA_XX.get(), XxCreationOfElytraXxRenderer::new);
	}
}