/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.dstest.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.registries.Registries;

import net.mcreator.dstest.entity.XxCreationOfElytraXxEntity;
import net.mcreator.dstest.entity.VoiderEntity;
import net.mcreator.dstest.entity.ErikLoverMining7008Entity;
import net.mcreator.dstest.DstestMod;

@EventBusSubscriber
public class DstestModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(Registries.ENTITY_TYPE, DstestMod.MODID);
	public static final DeferredHolder<EntityType<?>, EntityType<VoiderEntity>> VOIDER = register("voider",
			EntityType.Builder.<VoiderEntity>of(VoiderEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<ErikLoverMining7008Entity>> ERIK_LOVER_MINING_7008 = register("erik_lover_mining_7008",
			EntityType.Builder.<ErikLoverMining7008Entity>of(ErikLoverMining7008Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<XxCreationOfElytraXxEntity>> XX_CREATION_OF_ELYTRA_XX = register("xx_creation_of_elytra_xx",
			EntityType.Builder.<XxCreationOfElytraXxEntity>of(XxCreationOfElytraXxEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).sized(0.6f, 1.8f));

	// Start of user code block custom entities
	// End of user code block custom entities
	private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(registryname));
	}

	@SubscribeEvent
	public static void init(RegisterSpawnPlacementsEvent event) {
		VoiderEntity.init(event);
		ErikLoverMining7008Entity.init(event);
		XxCreationOfElytraXxEntity.init(event);
	}

	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(VOIDER.get(), VoiderEntity.createAttributes().build());
		event.put(ERIK_LOVER_MINING_7008.get(), ErikLoverMining7008Entity.createAttributes().build());
		event.put(XX_CREATION_OF_ELYTRA_XX.get(), XxCreationOfElytraXxEntity.createAttributes().build());
	}
}