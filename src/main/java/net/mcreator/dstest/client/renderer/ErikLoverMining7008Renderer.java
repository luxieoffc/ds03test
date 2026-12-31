package net.mcreator.dstest.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.HumanoidModel;

import net.mcreator.dstest.entity.ErikLoverMining7008Entity;

public class ErikLoverMining7008Renderer extends HumanoidMobRenderer<ErikLoverMining7008Entity, HumanoidModel<ErikLoverMining7008Entity>> {
	private final ResourceLocation entityTexture = ResourceLocation.parse("dstest:textures/entities/stevev2.png");

	public ErikLoverMining7008Renderer(EntityRendererProvider.Context context) {
		super(context, new HumanoidModel<ErikLoverMining7008Entity>(context.bakeLayer(ModelLayers.PLAYER)), 0.5f);
		this.addLayer(new HumanoidArmorLayer(this, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR)), new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR)), context.getModelManager()));
	}

	@Override
	public ResourceLocation getTextureLocation(ErikLoverMining7008Entity entity) {
		return entityTexture;
	}
}