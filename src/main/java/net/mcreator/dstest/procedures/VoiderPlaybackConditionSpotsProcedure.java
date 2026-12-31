package net.mcreator.dstest.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.dstest.entity.VoiderEntity;

public class VoiderPlaybackConditionSpotsProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		return entity instanceof VoiderEntity _datEntL0 && _datEntL0.getEntityData().get(VoiderEntity.DATA_IsAngry);
	}
}