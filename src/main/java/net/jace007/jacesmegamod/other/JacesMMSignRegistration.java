package net.jace007.jacesmegamod.other;

import net.jace007.jacesmegamod.block.JacesMMBlocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;

public class JacesMMSignRegistration {

    public static void registerSignBlocks(BlockEntityTypeAddBlocksEvent event) {

        // Regular signs
        event.modify(
                BlockEntityTypes.SIGN,
                JacesMMBlocks.ATOWN_TRUMPHWOOD_SIGN.get(),
                JacesMMBlocks.ATOWN_TRUMPHWOOD_WALL_SIGN.get(),
                JacesMMBlocks.AARON_MULBERRY_SIGN.get(),
                JacesMMBlocks.AARON_MULBERRY_WALL_SIGN.get(),
                JacesMMBlocks.ABBY_CHERRY_SIGN.get(),
                JacesMMBlocks.ABBY_CHERRY_WALL_SIGN.get(),
                JacesMMBlocks.AGRABAH_CEDAR_SIGN.get(),
                JacesMMBlocks.AGRABAH_CEDAR_WALL_SIGN.get()
        );

        // Hanging signs
        event.modify(
                BlockEntityTypes.HANGING_SIGN,
                JacesMMBlocks.ATOWN_TRUMPHWOOD_HANGING_SIGN.get(),
                JacesMMBlocks.ATOWN_TRUMPHWOOD_WALL_HANGING_SIGN.get(),
                JacesMMBlocks.AARON_MULBERRY_HANGING_SIGN.get(),
                JacesMMBlocks.AARON_MULBERRY_WALL_HANGING_SIGN.get(),
                JacesMMBlocks.ABBY_CHERRY_HANGING_SIGN.get(),
                JacesMMBlocks.ABBY_CHERRY_WALL_HANGING_SIGN.get(),
                JacesMMBlocks.AGRABAH_CEDAR_HANGING_SIGN.get(),
                JacesMMBlocks.AGRABAH_CEDAR_WALL_HANGING_SIGN.get()
        );
    }
}