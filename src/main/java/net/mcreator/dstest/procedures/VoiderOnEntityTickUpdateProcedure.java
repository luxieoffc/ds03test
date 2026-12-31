package net.mcreator.dstest.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Entity;

import net.mcreator.dstest.entity.VoiderEntity;
import net.mcreator.dstest.DstestMod;

public class VoiderOnEntityTickUpdateProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof Mob _mobEnt0 && _mobEnt0.isAggressive() && !(entity instanceof VoiderEntity _datEntL1 && _datEntL1.getEntityData().get(VoiderEntity.DATA_IsAngry))) {
			if (entity instanceof VoiderEntity _datEntSetL)
				_datEntSetL.getEntityData().set(VoiderEntity.DATA_IsAngry, true);
			DstestMod.queueServerWork(33, () -> {
				if (entity instanceof VoiderEntity _datEntSetL)
					_datEntSetL.getEntityData().set(VoiderEntity.DATA_IsAngry, false);
			});
		}
	}
}