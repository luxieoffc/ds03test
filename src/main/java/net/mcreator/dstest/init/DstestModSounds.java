/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.dstest.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

import net.mcreator.dstest.DstestMod;

public class DstestModSounds {
	public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(Registries.SOUND_EVENT, DstestMod.MODID);
	public static final DeferredHolder<SoundEvent, SoundEvent> DREAMYLANDAMB = REGISTRY.register("dreamylandamb", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("dstest", "dreamylandamb")));
	public static final DeferredHolder<SoundEvent, SoundEvent> VOIDERWALKING = REGISTRY.register("voiderwalking", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("dstest", "voiderwalking")));
	public static final DeferredHolder<SoundEvent, SoundEvent> VOIDERBREATHING = REGISTRY.register("voiderbreathing", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("dstest", "voiderbreathing")));
	public static final DeferredHolder<SoundEvent, SoundEvent> ERIKBOSSFIGHT = REGISTRY.register("erikbossfight", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("dstest", "erikbossfight")));
	public static final DeferredHolder<SoundEvent, SoundEvent> CREATIONOFELYTRA = REGISTRY.register("creationofelytra", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("dstest", "creationofelytra")));
}