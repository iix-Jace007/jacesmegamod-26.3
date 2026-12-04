package net.jace007.jacesmegamod.datagen;

import net.jace007.jacesmegamod.JacesMegaMod;
import net.jace007.jacesmegamod.block.JacesMMBlocks;
import net.jace007.jacesmegamod.item.JaceMMItems;
import net.jace007.jacesmegamod.tags.JacesMMTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class JacesMMItemTagsProvider extends ItemTagsProvider {
    public JacesMMItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, JacesMegaMod.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {

        // A-Town Trumphwood
        tag(ItemTags.PLANKS)
                .add(JaceMMItems.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS.asItem()));
        tag(ItemTags.LOGS_THAT_BURN)
                .add(JaceMMItems.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG.asItem()))
                .add(JaceMMItems.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_WOOD.asItem()))
                .add(JaceMMItems.getRK(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG.asItem()))
                .add(JaceMMItems.getRK(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_WOOD.asItem()));
        tag(JacesMMTags.Items.ATOWN_TRUMPHWOOD_LOGS)
                .add(JaceMMItems.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG.asItem()))
                .add(JaceMMItems.getRK(JacesMMBlocks.ATOWN_TRUMPHWOOD_WOOD.asItem()))
                .add(JaceMMItems.getRK(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG.asItem()))
                .add(JaceMMItems.getRK(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_WOOD.asItem()));
        tag(ItemTags.SIGNS)
                .add(JaceMMItems.getRK(JaceMMItems.ATOWN_TRUMPHWOOD_SIGN.asItem()));

        tag(ItemTags.HANGING_SIGNS)
                .add(JaceMMItems.getRK(JaceMMItems.ATOWN_TRUMPHWOOD_HANGING_SIGN.asItem()));

        // Aaron Mulberry
        tag(ItemTags.PLANKS)
                .add(JaceMMItems.getRK(JacesMMBlocks.AARON_MULBERRY_PLANKS.asItem()));
        tag(ItemTags.LOGS_THAT_BURN)
                .add(JaceMMItems.getRK(JacesMMBlocks.AARON_MULBERRY_LOG.asItem()))
                .add(JaceMMItems.getRK(JacesMMBlocks.AARON_MULBERRY_WOOD.asItem()))
                .add(JaceMMItems.getRK(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG.asItem()))
                .add(JaceMMItems.getRK(JacesMMBlocks.STRIPPED_AARON_MULBERRY_WOOD.asItem()));
        tag(JacesMMTags.Items.AARON_MULBERRY_LOGS)
                .add(JaceMMItems.getRK(JacesMMBlocks.AARON_MULBERRY_LOG.asItem()))
                .add(JaceMMItems.getRK(JacesMMBlocks.AARON_MULBERRY_WOOD.asItem()))
                .add(JaceMMItems.getRK(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG.asItem()))
                .add(JaceMMItems.getRK(JacesMMBlocks.STRIPPED_AARON_MULBERRY_WOOD.asItem()));
        tag(ItemTags.SIGNS)
                .add(JaceMMItems.getRK(JaceMMItems.AARON_MULBERRY_SIGN.asItem()));

        tag(ItemTags.HANGING_SIGNS)
                .add(JaceMMItems.getRK(JaceMMItems.AARON_MULBERRY_HANGING_SIGN.get()));

        // Abby Cherry
        tag(ItemTags.PLANKS)
                .add(JaceMMItems.getRK(JacesMMBlocks.ABBY_CHERRY_PLANKS.asItem()));
        tag(ItemTags.LOGS_THAT_BURN)
                .add(JaceMMItems.getRK(JacesMMBlocks.ABBY_CHERRY_LOG.asItem()))
                .add(JaceMMItems.getRK(JacesMMBlocks.ABBY_CHERRY_WOOD.asItem()))
                .add(JaceMMItems.getRK(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG.asItem()))
                .add(JaceMMItems.getRK(JacesMMBlocks.STRIPPED_ABBY_CHERRY_WOOD.asItem()));
        tag(JacesMMTags.Items.ABBY_CHERRY_LOGS)
                .add(JaceMMItems.getRK(JacesMMBlocks.ABBY_CHERRY_LOG.asItem()))
                .add(JaceMMItems.getRK(JacesMMBlocks.ABBY_CHERRY_WOOD.asItem()))
                .add(JaceMMItems.getRK(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG.asItem()))
                .add(JaceMMItems.getRK(JacesMMBlocks.STRIPPED_ABBY_CHERRY_WOOD.asItem()));
        tag(ItemTags.SIGNS)
                .add(JaceMMItems.getRK(JaceMMItems.ABBY_CHERRY_SIGN.asItem()));

        tag(ItemTags.HANGING_SIGNS)
                .add(JaceMMItems.getRK(JaceMMItems.ABBY_CHERRY_HANGING_SIGN.get()));

        // Agrabah Cedar
        tag(ItemTags.PLANKS)
                .add(JaceMMItems.getRK(JacesMMBlocks.AGRABAH_CEDAR_PLANKS.asItem()));
        tag(ItemTags.LOGS_THAT_BURN)
                .add(JaceMMItems.getRK(JacesMMBlocks.AGRABAH_CEDAR_LOG.asItem()))
                .add(JaceMMItems.getRK(JacesMMBlocks.AGRABAH_CEDAR_WOOD.asItem()))
                .add(JaceMMItems.getRK(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG.asItem()))
                .add(JaceMMItems.getRK(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_WOOD.asItem()));
        tag(JacesMMTags.Items.AGRABAH_CEDAR_LOGS)
                .add(JaceMMItems.getRK(JacesMMBlocks.AGRABAH_CEDAR_LOG.asItem()))
                .add(JaceMMItems.getRK(JacesMMBlocks.AGRABAH_CEDAR_WOOD.asItem()))
                .add(JaceMMItems.getRK(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG.asItem()))
                .add(JaceMMItems.getRK(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_WOOD.asItem()));
        tag(ItemTags.SIGNS)
                .add(JaceMMItems.getRK(JaceMMItems.AGRABAH_CEDAR_SIGN.asItem()));

        tag(ItemTags.HANGING_SIGNS)
                .add(JaceMMItems.getRK(JaceMMItems.AGRABAH_CEDAR_HANGING_SIGN.get()));

    }
}
