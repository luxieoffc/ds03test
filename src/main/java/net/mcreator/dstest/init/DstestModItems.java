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

import net.mcreator.dstest.item.Season1Item;
import net.mcreator.dstest.item.Dream2Item;
import net.mcreator.dstest.DstestMod;

public class DstestModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(DstestMod.MODID);
	public static final DeferredItem<Item> DREAMYGRASS;
	public static final DeferredItem<Item> DREAMYFLOWERR;
	public static final DeferredItem<Item> TREES_WITH_EYES;
	public static final DeferredItem<Item> DREAM_2;
	public static final DeferredItem<Item> CRYING_LEAVES;
	public static final DeferredItem<Item> SEASON_1;
	static {
		DREAMYGRASS = block(DstestModBlocks.DREAMYGRASS);
		DREAMYFLOWERR = block(DstestModBlocks.DREAMYFLOWERR, new Item.Properties().rarity(Rarity.RARE));
		TREES_WITH_EYES = block(DstestModBlocks.TREES_WITH_EYES, new Item.Properties().rarity(Rarity.RARE).fireResistant());
		DREAM_2 = REGISTRY.register("dream_2", Dream2Item::new);
		CRYING_LEAVES = block(DstestModBlocks.CRYING_LEAVES, new Item.Properties().rarity(Rarity.RARE));
		SEASON_1 = REGISTRY.register("season_1", Season1Item::new);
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