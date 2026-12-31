package net.mcreator.dstest.procedures;

import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.ICancellableEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.GameType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.tags.BlockTags;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.network.protocol.game.ClientboundUpdateMobEffectPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerAbilitiesPacket;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.network.protocol.game.ClientboundGameEventPacket;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.BlockPos;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.advancements.AdvancementHolder;

import net.mcreator.dstest.network.DstestModVariables;
import net.mcreator.dstest.DstestMod;

import javax.annotation.Nullable;

@EventBusSubscriber
public class DreamsProcedure {
	@SubscribeEvent
	public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
		if (event.getHand() != InteractionHand.MAIN_HAND)
			return;
		execute(event, event.getLevel(), event.getPos().getX(), event.getPos().getY(), event.getPos().getZ(), event.getLevel().getBlockState(event.getPos()), event.getEntity());
	}

	public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate, Entity entity) {
		execute(null, world, x, y, z, blockstate, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, BlockState blockstate, Entity entity) {
		if (entity == null)
			return;
		if (blockstate.is(BlockTags.create(ResourceLocation.parse("minecraft:beds")))) {
			DstestMod.queueServerWork(40, () -> {
				if (event instanceof ICancellableEvent _cancellable) {
					_cancellable.setCanceled(true);
				}
			});
			DstestMod.queueServerWork(60, () -> {
				{
					DstestModVariables.PlayerVariables _vars = entity.getData(DstestModVariables.PLAYER_VARIABLES);
					_vars.RandomDream = Mth.nextInt(RandomSource.create(), 1, 4);
					_vars.markSyncDirty();
				}
				if (entity.getData(DstestModVariables.PLAYER_VARIABLES).RandomDream == 1) {
					if (DstestModVariables.MapVariables.get(world).IsAnyBodyInDream1 == false) {
						if (entity instanceof Player _player && !_player.level().isClientSide())
							_player.displayClientMessage(Component.literal("\"goodnight, me\""), true);
						if (entity instanceof ServerPlayer _player && !_player.level().isClientSide()) {
							ResourceKey<Level> destinationType = ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse("dstest:dream_1"));
							if (_player.level().dimension() == destinationType)
								return;
							ServerLevel nextLevel = _player.server.getLevel(destinationType);
							if (nextLevel != null) {
								_player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0));
								_player.teleportTo(nextLevel, _player.getX(), _player.getY(), _player.getZ(), _player.getYRot(), _player.getXRot());
								_player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));
								for (MobEffectInstance _effectinstance : _player.getActiveEffects())
									_player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance, false));
								_player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
							}
						}
						{
							DstestModVariables.PlayerVariables _vars = entity.getData(DstestModVariables.PLAYER_VARIABLES);
							_vars.dreameffect = true;
							_vars.markSyncDirty();
						}
						DstestModVariables.MapVariables.get(world).IsAnyBodyInDream1 = true;
						DstestModVariables.MapVariables.get(world).markSyncDirty();
						if (entity instanceof Player _player)
							_player.closeContainer();
						if (entity instanceof ServerPlayer _player) {
							AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.parse("dstest:firstdreamever"));
							if (_adv != null) {
								AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
								if (!_ap.isDone()) {
									for (String criteria : _ap.getRemainingCriteria())
										_player.getAdvancements().award(_adv, criteria);
								}
							}
						}
						if (entity instanceof Player _player && !_player.level().isClientSide())
							_player.displayClientMessage(Component.literal("\"am i dreaming?\""), true);
						if (entity instanceof ServerPlayer _player)
							_player.setGameMode(GameType.ADVENTURE);
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 800, 1));
						{
							Entity _ent = entity;
							_ent.teleportTo(x, (y + 50), z);
							if (_ent instanceof ServerPlayer _serverPlayer)
								_serverPlayer.connection.teleport(x, (y + 50), z, _ent.getYRot(), _ent.getXRot());
						}
						DstestMod.queueServerWork(800, () -> {
							DstestModVariables.MapVariables.get(world).IsAnyBodyInDream1 = false;
							DstestModVariables.MapVariables.get(world).markSyncDirty();
							if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 4));
							DstestMod.queueServerWork(40, () -> {
								{
									DstestModVariables.PlayerVariables _vars = entity.getData(DstestModVariables.PLAYER_VARIABLES);
									_vars.dreameffect = false;
									_vars.markSyncDirty();
								}
								{
									Entity _ent = entity;
									_ent.teleportTo(x, y, z);
									if (_ent instanceof ServerPlayer _serverPlayer)
										_serverPlayer.connection.teleport(x, y, z, _ent.getYRot(), _ent.getXRot());
								}
								if (entity instanceof ServerPlayer _player && !_player.level().isClientSide()) {
									ResourceKey<Level> destinationType = Level.OVERWORLD;
									if (_player.level().dimension() == destinationType)
										return;
									ServerLevel nextLevel = _player.server.getLevel(destinationType);
									if (nextLevel != null) {
										_player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0));
										_player.teleportTo(nextLevel, _player.getX(), _player.getY(), _player.getZ(), _player.getYRot(), _player.getXRot());
										_player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));
										for (MobEffectInstance _effectinstance : _player.getActiveEffects())
											_player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance, false));
										_player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
									}
								}
								if (entity instanceof ServerPlayer _player)
									_player.setGameMode(GameType.SURVIVAL);
								if (world instanceof ServerLevel _level)
									_level.setDayTime(0);
							});
						});
					}
				} else if (entity.getData(DstestModVariables.PLAYER_VARIABLES).RandomDream == 2) {
					if (DstestModVariables.MapVariables.get(world).IsAnyBodyInDream2 == false) {
						if (entity instanceof Player _player && !_player.level().isClientSide())
							_player.displayClientMessage(Component.literal("\"i can not sleep... something is watching.\""), true);
						if (entity instanceof ServerPlayer _player && !_player.level().isClientSide()) {
							ResourceKey<Level> destinationType = ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse("dstest:dream_2"));
							if (_player.level().dimension() == destinationType)
								return;
							ServerLevel nextLevel = _player.server.getLevel(destinationType);
							if (nextLevel != null) {
								_player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0));
								_player.teleportTo(nextLevel, _player.getX(), _player.getY(), _player.getZ(), _player.getYRot(), _player.getXRot());
								_player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));
								for (MobEffectInstance _effectinstance : _player.getActiveEffects())
									_player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance, false));
								_player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
							}
						}
						{
							DstestModVariables.PlayerVariables _vars = entity.getData(DstestModVariables.PLAYER_VARIABLES);
							_vars.dreameffect = true;
							_vars.markSyncDirty();
						}
						DstestModVariables.MapVariables.get(world).IsAnyBodyInDream2 = true;
						DstestModVariables.MapVariables.get(world).markSyncDirty();
						if (entity instanceof Player _player)
							_player.closeContainer();
						if (entity instanceof ServerPlayer _player) {
							AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.parse("dstest:firstdreamever"));
							if (_adv != null) {
								AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
								if (!_ap.isDone()) {
									for (String criteria : _ap.getRemainingCriteria())
										_player.getAdvancements().award(_adv, criteria);
								}
							}
						}
						if (entity instanceof Player _player && !_player.level().isClientSide())
							_player.displayClientMessage(Component.literal("\"nightmare...\""), true);
						if (entity instanceof ServerPlayer _player)
							_player.setGameMode(GameType.ADVENTURE);
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 800, 1));
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 800, 1));
						{
							Entity _ent = entity;
							_ent.teleportTo(x, (y + 150), z);
							if (_ent instanceof ServerPlayer _serverPlayer)
								_serverPlayer.connection.teleport(x, (y + 150), z, _ent.getYRot(), _ent.getXRot());
						}
						DstestMod.queueServerWork(800, () -> {
							DstestModVariables.MapVariables.get(world).IsAnyBodyInDream2 = false;
							DstestModVariables.MapVariables.get(world).markSyncDirty();
							if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 4));
							DstestMod.queueServerWork(40, () -> {
								{
									DstestModVariables.PlayerVariables _vars = entity.getData(DstestModVariables.PLAYER_VARIABLES);
									_vars.dreameffect = false;
									_vars.markSyncDirty();
								}
								{
									Entity _ent = entity;
									_ent.teleportTo(x, y, z);
									if (_ent instanceof ServerPlayer _serverPlayer)
										_serverPlayer.connection.teleport(x, y, z, _ent.getYRot(), _ent.getXRot());
								}
								if (entity instanceof ServerPlayer _player && !_player.level().isClientSide()) {
									ResourceKey<Level> destinationType = Level.OVERWORLD;
									if (_player.level().dimension() == destinationType)
										return;
									ServerLevel nextLevel = _player.server.getLevel(destinationType);
									if (nextLevel != null) {
										_player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0));
										_player.teleportTo(nextLevel, _player.getX(), _player.getY(), _player.getZ(), _player.getYRot(), _player.getXRot());
										_player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));
										for (MobEffectInstance _effectinstance : _player.getActiveEffects())
											_player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance, false));
										_player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
									}
								}
								if (entity instanceof ServerPlayer _player)
									_player.setGameMode(GameType.SURVIVAL);
								if (world instanceof ServerLevel _level)
									_level.setDayTime(0);
							});
						});
					}
				} else if (entity.getData(DstestModVariables.PLAYER_VARIABLES).RandomDream == 3) {
					if (DstestModVariables.MapVariables.get(world).IsAnyBodyInDream3 == false) {
						if (entity instanceof Player _player && !_player.level().isClientSide())
							_player.displayClientMessage(Component.literal("\"goodnight... me?... or us\""), true);
						if (entity instanceof ServerPlayer _player && !_player.level().isClientSide()) {
							ResourceKey<Level> destinationType = ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse("dstest:dream_3"));
							if (_player.level().dimension() == destinationType)
								return;
							ServerLevel nextLevel = _player.server.getLevel(destinationType);
							if (nextLevel != null) {
								_player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0));
								_player.teleportTo(nextLevel, _player.getX(), _player.getY(), _player.getZ(), _player.getYRot(), _player.getXRot());
								_player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));
								for (MobEffectInstance _effectinstance : _player.getActiveEffects())
									_player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance, false));
								_player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
							}
						}
						{
							DstestModVariables.PlayerVariables _vars = entity.getData(DstestModVariables.PLAYER_VARIABLES);
							_vars.dreameffect = true;
							_vars.markSyncDirty();
						}
						DstestModVariables.MapVariables.get(world).IsAnyBodyInDream3 = true;
						DstestModVariables.MapVariables.get(world).markSyncDirty();
						if (entity instanceof Player _player)
							_player.closeContainer();
						if (entity instanceof ServerPlayer _player) {
							AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.parse("dstest:firstdreamever"));
							if (_adv != null) {
								AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
								if (!_ap.isDone()) {
									for (String criteria : _ap.getRemainingCriteria())
										_player.getAdvancements().award(_adv, criteria);
								}
							}
						}
						if (entity instanceof Player _player && !_player.level().isClientSide())
							_player.displayClientMessage(Component.literal("\"..am i... dreaming.. or.. ugh.. not??\""), true);
						if (entity instanceof ServerPlayer _player)
							_player.setGameMode(GameType.ADVENTURE);
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 800, 1));
						{
							Entity _ent = entity;
							_ent.teleportTo(x, (y + 150), z);
							if (_ent instanceof ServerPlayer _serverPlayer)
								_serverPlayer.connection.teleport(x, (y + 150), z, _ent.getYRot(), _ent.getXRot());
						}
						DstestMod.queueServerWork(800, () -> {
							DstestModVariables.MapVariables.get(world).IsAnyBodyInDream3 = false;
							DstestModVariables.MapVariables.get(world).markSyncDirty();
							if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 4));
							DstestMod.queueServerWork(40, () -> {
								{
									DstestModVariables.PlayerVariables _vars = entity.getData(DstestModVariables.PLAYER_VARIABLES);
									_vars.dreameffect = false;
									_vars.markSyncDirty();
								}
								{
									Entity _ent = entity;
									_ent.teleportTo(x, y, z);
									if (_ent instanceof ServerPlayer _serverPlayer)
										_serverPlayer.connection.teleport(x, y, z, _ent.getYRot(), _ent.getXRot());
								}
								if (entity instanceof ServerPlayer _player && !_player.level().isClientSide()) {
									ResourceKey<Level> destinationType = Level.OVERWORLD;
									if (_player.level().dimension() == destinationType)
										return;
									ServerLevel nextLevel = _player.server.getLevel(destinationType);
									if (nextLevel != null) {
										_player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0));
										_player.teleportTo(nextLevel, _player.getX(), _player.getY(), _player.getZ(), _player.getYRot(), _player.getXRot());
										_player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));
										for (MobEffectInstance _effectinstance : _player.getActiveEffects())
											_player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance, false));
										_player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
									}
								}
								if (entity instanceof ServerPlayer _player)
									_player.setGameMode(GameType.SURVIVAL);
								if (world instanceof ServerLevel _level)
									_level.setDayTime(0);
							});
						});
					}
				} else if (entity.getData(DstestModVariables.PLAYER_VARIABLES).RandomDream == 4) {
					if (DstestModVariables.MapVariables.get(world).IsAnyBodyInServer1Dream == false) {
						if (entity instanceof Player _player && !_player.level().isClientSide())
							_player.displayClientMessage(Component.literal("\"goodnight\""), true);
						if (entity instanceof ServerPlayer _player && !_player.level().isClientSide()) {
							ResourceKey<Level> destinationType = ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse("dstest:dream_3"));
							if (_player.level().dimension() == destinationType)
								return;
							ServerLevel nextLevel = _player.server.getLevel(destinationType);
							if (nextLevel != null) {
								_player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0));
								_player.teleportTo(nextLevel, _player.getX(), _player.getY(), _player.getZ(), _player.getYRot(), _player.getXRot());
								_player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));
								for (MobEffectInstance _effectinstance : _player.getActiveEffects())
									_player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance, false));
								_player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
							}
						}
						{
							DstestModVariables.PlayerVariables _vars = entity.getData(DstestModVariables.PLAYER_VARIABLES);
							_vars.dreameffect = true;
							_vars.markSyncDirty();
						}
						DstestModVariables.MapVariables.get(world).IsAnyBodyInDream3 = true;
						DstestModVariables.MapVariables.get(world).markSyncDirty();
						if (entity instanceof Player _player)
							_player.closeContainer();
						if (entity instanceof ServerPlayer _player) {
							AdvancementHolder _adv = _player.server.getAdvancements().get(ResourceLocation.parse("dstest:firstdreamever"));
							if (_adv != null) {
								AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
								if (!_ap.isDone()) {
									for (String criteria : _ap.getRemainingCriteria())
										_player.getAdvancements().award(_adv, criteria);
								}
							}
						}
						if (entity instanceof Player _player && !_player.level().isClientSide())
							_player.displayClientMessage(Component.literal("\"i like it in here\""), true);
						if (entity instanceof ServerPlayer _player)
							_player.setGameMode(GameType.ADVENTURE);
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 800, 1));
						{
							Entity _ent = entity;
							_ent.teleportTo(x, (y + 150), z);
							if (_ent instanceof ServerPlayer _serverPlayer)
								_serverPlayer.connection.teleport(x, (y + 150), z, _ent.getYRot(), _ent.getXRot());
						}
						DstestMod.queueServerWork(800, () -> {
							DstestModVariables.MapVariables.get(world).IsAnyBodyInServer1Dream = false;
							DstestModVariables.MapVariables.get(world).markSyncDirty();
							if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 4));
							DstestMod.queueServerWork(40, () -> {
								{
									DstestModVariables.PlayerVariables _vars = entity.getData(DstestModVariables.PLAYER_VARIABLES);
									_vars.dreameffect = false;
									_vars.markSyncDirty();
								}
								{
									Entity _ent = entity;
									_ent.teleportTo(x, y, z);
									if (_ent instanceof ServerPlayer _serverPlayer)
										_serverPlayer.connection.teleport(x, y, z, _ent.getYRot(), _ent.getXRot());
								}
								if (entity instanceof ServerPlayer _player && !_player.level().isClientSide()) {
									ResourceKey<Level> destinationType = Level.OVERWORLD;
									if (_player.level().dimension() == destinationType)
										return;
									ServerLevel nextLevel = _player.server.getLevel(destinationType);
									if (nextLevel != null) {
										_player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0));
										_player.teleportTo(nextLevel, _player.getX(), _player.getY(), _player.getZ(), _player.getYRot(), _player.getXRot());
										_player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));
										for (MobEffectInstance _effectinstance : _player.getActiveEffects())
											_player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance, false));
										_player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
									}
								}
								if (entity instanceof ServerPlayer _player)
									_player.setGameMode(GameType.SURVIVAL);
								if (world instanceof ServerLevel _level)
									_level.setDayTime(0);
							});
						});
					}
				}
			});
		}
	}
}