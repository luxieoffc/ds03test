package net.mcreator.dstest.client.model;

import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.EntityModel;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class ModelVoider<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("dstest", "model_voider"), "main");
	public final ModelPart right_leg;
	public final ModelPart head;
	public final ModelPart Chain10;
	public final ModelPart Chain11;
	public final ModelPart Chain12;
	public final ModelPart Chain13;
	public final ModelPart Chain5;
	public final ModelPart Chain6;
	public final ModelPart Chain7;
	public final ModelPart Chain8;
	public final ModelPart Chain9;
	public final ModelPart body;
	public final ModelPart left_arm;
	public final ModelPart right_arm;
	public final ModelPart Chain;
	public final ModelPart Chain2;
	public final ModelPart Chain3;
	public final ModelPart Chain4;
	public final ModelPart Sword;
	public final ModelPart left_leg;

	public ModelVoider(ModelPart root) {
		this.right_leg = root.getChild("right_leg");
		this.head = root.getChild("head");
		this.Chain10 = this.head.getChild("Chain10");
		this.Chain11 = this.head.getChild("Chain11");
		this.Chain12 = this.head.getChild("Chain12");
		this.Chain13 = this.head.getChild("Chain13");
		this.Chain5 = this.head.getChild("Chain5");
		this.Chain6 = this.head.getChild("Chain6");
		this.Chain7 = this.head.getChild("Chain7");
		this.Chain8 = this.head.getChild("Chain8");
		this.Chain9 = this.head.getChild("Chain9");
		this.body = root.getChild("body");
		this.left_arm = root.getChild("left_arm");
		this.right_arm = root.getChild("right_arm");
		this.Chain = this.right_arm.getChild("Chain");
		this.Chain2 = this.Chain.getChild("Chain2");
		this.Chain3 = this.Chain2.getChild("Chain3");
		this.Chain4 = this.Chain3.getChild("Chain4");
		this.Sword = this.right_arm.getChild("Sword");
		this.left_leg = root.getChild("left_leg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(32, 0).addBox(-2.1F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.9F, 12.0F, 0.0F));
		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition Chain10 = head.addOrReplaceChild("Chain10",
				CubeListBuilder.create().texOffs(27, 19).addBox(0.0F, -1.3F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, -1.3F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, -0.4F, -0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, 0.5F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, 0.5F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.1F, -0.9F, -4.2F, 0.0F, 1.5708F, -0.4712F));
		PartDefinition Chain11 = head.addOrReplaceChild("Chain11",
				CubeListBuilder.create().texOffs(27, 19).addBox(0.0F, -1.3F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, -1.3F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, -0.4F, -0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, 0.5F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, 0.5F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.9F, -3.2F, -4.2F, 0.0F, 1.5708F, -0.4712F));
		PartDefinition Chain12 = head.addOrReplaceChild("Chain12",
				CubeListBuilder.create().texOffs(27, 19).addBox(0.0F, -1.3F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, -1.3F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, -0.4F, -0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, 0.5F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, 0.5F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.6F, -5.6F, -4.2F, 0.0F, 1.5708F, -0.4712F));
		PartDefinition Chain13 = head.addOrReplaceChild("Chain13",
				CubeListBuilder.create().texOffs(27, 19).addBox(0.0F, -1.3F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, -1.3F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, -0.4F, -0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, 0.5F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, 0.5F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.9F, -6.4F, -4.2F, 0.0F, 1.5708F, -1.1519F));
		PartDefinition Chain5 = head.addOrReplaceChild("Chain5",
				CubeListBuilder.create().texOffs(27, 19).addBox(0.0F, -1.3F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, -1.3F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, -0.4F, -0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, 0.5F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, 0.5F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, -5.7F, 4.0F, 0.0F, 1.5708F, 0.0F));
		PartDefinition Chain6 = head.addOrReplaceChild("Chain6",
				CubeListBuilder.create().texOffs(27, 19).addBox(0.0F, -1.3F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, -1.3F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, -0.4F, -0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, 0.5F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, 0.5F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, -3.0F, 4.0F, 0.0F, 1.5708F, 0.0F));
		PartDefinition Chain7 = head.addOrReplaceChild("Chain7",
				CubeListBuilder.create().texOffs(27, 19).addBox(0.0F, -1.3F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, -1.3F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, -0.4F, -0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, 0.5F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, 0.5F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, -0.3F, 4.0F, 0.0F, 1.5708F, 0.0F));
		PartDefinition Chain8 = head.addOrReplaceChild("Chain8",
				CubeListBuilder.create().texOffs(27, 19).addBox(0.0F, -1.3F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, -1.3F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, -0.4F, -0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, 0.5F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, 0.5F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 2.4F, 4.0F, 0.0F, 1.5708F, 0.0F));
		PartDefinition Chain9 = head.addOrReplaceChild("Chain9",
				CubeListBuilder.create().texOffs(27, 19).addBox(0.0F, -1.3F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, -1.3F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, -0.4F, -0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, 0.5F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, 0.5F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 5.1F, 4.0F, 0.0F, 1.5708F, 0.0F));
		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 16).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm",
				CubeListBuilder.create().texOffs(16, 32).addBox(-1.0F, -2.0F, -2.0F, 4.0F, 11.8F, 4.0F, new CubeDeformation(0.0F)).texOffs(34, 33).addBox(-1.0F, 9.8F, -2.0F, 1.0F, 2.4F, 0.0F, new CubeDeformation(0.0F)).texOffs(36, 33)
						.addBox(0.0F, 9.8F, -2.0F, 1.0F, 1.4F, 0.0F, new CubeDeformation(0.0F)).texOffs(34, 35).addBox(2.0F, 9.8F, -2.0F, 1.0F, 2.4F, 0.0F, new CubeDeformation(0.0F)).texOffs(32, 33)
						.addBox(2.0F, 9.8F, 2.0F, 1.0F, 3.4F, 0.0F, new CubeDeformation(0.0F)).texOffs(36, 34).addBox(1.0F, 9.8F, 2.0F, 1.0F, 1.4F, 0.0F, new CubeDeformation(0.0F)).texOffs(32, 36)
						.addBox(-1.0F, 9.8F, 2.0F, 1.0F, 2.4F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offset(5.0F, 2.0F, 0.0F));
		PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm",
				CubeListBuilder.create().texOffs(24, 16).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.9F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-7.0F, -2.0F, 2.0F, 4.0F, 0.9F, 0.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-4.0F, -1.1F, 2.0F, 1.0F, 0.9F, 0.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-6.0F, -0.2F, 2.0F, 3.0F, 0.9F, 0.0F, new CubeDeformation(0.0F)).texOffs(1, 0)
						.addBox(-5.0F, 0.8F, 2.0F, 2.0F, 0.9F, 0.0F, new CubeDeformation(0.0F)).texOffs(2, 0).addBox(-4.0F, 1.8F, 2.0F, 1.0F, 0.9F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-5.0F, 2.0F, 0.0F));
		PartDefinition Chain = right_arm.addOrReplaceChild("Chain",
				CubeListBuilder.create().texOffs(27, 19).addBox(0.0F, -1.3F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, -1.3F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, -0.4F, -0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, 0.5F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, 0.5F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-3.0F, 12.2F, 0.5F));
		PartDefinition Chain2 = Chain.addOrReplaceChild("Chain2",
				CubeListBuilder.create().texOffs(27, 19).addBox(0.0F, -1.3F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, -1.3F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, -0.4F, -0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, 0.5F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, 0.5F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 2.7F, 0.0F));
		PartDefinition Chain3 = Chain2.addOrReplaceChild("Chain3",
				CubeListBuilder.create().texOffs(27, 19).addBox(0.0F, -1.3F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, -1.3F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, -0.4F, -0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, 0.5F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, 0.5F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 2.7F, 0.0F));
		PartDefinition Chain4 = Chain3.addOrReplaceChild("Chain4",
				CubeListBuilder.create().texOffs(27, 19).addBox(0.0F, -1.3F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, -1.3F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, -0.4F, -0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19).addBox(0.0F, 0.5F, -1.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)).texOffs(27, 19)
						.addBox(0.0F, 0.5F, 0.5F, 0.0F, 0.9F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 2.7F, 0.0F));
		PartDefinition Sword = right_arm.addOrReplaceChild("Sword",
				CubeListBuilder.create().texOffs(0, -1).addBox(-0.7F, -0.5F, -2.4F, 0.7F, 0.8F, 3.4F, new CubeDeformation(0.0F)).texOffs(-6, -8).addBox(-0.6F, -0.9F, -13.9F, 0.5F, 1.6F, 10.8F, new CubeDeformation(0.0F)).texOffs(4, 2)
						.addBox(-0.6F, -1.8F, -8.9F, 0.5F, 0.9F, 0.8F, new CubeDeformation(0.0F)).texOffs(4, 2).addBox(-0.6F, 0.7F, -8.9F, 0.5F, 0.9F, 0.8F, new CubeDeformation(0.0F)).texOffs(5, 3)
						.addBox(-0.5F, -0.8F, -14.7F, 0.3F, 1.4F, 0.8F, new CubeDeformation(0.0F)).texOffs(5, 3).addBox(-0.5F, -0.1F, -15.5F, 0.3F, 0.7F, 0.8F, new CubeDeformation(0.0F)).texOffs(5, 3)
						.addBox(-0.5F, -0.8F, -16.3F, 0.3F, 0.7F, 0.8F, new CubeDeformation(0.0F)).texOffs(3, 2).addBox(-0.8F, -1.6F, -3.1F, 0.9F, 3.0F, 0.7F, new CubeDeformation(0.0F)).texOffs(3, 2)
						.addBox(-0.8F, -2.2F, -3.8F, 0.9F, 0.6F, 0.7F, new CubeDeformation(0.0F)).texOffs(3, 2).addBox(-0.8F, 1.3F, -3.8F, 0.9F, 0.6F, 0.7F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 10.0F, 0.4F));
		PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg",
				CubeListBuilder.create().texOffs(0, 32).addBox(-1.9F, 7.0F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 32).addBox(-1.9F, 0.0F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(4, 34)
						.addBox(-0.9F, 5.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(5, 35).addBox(-1.9F, 5.0F, -2.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(5, 35)
						.addBox(1.1F, 5.0F, -2.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(5, 35).addBox(-1.9F, 5.0F, 1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(5, 35)
						.addBox(1.1F, 5.0F, 1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(1.9F, 12.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int rgb) {
		right_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
		head.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
		left_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
		right_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
		left_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
	}

	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}
}