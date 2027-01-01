package net.mcreator.dstest.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.HumanoidModel;

import net.mcreator.dstest.entity.XxCreationOfElytraXxEntity;

public class XxCreationOfElytraXxRenderer extends HumanoidMobRenderer<XxCreationOfElytraXxEntity, HumanoidModel<XxCreationOfElytraXxEntity>> {
	private final ResourceLocation entityTexture = ResourceLocation.parse("dstest:textures/entities/elytra.png");

	public XxCreationOfElytraXxRenderer(EntityRendererProvider.Context context) {
		super(context, new HumanoidModel<XxCreationOfElytraXxEntity>(context.bakeLayer(ModelLayers.PLAYER)), 0.5f);
		this.addLayer(new HumanoidArmorLayer(this, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR)), new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR)), context.getModelManager()));
	}

	@Override
	public ResourceLocation getTextureLocation(XxCreationOfElytraXxEntity entity) {
		return entityTexture;
	}
}