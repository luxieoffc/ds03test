/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.dstest.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import net.mcreator.dstest.DstestMod;

public class DstestModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DstestMod.MODID);
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> DS = REGISTRY.register("ds",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.dstest.ds")).icon(() -> new ItemStack(DstestModBlocks.DREAMYFLOWER.get())).displayItems((parameters, tabData) -> {
				tabData.accept(DstestModItems.DREAM_1.get());
				tabData.accept(DstestModBlocks.DREAMYFLOWER.get().asItem());
			}).build());
}