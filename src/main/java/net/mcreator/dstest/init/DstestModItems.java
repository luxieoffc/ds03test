/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.dstest.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import net.mcreator.dstest.item.Dream1Item;
import net.mcreator.dstest.DstestMod;

public class DstestModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(DstestMod.MODID);
	public static final DeferredItem<Item> DREAMYGRASS;
	public static final DeferredItem<Item> DREAM_1;
	public static final DeferredItem<Item> DREAMYFLOWERR;
	static {
		DREAMYGRASS = block(DstestModBlocks.DREAMYGRASS);
		DREAM_1 = REGISTRY.register("dream_1", Dream1Item::new);
		DREAMYFLOWERR = block(DstestModBlocks.DREAMYFLOWERR, new Item.Properties().rarity(Rarity.RARE));
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), properties));
	}
}