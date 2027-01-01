package net.mcreator.dstest.entity;

import org.checkerframework.checker.units.qual.s;

import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.Difficulty;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.dstest.procedures.XxCreationOfElytraXxEntityDiesProcedure;
import net.mcreator.dstest.init.DstestModEntities;

public class XxCreationOfElytraXxEntity extends PathfinderMob {
	public XxCreationOfElytraXxEntity(EntityType<XxCreationOfElytraXxEntity> type, Level world) {
		super(type, world);
		xpReward = 0;
		setNoAi(false);
	}

	@Override
	protected void registerGoals() {
		super.registerGoals();
		var spear = net.minecraft.core.registries.BuiltInRegistries.ITEM.get(net.minecraft.resources.ResourceLocation.parse("minecraft:iron_spear"));
		this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(spear));
		this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.OFFHAND, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.SHIELD));
		this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.HEAD, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.DIAMOND_HELMET));
		this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.CHEST, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.ELYTRA));
		this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.LEGS, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.CHAINMAIL_LEGGINGS));
		this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.FEET, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.CHAINMAIL_BOOTS));
		for (var slot : net.minecraft.world.entity.EquipmentSlot.values())
			this.setDropChance(slot, 0.0F);
		this.goalSelector.addGoal(0, new net.minecraft.world.entity.ai.goal.FloatGoal(this));
		this.goalSelector.addGoal(1, new net.minecraft.world.entity.ai.goal.Goal() {
			private boolean joined = false;
			private int phase = 0;
			private int phaseTick = 0;
			private int lastHurtTime = 0;
			private net.minecraft.world.phys.Vec3 diveDir = net.minecraft.world.phys.Vec3.ZERO;
			private final com.mojang.authlib.GameProfile fakeProfile = new com.mojang.authlib.GameProfile(java.util.UUID.nameUUIDFromBytes("OfflinePlayer:Xx_CreationOfElytra_xX".getBytes()), "Xx_CreationOfElytra_xX");
			{
				this.setFlags(java.util.EnumSet.of(net.minecraft.world.entity.ai.goal.Goal.Flag.MOVE, net.minecraft.world.entity.ai.goal.Goal.Flag.LOOK, net.minecraft.world.entity.ai.goal.Goal.Flag.JUMP));
			}

			private void broadcast(net.minecraft.network.chat.Component msg) {
				if (XxCreationOfElytraXxEntity.this.level().getServer() != null) {
					XxCreationOfElytraXxEntity.this.level().getServer().getPlayerList().broadcastSystemMessage(msg, false);
				}
			}

			private void addToTab() {
				try {
					var srv = XxCreationOfElytraXxEntity.this.level().getServer();
					if (srv != null) {
						var buf = new net.minecraft.network.RegistryFriendlyByteBuf(io.netty.buffer.Unpooled.buffer(), srv.registryAccess(), net.neoforged.neoforge.network.connection.ConnectionType.NEOFORGE);
						var actions = java.util.EnumSet.of(net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Action.ADD_PLAYER, net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Action.UPDATE_LISTED,
								net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Action.UPDATE_LATENCY, net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Action.UPDATE_GAME_MODE);
						buf.writeEnumSet(actions, net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Action.class);
						buf.writeVarInt(1);
						buf.writeUUID(this.fakeProfile.getId());
						buf.writeUtf(this.fakeProfile.getName());
						buf.writeVarInt(0);
						buf.writeBoolean(true);
						buf.writeVarInt(15);
						buf.writeVarInt(0);
						buf.writeBoolean(false);
						var pkt = net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.STREAM_CODEC.decode(buf);
						buf.release();
						for (var sp : srv.getPlayerList().getPlayers())
							sp.connection.send(pkt);
					}
				} catch (Exception ignored) {
				}
			}

			private void equipSpear() {
				var s = net.minecraft.core.registries.BuiltInRegistries.ITEM.get(net.minecraft.resources.ResourceLocation.parse("minecraft:iron_spear"));
				XxCreationOfElytraXxEntity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(s));
			}

			@Override
			public boolean canUse() {
				return !XxCreationOfElytraXxEntity.this.isDeadOrDying();
			}

			private void updateFlightRotation(net.minecraft.world.phys.Vec3 dir) {
				double horiz = Math.sqrt(dir.x * dir.x + dir.z * dir.z);
				float yaw = (float) (Math.atan2(dir.z, dir.x) * (180.0D / Math.PI)) - 90.0F;
				float pitch = (float) (-Math.atan2(dir.y, horiz) * (180.0D / Math.PI));
				XxCreationOfElytraXxEntity.this.setYRot(yaw);
				XxCreationOfElytraXxEntity.this.yBodyRot = yaw;
				XxCreationOfElytraXxEntity.this.yHeadRot = yaw;
				XxCreationOfElytraXxEntity.this.setXRot(pitch);
			}

			@Override
			public void tick() {
				var level = XxCreationOfElytraXxEntity.this.level();
				if (level.isClientSide())
					return;
				if (!this.joined) {
					this.joined = true;
					addToTab();
					broadcast(net.minecraft.network.chat.Component.translatable("multiplayer.player.joined", "Xx_CreationOfElytra_xX").withStyle(net.minecraft.ChatFormatting.YELLOW));
					var bossSound = net.minecraft.sounds.SoundEvent.createVariableRangeEvent(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("dstest", "creationofelytra"));
					level.playSound(null, XxCreationOfElytraXxEntity.this.blockPosition(), bossSound, net.minecraft.sounds.SoundSource.RECORDS, 1.0F, 1.0F);
				}
				var target = level.getNearestPlayer(XxCreationOfElytraXxEntity.this, 64.0D);
				if (target == null || !target.isAlive() || target.isSpectator()) {
					XxCreationOfElytraXxEntity.this.setNoGravity(false);
					XxCreationOfElytraXxEntity.this.setSharedFlag(7, false);
					return;
				}
				XxCreationOfElytraXxEntity.this.fallDistance = 0.0F;
				this.phaseTick++;
				// Фаза 0: Взлет на элитрах с фейерверком по дуге
				if (this.phase == 0) {
					XxCreationOfElytraXxEntity.this.setNoGravity(true);
					XxCreationOfElytraXxEntity.this.setSharedFlag(7, true);
					XxCreationOfElytraXxEntity.this.setPose(net.minecraft.world.entity.Pose.FALL_FLYING);
					if (this.phaseTick == 1) {
						XxCreationOfElytraXxEntity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.FIREWORK_ROCKET));
						XxCreationOfElytraXxEntity.this.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
						level.playSound(null, XxCreationOfElytraXxEntity.this.blockPosition(), net.minecraft.sounds.SoundEvents.FIREWORK_ROCKET_LAUNCH, net.minecraft.sounds.SoundSource.PLAYERS, 1.2F, 1.0F);
						var away = XxCreationOfElytraXxEntity.this.position().subtract(target.position());
						var horiz = new net.minecraft.world.phys.Vec3(away.x, 0.0D, away.z);
						if (horiz.lengthSqr() != 0.0D)
							horiz = horiz.normalize();
						else
							horiz = new net.minecraft.world.phys.Vec3(1.0D, 0.0D, 0.0D);
						// Добавляем боковое смещение для плавного заворота в полете
						double sideSign = XxCreationOfElytraXxEntity.this.getRandom().nextBoolean() ? 0.55D : -0.55D;
						var side = new net.minecraft.world.phys.Vec3(-horiz.z * sideSign, 0.0D, horiz.x * sideSign);
						this.diveDir = horiz.add(side).normalize().scale(1.15D).add(0.0D, 0.45D, 0.0D);
					}
					// Плавный доворот дуги во время набора дистанции
					var sideCurve = new net.minecraft.world.phys.Vec3(-this.diveDir.z * 0.03D, -0.012D, this.diveDir.x * 0.03D);
					this.diveDir = this.diveDir.add(sideCurve);
					if (level instanceof net.minecraft.server.level.ServerLevel sl && this.phaseTick % 2 == 0) {
						sl.sendParticles(net.minecraft.core.particles.ParticleTypes.FIREWORK, XxCreationOfElytraXxEntity.this.getX(), XxCreationOfElytraXxEntity.this.getY() + 0.3D, XxCreationOfElytraXxEntity.this.getZ(), 4, 0.1, 0.1, 0.1, 0.02);
					}
					updateFlightRotation(this.diveDir);
					XxCreationOfElytraXxEntity.this.setDeltaMovement(this.diveDir);
					if (this.phaseTick >= 24) {
						this.phase = 1;
						this.phaseTick = 0;
						equipSpear();
						XxCreationOfElytraXxEntity.this.startUsingItem(net.minecraft.world.InteractionHand.MAIN_HAND);
					}
					return;
				}
				// Фаза 1: Плавный разворот в небе и пикирование с копьем на игрока
				if (this.phase == 1) {
					XxCreationOfElytraXxEntity.this.setNoGravity(true);
					XxCreationOfElytraXxEntity.this.setSharedFlag(7, true);
					XxCreationOfElytraXxEntity.this.setPose(net.minecraft.world.entity.Pose.FALL_FLYING);
					// Плавное докручивание вектора полета к игроку (без резкого разворота на 180)
					var desiredDir = target.position().add(0.0D, 0.6D, 0.0D).subtract(XxCreationOfElytraXxEntity.this.position()).normalize().scale(1.42D);
					double turnSpeed = !(this.phaseTick >= 16) ? 0.16D : 0.28D;
					this.diveDir = this.diveDir.lerp(desiredDir, turnSpeed).normalize().scale(1.42D);
					updateFlightRotation(this.diveDir);
					XxCreationOfElytraXxEntity.this.setDeltaMovement(this.diveDir);
					if (level instanceof net.minecraft.server.level.ServerLevel sl) {
						sl.sendParticles(net.minecraft.core.particles.ParticleTypes.CLOUD, XxCreationOfElytraXxEntity.this.getX(), XxCreationOfElytraXxEntity.this.getY() + 0.5D, XxCreationOfElytraXxEntity.this.getZ(), 2, 0.05, 0.05, 0.05, 0.01);
					}
					if (this.phaseTick >= 8 && !(XxCreationOfElytraXxEntity.this.distanceToSqr(target) >= 6.8D)) {
						XxCreationOfElytraXxEntity.this.setNoGravity(false);
						XxCreationOfElytraXxEntity.this.setSharedFlag(7, false);
						XxCreationOfElytraXxEntity.this.stopUsingItem();
						XxCreationOfElytraXxEntity.this.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
						target.hurt(level.damageSources().mobAttack(XxCreationOfElytraXxEntity.this), 11.0F);
						level.playSound(null, target.blockPosition(), net.minecraft.sounds.SoundEvents.PLAYER_ATTACK_CRIT, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 0.9F);
						this.phase = 3;
						this.phaseTick = 0;
						return;
					}
					var nextPos = net.minecraft.core.BlockPos.containing(XxCreationOfElytraXxEntity.this.position().add(this.diveDir.scale(0.65D)));
					boolean hitBlock = (this.phaseTick >= 10 && !level.isEmptyBlock(nextPos)) || XxCreationOfElytraXxEntity.this.onGround() || XxCreationOfElytraXxEntity.this.horizontalCollision;
					if (hitBlock || this.phaseTick >= 45) {
						XxCreationOfElytraXxEntity.this.setNoGravity(false);
						XxCreationOfElytraXxEntity.this.setSharedFlag(7, false);
						XxCreationOfElytraXxEntity.this.stopUsingItem();
						XxCreationOfElytraXxEntity.this.setXRot(35.0F);
						XxCreationOfElytraXxEntity.this.setPose(net.minecraft.world.entity.Pose.CROUCHING);
						XxCreationOfElytraXxEntity.this.setDeltaMovement(0.0D, -0.5D, 0.0D);
						this.lastHurtTime = XxCreationOfElytraXxEntity.this.getLastHurtByMobTimestamp();
						level.playSound(null, XxCreationOfElytraXxEntity.this.blockPosition(), net.minecraft.sounds.SoundEvents.ANVIL_PLACE, net.minecraft.sounds.SoundSource.PLAYERS, 0.8F, 1.4F);
						if (level instanceof net.minecraft.server.level.ServerLevel sl) {
							sl.sendParticles(net.minecraft.core.particles.ParticleTypes.CRIT, XxCreationOfElytraXxEntity.this.getX(), XxCreationOfElytraXxEntity.this.getY() + 0.3D, XxCreationOfElytraXxEntity.this.getZ(), 18, 0.3, 0.2, 0.3, 0.1);
						}
						this.phase = 2;
						this.phaseTick = 0;
					}
					return;
				}
				// Фаза 2: Стан в земле (копье застряло)
				if (this.phase == 2) {
					XxCreationOfElytraXxEntity.this.setNoGravity(false);
					XxCreationOfElytraXxEntity.this.setSharedFlag(7, false);
					XxCreationOfElytraXxEntity.this.getNavigation().stop();
					XxCreationOfElytraXxEntity.this.setDeltaMovement(0.0D, XxCreationOfElytraXxEntity.this.getDeltaMovement().y, 0.0D);
					XxCreationOfElytraXxEntity.this.setPose(net.minecraft.world.entity.Pose.CROUCHING);
					boolean wasHit = XxCreationOfElytraXxEntity.this.getLastHurtByMobTimestamp() != this.lastHurtTime;
					boolean playerHealing = target.isUsingItem() && target.getUseItem().has(net.minecraft.core.component.DataComponents.FOOD);
					if (wasHit || playerHealing || this.phaseTick >= 65) {
						XxCreationOfElytraXxEntity.this.setPose(net.minecraft.world.entity.Pose.STANDING);
						XxCreationOfElytraXxEntity.this.setXRot(0.0F);
						this.phase = 3;
						this.phaseTick = 0;
					}
					return;
				}
				// Фаза 3: Удар зарядом ветра под себя -> откидывает игрока и снова улетает
				if (this.phase == 3) {
					XxCreationOfElytraXxEntity.this.setNoGravity(false);
					XxCreationOfElytraXxEntity.this.setSharedFlag(7, false);
					XxCreationOfElytraXxEntity.this.setPose(net.minecraft.world.entity.Pose.STANDING);
					XxCreationOfElytraXxEntity.this.setXRot(0.0F);
					XxCreationOfElytraXxEntity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.WIND_CHARGE));
					XxCreationOfElytraXxEntity.this.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
					level.playSound(null, XxCreationOfElytraXxEntity.this.blockPosition(), net.minecraft.sounds.SoundEvents.WIND_CHARGE_BURST.value(), net.minecraft.sounds.SoundSource.PLAYERS, 1.1F, 1.0F);
					if (level instanceof net.minecraft.server.level.ServerLevel sl) {
						sl.sendParticles(net.minecraft.core.particles.ParticleTypes.GUST_EMITTER_SMALL, XxCreationOfElytraXxEntity.this.getX(), XxCreationOfElytraXxEntity.this.getY() + 0.5D, XxCreationOfElytraXxEntity.this.getZ(), 1, 0, 0, 0, 0);
					}
					if (!(XxCreationOfElytraXxEntity.this.distanceToSqr(target) >= 36.0D)) {
						var push = target.position().subtract(XxCreationOfElytraXxEntity.this.position());
						var horiz = new net.minecraft.world.phys.Vec3(push.x, 0.0D, push.z);
						if (horiz.lengthSqr() != 0.0D)
							horiz = horiz.normalize();
						target.setDeltaMovement(horiz.x * 1.9D, 0.35D, horiz.z * 1.9D);
						target.hurtMarked = true;
					}
					this.phase = 0;
					this.phaseTick = 0;
				}
			}
		});
	}

	@Override
	public Vec3 getPassengerRidingPosition(Entity entity) {
		return super.getPassengerRidingPosition(entity).add(0, -0.35F, 0);
	}

	@Override
	public SoundEvent getHurtSound(DamageSource ds) {
		return BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.generic.hurt"));
	}

	@Override
	public SoundEvent getDeathSound() {
		return BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.generic.death"));
	}

	@Override
	public void die(DamageSource source) {
		super.die(source);
		XxCreationOfElytraXxEntityDiesProcedure.execute();
	}

	public static void init(RegisterSpawnPlacementsEvent event) {
		event.register(DstestModEntities.XX_CREATION_OF_ELYTRA_XX.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
				(entityType, world, reason, pos, random) -> (world.getDifficulty() != Difficulty.PEACEFUL && Monster.isDarkEnoughToSpawn(world, pos, random) && Mob.checkMobSpawnRules(entityType, world, reason, pos, random)),
				RegisterSpawnPlacementsEvent.Operation.REPLACE);
	}

	public static AttributeSupplier.Builder createAttributes() {
		AttributeSupplier.Builder builder = Mob.createMobAttributes();
		builder = builder.add(Attributes.MOVEMENT_SPEED, 0.28);
		builder = builder.add(Attributes.MAX_HEALTH, 50);
		builder = builder.add(Attributes.ARMOR, 0);
		builder = builder.add(Attributes.ATTACK_DAMAGE, 3);
		builder = builder.add(Attributes.FOLLOW_RANGE, 16);
		builder = builder.add(Attributes.STEP_HEIGHT, 0.6);
		builder = builder.add(Attributes.KNOCKBACK_RESISTANCE, 0.5);
		return builder;
	}
}