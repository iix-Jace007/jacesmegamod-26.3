package net.jace007.jacesmegamod.worldgen.foliage;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;

public class JacesMMNarrowFoliagePlacer extends FoliagePlacer {

    // Codec
    public static final MapCodec<JacesMMNarrowFoliagePlacer> CODEC =
            RecordCodecBuilder.mapCodec(instance ->
                    foliagePlacerParts(instance).apply(
                            instance,
                            JacesMMNarrowFoliagePlacer::new
                    )
            );

    // Constructor
    public JacesMMNarrowFoliagePlacer(
            IntProvider radius,
            IntProvider offset
    ) {
        super(radius, offset);
    }

    // Foliage Placer Type
    @Override
    protected FoliagePlacerType<?> type() {
        return JacesMMFoliagePlacerTypes.NARROW.get();
    }

    // Create Foliage
    @Override
    protected void createFoliage(
            WorldGenLevel level,
            FoliageSetter foliageSetter,
            RandomSource random,
            TreeFeature tree,
            int treeHeight,
            FoliageAttachment foliageAttachment,
            int foliageHeight,
            int leafRadius,
            int offset
    ) {
        BlockPos center = foliageAttachment.pos();

        // Four layers of leaves around the trunk.
        for (int y = 0; y < 4; y++) {
            BlockPos layer = center.below(y);

            tryPlaceLeaf(level, foliageSetter, random, tree, layer.north());
            tryPlaceLeaf(level, foliageSetter, random, tree, layer.south());
            tryPlaceLeaf(level, foliageSetter, random, tree, layer.east());
            tryPlaceLeaf(level, foliageSetter, random, tree, layer.west());
        }

        // One leaf above the trunk.
        tryPlaceLeaf(
                level,
                foliageSetter,
                random,
                tree,
                center.above()
        );
    }

    // Foliage Height
    @Override
    public int foliageHeight(
            RandomSource random,
            int treeHeight,
            TreeFeature tree
    ) {
        return Math.min(4, treeHeight);
    }

    // Skip Location
    @Override
    protected boolean shouldSkipLocation(
            RandomSource random,
            int dx,
            int y,
            int dz,
            int currentRadius,
            boolean doubleTrunk
    ) {
        return false;
    }
}