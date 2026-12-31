package net.mcreator.dstest.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

import net.mcreator.dstest.entity.VoiderEntity;
import net.mcreator.dstest.client.model.animations.VoiderAnimation;
import net.mcreator.dstest.client.model.ModelVoider;

public class VoiderRenderer extends MobRenderer<VoiderEntity, ModelVoider<VoiderEntity>> {
	private final ResourceLocation entityTexture = ResourceLocation.parse("dstest:textures/entities/textureforvoider.png");

	public VoiderRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(ModelVoider.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(VoiderEntity entity) {
		return entityTexture;
	}

	private static final class AnimatedModel extends ModelVoider<VoiderEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<VoiderEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(VoiderEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animate(entity.animationState0, VoiderAnimation.Angry, ageInTicks, 1f);
				this.animate(entity.animationState1, VoiderAnimation.Sword, ageInTicks, 1f);
				this.animate(entity.animationState2, VoiderAnimation.Run, ageInTicks, 1f);
				this.animate(entity.animationState3, VoiderAnimation.Idle, ageInTicks, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(VoiderEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}