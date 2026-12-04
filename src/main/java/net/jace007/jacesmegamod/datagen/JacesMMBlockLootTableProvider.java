package net.jace007.jacesmegamod.datagen;

import net.jace007.jacesmegamod.block.JacesMMBlocks;
import net.jace007.jacesmegamod.item.JaceMMItems;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import org.jspecify.annotations.NonNull;

import java.util.Set;

public class JacesMMBlockLootTableProvider extends BlockLootSubProvider {
    public JacesMMBlockLootTableProvider(LootTableSubProvider.Context context) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), context);
    }

    @Override
    protected void generate() {

        // A-Town Trumphwood
        dropOther(JacesMMBlocks.ATOWN_TRUMPHWOOD_SIGN.get(),
                JaceMMItems.ATOWN_TRUMPHWOOD_SIGN.get());
        dropOther(JacesMMBlocks.ATOWN_TRUMPHWOOD_WALL_SIGN.get(),
                JaceMMItems.ATOWN_TRUMPHWOOD_SIGN.get());
        dropOther(JacesMMBlocks.ATOWN_TRUMPHWOOD_HANGING_SIGN.get(),
                JaceMMItems.ATOWN_TRUMPHWOOD_HANGING_SIGN.get());
        dropOther(JacesMMBlocks.ATOWN_TRUMPHWOOD_WALL_HANGING_SIGN.get(),
                JaceMMItems.ATOWN_TRUMPHWOOD_HANGING_SIGN.get());
        dropSelf(JacesMMBlocks.ATOWN_TRUMPHWOOD_STAIRS.get());
        dropSelf(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_STAIRS.get());
        dropSelf(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG_STAIRS.get());
        add(JacesMMBlocks.ATOWN_TRUMPHWOOD_SLAB.get(), this ::createSlabItemTable);
        add(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_SLAB.get(), this::createSlabItemTable);
        add(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG_SLAB.get(), this::createSlabItemTable);
        dropSelf(JacesMMBlocks.ATOWN_TRUMPHWOOD_PRESSUREPLATE.get());
        dropSelf(JacesMMBlocks.ATOWN_TRUMPHWOOD_BUTTON.get());
        dropSelf(JacesMMBlocks.ATOWN_TRUMPHWOOD_FENCE.get());
        dropSelf(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_FENCE.get());
        dropSelf(JacesMMBlocks.ATOWN_TRUMPHWOOD_FENCE_GATE.get());
        dropSelf(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_FENCE_GATE.get());
        dropSelf(JacesMMBlocks.ATOWN_TRUMPHWOOD_TRAPDOOR.get());
        dropSelf(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_TRAPDOOR.get());
        add(JacesMMBlocks.ATOWN_TRUMPHWOOD_DOOR.get(), this::createDoorTable);
        dropSelf(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS.get());
        dropSelf(JacesMMBlocks.ATOWN_TRUMPHWOOD_SAPLING.get());
        dropSelf(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG.get());
        dropSelf(JacesMMBlocks.ATOWN_TRUMPHWOOD_WOOD.get());
        dropSelf(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG.get());
        dropSelf(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_WOOD.get());
        add(JacesMMBlocks.ATOWN_TRUMPHWOOD_LEAVES.get(), block -> createLeavesDrops(block,
                JacesMMBlocks.ATOWN_TRUMPHWOOD_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
        add(JacesMMBlocks.POTTED_ATOWN_TRUMPHWOOD_SAPLING.get(), createPotFlowerItemTable(JacesMMBlocks.ATOWN_TRUMPHWOOD_SAPLING));

        // Aaron Mulberry
        dropOther(JacesMMBlocks.AARON_MULBERRY_SIGN.get(),
                JaceMMItems.AARON_MULBERRY_SIGN.get());
        dropOther(JacesMMBlocks.AARON_MULBERRY_WALL_SIGN.get(),
                JaceMMItems.AARON_MULBERRY_SIGN.get());
        dropOther(JacesMMBlocks.AARON_MULBERRY_HANGING_SIGN.get(),
                JaceMMItems.AARON_MULBERRY_HANGING_SIGN.get());
        dropOther(JacesMMBlocks.AARON_MULBERRY_WALL_HANGING_SIGN.get(),
                JaceMMItems.AARON_MULBERRY_HANGING_SIGN.get());
        dropSelf(JacesMMBlocks.AARON_MULBERRY_STAIRS.get());
        dropSelf(JacesMMBlocks.AARON_MULBERRY_LOG_STAIRS.get());
        dropSelf(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG_STAIRS.get());
        add(JacesMMBlocks.AARON_MULBERRY_SLAB.get(), this ::createSlabItemTable);
        add(JacesMMBlocks.AARON_MULBERRY_LOG_SLAB.get(), this::createSlabItemTable);
        add(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG_SLAB.get(), this::createSlabItemTable);
        dropSelf(JacesMMBlocks.AARON_MULBERRY_PRESSUREPLATE.get());
        dropSelf(JacesMMBlocks.AARON_MULBERRY_BUTTON.get());
        dropSelf(JacesMMBlocks.AARON_MULBERRY_FENCE.get());
        dropSelf(JacesMMBlocks.AARON_MULBERRY_LOG_FENCE.get());
        dropSelf(JacesMMBlocks.AARON_MULBERRY_FENCE_GATE.get());
        dropSelf(JacesMMBlocks.AARON_MULBERRY_LOG_FENCE_GATE.get());
        dropSelf(JacesMMBlocks.AARON_MULBERRY_TRAPDOOR.get());
        dropSelf(JacesMMBlocks.AARON_MULBERRY_LOG_TRAPDOOR.get());
        add(JacesMMBlocks.AARON_MULBERRY_DOOR.get(), this::createDoorTable);
        dropSelf(JacesMMBlocks.AARON_MULBERRY_PLANKS.get());
        dropSelf(JacesMMBlocks.AARON_MULBERRY_SAPLING.get());
        dropSelf(JacesMMBlocks.AARON_MULBERRY_LOG.get());
        dropSelf(JacesMMBlocks.AARON_MULBERRY_WOOD.get());
        dropSelf(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG.get());
        dropSelf(JacesMMBlocks.STRIPPED_AARON_MULBERRY_WOOD.get());
        add(JacesMMBlocks.AARON_MULBERRY_LEAVES.get(), block -> createLeavesDrops(block,
                JacesMMBlocks.AARON_MULBERRY_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
        add(JacesMMBlocks.POTTED_AARON_MULBERRY_SAPLING.get(), createPotFlowerItemTable(JacesMMBlocks.AARON_MULBERRY_SAPLING));

        // Abby Cherry
        dropOther(JacesMMBlocks.ABBY_CHERRY_SIGN.get(),
                JaceMMItems.ABBY_CHERRY_SIGN.get());
        dropOther(JacesMMBlocks.ABBY_CHERRY_WALL_SIGN.get(),
                JaceMMItems.ABBY_CHERRY_SIGN.get());
        dropOther(JacesMMBlocks.ABBY_CHERRY_HANGING_SIGN.get(),
                JaceMMItems.ABBY_CHERRY_HANGING_SIGN.get());
        dropOther(JacesMMBlocks.ABBY_CHERRY_WALL_HANGING_SIGN.get(),
                JaceMMItems.ABBY_CHERRY_HANGING_SIGN.get());
        dropSelf(JacesMMBlocks.ABBY_CHERRY_STAIRS.get());
        dropSelf(JacesMMBlocks.ABBY_CHERRY_LOG_STAIRS.get());
        dropSelf(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG_STAIRS.get());
        add(JacesMMBlocks.ABBY_CHERRY_SLAB.get(), this ::createSlabItemTable);
        add(JacesMMBlocks.ABBY_CHERRY_LOG_SLAB.get(), this::createSlabItemTable);
        add(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG_SLAB.get(), this::createSlabItemTable);
        dropSelf(JacesMMBlocks.ABBY_CHERRY_PRESSUREPLATE.get());
        dropSelf(JacesMMBlocks.ABBY_CHERRY_BUTTON.get());
        dropSelf(JacesMMBlocks.ABBY_CHERRY_FENCE.get());
        dropSelf(JacesMMBlocks.ABBY_CHERRY_LOG_FENCE.get());
        dropSelf(JacesMMBlocks.ABBY_CHERRY_FENCE_GATE.get());
        dropSelf(JacesMMBlocks.ABBY_CHERRY_LOG_FENCE_GATE.get());
        dropSelf(JacesMMBlocks.ABBY_CHERRY_TRAPDOOR.get());
        dropSelf(JacesMMBlocks.ABBY_CHERRY_LOG_TRAPDOOR.get());
        add(JacesMMBlocks.ABBY_CHERRY_DOOR.get(), this::createDoorTable);
        dropSelf(JacesMMBlocks.ABBY_CHERRY_PLANKS.get());
        dropSelf(JacesMMBlocks.ABBY_CHERRY_SAPLING.get());
        dropSelf(JacesMMBlocks.ABBY_CHERRY_LOG.get());
        dropSelf(JacesMMBlocks.ABBY_CHERRY_WOOD.get());
        dropSelf(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG.get());
        dropSelf(JacesMMBlocks.STRIPPED_ABBY_CHERRY_WOOD.get());
        add(JacesMMBlocks.ABBY_CHERRY_LEAVES.get(), block -> createLeavesDrops(block,
                JacesMMBlocks.ABBY_CHERRY_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
        add(JacesMMBlocks.POTTED_ABBY_CHERRY_SAPLING.get(), createPotFlowerItemTable(JacesMMBlocks.ABBY_CHERRY_SAPLING));

        // Agrabah Cedar
        dropOther(JacesMMBlocks.AGRABAH_CEDAR_SIGN.get(),
                JaceMMItems.AGRABAH_CEDAR_SIGN.get());
        dropOther(JacesMMBlocks.AGRABAH_CEDAR_WALL_SIGN.get(),
                JaceMMItems.AGRABAH_CEDAR_SIGN.get());
        dropOther(JacesMMBlocks.AGRABAH_CEDAR_HANGING_SIGN.get(),
                JaceMMItems.AGRABAH_CEDAR_HANGING_SIGN.get());
        dropOther(JacesMMBlocks.AGRABAH_CEDAR_WALL_HANGING_SIGN.get(),
                JaceMMItems.AGRABAH_CEDAR_HANGING_SIGN.get());
        dropSelf(JacesMMBlocks.AGRABAH_CEDAR_STAIRS.get());
        dropSelf(JacesMMBlocks.AGRABAH_CEDAR_LOG_STAIRS.get());
        dropSelf(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG_STAIRS.get());
        add(JacesMMBlocks.AGRABAH_CEDAR_SLAB.get(), this ::createSlabItemTable);
        add(JacesMMBlocks.AGRABAH_CEDAR_LOG_SLAB.get(), this::createSlabItemTable);
        add(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG_SLAB.get(), this::createSlabItemTable);
        dropSelf(JacesMMBlocks.AGRABAH_CEDAR_PRESSUREPLATE.get());
        dropSelf(JacesMMBlocks.AGRABAH_CEDAR_BUTTON.get());
        dropSelf(JacesMMBlocks.AGRABAH_CEDAR_FENCE.get());
        dropSelf(JacesMMBlocks.AGRABAH_CEDAR_LOG_FENCE.get());
        dropSelf(JacesMMBlocks.AGRABAH_CEDAR_FENCE_GATE.get());
        dropSelf(JacesMMBlocks.AGRABAH_CEDAR_LOG_FENCE_GATE.get());
        dropSelf(JacesMMBlocks.AGRABAH_CEDAR_TRAPDOOR.get());
        dropSelf(JacesMMBlocks.AGRABAH_CEDAR_LOG_TRAPDOOR.get());
        add(JacesMMBlocks.AGRABAH_CEDAR_DOOR.get(), this::createDoorTable);
        dropSelf(JacesMMBlocks.AGRABAH_CEDAR_PLANKS.get());
        dropSelf(JacesMMBlocks.AGRABAH_CEDAR_SAPLING.get());
        dropSelf(JacesMMBlocks.AGRABAH_CEDAR_LOG.get());
        dropSelf(JacesMMBlocks.AGRABAH_CEDAR_WOOD.get());
        dropSelf(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG.get());
        dropSelf(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_WOOD.get());
        add(JacesMMBlocks.AGRABAH_CEDAR_LEAVES.get(), block -> createLeavesDrops(block,
                JacesMMBlocks.AGRABAH_CEDAR_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
        add(JacesMMBlocks.POTTED_AGRABAH_CEDAR_SAPLING.get(), createPotFlowerItemTable(JacesMMBlocks.AGRABAH_CEDAR_SAPLING));

    }

    @Override
    protected @NonNull Iterable<Block> getKnownBlocks() {
        return JacesMMBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
