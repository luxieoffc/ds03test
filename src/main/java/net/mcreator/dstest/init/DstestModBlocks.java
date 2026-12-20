/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.dstest.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.Block;

import net.mcreator.dstest.block.DreamygrassBlock;
import net.mcreator.dstest.block.DreamyflowerrBlock;
import net.mcreator.dstest.block.Dream1PortalBlock;
import net.mcreator.dstest.DstestMod;

public class DstestModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(DstestMod.MODID);
	public static final DeferredBlock<Block> DREAMYGRASS;
	public static final DeferredBlock<Block> DREAM_1_PORTAL;
	public static final DeferredBlock<Block> DREAMYFLOWERR;
	static {
		DREAMYGRASS = REGISTRY.register("dreamygrass", DreamygrassBlock::new);
		DREAM_1_PORTAL = REGISTRY.register("dream_1_portal", Dream1PortalBlock::new);
		DREAMYFLOWERR = REGISTRY.register("dreamyflowerr", DreamyflowerrBlock::new);
	}
	// Start of user code block custom blocks
	// End of user code block custom blocks
}