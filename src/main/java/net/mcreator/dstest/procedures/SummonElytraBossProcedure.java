package net.mcreator.dstest.procedures;

import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import javax.annotation.Nullable;

@EventBusSubscriber
public class SummonElytraBossProcedure {
	@SubscribeEvent
	public static void onEntityAttacked(LivingDamageEvent.Pre event) {
		if (event.getEntity() != null) {
			execute(event);
		}
	}

	public static void execute() {
		execute(null);
	}

	private static void execute(@Nullable Event event) {
		var srv = net.neoforged.neoforge.server.ServerLifecycleHooks.getCurrentServer();
		if (srv != null) {
			for (var sp : srv.getPlayerList().getPlayers()) {
				var sl = sp.serverLevel();
				var items = sl.getEntitiesOfClass(net.minecraft.world.entity.item.ItemEntity.class, sp.getBoundingBox().inflate(16.0D));
				for (var itemEnt : items) {
					if (itemEnt.getItem().is(net.minecraft.world.item.Items.WITHER_ROSE)) {
						var pos = itemEnt.blockPosition();
						var state = sl.getBlockState(pos);
						var belowState = sl.getBlockState(pos.below());
						boolean inFire = itemEnt.isOnFire() || itemEnt.getRemainingFireTicks() != 0 || itemEnt.isInLava() || state.is(net.minecraft.tags.BlockTags.FIRE) || state.is(net.minecraft.tags.BlockTags.CAMPFIRES)
								|| belowState.is(net.minecraft.tags.BlockTags.FIRE) || belowState.is(net.minecraft.tags.BlockTags.CAMPFIRES) || state.is(net.minecraft.world.level.block.Blocks.LAVA);
						if (inFire) {
							double rx = itemEnt.getX();
							double ry = itemEnt.getY();
							double rz = itemEnt.getZ();
							itemEnt.discard();
							sl.sendParticles(net.minecraft.core.particles.ParticleTypes.SOUL_FIRE_FLAME, rx, ry + 0.5, rz, 40, 0.4, 0.4, 0.4, 0.06);
							sl.playSound(null, pos, net.minecraft.sounds.SoundEvents.WITHER_SPAWN, net.minecraft.sounds.SoundSource.HOSTILE, 0.9F, 1.3F);
							var boss = net.mcreator.dstest.init.DstestModEntities.XX_CREATION_OF_ELYTRA_XX.get().create(sl);
							if (boss != null) {
								boss.moveTo(rx + 2.5, ry + 1.0, rz + 2.5, 0, 0);
								boss.setPersistenceRequired();
								sl.addFreshEntity(boss);
							}
							break;
						}
					}
				}
			}
		}
	}
}