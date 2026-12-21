package net.mcreator.dstest.procedures;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerWakeUpEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetTitlesAnimationPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;

@EventBusSubscriber
public class DreamsecondscriptProcedure {

	// Пробуждение после ванильного сна: телепорт в мир сна
	@SubscribeEvent
	public static void onPlayerWakeUp(PlayerWakeUpEvent event) {
		executeWake(event.getEntity());
	}

	// Тик: обратный отсчёт сна и возврат
	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		executeTick(event.getEntity());
	}

	public static void executeWake(Entity entity) {
		if (entity == null || !(entity instanceof ServerPlayer _player))
			return;

		CompoundTag _data = _player.getPersistentData();
		if (!_data.getBoolean("dreamPending"))
			return;

		_data.putBoolean("dreamPending", false);
		_data.putBoolean("dreamActive", true);
		_data.putInt("dreamTimer", 0);

		ServerLevel _dream = _player.server.getLevel(net.minecraft.resources.ResourceKey.create(
				net.minecraft.core.registries.Registries.DIMENSION,
				net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("dstest", "dream1")));
		if (_dream != null) {
			_player.teleportTo(_dream, 0.5, 80.0, 0.5, _player.getYRot(), _player.getXRot());
		}

		_player.connection.send(new ClientboundSetTitlesAnimationPacket(10, 400, 10));
		_player.connection.send(new ClientboundSetTitleTextPacket(Component.literal("you are dreaming")));
	}

	public static void executeTick(Entity entity) {
		if (entity == null || !(entity instanceof ServerPlayer _player))
			return;

		CompoundTag _data = _player.getPersistentData();
		if (!_data.getBoolean("dreamActive"))
			return;

		int _t = _data.getInt("dreamTimer") + 1;
		_data.putInt("dreamTimer", _t);

		// за 3 секунды до пробуждения экран «уходит»
		if (_t == 360) {
			_player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 80, 0, false, false, false));
		}

		// 20-я секунда: возврат в обычный мир, к кровати
		if (_t >= 420) {
			_data.putBoolean("dreamActive", false);
			_data.putInt("dreamTimer", 0);
			_player.removeEffect(MobEffects.DARKNESS);

			ServerLevel _back = _player.server.getLevel(Level.OVERWORLD);
			if (_back != null) {
				double _x = _data.getDouble("dreamReturnX");
				double _y = _data.getDouble("dreamReturnY");
				double _z = _data.getDouble("dreamReturnZ");
				_player.teleportTo(_back, _x, _y, _z, _player.getYRot(), _player.getXRot());
			}
		}
	}
}
