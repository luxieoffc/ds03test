package net.mcreator.dstest.entity;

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
		this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.IRON_PICKAXE));
		this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.HEAD, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.IRON_HELMET));
		this.setDropChance(net.minecraft.world.entity.EquipmentSlot.MAINHAND, 0.0F);
		this.setDropChance(net.minecraft.world.entity.EquipmentSlot.HEAD, 0.0F);
		this.goalSelector.addGoal(0, new net.minecraft.world.entity.ai.goal.FloatGoal(this));
		this.goalSelector.addGoal(1, new net.minecraft.world.entity.ai.goal.Goal() {
			private boolean joined = false;
			private boolean deathHandled = false;
			private int advTimer = 600;
			private int hitCount = 0;
			private int lastHurtTime = 0;
			private boolean enraged = false;
			private int gearTick = 0;
			private int attackCooldown = 0;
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

			private void addToTab() {
				try {
					net.minecraft.server.MinecraftServer srv = ErikLoverMining7008Entity.this.level().getServer();
					if (srv != null) {
						net.minecraft.network.RegistryFriendlyByteBuf buf = new net.minecraft.network.RegistryFriendlyByteBuf(io.netty.buffer.Unpooled.buffer(), srv.registryAccess(), net.neoforged.neoforge.network.connection.ConnectionType.NEOFORGE);
						java.util.EnumSet<net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Action> actions = java.util.EnumSet.of(net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Action.ADD_PLAYER,
								net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Action.UPDATE_LISTED, net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Action.UPDATE_LATENCY,
								net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Action.UPDATE_GAME_MODE);
						buf.writeEnumSet(actions, net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Action.class);
						buf.writeVarInt(1);
						buf.writeUUID(this.fakeProfile.getId());
						buf.writeUtf(this.fakeProfile.getName());
						buf.writeVarInt(0);
						buf.writeBoolean(true);
						buf.writeVarInt(15);
						buf.writeVarInt(0);
						buf.writeBoolean(false);
						net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket pkt = net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.STREAM_CODEC.decode(buf);
						buf.release();
						for (net.minecraft.server.level.ServerPlayer sp : srv.getPlayerList().getPlayers()) {
							sp.connection.send(pkt);
						}
					}
				} catch (Exception ignored) {
				}
			}

			private void removeFromTab() {
				try {
					net.minecraft.server.MinecraftServer srv = ErikLoverMining7008Entity.this.level().getServer();
					if (srv != null) {
						for (net.minecraft.server.level.ServerPlayer sp : srv.getPlayerList().getPlayers()) {
							sp.connection.send(new net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket(java.util.List.of(this.fakeProfile.getId())));
						}
					}
				} catch (Exception ignored) {
				}
			}

			@Override
			public boolean canUse() {
				if (!ErikLoverMining7008Entity.this.level().isClientSide()) {
					if (ErikLoverMining7008Entity.this.isDeadOrDying() && !this.deathHandled) {
						this.deathHandled = true;
						broadcast(net.minecraft.network.chat.Component.translatable("chat.erik.death"));
						removeFromTab();
						broadcast(net.minecraft.network.chat.Component.translatable("multiplayer.player.left", "_ErikLoveMining7008_").withStyle(net.minecraft.ChatFormatting.YELLOW));
						return false;
					}
					if (!this.joined) {
						this.joined = true;
						addToTab();
						broadcast(net.minecraft.network.chat.Component.translatable("multiplayer.player.joined", "_ErikLoveMining7008_").withStyle(net.minecraft.ChatFormatting.YELLOW));
					}
					if (!this.enraged && --this.advTimer == 0) {
						this.advTimer = 900 + ErikLoverMining7008Entity.this.getRandom().nextInt(900);
						String key = this.advKeys[ErikLoverMining7008Entity.this.getRandom().nextInt(this.advKeys.length)];
						net.minecraft.network.chat.Component advTitle = net.minecraft.network.chat.Component.literal("[").append(net.minecraft.network.chat.Component.translatable(key)).append("]").withStyle(net.minecraft.ChatFormatting.GREEN);
						broadcast(net.minecraft.network.chat.Component.translatable("chat.type.advancement.task", "_ErikLoveMining7008_", advTitle));
					}
					int hurtTime = ErikLoverMining7008Entity.this.getLastHurtByMobTimestamp();
					if (hurtTime != this.lastHurtTime && ErikLoverMining7008Entity.this.getLastHurtByMob() != null) {
						this.lastHurtTime = hurtTime;
						this.hitCount++;
						if (this.hitCount >= 4 && !this.enraged) {
							this.enraged = true;
							this.rageTarget = ErikLoverMining7008Entity.this.getLastHurtByMob();
							this.gearTick = 0;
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
				net.minecraft.world.level.Level level = ErikLoverMining7008Entity.this.level();
				if (level.isClientSide())
					return;
				if (this.rageTarget == null || !this.rageTarget.isAlive()) {
					removeFromTab();
					broadcast(net.minecraft.network.chat.Component.translatable("multiplayer.player.left", "_ErikLoveMining7008_").withStyle(net.minecraft.ChatFormatting.YELLOW));
					broadcast(net.minecraft.network.chat.Component.translatable("chat.erik.ragequit"));
					ErikLoverMining7008Entity.this.discard();
					return;
				}
				ErikLoverMining7008Entity.this.setSprinting(true);
				ErikLoverMining7008Entity.this.getLookControl().setLookAt(this.rageTarget, 45.0F, 45.0F);
				this.gearTick++;
				if (this.gearTick == 1) {
					equip(net.minecraft.world.entity.EquipmentSlot.FEET, net.minecraft.world.item.Items.IRON_BOOTS);
				} else if (this.gearTick == 7) {
					equip(net.minecraft.world.entity.EquipmentSlot.LEGS, net.minecraft.world.item.Items.IRON_LEGGINGS);
				} else if (this.gearTick == 14) {
					equip(net.minecraft.world.entity.EquipmentSlot.CHEST, net.minecraft.world.item.Items.IRON_CHESTPLATE);
				} else if (this.gearTick == 20) {
					ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.GOLDEN_APPLE));
					ErikLoverMining7008Entity.this.startUsingItem(net.minecraft.world.InteractionHand.MAIN_HAND);
				} else if (this.gearTick >= 21 && !(this.gearTick >= 48)) {
					if (this.gearTick % 4 == 0) {
						level.playSound(null, ErikLoverMining7008Entity.this.blockPosition(), net.minecraft.sounds.SoundEvents.GENERIC_EAT, net.minecraft.sounds.SoundSource.PLAYERS, 0.9F, 1.0F);
					}
				} else if (this.gearTick == 48) {
					ErikLoverMining7008Entity.this.stopUsingItem();
					level.playSound(null, ErikLoverMining7008Entity.this.blockPosition(), net.minecraft.sounds.SoundEvents.PLAYER_BURP, net.minecraft.sounds.SoundSource.PLAYERS, 0.9F, 1.0F);
					ErikLoverMining7008Entity.this.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.REGENERATION, 100, 1));
					ErikLoverMining7008Entity.this.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.ABSORPTION, 2400, 0));
					ErikLoverMining7008Entity.this.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.IRON_AXE));
					ErikLoverMining7008Entity.this.setDropChance(net.minecraft.world.entity.EquipmentSlot.MAINHAND, 0.0F);
				}
				double moveSpeed = !(this.gearTick >= 48) ? 0.65D : 1.15D;
				ErikLoverMining7008Entity.this.getNavigation().moveTo(this.rageTarget, moveSpeed);
				if (this.gearTick >= 48 && ErikLoverMining7008Entity.this.onGround() && ErikLoverMining7008Entity.this.getDeltaMovement().horizontalDistanceSqr() >= 0.01D && ErikLoverMining7008Entity.this.tickCount % 12 == 0) {
					ErikLoverMining7008Entity.this.jumpFromGround();
				}
				if (this.attackCooldown != 0)
					this.attackCooldown--;
				if (!(ErikLoverMining7008Entity.this.distanceToSqr(this.rageTarget) >= 5.0D) && this.attackCooldown == 0 && this.gearTick >= 48) {
					this.attackCooldown = 14;
					ErikLoverMining7008Entity.this.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
					this.rageTarget.hurt(level.damageSources().mobAttack(ErikLoverMining7008Entity.this), 7.0F);
				}
			}

			private void equip(net.minecraft.world.entity.EquipmentSlot slot, net.minecraft.world.item.Item item) {
				ErikLoverMining7008Entity.this.setItemSlot(slot, new net.minecraft.world.item.ItemStack(item));
				ErikLoverMining7008Entity.this.setDropChance(slot, 0.0F);
				ErikLoverMining7008Entity.this.level().playSound(null, ErikLoverMining7008Entity.this.blockPosition(), net.minecraft.sounds.SoundEvents.ARMOR_EQUIP_IRON.value(), net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.0F);
			}
		});
		this.goalSelector.addGoal(2, new net.minecraft.world.entity.ai.goal.Goal() {
			private net.minecraft.world.entity.LivingEntity attacker;
			private int fleeTicks = 0;
			private int lookBackTicks = 0;
			{
				this.setFlags(java.util.EnumSet.of(net.minecraft.world.entity.ai.goal.Goal.Flag.MOVE, net.minecraft.world.entity.ai.goal.Goal.Flag.LOOK, net.minecraft.world.entity.ai.goal.Goal.Flag.JUMP));
			}

			@Override
			public boolean canUse() {
				if (ErikLoverMining7008Entity.this.isDeadOrDying())
					return false;
				net.minecraft.world.entity.LivingEntity lastHurt = ErikLoverMining7008Entity.this.getLastHurtByMob();
				if (lastHurt != null && lastHurt.isAlive()) {
					int diff = ErikLoverMining7008Entity.this.tickCount - ErikLoverMining7008Entity.this.getLastHurtByMobTimestamp();
					if (diff >= 0 && !(diff >= 120)) {
						this.attacker = lastHurt;
						return true;
					}
				}
				return false;
			}

			@Override
			public void start() {
				this.fleeTicks = 120;
				ErikLoverMining7008Entity.this.setSprinting(true);
			}

			@Override
			public boolean canContinueToUse() {
				return this.fleeTicks != 0 && this.attacker != null && this.attacker.isAlive() && !ErikLoverMining7008Entity.this.isDeadOrDying();
			}

			@Override
			public void tick() {
				this.fleeTicks--;
				net.minecraft.world.phys.Vec3 away = ErikLoverMining7008Entity.this.position().subtract(this.attacker.position()).normalize();
				double tx = ErikLoverMining7008Entity.this.getX() + away.x * 16.0D;
				double tz = ErikLoverMining7008Entity.this.getZ() + away.z * 16.0D;
				if (ErikLoverMining7008Entity.this.getNavigation().isDone() || this.fleeTicks % 15 == 0) {
					ErikLoverMining7008Entity.this.getNavigation().moveTo(tx, ErikLoverMining7008Entity.this.getY(), tz, 1.15D);
				}
				if (ErikLoverMining7008Entity.this.onGround() && ErikLoverMining7008Entity.this.getDeltaMovement().horizontalDistanceSqr() >= 0.01D && this.fleeTicks % 12 == 0) {
					ErikLoverMining7008Entity.this.jumpFromGround();
				}
				if (this.fleeTicks % 40 == 0)
					this.lookBackTicks = 8;
				if (this.lookBackTicks != 0) {
					this.lookBackTicks--;
					ErikLoverMining7008Entity.this.getLookControl().setLookAt(this.attacker, 60.0F, 30.0F);
				} else {
					ErikLoverMining7008Entity.this.getLookControl().setLookAt(tx, ErikLoverMining7008Entity.this.getEyeY(), tz, 40.0F, 30.0F);
				}
			}

			@Override
			public void stop() {
				ErikLoverMining7008Entity.this.setSprinting(false);
				this.attacker = null;
			}
		});
		this.goalSelector.addGoal(3, new net.minecraft.world.entity.ai.goal.Goal() {
			private net.minecraft.world.entity.player.Player player;
			private int greetTicks = 0;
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
				this.greetTicks = 36;
				ErikLoverMining7008Entity.this.getNavigation().stop();
			}

			@Override
			public boolean canContinueToUse() {
				return this.greetTicks != 0 && this.player != null && this.player.isAlive() && !ErikLoverMining7008Entity.this.isDeadOrDying();
			}

			@Override
			public void tick() {
				this.greetTicks--;
				ErikLoverMining7008Entity.this.getNavigation().stop();
				ErikLoverMining7008Entity.this.getLookControl().setLookAt(this.player, 35.0F, 35.0F);
				if (ErikLoverMining7008Entity.this.onGround() && (this.greetTicks == 30 || this.greetTicks == 18 || this.greetTicks == 6)) {
					ErikLoverMining7008Entity.this.jumpFromGround();
				}
			}

			@Override
			public void stop() {
				this.player = null;
				this.cooldown = 600;
			}
		});
		this.goalSelector.addGoal(4, new net.minecraft.world.entity.ai.goal.Goal() {
			private net.minecraft.core.BlockPos targetBlock = null;
			private int mineProgress = 0;
			private int searchCooldown = 0;
			{
				this.setFlags(java.util.EnumSet.of(net.minecraft.world.entity.ai.goal.Goal.Flag.MOVE, net.minecraft.world.entity.ai.goal.Goal.Flag.LOOK));
			}

			@Override
			public boolean canUse() {
				if (ErikLoverMining7008Entity.this.isDeadOrDying())
					return false;
				if (this.searchCooldown != 0) {
					this.searchCooldown--;
					return false;
				}
				this.targetBlock = findVisibleOreOrStone();
				if (this.targetBlock == null) {
					this.searchCooldown = 15;
					return false;
				}
				return true;
			}

			@Override
			public void start() {
				this.mineProgress = 0;
				ErikLoverMining7008Entity.this.getNavigation().moveTo(this.targetBlock.getX() + 0.5D, this.targetBlock.getY(), this.targetBlock.getZ() + 0.5D, 1.0D);
			}

			@Override
			public boolean canContinueToUse() {
				return this.targetBlock != null && isMineable(this.targetBlock) && !(this.mineProgress >= 80) && !ErikLoverMining7008Entity.this.isDeadOrDying();
			}

			@Override
			public void tick() {
				net.minecraft.world.level.Level level = ErikLoverMining7008Entity.this.level();
				if (level.isClientSide())
					return;
				double distSqr = ErikLoverMining7008Entity.this.distanceToSqr(this.targetBlock.getX() + 0.5D, this.targetBlock.getY() + 0.5D, this.targetBlock.getZ() + 0.5D);
				ErikLoverMining7008Entity.this.getLookControl().setLookAt(this.targetBlock.getX() + 0.5D, this.targetBlock.getY() + 0.5D, this.targetBlock.getZ() + 0.5D, 30.0F, 30.0F);
				if (distSqr >= 12.0D || !hasDirectLineOfSight(level, this.targetBlock)) {
					if (ErikLoverMining7008Entity.this.getNavigation().isDone()) {
						ErikLoverMining7008Entity.this.getNavigation().moveTo(this.targetBlock.getX() + 0.5D, this.targetBlock.getY(), this.targetBlock.getZ() + 0.5D, 1.05D);
					}
					if (ErikLoverMining7008Entity.this.onGround() && ErikLoverMining7008Entity.this.getDeltaMovement().horizontalDistanceSqr() >= 0.01D && ErikLoverMining7008Entity.this.tickCount % 14 == 0) {
						ErikLoverMining7008Entity.this.jumpFromGround();
					}
				} else {
					ErikLoverMining7008Entity.this.getNavigation().stop();
					this.mineProgress++;
					if (this.mineProgress % 6 == 0) {
						ErikLoverMining7008Entity.this.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
						level.playSound(null, this.targetBlock, level.getBlockState(this.targetBlock).getSoundType().getHitSound(), net.minecraft.sounds.SoundSource.BLOCKS, 0.6F, 1.0F);
					}
					if (this.mineProgress >= 24) {
						level.destroyBlock(this.targetBlock, true, ErikLoverMining7008Entity.this);
						this.targetBlock = null;
					}
				}
			}

			@Override
			public void stop() {
				this.targetBlock = null;
				this.mineProgress = 0;
			}

			private boolean hasDirectLineOfSight(net.minecraft.world.level.Level level, net.minecraft.core.BlockPos pos) {
				net.minecraft.world.phys.Vec3 eye = ErikLoverMining7008Entity.this.getEyePosition();
				net.minecraft.world.phys.Vec3 center = net.minecraft.world.phys.Vec3.atCenterOf(pos);
				net.minecraft.world.phys.BlockHitResult hit = level
						.clip(new net.minecraft.world.level.ClipContext(eye, center, net.minecraft.world.level.ClipContext.Block.COLLIDER, net.minecraft.world.level.ClipContext.Fluid.NONE, ErikLoverMining7008Entity.this));
				return hit.getType() == net.minecraft.world.phys.HitResult.Type.MISS || hit.getBlockPos().equals(pos);
			}

			private boolean isExposed(net.minecraft.world.level.Level level, net.minecraft.core.BlockPos pos) {
				for (net.minecraft.core.Direction dir : net.minecraft.core.Direction.values()) {
					if (!level.getBlockState(pos.relative(dir)).isSolidRender(level, pos.relative(dir)))
						return true;
				}
				return false;
			}

			private net.minecraft.core.BlockPos findVisibleOreOrStone() {
				net.minecraft.world.level.Level level = ErikLoverMining7008Entity.this.level();
				net.minecraft.core.BlockPos origin = ErikLoverMining7008Entity.this.blockPosition();
				net.minecraft.core.BlockPos bestStone = null;
				double bestDist = Double.MAX_VALUE;
				for (int dx = -8; dx != 9; dx++) {
					for (int dy = -3; dy != 5; dy++) {
						for (int dz = -8; dz != 9; dz++) {
							net.minecraft.core.BlockPos pos = origin.offset(dx, dy, dz);
							if (!isMineable(pos) || !isExposed(level, pos) || !hasDirectLineOfSight(level, pos))
								continue;
							if (level.getBlockState(pos).is(net.neoforged.neoforge.common.Tags.Blocks.ORES))
								return pos;
							double d = origin.distSqr(pos);
							if (!(d >= bestDist) && d >= 1.5D) {
								bestDist = d;
								bestStone = pos;
							}
						}
					}
				}
				return bestStone;
			}

			private boolean isMineable(net.minecraft.core.BlockPos pos) {
				net.minecraft.world.level.block.state.BlockState state = ErikLoverMining7008Entity.this.level().getBlockState(pos);
				return state.is(net.neoforged.neoforge.common.Tags.Blocks.ORES) || state.is(net.minecraft.tags.BlockTags.BASE_STONE_OVERWORLD) || state.is(net.minecraft.tags.BlockTags.BASE_STONE_NETHER);
			}
		});
		this.goalSelector.addGoal(5, new net.minecraft.world.entity.ai.goal.Goal() {
			private net.minecraft.core.BlockPos exploreTarget = null;
			private int reselectTimer = 0;
			{
				this.setFlags(java.util.EnumSet.of(net.minecraft.world.entity.ai.goal.Goal.Flag.MOVE, net.minecraft.world.entity.ai.goal.Goal.Flag.LOOK));
			}

			@Override
			public boolean canUse() {
				return !ErikLoverMining7008Entity.this.isDeadOrDying();
			}

			@Override
			public void tick() {
				net.minecraft.world.level.Level level = ErikLoverMining7008Entity.this.level();
				if (level.isClientSide())
					return;
				if (this.exploreTarget == null || ErikLoverMining7008Entity.this.getNavigation().isDone() || ++this.reselectTimer >= 100) {
					this.reselectTimer = 0;
					this.exploreTarget = findCaveOrBuildingOrField();
					ErikLoverMining7008Entity.this.getNavigation().moveTo(this.exploreTarget.getX() + 0.5D, this.exploreTarget.getY(), this.exploreTarget.getZ() + 0.5D, 1.05D);
				}
				if (ErikLoverMining7008Entity.this.onGround() && ErikLoverMining7008Entity.this.getDeltaMovement().horizontalDistanceSqr() >= 0.01D && ErikLoverMining7008Entity.this.tickCount % 13 == 0) {
					ErikLoverMining7008Entity.this.jumpFromGround();
				}
			}

			private net.minecraft.core.BlockPos findCaveOrBuildingOrField() {
				net.minecraft.world.level.Level level = ErikLoverMining7008Entity.this.level();
				net.minecraft.core.BlockPos origin = ErikLoverMining7008Entity.this.blockPosition();
				for (int i = 0; i != 24; i++) {
					int rx = ErikLoverMining7008Entity.this.getRandom().nextInt(33) - 16;
					int ry = ErikLoverMining7008Entity.this.getRandom().nextInt(13) - 6;
					int rz = ErikLoverMining7008Entity.this.getRandom().nextInt(33) - 16;
					net.minecraft.core.BlockPos p = origin.offset(rx, ry, rz);
					net.minecraft.world.level.block.state.BlockState st = level.getBlockState(p);
					if (st.is(net.minecraft.tags.BlockTags.PLANKS) || st.is(net.minecraft.tags.BlockTags.DOORS) || st.is(net.minecraft.world.level.block.Blocks.COBBLESTONE)) {
						return p;
					}
					if (level.isEmptyBlock(p) && !(level.getBrightness(net.minecraft.world.level.LightLayer.SKY, p) >= 4)) {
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

	public static void init(RegisterSpawnPlacementsEvent event) {
	}

	public static AttributeSupplier.Builder createAttributes() {
		AttributeSupplier.Builder builder = Mob.createMobAttributes();
		builder = builder.add(Attributes.MOVEMENT_SPEED, 0.3);
		builder = builder.add(Attributes.MAX_HEALTH, 10);
		builder = builder.add(Attributes.ARMOR, 0);
		builder = builder.add(Attributes.ATTACK_DAMAGE, 3);
		builder = builder.add(Attributes.FOLLOW_RANGE, 16);
		builder = builder.add(Attributes.STEP_HEIGHT, 0.6);
		return builder;
	}
}