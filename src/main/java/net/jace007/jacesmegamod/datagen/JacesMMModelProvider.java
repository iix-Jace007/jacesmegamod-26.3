package net.jace007.jacesmegamod.datagen;

import net.jace007.jacesmegamod.JacesMegaMod;
import net.jace007.jacesmegamod.block.JacesMMBlocks;
import net.jace007.jacesmegamod.model.signs.JacesMMSignModelGenerator;
import net.jace007.jacesmegamod.item.JaceMMItems;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.*;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

public class JacesMMModelProvider extends ModelProvider {
    public JacesMMModelProvider(PackOutput output) {
        super(output, JacesMegaMod.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {

        //* ITEMS *//

        //itemModels.generateFlatItem(JaceMMItems.GOTHITE_INGOT.get(), ModelTemplates.FLAT_ITEM);
        //itemModels.generateFlatItem(JaceMMItems.BALLOONITE.get(), ModelTemplates.FLAT_ITEM);

        //* BLOCKS *//

        //blockModels.createTrivialCube(JacesMMBlocks.BALLOONITE_BLOCK.get());
        //blockModels.createTrivialCube(JacesMMBlocks.BALLOONITE_ORE.get());

        // A-Town Trumphwood
        blockModels.createTintedLeaves(
                JacesMMBlocks.ATOWN_TRUMPHWOOD_LEAVES.get(), TexturedModel.LEAVES, -1);
        blockModels.createPlantWithDefaultItem(
                JacesMMBlocks.ATOWN_TRUMPHWOOD_SAPLING.get(), JacesMMBlocks.POTTED_ATOWN_TRUMPHWOOD_SAPLING.get(),
                BlockModelGenerators.PlantType.NOT_TINTED);
        itemModels.generateFlatItem(
                JacesMMBlocks.ATOWN_TRUMPHWOOD_HANGING_SIGN.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(
                JacesMMBlocks.ATOWN_TRUMPHWOOD_SIGN.get().asItem(), ModelTemplates.FLAT_ITEM);
        blockModels.woodProvider(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG.get())
                .logWithHorizontal(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG.get())
                .wood(JacesMMBlocks.ATOWN_TRUMPHWOOD_WOOD.get());
        blockModels.woodProvider(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG.get())
                .logWithHorizontal(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG.get())
                .wood(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_WOOD.get());
        blockModels.familyWithExistingFullBlock(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG.get())
                .stairs(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_STAIRS.get())
                .slab(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_SLAB.get())
                .fence(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_FENCE.get())
                .fenceGate(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_FENCE_GATE.get())
                .trapdoor(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_TRAPDOOR.get());
        blockModels.familyWithExistingFullBlock(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG.get())
                .stairs(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG_STAIRS.get())
                .slab(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG_SLAB.get());
        blockModels.family(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS.get())
                .stairs(JacesMMBlocks.ATOWN_TRUMPHWOOD_STAIRS.get())
                .slab(JacesMMBlocks.ATOWN_TRUMPHWOOD_SLAB.get())
                .pressurePlate(JacesMMBlocks.ATOWN_TRUMPHWOOD_PRESSUREPLATE.get())
                .button(JacesMMBlocks.ATOWN_TRUMPHWOOD_BUTTON.get())
                .fence(JacesMMBlocks.ATOWN_TRUMPHWOOD_FENCE.get())
                .fenceGate(JacesMMBlocks.ATOWN_TRUMPHWOOD_FENCE_GATE.get())
                .door(JacesMMBlocks.ATOWN_TRUMPHWOOD_DOOR.get())
                .trapdoor(JacesMMBlocks.ATOWN_TRUMPHWOOD_TRAPDOOR.get());
        generateBoatItem(itemModels, JaceMMItems.ATOWN_TRUMPHWOOD_BOAT.get(),
                "item/boat/atown_trumphwood", false);
        generateBoatItem(itemModels, JaceMMItems.ATOWN_TRUMPHWOOD_CHEST_BOAT.get(),
                "item/chest_boat/atown_trumphwood", true);


        // Aaron Mulberry
        blockModels.createTintedLeaves(
                JacesMMBlocks.AARON_MULBERRY_LEAVES.get(), TexturedModel.LEAVES, -1);
        blockModels.createPlantWithDefaultItem(
                JacesMMBlocks.AARON_MULBERRY_SAPLING.get(), JacesMMBlocks.POTTED_AARON_MULBERRY_SAPLING.get(),
                BlockModelGenerators.PlantType.NOT_TINTED);
        itemModels.generateFlatItem(
                JacesMMBlocks.AARON_MULBERRY_HANGING_SIGN.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(
                JacesMMBlocks.AARON_MULBERRY_SIGN.get().asItem(), ModelTemplates.FLAT_ITEM);
        blockModels.woodProvider(JacesMMBlocks.AARON_MULBERRY_LOG.get())
                .logWithHorizontal(JacesMMBlocks.AARON_MULBERRY_LOG.get())
                .wood(JacesMMBlocks.AARON_MULBERRY_WOOD.get());
        blockModels.woodProvider(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG.get())
                .logWithHorizontal(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG.get())
                .wood(JacesMMBlocks.STRIPPED_AARON_MULBERRY_WOOD.get());
        blockModels.familyWithExistingFullBlock(JacesMMBlocks.AARON_MULBERRY_LOG.get())
                .stairs(JacesMMBlocks.AARON_MULBERRY_LOG_STAIRS.get())
                .slab(JacesMMBlocks.AARON_MULBERRY_LOG_SLAB.get())
                .fence(JacesMMBlocks.AARON_MULBERRY_LOG_FENCE.get())
                .fenceGate(JacesMMBlocks.AARON_MULBERRY_LOG_FENCE_GATE.get())
                .trapdoor(JacesMMBlocks.AARON_MULBERRY_LOG_TRAPDOOR.get());
        blockModels.familyWithExistingFullBlock(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG.get())
                .stairs(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG_STAIRS.get())
                .slab(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG_SLAB.get());
        blockModels.family(JacesMMBlocks.AARON_MULBERRY_PLANKS.get())
                .stairs(JacesMMBlocks.AARON_MULBERRY_STAIRS.get())
                .slab(JacesMMBlocks.AARON_MULBERRY_SLAB.get())
                .pressurePlate(JacesMMBlocks.AARON_MULBERRY_PRESSUREPLATE.get())
                .button(JacesMMBlocks.AARON_MULBERRY_BUTTON.get())
                .fence(JacesMMBlocks.AARON_MULBERRY_FENCE.get())
                .fenceGate(JacesMMBlocks.AARON_MULBERRY_FENCE_GATE.get())
                .door(JacesMMBlocks.AARON_MULBERRY_DOOR.get())
                .trapdoor(JacesMMBlocks.AARON_MULBERRY_TRAPDOOR.get());
        generateBoatItem(itemModels, JaceMMItems.AARON_MULBERRY_BOAT.get(),
                "item/boat/aaron_mulberry", false);
        generateBoatItem(itemModels, JaceMMItems.AARON_MULBERRY_CHEST_BOAT.get(),
                "item/chest_boat/aaron_mulberry", true);

        // Abby Cherry
        blockModels.createTintedLeaves(
                JacesMMBlocks.ABBY_CHERRY_LEAVES.get(), TexturedModel.LEAVES, -1);
        blockModels.createPlantWithDefaultItem(
                JacesMMBlocks.ABBY_CHERRY_SAPLING.get(), JacesMMBlocks.POTTED_ABBY_CHERRY_SAPLING.get(),
                BlockModelGenerators.PlantType.NOT_TINTED);
        itemModels.generateFlatItem(
                JacesMMBlocks.ABBY_CHERRY_HANGING_SIGN.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(
                JacesMMBlocks.ABBY_CHERRY_SIGN.get().asItem(), ModelTemplates.FLAT_ITEM);
        blockModels.woodProvider(JacesMMBlocks.ABBY_CHERRY_LOG.get())
                .logWithHorizontal(JacesMMBlocks.ABBY_CHERRY_LOG.get())
                .wood(JacesMMBlocks.ABBY_CHERRY_WOOD.get());
        blockModels.woodProvider(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG.get())
                .logWithHorizontal(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG.get())
                .wood(JacesMMBlocks.STRIPPED_ABBY_CHERRY_WOOD.get());
        blockModels.familyWithExistingFullBlock(JacesMMBlocks.ABBY_CHERRY_LOG.get())
                .stairs(JacesMMBlocks.ABBY_CHERRY_LOG_STAIRS.get())
                .slab(JacesMMBlocks.ABBY_CHERRY_LOG_SLAB.get())
                .fence(JacesMMBlocks.ABBY_CHERRY_LOG_FENCE.get())
                .fenceGate(JacesMMBlocks.ABBY_CHERRY_LOG_FENCE_GATE.get())
                .trapdoor(JacesMMBlocks.ABBY_CHERRY_LOG_TRAPDOOR.get());
        blockModels.familyWithExistingFullBlock(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG.get())
                .stairs(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG_STAIRS.get())
                .slab(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG_SLAB.get());
        blockModels.family(JacesMMBlocks.ABBY_CHERRY_PLANKS.get())
                .stairs(JacesMMBlocks.ABBY_CHERRY_STAIRS.get())
                .slab(JacesMMBlocks.ABBY_CHERRY_SLAB.get())
                .pressurePlate(JacesMMBlocks.ABBY_CHERRY_PRESSUREPLATE.get())
                .button(JacesMMBlocks.ABBY_CHERRY_BUTTON.get())
                .fence(JacesMMBlocks.ABBY_CHERRY_FENCE.get())
                .fenceGate(JacesMMBlocks.ABBY_CHERRY_FENCE_GATE.get())
                .door(JacesMMBlocks.ABBY_CHERRY_DOOR.get())
                .trapdoor(JacesMMBlocks.ABBY_CHERRY_TRAPDOOR.get());
        generateBoatItem(itemModels, JaceMMItems.ABBY_CHERRY_BOAT.get(),
                "item/boat/abby_cherry", false);
        generateBoatItem(itemModels, JaceMMItems.ABBY_CHERRY_CHEST_BOAT.get(),
                "item/chest_boat/abby_cherry", true);

        //Abyssal Mangrove
        blockModels.createTintedLeaves(
                JacesMMBlocks.ABYSSAL_MANGROVE_LEAVES.get(), TexturedModel.LEAVES, -1);
        blockModels.createPlantWithDefaultItem(
                JacesMMBlocks.ABYSSAL_MANGROVE_SAPLING.get(), JacesMMBlocks.POTTED_ABYSSAL_MANGROVE_SAPLING.get(),
                BlockModelGenerators.PlantType.NOT_TINTED);
        itemModels.generateFlatItem(
                JacesMMBlocks.ABYSSAL_MANGROVE_HANGING_SIGN.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(
                JacesMMBlocks.ABYSSAL_MANGROVE_SIGN.get().asItem(), ModelTemplates.FLAT_ITEM);
        blockModels.woodProvider(JacesMMBlocks.ABYSSAL_MANGROVE_LOG.get())
                .logWithHorizontal(JacesMMBlocks.ABYSSAL_MANGROVE_LOG.get())
                .wood(JacesMMBlocks.ABYSSAL_MANGROVE_WOOD.get());
        blockModels.woodProvider(JacesMMBlocks.STRIPPED_ABYSSAL_MANGROVE_LOG.get())
                .logWithHorizontal(JacesMMBlocks.STRIPPED_ABYSSAL_MANGROVE_LOG.get())
                .wood(JacesMMBlocks.STRIPPED_ABYSSAL_MANGROVE_WOOD.get());
        blockModels.familyWithExistingFullBlock(JacesMMBlocks.ABYSSAL_MANGROVE_LOG.get())
                .stairs(JacesMMBlocks.ABYSSAL_MANGROVE_LOG_STAIRS.get())
                .slab(JacesMMBlocks.ABYSSAL_MANGROVE_LOG_SLAB.get())
                .fence(JacesMMBlocks.ABYSSAL_MANGROVE_LOG_FENCE.get())
                .fenceGate(JacesMMBlocks.ABYSSAL_MANGROVE_LOG_FENCE_GATE.get())
                .trapdoor(JacesMMBlocks.ABYSSAL_MANGROVE_LOG_TRAPDOOR.get());
        blockModels.familyWithExistingFullBlock(JacesMMBlocks.STRIPPED_ABYSSAL_MANGROVE_LOG.get())
                .stairs(JacesMMBlocks.STRIPPED_ABYSSAL_MANGROVE_LOG_STAIRS.get())
                .slab(JacesMMBlocks.STRIPPED_ABYSSAL_MANGROVE_LOG_SLAB.get());
        blockModels.family(JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS.get())
                .stairs(JacesMMBlocks.ABYSSAL_MANGROVE_STAIRS.get())
                .slab(JacesMMBlocks.ABYSSAL_MANGROVE_SLAB.get())
                .pressurePlate(JacesMMBlocks.ABYSSAL_MANGROVE_PRESSUREPLATE.get())
                .button(JacesMMBlocks.ABYSSAL_MANGROVE_BUTTON.get())
                .fence(JacesMMBlocks.ABYSSAL_MANGROVE_FENCE.get())
                .fenceGate(JacesMMBlocks.ABYSSAL_MANGROVE_FENCE_GATE.get())
                .door(JacesMMBlocks.ABYSSAL_MANGROVE_DOOR.get())
                .trapdoor(JacesMMBlocks.ABYSSAL_MANGROVE_TRAPDOOR.get());
        generateBoatItem(itemModels, JaceMMItems.ABYSSAL_MANGROVE_BOAT.get(),
                "item/boat/abyssal_mangrove", false);
        generateBoatItem(itemModels, JaceMMItems.ABYSSAL_MANGROVE_CHEST_BOAT.get(),
                "item/chest_boat/abyssal_mangrove", true);

        // Agrabah Cedar
        blockModels.createTintedLeaves(
                JacesMMBlocks.AGRABAH_CEDAR_LEAVES.get(), TexturedModel.LEAVES, -1);
        blockModels.createPlantWithDefaultItem(
                JacesMMBlocks.AGRABAH_CEDAR_SAPLING.get(), JacesMMBlocks.POTTED_AGRABAH_CEDAR_SAPLING.get(),
                BlockModelGenerators.PlantType.NOT_TINTED);
        itemModels.generateFlatItem(
                JacesMMBlocks.AGRABAH_CEDAR_HANGING_SIGN.get().asItem(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(
                JacesMMBlocks.AGRABAH_CEDAR_SIGN.get().asItem(), ModelTemplates.FLAT_ITEM);
        blockModels.woodProvider(JacesMMBlocks.AGRABAH_CEDAR_LOG.get())
                .logWithHorizontal(JacesMMBlocks.AGRABAH_CEDAR_LOG.get())
                .wood(JacesMMBlocks.AGRABAH_CEDAR_WOOD.get());
        blockModels.woodProvider(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG.get())
                .logWithHorizontal(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG.get())
                .wood(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_WOOD.get());
        blockModels.familyWithExistingFullBlock(JacesMMBlocks.AGRABAH_CEDAR_LOG.get())
                .stairs(JacesMMBlocks.AGRABAH_CEDAR_LOG_STAIRS.get())
                .slab(JacesMMBlocks.AGRABAH_CEDAR_LOG_SLAB.get())
                .fence(JacesMMBlocks.AGRABAH_CEDAR_LOG_FENCE.get())
                .fenceGate(JacesMMBlocks.AGRABAH_CEDAR_LOG_FENCE_GATE.get())
                .trapdoor(JacesMMBlocks.AGRABAH_CEDAR_LOG_TRAPDOOR.get());
        blockModels.familyWithExistingFullBlock(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG.get())
                .stairs(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG_STAIRS.get())
                .slab(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG_SLAB.get());
        blockModels.family(JacesMMBlocks.AGRABAH_CEDAR_PLANKS.get())
                .stairs(JacesMMBlocks.AGRABAH_CEDAR_STAIRS.get())
                .slab(JacesMMBlocks.AGRABAH_CEDAR_SLAB.get())
                .pressurePlate(JacesMMBlocks.AGRABAH_CEDAR_PRESSUREPLATE.get())
                .button(JacesMMBlocks.AGRABAH_CEDAR_BUTTON.get())
                .fence(JacesMMBlocks.AGRABAH_CEDAR_FENCE.get())
                .fenceGate(JacesMMBlocks.AGRABAH_CEDAR_FENCE_GATE.get())
                .door(JacesMMBlocks.AGRABAH_CEDAR_DOOR.get())
                .trapdoor(JacesMMBlocks.AGRABAH_CEDAR_TRAPDOOR.get());
        generateBoatItem(itemModels, JaceMMItems.AGRABAH_CEDAR_BOAT.get(),
                "item/boat/agrabah_cedar", false);
        generateBoatItem(itemModels, JaceMMItems.AGRABAH_CEDAR_CHEST_BOAT.get(),
                "item/chest_boat/agrabah_cedar", true);

        /* signs */
        JacesMMSignModelGenerator.register(blockModels);
    }

    private static void generateBoatItem(
            ItemModelGenerators itemModels,
            Item item,
            String texturePath,
            boolean chestBoat)
    {
        Identifier texture = Identifier.fromNamespaceAndPath(
                JacesMegaMod.MOD_ID,
                texturePath
        );

        itemModels.generateFlatItem(
                item,
                texture,
                ModelTemplates.FLAT_ITEM
        );
    }
}