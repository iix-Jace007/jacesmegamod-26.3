package net.jace007.jacesmegamod.worldgen;

import net.jace007.jacesmegamod.JacesMegaMod;
import net.jace007.jacesmegamod.block.JacesMMBlocks;
import net.jace007.jacesmegamod.worldgen.foliage.JacesMMNarrowFoliagePlacer;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

public class JacesMMFeatures {
    // Feature --> Any Type of "build"
    // A Tree ==> Feature -> once Configured (you give values)
    // CF -> Describes HOW something looks like, how it is built.
    public static final ResourceKey<Feature>
            OVERWORLD_BALLOONITE_ORE_KEY = registerKey("overworld_ballonite_ore");

    public static final ResourceKey<Feature>
            ATOWN_TRUMPHWOOD_KEY = registerKey("atown_trumphwood");
    public static final ResourceKey<Feature>
            AARON_MULBERRY_KEY = registerKey("aaron_mulberry");
    public static final ResourceKey<Feature>
            ABBY_CHERRY_KEY = registerKey("abby_cherry");
    public static final ResourceKey<Feature>
            AGRABAH_CEDAR_KEY = registerKey("agrabah_cedar");




    public static void bootstrap(BootstrapContext<Feature> context) {
        RuleTest stoneReplaceables = new
                TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);
        RuleTest deepslateReplaceables = new
                TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);

        //context.register(OVERWORLD_BALLOONITE_ORE_KEY, new OreFeature(List.of(
        //                BlockReplacement.replace(stoneReplaceables,
        //                        JacesMMBlocks.BALLOONITE_ORE.get().defaultBlockState())),7));

        context.register(ATOWN_TRUMPHWOOD_KEY, new TreeFeature.Builder(
                BlockStateProvider.of(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG.get()),
                new StraightTrunkPlacer(6, 0, 0),
                BlockStateProvider.of(JacesMMBlocks.ATOWN_TRUMPHWOOD_LEAVES.get()),
                new JacesMMNarrowFoliagePlacer(ConstantInt.of(3), ConstantInt.of(2)),
                new TwoLayersFeatureSize(1, 0, 2),
                BlockStateProvider.holderOf(Blocks.GRASS_BLOCK)).build());

        context.register(AARON_MULBERRY_KEY, new TreeFeature.Builder(
                BlockStateProvider.of(JacesMMBlocks.AARON_MULBERRY_LOG.get()),
                new StraightTrunkPlacer(6, 0, 0),
                BlockStateProvider.of(JacesMMBlocks.AARON_MULBERRY_LEAVES.get()),
                new JacesMMNarrowFoliagePlacer(ConstantInt.of(3), ConstantInt.of(2)),
                new TwoLayersFeatureSize(1, 0, 2),
                BlockStateProvider.holderOf(Blocks.GRASS_BLOCK)).build());

        context.register(ABBY_CHERRY_KEY, new TreeFeature.Builder(
                BlockStateProvider.of(JacesMMBlocks.ABBY_CHERRY_LOG.get()),
                new StraightTrunkPlacer(6, 0, 0),
                BlockStateProvider.of(JacesMMBlocks.ABBY_CHERRY_LEAVES.get()),
                new JacesMMNarrowFoliagePlacer(ConstantInt.of(3), ConstantInt.of(2)),
                new TwoLayersFeatureSize(1, 0, 2),
                BlockStateProvider.holderOf(Blocks.GRASS_BLOCK)).build());

        context.register(AGRABAH_CEDAR_KEY, new TreeFeature.Builder(
                BlockStateProvider.of(JacesMMBlocks.AGRABAH_CEDAR_LOG.get()),
                new StraightTrunkPlacer(6, 0, 0),
                BlockStateProvider.of(JacesMMBlocks.AGRABAH_CEDAR_LEAVES.get()),
                new JacesMMNarrowFoliagePlacer(ConstantInt.of(3), ConstantInt.of(2)),
                new TwoLayersFeatureSize(1, 0, 2),
                BlockStateProvider.holderOf(Blocks.GRASS_BLOCK)).build());



    }

    public static ResourceKey<Feature> registerKey(String name) {
        return ResourceKey.create(Registries.FEATURE, Identifier.fromNamespaceAndPath(JacesMegaMod.MOD_ID, name));
    }
}