package net.jace007.jacesmegamod.datagen;

import net.jace007.jacesmegamod.worldgen.JacesMMBiomeModifiers;
import net.jace007.jacesmegamod.worldgen.JacesMMFeatures;
import net.jace007.jacesmegamod.worldgen.JacesMMPlacedFeatures;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.resources.RegistryDataLoader;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class JacesMMDatapackProvider {
    public static final RegistrySetBuilder WORLD_BUILDER = new RegistrySetBuilder()
            .add(Registries.FEATURE, JacesMMFeatures::bootstrap)
            .add(Registries.PLACED_FEATURE, JacesMMPlacedFeatures::bootstrap);

    public static final RegistrySetBuilder RELOADABLE_BUILDER = new RegistrySetBuilder()
                .add(Registries.LOOT_TABLE, new LootTableProvider(Set.of(), List.of(
                        new LootTableProvider.SubProviderEntry(JacesMMBlockLootTableProvider::new, LootContextParamSets.BLOCK))))
                .add(JacesMMRecipeProvider.create());

}
