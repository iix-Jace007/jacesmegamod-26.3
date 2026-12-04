package net.jace007.jacesmegamod.datagen;

import net.jace007.jacesmegamod.JacesMegaMod;
import net.jace007.jacesmegamod.block.JacesMMBlocks;
import net.jace007.jacesmegamod.item.JaceMMItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class JacesMMBlockTagsProvider extends BlockTagsProvider {
    public JacesMMBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, JacesMegaMod.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {

        // A-Town Trumphwood
        tag(BlockTags.STAIRS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_STAIRS.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_STAIRS.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG_STAIRS.get()));
        tag(BlockTags.WOODEN_STAIRS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_STAIRS.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_STAIRS.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG_STAIRS.get()));
        tag(BlockTags.SLABS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_SLAB.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_SLAB.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG_SLAB.get()));
        tag(BlockTags.WOODEN_SLABS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_SLAB.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_SLAB.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG_SLAB.get()));
        tag(BlockTags.PRESSURE_PLATES)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_PRESSUREPLATE.get()));
        tag(BlockTags.WOODEN_PRESSURE_PLATES)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_PRESSUREPLATE.get()));
        tag(BlockTags.BUTTONS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_BUTTON.get()));
        tag(BlockTags.WOODEN_BUTTONS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_BUTTON.get()));
        tag(BlockTags.FENCES)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_FENCE.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_FENCE.get()));
        tag(BlockTags.WOODEN_FENCES)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_FENCE.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_FENCE.get()));
        tag(BlockTags.FENCE_GATES)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_FENCE_GATE.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_FENCE_GATE.get()));
        tag(BlockTags.LEAVES)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_LEAVES.get()));
        tag(BlockTags.PREVENTS_NEARBY_LEAF_DECAY)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_WOOD.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_WOOD.get()));
        tag(BlockTags.STANDING_SIGNS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_SIGN.get()));
        tag(BlockTags.WALL_SIGNS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_WALL_SIGN.get()));
        tag(BlockTags.CEILING_HANGING_SIGNS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_HANGING_SIGN.get()));
        tag(BlockTags.WALL_HANGING_SIGNS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_WALL_HANGING_SIGN.get()));

        // Aaron Mulberry
        tag(BlockTags.STAIRS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AARON_MULBERRY_STAIRS.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AARON_MULBERRY_LOG_STAIRS.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG_STAIRS.get()));
        tag(BlockTags.WOODEN_STAIRS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AARON_MULBERRY_STAIRS.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AARON_MULBERRY_LOG_STAIRS.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG_STAIRS.get()));
        tag(BlockTags.SLABS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AARON_MULBERRY_SLAB.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AARON_MULBERRY_LOG_SLAB.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG_SLAB.get()));
        tag(BlockTags.WOODEN_SLABS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AARON_MULBERRY_SLAB.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AARON_MULBERRY_LOG_SLAB.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG_SLAB.get()));
        tag(BlockTags.PRESSURE_PLATES)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AARON_MULBERRY_PRESSUREPLATE.get()));
        tag(BlockTags.WOODEN_PRESSURE_PLATES)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AARON_MULBERRY_PRESSUREPLATE.get()));
        tag(BlockTags.BUTTONS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AARON_MULBERRY_BUTTON.get()));
        tag(BlockTags.WOODEN_BUTTONS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AARON_MULBERRY_BUTTON.get()));
        tag(BlockTags.FENCES)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AARON_MULBERRY_FENCE.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AARON_MULBERRY_LOG_FENCE.get()));
        tag(BlockTags.WOODEN_FENCES)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AARON_MULBERRY_FENCE.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AARON_MULBERRY_LOG_FENCE.get()));
        tag(BlockTags.FENCE_GATES)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AARON_MULBERRY_FENCE_GATE.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AARON_MULBERRY_LOG_FENCE_GATE.get()));
        tag(BlockTags.LEAVES)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AARON_MULBERRY_LEAVES.get()));
        tag(BlockTags.PREVENTS_NEARBY_LEAF_DECAY)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AARON_MULBERRY_LOG.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AARON_MULBERRY_WOOD.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.STRIPPED_AARON_MULBERRY_WOOD.get()));
        tag(BlockTags.STANDING_SIGNS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AARON_MULBERRY_SIGN.get()));
        tag(BlockTags.WALL_SIGNS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AARON_MULBERRY_WALL_SIGN.get()));
        tag(BlockTags.CEILING_HANGING_SIGNS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AARON_MULBERRY_HANGING_SIGN.get()));
        tag(BlockTags.WALL_HANGING_SIGNS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AARON_MULBERRY_WALL_HANGING_SIGN.get()));

        // Abby Cherry
        tag(BlockTags.STAIRS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ABBY_CHERRY_STAIRS.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ABBY_CHERRY_LOG_STAIRS.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG_STAIRS.get()));
        tag(BlockTags.WOODEN_STAIRS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ABBY_CHERRY_STAIRS.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ABBY_CHERRY_LOG_STAIRS.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG_STAIRS.get()));
        tag(BlockTags.SLABS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ABBY_CHERRY_SLAB.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ABBY_CHERRY_LOG_SLAB.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG_SLAB.get()));
        tag(BlockTags.WOODEN_SLABS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ABBY_CHERRY_SLAB.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ABBY_CHERRY_LOG_SLAB.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG_SLAB.get()));
        tag(BlockTags.PRESSURE_PLATES)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ABBY_CHERRY_PRESSUREPLATE.get()));
        tag(BlockTags.WOODEN_PRESSURE_PLATES)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ABBY_CHERRY_PRESSUREPLATE.get()));
        tag(BlockTags.BUTTONS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ABBY_CHERRY_BUTTON.get()));
        tag(BlockTags.WOODEN_BUTTONS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ABBY_CHERRY_BUTTON.get()));
        tag(BlockTags.FENCES)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ABBY_CHERRY_FENCE.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ABBY_CHERRY_LOG_FENCE.get()));
        tag(BlockTags.WOODEN_FENCES)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ABBY_CHERRY_FENCE.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ABBY_CHERRY_LOG_FENCE.get()));
        tag(BlockTags.FENCE_GATES)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ABBY_CHERRY_FENCE_GATE.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ABBY_CHERRY_LOG_FENCE_GATE.get()));
        tag(BlockTags.LEAVES)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ABBY_CHERRY_LEAVES.get()));
        tag(BlockTags.PREVENTS_NEARBY_LEAF_DECAY)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ABBY_CHERRY_LOG.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ABBY_CHERRY_WOOD.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.STRIPPED_ABBY_CHERRY_WOOD.get()));
        tag(BlockTags.STANDING_SIGNS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ABBY_CHERRY_SIGN.get()));
        tag(BlockTags.WALL_SIGNS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ABBY_CHERRY_WALL_SIGN.get()));
        tag(BlockTags.CEILING_HANGING_SIGNS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ABBY_CHERRY_HANGING_SIGN.get()));
        tag(BlockTags.WALL_HANGING_SIGNS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.ABBY_CHERRY_WALL_HANGING_SIGN.get()));

        // Agrabah Cedar
        tag(BlockTags.STAIRS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AGRABAH_CEDAR_STAIRS.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AGRABAH_CEDAR_LOG_STAIRS.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG_STAIRS.get()));
        tag(BlockTags.WOODEN_STAIRS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AGRABAH_CEDAR_STAIRS.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AGRABAH_CEDAR_LOG_STAIRS.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG_STAIRS.get()));
        tag(BlockTags.SLABS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AGRABAH_CEDAR_SLAB.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AGRABAH_CEDAR_LOG_SLAB.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG_SLAB.get()));
        tag(BlockTags.WOODEN_SLABS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AGRABAH_CEDAR_SLAB.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AGRABAH_CEDAR_LOG_SLAB.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG_SLAB.get()));
        tag(BlockTags.PRESSURE_PLATES)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AGRABAH_CEDAR_PRESSUREPLATE.get()));
        tag(BlockTags.WOODEN_PRESSURE_PLATES)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AGRABAH_CEDAR_PRESSUREPLATE.get()));
        tag(BlockTags.BUTTONS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AGRABAH_CEDAR_BUTTON.get()));
        tag(BlockTags.WOODEN_BUTTONS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AGRABAH_CEDAR_BUTTON.get()));
        tag(BlockTags.FENCES)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AGRABAH_CEDAR_FENCE.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AGRABAH_CEDAR_LOG_FENCE.get()));
        tag(BlockTags.WOODEN_FENCES)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AGRABAH_CEDAR_FENCE.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AGRABAH_CEDAR_LOG_FENCE.get()));
        tag(BlockTags.FENCE_GATES)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AGRABAH_CEDAR_FENCE_GATE.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AGRABAH_CEDAR_LOG_FENCE_GATE.get()));
        tag(BlockTags.LEAVES)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AGRABAH_CEDAR_LEAVES.get()));
        tag(BlockTags.PREVENTS_NEARBY_LEAF_DECAY)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AGRABAH_CEDAR_LOG.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AGRABAH_CEDAR_WOOD.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG.get()))
                .add(JacesMMBlocks.getRK(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_WOOD.get()));
        tag(BlockTags.STANDING_SIGNS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AGRABAH_CEDAR_SIGN.get()));
        tag(BlockTags.WALL_SIGNS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AGRABAH_CEDAR_WALL_SIGN.get()));
        tag(BlockTags.CEILING_HANGING_SIGNS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AGRABAH_CEDAR_HANGING_SIGN.get()));
        tag(BlockTags.WALL_HANGING_SIGNS)
                .add(JacesMMBlocks.getRK(JacesMMBlocks.AGRABAH_CEDAR_WALL_HANGING_SIGN.get()));
    }
}