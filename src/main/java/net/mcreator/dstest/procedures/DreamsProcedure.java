package net.mcreator.dstest.procedures;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.tags.BlockTags;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionHand;

@EventBusSubscriber
public class DreamsProcedure {

	@SubscribeEvent
	public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
		if (event.getHand() != InteractionHand.MAIN_HAND)
			return;
		BlockState blockstate = event.getLevel().getBlockState(event.getPos());
		if (!blockstate.is(BlockTags.BEDS))
			return;

		// событие НЕ отменяем: ванильный сон работает как обычно

		// 80% шанс: при пробуждении игрок попадёт в сон (Dream1)
		if (Math.random() < 0.8) {
			if (event.getEntity() instanceof ServerPlayer _player) {
				CompoundTag _data = _player.getPersistentData();
				_data.putDouble("dreamReturnX", _player.getX());
				_data.putDouble("dreamReturnY", _player.getY());
				_data.putDouble("dreamReturnZ", _player.getZ());
				_data.putBoolean("dreamPending", true);
			}
		}
	}
}
