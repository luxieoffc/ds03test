/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.dstest.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import net.mcreator.dstest.DstestMod;

@EventBusSubscriber
public class DstestModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DstestMod.MODID);
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> DS = REGISTRY.register("ds",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.dstest.ds")).icon(() -> new ItemStack(DstestModBlocks.DREAMYFLOWERR.get())).displayItems((parameters, tabData) -> {
				tabData.accept(DstestModBlocks.DREAMYGRASS.get().asItem());
				tabData.accept(DstestModBlocks.DREAMYFLOWERR.get().asItem());
				tabData.accept(DstestModBlocks.TREES_WITH_EYES.get().asItem());
				tabData.accept(DstestModItems.DREAM_2.get());
				tabData.accept(DstestModItems.ERIK_LOVER_MINING_7008_SPAWN_EGG.get());
				tabData.accept(DstestModItems.ERIKS_PICK_AXE.get());
			}).withSearchBar().build());

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
			tabData.accept(DstestModItems.SEASON_1.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
			tabData.accept(DstestModItems.VOIDER_SPAWN_EGG.get());
			tabData.accept(DstestModItems.XX_CREATION_OF_ELYTRA_XX_SPAWN_EGG.get());
		}
	}
}