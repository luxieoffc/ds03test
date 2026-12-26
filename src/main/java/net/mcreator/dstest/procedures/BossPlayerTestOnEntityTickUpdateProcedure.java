package net.mcreator.dstest.procedures;

import net.minecraft.world.entity.Entity;

public class BossPlayerTestOnEntityTickUpdateProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		entity.getPersistentData().putDouble("Debug", 0);
	}
}