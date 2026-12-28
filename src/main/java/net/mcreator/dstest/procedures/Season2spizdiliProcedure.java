package net.mcreator.dstest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import java.util.Optional;

@EventBusSubscriber(modid = "dstest")
public class Season2spizdiliProcedure {

    private static final ResourceKey<Level> DIMENSION =
        ResourceKey.create(
            Registries.DIMENSION,
            ResourceLocation.fromNamespaceAndPath("dstest", "season_1")
        );

    private static final ResourceLocation STRUCTURE =
        ResourceLocation.fromNamespaceAndPath("dstest", "spawnspizdili");

    public static class SpawnData extends SavedData {

        private boolean spawned = false;

        public static final SavedData.Factory<SpawnData> FACTORY =
            new SavedData.Factory<>(
                SpawnData::new,
                SpawnData::load
            );

        public static SpawnData load(CompoundTag tag, HolderLookup.Provider registries) {
            SpawnData data = new SpawnData();
            data.spawned = tag.getBoolean("Spawned");
            return data;
        }

        @Override
        public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
            tag.putBoolean("Spawned", spawned);
            return tag;
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {

        if (!(event.getEntity() instanceof ServerPlayer player))
            return;

        if (player.level().dimension() != DIMENSION)
            return;

        ServerLevel level = (ServerLevel) player.level();

        SpawnData data = level.getDataStorage().computeIfAbsent(
            SpawnData.FACTORY,
            "dstest_spawn_structure"
        );

        if (data.spawned)
            return;

        Optional<StructureTemplate> template =
            level.getStructureManager().get(STRUCTURE);

        if (template.isEmpty())
            return;

        BlockPos pos = player.blockPosition();

        boolean success = template.get().placeInWorld(
            level,
            pos,
            pos,
            new StructurePlaceSettings(),
            level.random,
            2
        );

        if (success) {
            data.spawned = true;
            data.setDirty();
        }
    }
}