/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.dstest.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.dstest.client.model.ModelVoider;
import net.mcreator.dstest.client.model.ModelErikLoveMining7008;

@EventBusSubscriber(Dist.CLIENT)
public class DstestModModels {
	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(ModelVoider.LAYER_LOCATION, ModelVoider::createBodyLayer);
		event.registerLayerDefinition(ModelErikLoveMining7008.LAYER_LOCATION, ModelErikLoveMining7008::createBodyLayer);
	}
}