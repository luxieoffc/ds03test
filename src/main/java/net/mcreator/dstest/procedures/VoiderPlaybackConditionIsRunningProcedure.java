package net.mcreator.dstest.procedures;

import net.minecraft.world.entity.Entity;

public class VoiderPlaybackConditionIsRunningProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		return entity.isSprinting();
	}
}