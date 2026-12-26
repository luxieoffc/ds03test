package net.mcreator.dstest.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.dstest.network.DstestModVariables;

public class DreamsEffectDisplayOverlayIngameProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		return entity.getData(DstestModVariables.PLAYER_VARIABLES).dreameffect;
	}
}