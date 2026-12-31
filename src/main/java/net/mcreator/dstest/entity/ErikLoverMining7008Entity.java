package net.mcreator.dstest.entity;

import org.checkerframework.checker.units.qual.m;

import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.dstest.procedures.ErikLoverMining7008EntityDiesProcedure;

public class ErikLoverMining7008Entity extends Monster {
	public ErikLoverMining7008Entity(EntityType<ErikLoverMining7008Entity> type, Level world) {
		super(type, world);
		xpReward = 0;
		setNoAi(false);
		setPersistenceRequired();
	}

	@Override
	protected void registerGoals() {
		super.registerGoals();
		this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.mcreator.dstest.init.DstestModItems.ERIKS_PICK_AXE.get()));
		this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.HEAD, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.IRON_HELMET));
		this.setDropChance(net.minecraft.world.entity.EquipmentSlot.MAINHAND, 0.0F);
		this.setDropChance(net.minecraft.world.entity.EquipmentSlot.HEAD, 0.0F);
		this.goalSelector.addGoal(0, new net.minecraft.world.entity.ai.goal.FloatGoal(this));
		this.goalSelector.addGoal(1, new net.minecraft.world.entity.ai.goal.Goal() {
			private boolean joined = false;
			private int advTimer = 600;
			private int torchCooldown = 40;
			private int torchSwapTicks = 0;
			private int hitCount = 0;
			private int lastHurtTime = 0;
			private boolean enraged = false;
			private int introTick = 0;
			private int bossTimer = 1660;
			private int attackCooldown = 0;
			private int windState = 0;
			private int windCooldown = 90;
			private int windTick = 0;
			private net.minecraft.core.BlockPos windWaterPos = null;
			private int healState = 0;
			private int pillarBuilt = 0;
			private double jumpStartY = 0;
			private int eatTick = 0;
			private int healCooldown = 0;
			private net.minecraft.core.BlockPos waterPos = null;
			private net.minecraft.world.entity.LivingEntity rageTarget;
			private final com.mojang.authlib.GameProfile fakeProfile = new com.mojang.authlib.GameProfile(java.util.UUID.nameUUIDFromBytes("OfflinePlayer:_ErikLoveMining7008_".getBytes()), "_ErikLoveMining7008_");
			private final String[] advKeys = {"advancements.story.mine_stone.title", "advancements.story.upgrade_tools.title", "advancements.story.smelt_iron.title", "advancements.story.iron_tools.title", "advancements.story.mine_diamond.title",
					"advancements.story.lava_bucket.title", "advancements.adventure.sleep_in_bed.title"};
			{
				this.setFlags(java.util.EnumSet.of(net.minecraft.world.entity.ai.goal.Goal.Flag.MOVE, net.minecraft.world.entity.ai.goal.Goal.Flag.LOOK, net.minecraft.world.entity.ai.goal.Goal.Flag.JUMP));
			}

			private void broadcast(net.minecraft.network.chat.Component msg) {
				if (ErikLoverMining7008Entity.this.level().getServer() != null) {
					ErikLoverMining7008Entity.this.level().getServer().getPlayerList().broadcastSystemMessage(msg, false);
				}
			}

			private void stopBossMusic() {
				var srv = ErikLoverMining7008Entity.this.level().getServer();
				if (srv != null) {
					var pkt = new net.minecraft.network.protocol.game.ClientboundStopSoundPacket(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("dstest", "erikbossfight"), net.minecraft.sounds.SoundSource.RECORDS);
					for (var sp : srv.getPlayerList().getPlayers())
						sp.connection.send(pkt);
				}
			}

			private void leaveServer(String message) {
				stopBossMusic();
				var level = ErikLoverMining7008Entity.this.level();
				if (this.waterPos != null && level.getBlockState(this.waterPos).is(net.minecraft.world.level.block.Blocks.WATER)) {
					level.setBlock(this.waterPos, net.minecraft.world.level.block.Blocks.AIR.defaultBlockState(), 3);
				}
				if (this.windWaterPos != null && level.getBlockState(this.windWaterPos).is(net.minecraft.world.level.block.Blocks.WATER)) {
					level.setBlock(this.windWaterPos, net.minecraft.world.level.block.Blocks.AIR.defaultBlockState(), 3);
				}
				broadcast(net.minecraft.network.chat.Component.literal(message));
				removeFromTab();
				broadcast(net.minecraft.network.chat.Component.translatable("multiplayer.player.left", "_ErikLoveMining7008_").withStyle(net.minecraft.ChatFormatting.YELLOW));
				ErikLoverMining7008Entity.this.discard();
			}

			private void addToTab() {
				try {
					var srv = ErikLoverMining7008Entity.this.level().getServer();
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

			private void removeFromTab() {
				try {
					var srv = ErikLoverMining7008Entity.this.level().getServer();
					if (srv != null) {
						for (var sp : srv.getPlayerList().getPlayers()) {
							sp.connection.send(new net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket(java.util.List.of(this.fakeProfile.getId())));
						}
					}
				} catch (Exception ignored) {
				}
			}

			private void pickupAndTorches() {
				var level = ErikLoverMining7008Entity.this.level();
				var items = level.getEntitiesOfClass(net.minecraft.world.entity.item.ItemEntity.class, ErikLoverMining7008Entity.this.getBoundingBox().inflate(2.2D));
				for (var item : items) {
					if (item.isAlive() && !item.hasPickUpDelay()) {
						level.playSound(null, ErikLoverMining7008Entity.this.blockPosition(), net.minecraft.sounds.SoundEvents.ITEM_PICKUP, net.minecraft.sounds.SoundSource.PLAYERS, 0.3F,
								1.0F + ErikLoverMining7008Entity.this.getRandom().nextFloat() * 0.4F);
						item.discard();
					}
				}
				if (this.torchSwapTicks != 0) {
					this.torchSwapTicks--;
					if (this.torchSwapTicks == 0 && !this.enraged) {
						ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.mcreator.dstest.init.DstestModItems.ERIKS_PICK_AXE.get()));
					}
				}
				if (this.torchCooldown != 0) {
					this.torchCooldown--;
				} else if (!this.enraged && ErikLoverMining7008Entity.this.onGround()) {
					var pos = ErikLoverMining7008Entity.this.blockPosition();
					if (!(level.getBrightness(net.minecraft.world.level.LightLayer.BLOCK, pos) >= 5) && !(level.getBrightness(net.minecraft.world.level.LightLayer.SKY, pos) >= 6) && level.isEmptyBlock(pos)
							&& level.getBlockState(pos.below()).isSolidRender(level, pos.below())) {
						ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.TORCH));
						ErikLoverMining7008Entity.this.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
						level.setBlock(pos, net.minecraft.world.level.block.Blocks.TORCH.defaultBlockState(), 3);
						level.playSound(null, pos, net.minecraft.world.level.block.Blocks.TORCH.defaultBlockState().getSoundType().getPlaceSound(), net.minecraft.sounds.SoundSource.BLOCKS, 0.7F, 1.0F);
						this.torchSwapTicks = 8;
						this.torchCooldown = 70;
					}
				}
			}

			@Override
			public boolean canUse() {
				if (!ErikLoverMining7008Entity.this.level().isClientSide()) {
					pickupAndTorches();
					if (!this.joined) {
						this.joined = true;
						addToTab();
						broadcast(net.minecraft.network.chat.Component.translatable("multiplayer.player.joined", "_ErikLoveMining7008_").withStyle(net.minecraft.ChatFormatting.YELLOW));
					}
					if (!this.enraged && --this.advTimer == 0) {
						this.advTimer = 900 + ErikLoverMining7008Entity.this.getRandom().nextInt(900);
						String key = this.advKeys[ErikLoverMining7008Entity.this.getRandom().nextInt(this.advKeys.length)];
						var advTitle = net.minecraft.network.chat.Component.literal("[").append(net.minecraft.network.chat.Component.translatable(key)).append("]").withStyle(net.minecraft.ChatFormatting.GREEN);
						broadcast(net.minecraft.network.chat.Component.translatable("chat.type.advancement.task", "_ErikLoveMining7008_", advTitle));
					}
					int hurtTime = ErikLoverMining7008Entity.this.getLastHurtByMobTimestamp();
					var lastHurt = ErikLoverMining7008Entity.this.getLastHurtByMob();
					if (hurtTime != this.lastHurtTime && lastHurt instanceof net.minecraft.world.entity.player.Player) {
						this.lastHurtTime = hurtTime;
						this.hitCount++;
						if (this.hitCount >= 4 && !this.enraged) {
							this.enraged = true;
							this.rageTarget = lastHurt;
							this.introTick = 0;
							this.bossTimer = 1660;
							ErikLoverMining7008Entity.this.setInvulnerable(true);
							ErikLoverMining7008Entity.this.getNavigation().stop();
							return true;
						}
					}
				}
				return this.enraged;
			}

			@Override
			public boolean canContinueToUse() {
				return this.enraged && !ErikLoverMining7008Entity.this.isDeadOrDying();
			}

			@Override
			public void tick() {
				var level = ErikLoverMining7008Entity.this.level();
				if (level.isClientSide())
					return;
				pickupAndTorches();
				if (--this.bossTimer == 0) {
					ErikLoverMining7008Entity.this.setInvulnerable(true);
					ErikLoverMining7008Entity.this.getNavigation().stop();
					leaveServer("<_ErikLoveMining7008_> ну к чёрту всё это");
					return;
				}
				if (this.rageTarget == null || !this.rageTarget.isAlive()) {
					leaveServer("<_ErikLoveMining7008_> попробуй ещё раз, токсик");
					return;
				}
				if (!(this.introTick >= 46)) {
					this.introTick++;
					ErikLoverMining7008Entity.this.getNavigation().stop();
					ErikLoverMining7008Entity.this.setDeltaMovement(0, ErikLoverMining7008Entity.this.getDeltaMovement().y, 0);
					ErikLoverMining7008Entity.this.getLookControl().setLookAt(this.rageTarget, 60.0F, 40.0F);
					if (this.introTick == 1) {
						var bossSound = net.minecraft.sounds.SoundEvent.createVariableRangeEvent(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("dstest", "erikbossfight"));
						level.playSound(null, ErikLoverMining7008Entity.this.blockPosition(), bossSound, net.minecraft.sounds.SoundSource.RECORDS, 1.0F, 1.0F);
						broadcast(net.minecraft.network.chat.Component.literal("<_ErikLoveMining7008_> почему."));
						equip(net.minecraft.world.entity.EquipmentSlot.FEET, net.minecraft.world.item.Items.IRON_BOOTS);
					} else if (this.introTick == 13) {
						broadcast(net.minecraft.network.chat.Component.literal("<_ErikLoveMining7008_> нельзя."));
						equip(net.minecraft.world.entity.EquipmentSlot.LEGS, net.minecraft.world.item.Items.IRON_LEGGINGS);
					} else if (this.introTick == 25) {
						broadcast(net.minecraft.network.chat.Component.literal("<_ErikLoveMining7008_> БЕЗ."));
						equip(net.minecraft.world.entity.EquipmentSlot.CHEST, net.minecraft.world.item.Items.IRON_CHESTPLATE);
					} else if (this.introTick == 37) {
						broadcast(net.minecraft.network.chat.Component.literal("<_ErikLoveMining7008_> ЭТОГО?"));
						ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.mcreator.dstest.init.DstestModItems.ERIKS_PICK_AXE.get()));
						ErikLoverMining7008Entity.this.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
						level.playSound(null, ErikLoverMining7008Entity.this.blockPosition(), net.minecraft.sounds.SoundEvents.ANVIL_LAND, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 0.8F);
						var pushDir = this.rageTarget.position().subtract(ErikLoverMining7008Entity.this.position());
						var horiz = new net.minecraft.world.phys.Vec3(pushDir.x, 0.0D, pushDir.z).normalize();
						this.rageTarget.setDeltaMovement(horiz.x * 2.2D, 0.05D, horiz.z * 2.2D);
						this.rageTarget.hurtMarked = true;
					} else if (this.introTick == 45) {
						ErikLoverMining7008Entity.this.setInvulnerable(false);
						ErikLoverMining7008Entity.this.setHealth(ErikLoverMining7008Entity.this.getMaxHealth());
					}
					return;
				}
				if (this.healCooldown != 0)
					this.healCooldown--;
				if (this.healState == 0 && this.windState == 0 && this.healCooldown == 0 && !(ErikLoverMining7008Entity.this.getHealth() >= 13.0F)) {
					this.healState = 1;
					this.pillarBuilt = 0;
					this.eatTick = 0;
				}
				if (this.healState != 0) {
					ErikLoverMining7008Entity.this.setSprinting(true);
					if (this.healState == 1) {
						var away = ErikLoverMining7008Entity.this.position().subtract(this.rageTarget.position()).normalize();
						double rx = ErikLoverMining7008Entity.this.getX() + away.x * 10.0D;
						double rz = ErikLoverMining7008Entity.this.getZ() + away.z * 10.0D;
						ErikLoverMining7008Entity.this.getNavigation().moveTo(rx, ErikLoverMining7008Entity.this.getY(), rz, 1.25D);
						if (ErikLoverMining7008Entity.this.onGround() && ErikLoverMining7008Entity.this.getDeltaMovement().horizontalDistanceSqr() >= 0.008D) {
							ErikLoverMining7008Entity.this.jumpFromGround();
						}
						if (ErikLoverMining7008Entity.this.distanceToSqr(this.rageTarget) >= 42.0D || ++this.eatTick >= 35) {
							this.eatTick = 0;
							this.healState = 2;
							ErikLoverMining7008Entity.this.getNavigation().stop();
						}
					} else if (this.healState == 2) {
						ErikLoverMining7008Entity.this.getNavigation().stop();
						ErikLoverMining7008Entity.this.setDeltaMovement(0, ErikLoverMining7008Entity.this.getDeltaMovement().y, 0);
						if (ErikLoverMining7008Entity.this.onGround()) {
							if (!(this.pillarBuilt >= 5) && level.isEmptyBlock(ErikLoverMining7008Entity.this.blockPosition().above(2))) {
								this.jumpStartY = ErikLoverMining7008Entity.this.getY();
								ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.COBBLESTONE));
								ErikLoverMining7008Entity.this.setDeltaMovement(0, 0.48D, 0);
							} else {
								this.healState = 3;
								this.eatTick = 0;
								ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.GOLDEN_APPLE));
								ErikLoverMining7008Entity.this.startUsingItem(net.minecraft.world.InteractionHand.MAIN_HAND);
							}
						} else if (ErikLoverMining7008Entity.this.getY() >= this.jumpStartY + 0.88D) {
							var placePos = net.minecraft.core.BlockPos.containing(ErikLoverMining7008Entity.this.getX(), this.jumpStartY + 0.15D, ErikLoverMining7008Entity.this.getZ());
							if (level.isEmptyBlock(placePos)) {
								ErikLoverMining7008Entity.this.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
								var cobble = net.minecraft.world.level.block.Blocks.COBBLESTONE.defaultBlockState();
								level.setBlock(placePos, cobble, 3);
								level.playSound(null, placePos, cobble.getSoundType().getPlaceSound(), net.minecraft.sounds.SoundSource.BLOCKS, 0.8F, 1.1F);
								this.pillarBuilt++;
								this.jumpStartY = ErikLoverMining7008Entity.this.getY() + 10.0D;
							}
						}
					} else if (this.healState == 3) {
						ErikLoverMining7008Entity.this.getNavigation().stop();
						ErikLoverMining7008Entity.this.getLookControl().setLookAt(this.rageTarget, 40.0F, 40.0F);
						this.eatTick++;
						if (this.eatTick % 4 == 0) {
							level.playSound(null, ErikLoverMining7008Entity.this.blockPosition(), net.minecraft.sounds.SoundEvents.GENERIC_EAT, net.minecraft.sounds.SoundSource.PLAYERS, 0.9F, 1.0F);
						}
						if (this.eatTick == 24 || this.eatTick == 48) {
							level.playSound(null, ErikLoverMining7008Entity.this.blockPosition(), net.minecraft.sounds.SoundEvents.PLAYER_BURP, net.minecraft.sounds.SoundSource.PLAYERS, 0.9F, 1.0F);
							ErikLoverMining7008Entity.this.heal(9.0F);
							ErikLoverMining7008Entity.this.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.REGENERATION, 100, 1));
							ErikLoverMining7008Entity.this.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.ABSORPTION, 2400, 0));
						}
						if (this.eatTick >= 50) {
							ErikLoverMining7008Entity.this.stopUsingItem();
							ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.WATER_BUCKET));
							var jumpDir = this.rageTarget.position().subtract(ErikLoverMining7008Entity.this.position());
							var horiz = new net.minecraft.world.phys.Vec3(jumpDir.x, 0.0D, jumpDir.z).normalize();
							ErikLoverMining7008Entity.this.setDeltaMovement(horiz.x * 0.45D, 0.42D, horiz.z * 0.45D);
							this.healState = 4;
							this.eatTick = 0;
						}
					} else if (this.healState == 4) {
						ErikLoverMining7008Entity.this.fallDistance = 0.0F;
						var below = ErikLoverMining7008Entity.this.blockPosition().below();
						if (!ErikLoverMining7008Entity.this.onGround() && !level.isEmptyBlock(below) && level.isEmptyBlock(ErikLoverMining7008Entity.this.blockPosition())) {
							this.waterPos = ErikLoverMining7008Entity.this.blockPosition();
							ErikLoverMining7008Entity.this.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
							level.setBlock(this.waterPos, net.minecraft.world.level.block.Blocks.WATER.defaultBlockState(), 3);
							level.playSound(null, this.waterPos, net.minecraft.sounds.SoundEvents.BUCKET_EMPTY, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.0F);
							ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.BUCKET));
							this.healState = 5;
							this.eatTick = 0;
						} else if (ErikLoverMining7008Entity.this.onGround()) {
							this.healState = 0;
							this.healCooldown = 240;
							ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.mcreator.dstest.init.DstestModItems.ERIKS_PICK_AXE.get()));
						}
					} else if (this.healState == 5) {
						if (++this.eatTick >= 5) {
							if (this.waterPos != null && level.getBlockState(this.waterPos).is(net.minecraft.world.level.block.Blocks.WATER)) {
								ErikLoverMining7008Entity.this.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
								level.setBlock(this.waterPos, net.minecraft.world.level.block.Blocks.AIR.defaultBlockState(), 3);
								level.playSound(null, this.waterPos, net.minecraft.sounds.SoundEvents.BUCKET_FILL, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.0F);
							}
							this.waterPos = null;
							this.healState = 0;
							this.healCooldown = 240;
							ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.mcreator.dstest.init.DstestModItems.ERIKS_PICK_AXE.get()));
						}
					}
					return;
				}
				if (this.windCooldown != 0)
					this.windCooldown--;
				if (this.windState == 0 && this.windCooldown == 0 && ErikLoverMining7008Entity.this.onGround() && !(ErikLoverMining7008Entity.this.distanceToSqr(this.rageTarget) >= 81.0D)) {
					this.windState = 1;
					this.windTick = 0;
					ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.WIND_CHARGE));
					ErikLoverMining7008Entity.this.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
					level.playSound(null, ErikLoverMining7008Entity.this.blockPosition(), net.minecraft.sounds.SoundEvents.WIND_CHARGE_BURST.value(), net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.0F);
					var jumpDir = this.rageTarget.position().subtract(ErikLoverMining7008Entity.this.position());
					var horiz = new net.minecraft.world.phys.Vec3(jumpDir.x, 0.0D, jumpDir.z).normalize();
					ErikLoverMining7008Entity.this.setDeltaMovement(horiz.x * 0.65D, 0.92D, horiz.z * 0.65D);
					return;
				}
				if (this.windState == 1) {
					this.windTick++;
					ErikLoverMining7008Entity.this.fallDistance = 0.0F;
					ErikLoverMining7008Entity.this.getLookControl().setLookAt(this.rageTarget, 60.0F, 60.0F);
					if (this.windTick == 6) {
						ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.mcreator.dstest.init.DstestModItems.ERIKS_PICK_AXE.get()));
					}
					if (this.windTick >= 8 && !(ErikLoverMining7008Entity.this.distanceToSqr(this.rageTarget) >= 6.5D)) {
						ErikLoverMining7008Entity.this.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
						level.playSound(null, ErikLoverMining7008Entity.this.blockPosition(), net.minecraft.sounds.SoundEvents.MACE_SMASH_GROUND, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.0F);
						this.rageTarget.hurt(level.damageSources().mobAttack(ErikLoverMining7008Entity.this), 13.0F);
						ErikLoverMining7008Entity.this.setDeltaMovement(0, 0.35D, 0);
						this.windState = 0;
						this.windCooldown = 110;
						return;
					}
					var below = ErikLoverMining7008Entity.this.blockPosition().below();
					if (this.windTick >= 10 && !ErikLoverMining7008Entity.this.onGround() && !level.isEmptyBlock(below) && level.isEmptyBlock(ErikLoverMining7008Entity.this.blockPosition())) {
						this.windWaterPos = ErikLoverMining7008Entity.this.blockPosition();
						ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.WATER_BUCKET));
						ErikLoverMining7008Entity.this.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
						level.setBlock(this.windWaterPos, net.minecraft.world.level.block.Blocks.WATER.defaultBlockState(), 3);
						level.playSound(null, this.windWaterPos, net.minecraft.sounds.SoundEvents.BUCKET_EMPTY, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.0F);
						ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.BUCKET));
						this.windState = 2;
						this.windTick = 0;
					} else if (ErikLoverMining7008Entity.this.onGround() && this.windTick >= 5) {
						this.windState = 0;
						this.windCooldown = 110;
						ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.mcreator.dstest.init.DstestModItems.ERIKS_PICK_AXE.get()));
					}
					return;
				}
				if (this.windState == 2) {
					if (++this.windTick >= 5) {
						if (this.windWaterPos != null && level.getBlockState(this.windWaterPos).is(net.minecraft.world.level.block.Blocks.WATER)) {
							ErikLoverMining7008Entity.this.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
							level.setBlock(this.windWaterPos, net.minecraft.world.level.block.Blocks.AIR.defaultBlockState(), 3);
							level.playSound(null, this.windWaterPos, net.minecraft.sounds.SoundEvents.BUCKET_FILL, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.0F);
						}
						this.windWaterPos = null;
						this.windState = 0;
						this.windCooldown = 110;
						ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.mcreator.dstest.init.DstestModItems.ERIKS_PICK_AXE.get()));
					}
					return;
				}
				ErikLoverMining7008Entity.this.setSprinting(true);
				ErikLoverMining7008Entity.this.getLookControl().setLookAt(this.rageTarget, 45.0F, 45.0F);
				ErikLoverMining7008Entity.this.getNavigation().moveTo(this.rageTarget, 1.18D);
				if (ErikLoverMining7008Entity.this.onGround() && ErikLoverMining7008Entity.this.getDeltaMovement().horizontalDistanceSqr() >= 0.008D) {
					ErikLoverMining7008Entity.this.jumpFromGround();
				}
				boolean targetBlocking = this.rageTarget.isBlocking();
				if (targetBlocking) {
					ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.IRON_AXE));
				} else {
					ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.mcreator.dstest.init.DstestModItems.ERIKS_PICK_AXE.get()));
				}
				if (this.attackCooldown != 0)
					this.attackCooldown--;
				if (!(ErikLoverMining7008Entity.this.distanceToSqr(this.rageTarget) >= 5.2D) && this.attackCooldown == 0) {
					this.attackCooldown = 14;
					ErikLoverMining7008Entity.this.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
					if (targetBlocking && this.rageTarget instanceof net.minecraft.world.entity.player.Player p) {
						p.stopUsingItem();
						p.getCooldowns().addCooldown(p.getUseItem().getItem(), 100);
						p.getCooldowns().addCooldown(net.minecraft.world.item.Items.SHIELD, 100);
						level.playSound(null, p.blockPosition(), net.minecraft.sounds.SoundEvents.SHIELD_BREAK, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.0F);
						ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.mcreator.dstest.init.DstestModItems.ERIKS_PICK_AXE.get()));
					} else {
						this.rageTarget.hurt(level.damageSources().mobAttack(ErikLoverMining7008Entity.this), 6.5F);
					}
				}
			}

			private void equip(net.minecraft.world.entity.EquipmentSlot slot, net.minecraft.world.item.Item item) {
				ErikLoverMining7008Entity.this.setItemSlot(slot, new net.minecraft.world.item.ItemStack(item));
				ErikLoverMining7008Entity.this.setDropChance(slot, 0.0F);
				ErikLoverMining7008Entity.this.level().playSound(null, ErikLoverMining7008Entity.this.blockPosition(), net.minecraft.sounds.SoundEvents.ARMOR_EQUIP_IRON.value(), net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.0F);
			}
		});
		this.goalSelector.addGoal(2, new net.minecraft.world.entity.ai.goal.Goal() {
			private net.minecraft.world.entity.LivingEntity threat;
			private int fleeTicks = 0;
			private int lookBackTicks = 0;
			{
				this.setFlags(java.util.EnumSet.of(net.minecraft.world.entity.ai.goal.Goal.Flag.MOVE, net.minecraft.world.entity.ai.goal.Goal.Flag.LOOK, net.minecraft.world.entity.ai.goal.Goal.Flag.JUMP));
			}

			@Override
			public boolean canUse() {
				if (ErikLoverMining7008Entity.this.isDeadOrDying())
					return false;
				var creepers = ErikLoverMining7008Entity.this.level().getEntitiesOfClass(net.minecraft.world.entity.monster.Creeper.class, ErikLoverMining7008Entity.this.getBoundingBox().inflate(5.5D));
				if (!creepers.isEmpty()) {
					this.threat = creepers.get(0);
					return true;
				}
				var lastHurt = ErikLoverMining7008Entity.this.getLastHurtByMob();
				if (lastHurt instanceof net.minecraft.world.entity.player.Player && lastHurt.isAlive()) {
					int diff = ErikLoverMining7008Entity.this.tickCount - ErikLoverMining7008Entity.this.getLastHurtByMobTimestamp();
					if (diff >= 0 && !(diff >= 120)) {
						this.threat = lastHurt;
						return true;
					}
				}
				return false;
			}

			@Override
			public void start() {
				this.fleeTicks = 100;
				ErikLoverMining7008Entity.this.setSprinting(true);
			}

			@Override
			public boolean canContinueToUse() {
				return this.fleeTicks != 0 && this.threat != null && this.threat.isAlive() && !ErikLoverMining7008Entity.this.isDeadOrDying();
			}

			@Override
			public void tick() {
				this.fleeTicks--;
				var away = ErikLoverMining7008Entity.this.position().subtract(this.threat.position()).normalize();
				double tx = ErikLoverMining7008Entity.this.getX() + away.x * 16.0D;
				double tz = ErikLoverMining7008Entity.this.getZ() + away.z * 16.0D;
				if (ErikLoverMining7008Entity.this.getNavigation().isDone() || this.fleeTicks % 15 == 0) {
					ErikLoverMining7008Entity.this.getNavigation().moveTo(tx, ErikLoverMining7008Entity.this.getY(), tz, 1.15D);
				}
				if (ErikLoverMining7008Entity.this.onGround() && ErikLoverMining7008Entity.this.getDeltaMovement().horizontalDistanceSqr() >= 0.008D) {
					ErikLoverMining7008Entity.this.jumpFromGround();
				}
				if (this.fleeTicks % 40 == 0)
					this.lookBackTicks = 8;
				if (this.lookBackTicks != 0) {
					this.lookBackTicks--;
					ErikLoverMining7008Entity.this.getLookControl().setLookAt(this.threat, 60.0F, 30.0F);
				} else {
					ErikLoverMining7008Entity.this.getLookControl().setLookAt(tx, ErikLoverMining7008Entity.this.getEyeY(), tz, 40.0F, 30.0F);
				}
			}

			@Override
			public void stop() {
				ErikLoverMining7008Entity.this.setSprinting(false);
				this.threat = null;
			}
		});
		this.goalSelector.addGoal(3, new net.minecraft.world.entity.ai.goal.Goal() {
			private net.minecraft.world.entity.monster.Monster monster;
			private int attackCd = 0;
			private int chaseTicks = 0;
			private int ignoreCooldown = 0;
			{
				this.setFlags(java.util.EnumSet.of(net.minecraft.world.entity.ai.goal.Goal.Flag.MOVE, net.minecraft.world.entity.ai.goal.Goal.Flag.LOOK, net.minecraft.world.entity.ai.goal.Goal.Flag.JUMP));
			}

			@Override
			public boolean canUse() {
				if (ErikLoverMining7008Entity.this.isDeadOrDying())
					return false;
				if (this.ignoreCooldown != 0) {
					this.ignoreCooldown--;
					return false;
				}
				var lastHurt = ErikLoverMining7008Entity.this.getLastHurtByMob();
				if (lastHurt instanceof net.minecraft.world.entity.monster.Monster m && m != ErikLoverMining7008Entity.this && !(m instanceof net.minecraft.world.entity.monster.Creeper) && m.isAlive()) {
					this.monster = m;
					return true;
				}
				var nearby = ErikLoverMining7008Entity.this.level().getEntitiesOfClass(net.minecraft.world.entity.monster.Monster.class, ErikLoverMining7008Entity.this.getBoundingBox().inflate(5.0D),
						m -> m != ErikLoverMining7008Entity.this && !(m instanceof net.minecraft.world.entity.monster.Creeper) && m.isAlive());
				if (!nearby.isEmpty()) {
					this.monster = nearby.get(0);
					return true;
				}
				return false;
			}

			@Override
			public void start() {
				this.chaseTicks = 0;
				ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.IRON_AXE));
				ErikLoverMining7008Entity.this.setSprinting(true);
			}

			@Override
			public boolean canContinueToUse() {
				return this.monster != null && this.monster.isAlive() && !(this.chaseTicks >= 60) && !(ErikLoverMining7008Entity.this.distanceToSqr(this.monster) >= 144.0D) && !ErikLoverMining7008Entity.this.isDeadOrDying();
			}

			@Override
			public void tick() {
				ErikLoverMining7008Entity.this.getLookControl().setLookAt(this.monster, 45.0F, 45.0F);
				ErikLoverMining7008Entity.this.getNavigation().moveTo(this.monster, 1.15D);
				if (ErikLoverMining7008Entity.this.onGround() && ErikLoverMining7008Entity.this.getDeltaMovement().horizontalDistanceSqr() >= 0.008D) {
					ErikLoverMining7008Entity.this.jumpFromGround();
				}
				if (this.attackCd != 0)
					this.attackCd--;
				if (!(ErikLoverMining7008Entity.this.distanceToSqr(this.monster) >= 4.8D)) {
					this.chaseTicks = 0;
					if (this.attackCd == 0) {
						this.attackCd = 14;
						ErikLoverMining7008Entity.this.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
						this.monster.hurt(ErikLoverMining7008Entity.this.level().damageSources().mobAttack(ErikLoverMining7008Entity.this), 7.0F);
					}
				} else {
					this.chaseTicks++;
				}
			}

			@Override
			public void stop() {
				if (this.chaseTicks >= 60)
					this.ignoreCooldown = 80;
				this.monster = null;
				this.chaseTicks = 0;
				ErikLoverMining7008Entity.this.setSprinting(false);
				ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.mcreator.dstest.init.DstestModItems.ERIKS_PICK_AXE.get()));
			}
		});
		this.goalSelector.addGoal(4, new net.minecraft.world.entity.ai.goal.Goal() {
			private net.minecraft.world.entity.player.Player player;
			private int hopsLeft = 0;
			private int timeout = 0;
			private int cooldown = 0;
			{
				this.setFlags(java.util.EnumSet.of(net.minecraft.world.entity.ai.goal.Goal.Flag.MOVE, net.minecraft.world.entity.ai.goal.Goal.Flag.LOOK, net.minecraft.world.entity.ai.goal.Goal.Flag.JUMP));
			}

			@Override
			public boolean canUse() {
				if (ErikLoverMining7008Entity.this.isDeadOrDying())
					return false;
				if (this.cooldown != 0) {
					this.cooldown--;
					return false;
				}
				this.player = ErikLoverMining7008Entity.this.level().getNearestPlayer(ErikLoverMining7008Entity.this, 7.0D);
				return this.player != null && this.player.isAlive() && !this.player.isSpectator();
			}

			@Override
			public void start() {
				this.hopsLeft = 3;
				this.timeout = 45;
				ErikLoverMining7008Entity.this.getNavigation().stop();
			}

			@Override
			public boolean canContinueToUse() {
				return (this.hopsLeft != 0 || !ErikLoverMining7008Entity.this.onGround()) && this.timeout != 0 && this.player != null && this.player.isAlive();
			}

			@Override
			public void tick() {
				this.timeout--;
				ErikLoverMining7008Entity.this.getNavigation().stop();
				ErikLoverMining7008Entity.this.getLookControl().setLookAt(this.player, 40.0F, 40.0F);
				if (ErikLoverMining7008Entity.this.onGround() && this.hopsLeft != 0) {
					ErikLoverMining7008Entity.this.jumpFromGround();
					this.hopsLeft--;
				}
			}

			@Override
			public void stop() {
				this.player = null;
				this.cooldown = 600;
			}
		});
		this.goalSelector.addGoal(5, new net.minecraft.world.entity.ai.goal.Goal() {
			private int pillarCount = 0;
			private double jumpStartY = 0;
			private boolean pillaring = false;
			private int buildCooldown = 0;

			@Override
			public boolean canUse() {
				if (ErikLoverMining7008Entity.this.isDeadOrDying())
					return false;
				if (this.buildCooldown != 0) {
					this.buildCooldown--;
					return false;
				}
				var level = ErikLoverMining7008Entity.this.level();
				var pos = ErikLoverMining7008Entity.this.blockPosition();
				var frontBelow = pos.relative(ErikLoverMining7008Entity.this.getDirection()).below();
				if (ErikLoverMining7008Entity.this.onGround() && ErikLoverMining7008Entity.this.getDeltaMovement().horizontalDistanceSqr() >= 0.008D) {
					if (level.isEmptyBlock(frontBelow) && level.isEmptyBlock(frontBelow.below())) {
						ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.COBBLESTONE));
						ErikLoverMining7008Entity.this.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
						var cobble = net.minecraft.world.level.block.Blocks.COBBLESTONE.defaultBlockState();
						level.setBlock(frontBelow, cobble, 3);
						level.playSound(null, frontBelow, cobble.getSoundType().getPlaceSound(), net.minecraft.sounds.SoundSource.BLOCKS, 0.7F, 1.0F);
						ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.mcreator.dstest.init.DstestModItems.ERIKS_PICK_AXE.get()));
						this.buildCooldown = 8;
						return false;
					}
				}
				if (ErikLoverMining7008Entity.this.onGround() && ErikLoverMining7008Entity.this.horizontalCollision && !(this.pillarCount >= 4)) {
					if (level.isEmptyBlock(pos.above(2)) && level.isEmptyBlock(pos)) {
						this.pillaring = true;
						this.jumpStartY = ErikLoverMining7008Entity.this.getY();
						ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.COBBLESTONE));
						ErikLoverMining7008Entity.this.jumpFromGround();
						return true;
					}
				} else if (ErikLoverMining7008Entity.this.onGround() && !ErikLoverMining7008Entity.this.horizontalCollision) {
					this.pillarCount = 0;
				}
				return false;
			}

			@Override
			public boolean canContinueToUse() {
				return this.pillaring && !ErikLoverMining7008Entity.this.onGround() && !ErikLoverMining7008Entity.this.isDeadOrDying();
			}

			@Override
			public void tick() {
				if (ErikLoverMining7008Entity.this.getY() >= this.jumpStartY + 1.02D) {
					var level = ErikLoverMining7008Entity.this.level();
					var placePos = net.minecraft.core.BlockPos.containing(ErikLoverMining7008Entity.this.getX(), this.jumpStartY + 0.2D, ErikLoverMining7008Entity.this.getZ());
					if (level.isEmptyBlock(placePos)) {
						ErikLoverMining7008Entity.this.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
						var cobble = net.minecraft.world.level.block.Blocks.COBBLESTONE.defaultBlockState();
						level.setBlock(placePos, cobble, 3);
						level.playSound(null, placePos, cobble.getSoundType().getPlaceSound(), net.minecraft.sounds.SoundSource.BLOCKS, 0.8F, 1.0F);
						this.pillarCount++;
					}
					this.pillaring = false;
				}
			}

			@Override
			public void stop() {
				this.pillaring = false;
				this.buildCooldown = 6;
				ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.mcreator.dstest.init.DstestModItems.ERIKS_PICK_AXE.get()));
			}
		});
		this.goalSelector.addGoal(6, new net.minecraft.world.entity.ai.goal.Goal() {
			private net.minecraft.core.BlockPos tablePos = null;
			private int craftTicks = 0;
			private int craftCooldown = 500;
			{
				this.setFlags(java.util.EnumSet.of(net.minecraft.world.entity.ai.goal.Goal.Flag.MOVE, net.minecraft.world.entity.ai.goal.Goal.Flag.LOOK));
			}

			@Override
			public boolean canUse() {
				if (ErikLoverMining7008Entity.this.isDeadOrDying() || !ErikLoverMining7008Entity.this.onGround())
					return false;
				if (this.craftCooldown != 0) {
					this.craftCooldown--;
					return false;
				}
				var pos = ErikLoverMining7008Entity.this.blockPosition().relative(ErikLoverMining7008Entity.this.getDirection());
				var level = ErikLoverMining7008Entity.this.level();
				if (level.isEmptyBlock(pos) && level.getBlockState(pos.below()).isSolidRender(level, pos.below())) {
					this.tablePos = pos;
					return true;
				}
				this.craftCooldown = 80;
				return false;
			}

			@Override
			public void start() {
				this.craftTicks = 0;
				var level = ErikLoverMining7008Entity.this.level();
				ErikLoverMining7008Entity.this.getNavigation().stop();
				ErikLoverMining7008Entity.this.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
				var table = net.minecraft.world.level.block.Blocks.CRAFTING_TABLE.defaultBlockState();
				level.setBlock(this.tablePos, table, 3);
				level.playSound(null, this.tablePos, table.getSoundType().getPlaceSound(), net.minecraft.sounds.SoundSource.BLOCKS, 0.8F, 1.0F);
			}

			@Override
			public boolean canContinueToUse() {
				return this.tablePos != null && !(this.craftTicks >= 65) && !ErikLoverMining7008Entity.this.isDeadOrDying();
			}

			@Override
			public void tick() {
				var level = ErikLoverMining7008Entity.this.level();
				if (level.isClientSide())
					return;
				this.craftTicks++;
				ErikLoverMining7008Entity.this.getNavigation().stop();
				ErikLoverMining7008Entity.this.getLookControl().setLookAt(this.tablePos.getX() + 0.5D, this.tablePos.getY() + 0.5D, this.tablePos.getZ() + 0.5D, 35.0F, 35.0F);
				if (this.craftTicks == 42) {
					ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.IRON_AXE));
				}
				if (this.craftTicks >= 43 && this.craftTicks % 6 == 0) {
					ErikLoverMining7008Entity.this.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
					level.playSound(null, this.tablePos, net.minecraft.world.level.block.Blocks.CRAFTING_TABLE.defaultBlockState().getSoundType().getHitSound(), net.minecraft.sounds.SoundSource.BLOCKS, 0.6F, 1.0F);
				}
				if (this.craftTicks == 64) {
					if (level.getBlockState(this.tablePos).is(net.minecraft.world.level.block.Blocks.CRAFTING_TABLE)) {
						level.destroyBlock(this.tablePos, false, ErikLoverMining7008Entity.this);
						level.playSound(null, ErikLoverMining7008Entity.this.blockPosition(), net.minecraft.sounds.SoundEvents.ITEM_PICKUP, net.minecraft.sounds.SoundSource.PLAYERS, 0.3F, 1.2F);
					}
					this.tablePos = null;
				}
			}

			@Override
			public void stop() {
				if (this.tablePos != null && ErikLoverMining7008Entity.this.level().getBlockState(this.tablePos).is(net.minecraft.world.level.block.Blocks.CRAFTING_TABLE)) {
					ErikLoverMining7008Entity.this.level().destroyBlock(this.tablePos, false, ErikLoverMining7008Entity.this);
				}
				this.tablePos = null;
				this.craftCooldown = 900 + ErikLoverMining7008Entity.this.getRandom().nextInt(600);
				ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.mcreator.dstest.init.DstestModItems.ERIKS_PICK_AXE.get()));
			}
		});
		this.goalSelector.addGoal(8, new net.minecraft.world.entity.ai.goal.Goal() {
			private net.minecraft.core.BlockPos moveTarget = null;
			private int stuckTimer = 0;
			private int passPlayerCooldown = 400;
			private boolean passingPlayer = false;
			private boolean droppedGift = false;
			{
				this.setFlags(java.util.EnumSet.of(net.minecraft.world.entity.ai.goal.Goal.Flag.MOVE, net.minecraft.world.entity.ai.goal.Goal.Flag.LOOK));
			}

			@Override
			public boolean canUse() {
				return !ErikLoverMining7008Entity.this.isDeadOrDying();
			}

			@Override
			public void tick() {
				var level = ErikLoverMining7008Entity.this.level();
				if (level.isClientSide())
					return;
				ErikLoverMining7008Entity.this.setSprinting(true);
				if (this.passPlayerCooldown != 0)
					this.passPlayerCooldown--;
				if (this.passingPlayer && !this.droppedGift) {
					var nearest = level.getNearestPlayer(ErikLoverMining7008Entity.this, 4.5D);
					if (nearest != null && nearest.isAlive()) {
						this.droppedGift = true;
						if (ErikLoverMining7008Entity.this.getRandom().nextInt(3) == 0) {
							ErikLoverMining7008Entity.this.getLookControl().setLookAt(nearest, 45.0F, 45.0F);
							ErikLoverMining7008Entity.this.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
							net.minecraft.world.item.Item[] gifts = {net.minecraft.world.item.Items.COBBLESTONE, net.minecraft.world.item.Items.COAL, net.minecraft.world.item.Items.RAW_IRON};
							var dropItem = new net.minecraft.world.item.ItemStack(gifts[ErikLoverMining7008Entity.this.getRandom().nextInt(gifts.length)], 1 + ErikLoverMining7008Entity.this.getRandom().nextInt(3));
							var entityItem = new net.minecraft.world.entity.item.ItemEntity(level, ErikLoverMining7008Entity.this.getX(), ErikLoverMining7008Entity.this.getEyeY() - 0.3D, ErikLoverMining7008Entity.this.getZ(), dropItem);
							var dir = nearest.position().subtract(ErikLoverMining7008Entity.this.position()).normalize();
							entityItem.setDeltaMovement(dir.x * 0.25D, 0.2D, dir.z * 0.25D);
							level.addFreshEntity(entityItem);
						}
					}
				}
				if (this.moveTarget == null || ErikLoverMining7008Entity.this.getNavigation().isDone() || ++this.stuckTimer >= 60) {
					this.stuckTimer = 0;
					this.passingPlayer = false;
					this.droppedGift = false;
					var player = level.getNearestPlayer(ErikLoverMining7008Entity.this, 36.0D);
					if (player != null && this.passPlayerCooldown == 0 && !player.isSpectator()) {
						this.passingPlayer = true;
						this.passPlayerCooldown = 1400 + ErikLoverMining7008Entity.this.getRandom().nextInt(800);
						int ox = (ErikLoverMining7008Entity.this.getRandom().nextBoolean() ? 3 : -3) + ErikLoverMining7008Entity.this.getRandom().nextInt(3) - 1;
						int oz = (ErikLoverMining7008Entity.this.getRandom().nextBoolean() ? 3 : -3) + ErikLoverMining7008Entity.this.getRandom().nextInt(3) - 1;
						this.moveTarget = player.blockPosition().offset(ox, 0, oz);
					} else {
						this.moveTarget = findCaveOrField();
					}
					ErikLoverMining7008Entity.this.getNavigation().moveTo(this.moveTarget.getX() + 0.5D, this.moveTarget.getY(), this.moveTarget.getZ() + 0.5D, 1.12D);
				}
				if (ErikLoverMining7008Entity.this.onGround() && ErikLoverMining7008Entity.this.getDeltaMovement().horizontalDistanceSqr() >= 0.008D) {
					ErikLoverMining7008Entity.this.jumpFromGround();
				}
			}

			private net.minecraft.core.BlockPos findCaveOrField() {
				var level = ErikLoverMining7008Entity.this.level();
				var origin = ErikLoverMining7008Entity.this.blockPosition();
				for (int i = 0; i != 28; i++) {
					int rx = ErikLoverMining7008Entity.this.getRandom().nextInt(33) - 16;
					int ry = ErikLoverMining7008Entity.this.getRandom().nextInt(15) - 9;
					int rz = ErikLoverMining7008Entity.this.getRandom().nextInt(33) - 16;
					var p = origin.offset(rx, ry, rz);
					if (level.isEmptyBlock(p) && level.getBlockState(p.below()).isSolidRender(level, p.below()) && !(level.getBrightness(net.minecraft.world.level.LightLayer.SKY, p) >= 4)) {
						return p;
					}
				}
				int wx = ErikLoverMining7008Entity.this.getRandom().nextInt(37) - 18;
				int wz = ErikLoverMining7008Entity.this.getRandom().nextInt(37) - 18;
				return level.getHeightmapPos(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, origin.offset(wx, 0, wz));
			}
		});
	}

	@Override
	public boolean removeWhenFarAway(double distanceToClosestPlayer) {
		return false;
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
		ErikLoverMining7008EntityDiesProcedure.execute();
	}

	public static void init(RegisterSpawnPlacementsEvent event) {
	}

	public static AttributeSupplier.Builder createAttributes() {
		AttributeSupplier.Builder builder = Mob.createMobAttributes();
		builder = builder.add(Attributes.MOVEMENT_SPEED, 0.3);
		builder = builder.add(Attributes.MAX_HEALTH, 40);
		builder = builder.add(Attributes.ARMOR, 0);
		builder = builder.add(Attributes.ATTACK_DAMAGE, 5);
		builder = builder.add(Attributes.FOLLOW_RANGE, 16);
		builder = builder.add(Attributes.STEP_HEIGHT, 0.6);
		return builder;
	}
}