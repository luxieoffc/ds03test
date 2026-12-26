package net.mcreator.dstest.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.PiglinModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.animation.definitions.ArmadilloAnimation;

import net.mcreator.dstest.entity.BossPlayerTestEntity;

public class BossPlayerTestRenderer extends MobRenderer<BossPlayerTestEntity, PiglinModel<BossPlayerTestEntity>> {
	private final ResourceLocation entityTexture = ResourceLocation.parse("dstest:textures/entities/avaopiat.png");

	public BossPlayerTestRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(ModelLayers.PIGLIN)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(BossPlayerTestEntity entity) {
		return entityTexture;
	}

	private static final class AnimatedModel extends PiglinModel<BossPlayerTestEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<BossPlayerTestEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(BossPlayerTestEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animate(entity.animationState0, ArmadilloAnimation.ARMADILLO_PEEK, ageInTicks, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(BossPlayerTestEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}