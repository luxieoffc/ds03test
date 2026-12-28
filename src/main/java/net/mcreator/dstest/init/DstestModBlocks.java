/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.dstest.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.Block;

import net.mcreator.dstest.block.*;
import net.mcreator.dstest.DstestMod;

public class DstestModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(DstestMod.MODID);
	public static final DeferredBlock<Block> DREAMYGRASS;
	public static final DeferredBlock<Block> DREAMYFLOWERR;
	public static final DeferredBlock<Block> TREES_WITH_EYES;
	public static final DeferredBlock<Block> DREAM_2_PORTAL;
	public static final DeferredBlock<Block> CRYING_LEAVES;
	public static final DeferredBlock<Block> SEASON_1_PORTAL;
	static {
		DREAMYGRASS = REGISTRY.register("dreamygrass", DreamygrassBlock::new);
		DREAMYFLOWERR = REGISTRY.register("dreamyflowerr", DreamyflowerrBlock::new);
		TREES_WITH_EYES = REGISTRY.register("trees_with_eyes", TreesWithEyesBlock::new);
		DREAM_2_PORTAL = REGISTRY.register("dream_2_portal", Dream2PortalBlock::new);
		CRYING_LEAVES = REGISTRY.register("crying_leaves", CryingLeavesBlock::new);
		SEASON_1_PORTAL = REGISTRY.register("season_1_portal", Season1PortalBlock::new);
	}
	// Start of user code block custom blocks
	// End of user code block custom blocks
}