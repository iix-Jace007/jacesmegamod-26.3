package net.jace007.jacesmegamod.datagen;

import net.jace007.jacesmegamod.block.JacesMMBlocks;
import net.jace007.jacesmegamod.item.JaceMMItems;
import net.jace007.jacesmegamod.tags.JacesMMTags;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.MultiRegistryBootstrap;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;

import java.util.concurrent.CompletableFuture;

public class JacesMMRecipeProvider extends RecipeProvider {
    public JacesMMRecipeProvider(BootstrapContext<Recipe<?>> recipeContext, BootstrapContext<Advancement> advancementContext) {
        super(recipeContext, advancementContext);
    }
    public static MultiRegistryBootstrap create() {
        return RecipeProvider.asBootstrap(JacesMMRecipeProvider::new);
    }

    @Override
    protected void buildRecipes() {

        // ATOWN_TRUMPHWOOD
        woodFromLogs(JacesMMBlocks.ATOWN_TRUMPHWOOD_WOOD, JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG);
        woodFromLogs(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG, JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG);
        planksFromLog(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS, JacesMMTags.Items.ATOWN_TRUMPHWOOD_LOGS, 4);
        stairBuilder(JacesMMBlocks.ATOWN_TRUMPHWOOD_STAIRS.get(), Ingredient.of(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS.get()), has(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS))
                .group("atown_trumphwood").save(output);
        stairBuilder(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_STAIRS.get(), Ingredient.of(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG.get()))
                .unlockedBy(getHasName(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG.get()), has(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG))
                .group("atown_trumphwood").save(output);
        stairBuilder(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG_STAIRS.get(), Ingredient.of(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG))
                .unlockedBy(getHasName(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG.get()), has(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG))
                .group("atown_trumphwood").save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, JacesMMBlocks.ATOWN_TRUMPHWOOD_SLAB.get(), JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS.get());
        slab(RecipeCategory.BUILDING_BLOCKS, JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_SLAB.get(), JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG.get());
        slab(RecipeCategory.BUILDING_BLOCKS, JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG_SLAB.get(), JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG);
        fenceBuilder(JacesMMBlocks.ATOWN_TRUMPHWOOD_FENCE.get(), Ingredient.of(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS.get()), has(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS))
                .group("atown_trumphwood").save(output);
        fenceBuilder(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_FENCE.get(), Ingredient.of(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG))
                .unlockedBy(getHasName(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG.get()), has(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG))
                .group("atown_trumphwood").save(output);
        fenceGateBuilder(JacesMMBlocks.ATOWN_TRUMPHWOOD_FENCE_GATE.get(), Ingredient.of(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS))
                .unlockedBy(getHasName(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS.get()), has(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS))
                .group("atown_trumphwood").save(output);
        fenceGateBuilder(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_FENCE_GATE.get(), Ingredient.of(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG))
                .unlockedBy(getHasName(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG.get()), has(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG))
                .group("atown_trumphwood").save(output);
        doorBuilder(JacesMMBlocks.ATOWN_TRUMPHWOOD_DOOR.get(), Ingredient.of(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS.get()), has(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS))
                .group("atown_trumphwood").save(output);
        trapdoorBuilder(JacesMMBlocks.ATOWN_TRUMPHWOOD_TRAPDOOR.get(), Ingredient.of(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS.get()), has(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS))
                .group("atown_trumphwood").save(output);
        trapdoorBuilder(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_TRAPDOOR.get(), Ingredient.of(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG.get()))
                .unlockedBy(getHasName(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG.get()), has(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG))
                .group("atown_trumphwood").save(output);
        buttonBuilder(JacesMMBlocks.ATOWN_TRUMPHWOOD_BUTTON.get(), Ingredient.of(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS.get()), has(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS))
                .group("atown_trumphwood").save(output);
        pressurePlate(JacesMMBlocks.ATOWN_TRUMPHWOOD_PRESSUREPLATE.get(), JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS);
        signBuilder(JaceMMItems.ATOWN_TRUMPHWOOD_SIGN.get(), Ingredient.of(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS.get()), has(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS.get()))
                .save(output);
        hangingSignBuilder(JaceMMItems.ATOWN_TRUMPHWOOD_HANGING_SIGN.get(), Ingredient.of(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG.get(), JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_WOOD.get()))
                .unlockedBy(getHasName(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG.get()), has(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG.get()))
                .save(output);

        // AARON_MULBERRY
        woodFromLogs(JacesMMBlocks.AARON_MULBERRY_WOOD, JacesMMBlocks.AARON_MULBERRY_LOG);
        woodFromLogs(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG, JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG);
        planksFromLog(JacesMMBlocks.AARON_MULBERRY_PLANKS, JacesMMTags.Items.AARON_MULBERRY_LOGS, 4);
        stairBuilder(JacesMMBlocks.AARON_MULBERRY_STAIRS.get(), Ingredient.of(JacesMMBlocks.AARON_MULBERRY_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.AARON_MULBERRY_PLANKS.get()), has(JacesMMBlocks.AARON_MULBERRY_PLANKS))
                .group("aaron_mulberry").save(output);
        stairBuilder(JacesMMBlocks.AARON_MULBERRY_LOG_STAIRS.get(), Ingredient.of(JacesMMBlocks.AARON_MULBERRY_LOG.get()))
                .unlockedBy(getHasName(JacesMMBlocks.AARON_MULBERRY_LOG.get()), has(JacesMMBlocks.AARON_MULBERRY_LOG))
                .group("aaron_mulberry").save(output);
        stairBuilder(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG_STAIRS.get(), Ingredient.of(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG))
                .unlockedBy(getHasName(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG.get()), has(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG))
                .group("aaron_mulberry").save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, JacesMMBlocks.AARON_MULBERRY_SLAB.get(), JacesMMBlocks.AARON_MULBERRY_PLANKS.get());
        slab(RecipeCategory.BUILDING_BLOCKS, JacesMMBlocks.AARON_MULBERRY_LOG_SLAB.get(), JacesMMBlocks.AARON_MULBERRY_LOG.get());
        slab(RecipeCategory.BUILDING_BLOCKS, JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG_SLAB.get(), JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG);
        fenceBuilder(JacesMMBlocks.AARON_MULBERRY_FENCE.get(), Ingredient.of(JacesMMBlocks.AARON_MULBERRY_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.AARON_MULBERRY_PLANKS.get()), has(JacesMMBlocks.AARON_MULBERRY_PLANKS))
                .group("aaron_mulberry").save(output);
        fenceBuilder(JacesMMBlocks.AARON_MULBERRY_LOG_FENCE.get(), Ingredient.of(JacesMMBlocks.AARON_MULBERRY_LOG))
                .unlockedBy(getHasName(JacesMMBlocks.AARON_MULBERRY_LOG.get()), has(JacesMMBlocks.AARON_MULBERRY_LOG))
                .group("aaron_mulberry").save(output);
        fenceGateBuilder(JacesMMBlocks.AARON_MULBERRY_FENCE_GATE.get(), Ingredient.of(JacesMMBlocks.AARON_MULBERRY_PLANKS))
                .unlockedBy(getHasName(JacesMMBlocks.AARON_MULBERRY_PLANKS.get()), has(JacesMMBlocks.AARON_MULBERRY_PLANKS))
                .group("aaron_mulberry").save(output);
        fenceGateBuilder(JacesMMBlocks.AARON_MULBERRY_LOG_FENCE_GATE.get(), Ingredient.of(JacesMMBlocks.AARON_MULBERRY_LOG))
                .unlockedBy(getHasName(JacesMMBlocks.AARON_MULBERRY_LOG.get()), has(JacesMMBlocks.AARON_MULBERRY_LOG))
                .group("aaron_mulberry").save(output);
        doorBuilder(JacesMMBlocks.AARON_MULBERRY_DOOR.get(), Ingredient.of(JacesMMBlocks.AARON_MULBERRY_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.AARON_MULBERRY_PLANKS.get()), has(JacesMMBlocks.AARON_MULBERRY_PLANKS))
                .group("aaron_mulberry").save(output);
        trapdoorBuilder(JacesMMBlocks.AARON_MULBERRY_TRAPDOOR.get(), Ingredient.of(JacesMMBlocks.AARON_MULBERRY_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.AARON_MULBERRY_PLANKS.get()), has(JacesMMBlocks.AARON_MULBERRY_PLANKS))
                .group("aaron_mulberry").save(output);
        trapdoorBuilder(JacesMMBlocks.AARON_MULBERRY_LOG_TRAPDOOR.get(), Ingredient.of(JacesMMBlocks.AARON_MULBERRY_LOG.get()))
                .unlockedBy(getHasName(JacesMMBlocks.AARON_MULBERRY_LOG.get()), has(JacesMMBlocks.AARON_MULBERRY_LOG))
                .group("aaron_mulberry").save(output);
        buttonBuilder(JacesMMBlocks.AARON_MULBERRY_BUTTON.get(), Ingredient.of(JacesMMBlocks.AARON_MULBERRY_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.AARON_MULBERRY_PLANKS.get()), has(JacesMMBlocks.AARON_MULBERRY_PLANKS))
                .group("aaron_mulberry").save(output);
        pressurePlate(JacesMMBlocks.AARON_MULBERRY_PRESSUREPLATE.get(), JacesMMBlocks.AARON_MULBERRY_PLANKS);
        signBuilder(JaceMMItems.AARON_MULBERRY_SIGN.get(), Ingredient.of(JacesMMBlocks.AARON_MULBERRY_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.AARON_MULBERRY_PLANKS.get()), has(JacesMMBlocks.AARON_MULBERRY_PLANKS.get()))
                .save(output);
        hangingSignBuilder(JaceMMItems.AARON_MULBERRY_HANGING_SIGN.get(), Ingredient.of(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG.get(), JacesMMBlocks.STRIPPED_AARON_MULBERRY_WOOD.get()))
                .unlockedBy(getHasName(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG.get()), has(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG.get()))
                .save(output);

        // Abby Cherry
        woodFromLogs(JacesMMBlocks.ABBY_CHERRY_WOOD, JacesMMBlocks.ABBY_CHERRY_LOG);
        woodFromLogs(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG, JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG);
        planksFromLog(JacesMMBlocks.ABBY_CHERRY_PLANKS, JacesMMTags.Items.ABBY_CHERRY_LOGS, 4);
        stairBuilder(JacesMMBlocks.ABBY_CHERRY_STAIRS.get(), Ingredient.of(JacesMMBlocks.ABBY_CHERRY_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.ABBY_CHERRY_PLANKS.get()), has(JacesMMBlocks.ABBY_CHERRY_PLANKS))
                .group("abby_cherry").save(output);
        stairBuilder(JacesMMBlocks.ABBY_CHERRY_LOG_STAIRS.get(), Ingredient.of(JacesMMBlocks.ABBY_CHERRY_LOG.get()))
                .unlockedBy(getHasName(JacesMMBlocks.ABBY_CHERRY_LOG.get()), has(JacesMMBlocks.ABBY_CHERRY_LOG))
                .group("abby_cherry").save(output);
        stairBuilder(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG_STAIRS.get(), Ingredient.of(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG))
                .unlockedBy(getHasName(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG.get()), has(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG))
                .group("abby_cherry").save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, JacesMMBlocks.ABBY_CHERRY_SLAB.get(), JacesMMBlocks.ABBY_CHERRY_PLANKS.get());
        slab(RecipeCategory.BUILDING_BLOCKS, JacesMMBlocks.ABBY_CHERRY_LOG_SLAB.get(), JacesMMBlocks.ABBY_CHERRY_LOG.get());
        slab(RecipeCategory.BUILDING_BLOCKS, JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG_SLAB.get(), JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG);
        fenceBuilder(JacesMMBlocks.ABBY_CHERRY_FENCE.get(), Ingredient.of(JacesMMBlocks.ABBY_CHERRY_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.ABBY_CHERRY_PLANKS.get()), has(JacesMMBlocks.ABBY_CHERRY_PLANKS))
                .group("abby_cherry").save(output);
        fenceBuilder(JacesMMBlocks.ABBY_CHERRY_LOG_FENCE.get(), Ingredient.of(JacesMMBlocks.ABBY_CHERRY_LOG))
                .unlockedBy(getHasName(JacesMMBlocks.ABBY_CHERRY_LOG.get()), has(JacesMMBlocks.ABBY_CHERRY_LOG))
                .group("abby_cherry").save(output);
        fenceGateBuilder(JacesMMBlocks.ABBY_CHERRY_FENCE_GATE.get(), Ingredient.of(JacesMMBlocks.ABBY_CHERRY_PLANKS))
                .unlockedBy(getHasName(JacesMMBlocks.ABBY_CHERRY_PLANKS.get()), has(JacesMMBlocks.ABBY_CHERRY_PLANKS))
                .group("abby_cherry").save(output);
        fenceGateBuilder(JacesMMBlocks.ABBY_CHERRY_LOG_FENCE_GATE.get(), Ingredient.of(JacesMMBlocks.ABBY_CHERRY_LOG))
                .unlockedBy(getHasName(JacesMMBlocks.ABBY_CHERRY_LOG.get()), has(JacesMMBlocks.ABBY_CHERRY_LOG))
                .group("abby_cherry").save(output);
        doorBuilder(JacesMMBlocks.ABBY_CHERRY_DOOR.get(), Ingredient.of(JacesMMBlocks.ABBY_CHERRY_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.ABBY_CHERRY_PLANKS.get()), has(JacesMMBlocks.ABBY_CHERRY_PLANKS))
                .group("abby_cherry").save(output);
        trapdoorBuilder(JacesMMBlocks.ABBY_CHERRY_TRAPDOOR.get(), Ingredient.of(JacesMMBlocks.ABBY_CHERRY_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.ABBY_CHERRY_PLANKS.get()), has(JacesMMBlocks.ABBY_CHERRY_PLANKS))
                .group("abby_cherry").save(output);
        trapdoorBuilder(JacesMMBlocks.ABBY_CHERRY_LOG_TRAPDOOR.get(), Ingredient.of(JacesMMBlocks.ABBY_CHERRY_LOG.get()))
                .unlockedBy(getHasName(JacesMMBlocks.ABBY_CHERRY_LOG.get()), has(JacesMMBlocks.ABBY_CHERRY_LOG))
                .group("abby_cherry").save(output);
        buttonBuilder(JacesMMBlocks.ABBY_CHERRY_BUTTON.get(), Ingredient.of(JacesMMBlocks.ABBY_CHERRY_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.ABBY_CHERRY_PLANKS.get()), has(JacesMMBlocks.ABBY_CHERRY_PLANKS))
                .group("abby_cherry").save(output);
        pressurePlate(JacesMMBlocks.ABBY_CHERRY_PRESSUREPLATE.get(), JacesMMBlocks.ABBY_CHERRY_PLANKS);
        signBuilder(JaceMMItems.ABBY_CHERRY_SIGN.get(), Ingredient.of(JacesMMBlocks.ABBY_CHERRY_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.ABBY_CHERRY_PLANKS.get()), has(JacesMMBlocks.ABBY_CHERRY_PLANKS.get()))
                .save(output);
        hangingSignBuilder(JaceMMItems.ABBY_CHERRY_HANGING_SIGN.get(), Ingredient.of(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG.get(), JacesMMBlocks.STRIPPED_ABBY_CHERRY_WOOD.get()))
                .unlockedBy(getHasName(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG.get()), has(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG.get()))
                .save(output);

        // Abyssal Mangrove
        woodFromLogs(JacesMMBlocks.ABYSSAL_MANGROVE_WOOD, JacesMMBlocks.ABYSSAL_MANGROVE_LOG);
        woodFromLogs(JacesMMBlocks.STRIPPED_ABYSSAL_MANGROVE_LOG, JacesMMBlocks.STRIPPED_ABYSSAL_MANGROVE_LOG);
        planksFromLog(JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS, JacesMMTags.Items.ABYSSAL_MANGROVE_LOGS, 4);
        stairBuilder(JacesMMBlocks.ABYSSAL_MANGROVE_STAIRS.get(), Ingredient.of(JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS.get()), has(JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS))
                .group("abyssal_mangrove").save(output);
        stairBuilder(JacesMMBlocks.ABYSSAL_MANGROVE_LOG_STAIRS.get(), Ingredient.of(JacesMMBlocks.ABYSSAL_MANGROVE_LOG.get()))
                .unlockedBy(getHasName(JacesMMBlocks.ABYSSAL_MANGROVE_LOG.get()), has(JacesMMBlocks.ABYSSAL_MANGROVE_LOG))
                .group("abyssal_mangrove").save(output);
        stairBuilder(JacesMMBlocks.STRIPPED_ABYSSAL_MANGROVE_LOG_STAIRS.get(), Ingredient.of(JacesMMBlocks.STRIPPED_ABYSSAL_MANGROVE_LOG))
                .unlockedBy(getHasName(JacesMMBlocks.STRIPPED_ABYSSAL_MANGROVE_LOG.get()), has(JacesMMBlocks.STRIPPED_ABYSSAL_MANGROVE_LOG))
                .group("abyssal_mangrove").save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, JacesMMBlocks.ABYSSAL_MANGROVE_SLAB.get(), JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS.get());
        slab(RecipeCategory.BUILDING_BLOCKS, JacesMMBlocks.ABYSSAL_MANGROVE_LOG_SLAB.get(), JacesMMBlocks.ABYSSAL_MANGROVE_LOG.get());
        slab(RecipeCategory.BUILDING_BLOCKS, JacesMMBlocks.STRIPPED_ABYSSAL_MANGROVE_LOG_SLAB.get(), JacesMMBlocks.STRIPPED_ABYSSAL_MANGROVE_LOG);
        fenceBuilder(JacesMMBlocks.ABYSSAL_MANGROVE_FENCE.get(), Ingredient.of(JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS.get()), has(JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS))
                .group("abyssal_mangrove").save(output);
        fenceBuilder(JacesMMBlocks.ABYSSAL_MANGROVE_LOG_FENCE.get(), Ingredient.of(JacesMMBlocks.ABYSSAL_MANGROVE_LOG))
                .unlockedBy(getHasName(JacesMMBlocks.ABYSSAL_MANGROVE_LOG.get()), has(JacesMMBlocks.ABYSSAL_MANGROVE_LOG))
                .group("abyssal_mangrove").save(output);
        fenceGateBuilder(JacesMMBlocks.ABYSSAL_MANGROVE_FENCE_GATE.get(), Ingredient.of(JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS))
                .unlockedBy(getHasName(JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS.get()), has(JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS))
                .group("abyssal_mangrove").save(output);
        fenceGateBuilder(JacesMMBlocks.ABYSSAL_MANGROVE_LOG_FENCE_GATE.get(), Ingredient.of(JacesMMBlocks.ABYSSAL_MANGROVE_LOG))
                .unlockedBy(getHasName(JacesMMBlocks.ABYSSAL_MANGROVE_LOG.get()), has(JacesMMBlocks.ABYSSAL_MANGROVE_LOG))
                .group("abyssal_mangrove").save(output);
        doorBuilder(JacesMMBlocks.ABYSSAL_MANGROVE_DOOR.get(), Ingredient.of(JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS.get()), has(JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS))
                .group("abyssal_mangrove").save(output);
        trapdoorBuilder(JacesMMBlocks.ABYSSAL_MANGROVE_TRAPDOOR.get(), Ingredient.of(JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS.get()), has(JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS))
                .group("abyssal_mangrove").save(output);
        trapdoorBuilder(JacesMMBlocks.ABYSSAL_MANGROVE_LOG_TRAPDOOR.get(), Ingredient.of(JacesMMBlocks.ABYSSAL_MANGROVE_LOG.get()))
                .unlockedBy(getHasName(JacesMMBlocks.ABYSSAL_MANGROVE_LOG.get()), has(JacesMMBlocks.ABYSSAL_MANGROVE_LOG))
                .group("abyssal_mangrove").save(output);
        buttonBuilder(JacesMMBlocks.ABYSSAL_MANGROVE_BUTTON.get(), Ingredient.of(JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS.get()), has(JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS))
                .group("abyssal_mangrove").save(output);
        pressurePlate(JacesMMBlocks.ABYSSAL_MANGROVE_PRESSUREPLATE.get(), JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS);
        signBuilder(JaceMMItems.ABYSSAL_MANGROVE_SIGN.get(), Ingredient.of(JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS.get()), has(JacesMMBlocks.ABYSSAL_MANGROVE_PLANKS.get()))
                .save(output);
        hangingSignBuilder(JaceMMItems.ABYSSAL_MANGROVE_HANGING_SIGN.get(), Ingredient.of(JacesMMBlocks.STRIPPED_ABYSSAL_MANGROVE_LOG.get(), JacesMMBlocks.STRIPPED_ABYSSAL_MANGROVE_WOOD.get()))
                .unlockedBy(getHasName(JacesMMBlocks.STRIPPED_ABYSSAL_MANGROVE_LOG.get()), has(JacesMMBlocks.STRIPPED_ABYSSAL_MANGROVE_LOG.get()))
                .save(output);

        // Agrabah Cedar
        woodFromLogs(JacesMMBlocks.AGRABAH_CEDAR_WOOD, JacesMMBlocks.AGRABAH_CEDAR_LOG);
        woodFromLogs(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG, JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG);
        planksFromLog(JacesMMBlocks.AGRABAH_CEDAR_PLANKS, JacesMMTags.Items.AGRABAH_CEDAR_LOGS, 4);
        stairBuilder(JacesMMBlocks.AGRABAH_CEDAR_STAIRS.get(), Ingredient.of(JacesMMBlocks.AGRABAH_CEDAR_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.AGRABAH_CEDAR_PLANKS.get()), has(JacesMMBlocks.AGRABAH_CEDAR_PLANKS))
                .group("agrabah_cedar").save(output);
        stairBuilder(JacesMMBlocks.AGRABAH_CEDAR_LOG_STAIRS.get(), Ingredient.of(JacesMMBlocks.AGRABAH_CEDAR_LOG.get()))
                .unlockedBy(getHasName(JacesMMBlocks.AGRABAH_CEDAR_LOG.get()), has(JacesMMBlocks.AGRABAH_CEDAR_LOG))
                .group("agrabah_cedar").save(output);
        stairBuilder(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG_STAIRS.get(), Ingredient.of(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG))
                .unlockedBy(getHasName(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG.get()), has(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG))
                .group("agrabah_cedar").save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, JacesMMBlocks.AGRABAH_CEDAR_SLAB.get(), JacesMMBlocks.AGRABAH_CEDAR_PLANKS.get());
        slab(RecipeCategory.BUILDING_BLOCKS, JacesMMBlocks.AGRABAH_CEDAR_LOG_SLAB.get(), JacesMMBlocks.AGRABAH_CEDAR_LOG.get());
        slab(RecipeCategory.BUILDING_BLOCKS, JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG_SLAB.get(), JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG);
        fenceBuilder(JacesMMBlocks.AGRABAH_CEDAR_FENCE.get(), Ingredient.of(JacesMMBlocks.AGRABAH_CEDAR_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.AGRABAH_CEDAR_PLANKS.get()), has(JacesMMBlocks.AGRABAH_CEDAR_PLANKS))
                .group("agrabah_cedar").save(output);
        fenceBuilder(JacesMMBlocks.AGRABAH_CEDAR_LOG_FENCE.get(), Ingredient.of(JacesMMBlocks.AGRABAH_CEDAR_LOG))
                .unlockedBy(getHasName(JacesMMBlocks.AGRABAH_CEDAR_LOG.get()), has(JacesMMBlocks.AGRABAH_CEDAR_LOG))
                .group("agrabah_cedar").save(output);
        fenceGateBuilder(JacesMMBlocks.AGRABAH_CEDAR_FENCE_GATE.get(), Ingredient.of(JacesMMBlocks.AGRABAH_CEDAR_PLANKS))
                .unlockedBy(getHasName(JacesMMBlocks.AGRABAH_CEDAR_PLANKS.get()), has(JacesMMBlocks.AGRABAH_CEDAR_PLANKS))
                .group("agrabah_cedar").save(output);
        fenceGateBuilder(JacesMMBlocks.AGRABAH_CEDAR_LOG_FENCE_GATE.get(), Ingredient.of(JacesMMBlocks.AGRABAH_CEDAR_LOG))
                .unlockedBy(getHasName(JacesMMBlocks.AGRABAH_CEDAR_LOG.get()), has(JacesMMBlocks.AGRABAH_CEDAR_LOG))
                .group("agrabah_cedar").save(output);
        doorBuilder(JacesMMBlocks.AGRABAH_CEDAR_DOOR.get(), Ingredient.of(JacesMMBlocks.AGRABAH_CEDAR_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.AGRABAH_CEDAR_PLANKS.get()), has(JacesMMBlocks.AGRABAH_CEDAR_PLANKS))
                .group("agrabah_cedar").save(output);
        trapdoorBuilder(JacesMMBlocks.AGRABAH_CEDAR_TRAPDOOR.get(), Ingredient.of(JacesMMBlocks.AGRABAH_CEDAR_PLANKS.get()))
                 .unlockedBy(getHasName(JacesMMBlocks.AGRABAH_CEDAR_PLANKS.get()), has(JacesMMBlocks.AGRABAH_CEDAR_PLANKS))
                 .group("agrabah_cedar").save(output);
        trapdoorBuilder(JacesMMBlocks.AGRABAH_CEDAR_LOG_TRAPDOOR.get(), Ingredient.of(JacesMMBlocks.AGRABAH_CEDAR_LOG.get()))
                .unlockedBy(getHasName(JacesMMBlocks.AGRABAH_CEDAR_LOG.get()), has(JacesMMBlocks.AGRABAH_CEDAR_LOG))
                .group("agrabah_cedar").save(output);
        buttonBuilder(JacesMMBlocks.AGRABAH_CEDAR_BUTTON.get(), Ingredient.of(JacesMMBlocks.AGRABAH_CEDAR_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.AGRABAH_CEDAR_PLANKS.get()), has(JacesMMBlocks.AGRABAH_CEDAR_PLANKS))
                .group("agrabah_cedar").save(output);
        pressurePlate(JacesMMBlocks.AGRABAH_CEDAR_PRESSUREPLATE.get(), JacesMMBlocks.AGRABAH_CEDAR_PLANKS);
        signBuilder(JaceMMItems.AGRABAH_CEDAR_SIGN.get(), Ingredient.of(JacesMMBlocks.AGRABAH_CEDAR_PLANKS.get()))
                .unlockedBy(getHasName(JacesMMBlocks.AGRABAH_CEDAR_PLANKS.get()), has(JacesMMBlocks.AGRABAH_CEDAR_PLANKS.get()))
                .save(output);
        hangingSignBuilder(JaceMMItems.AGRABAH_CEDAR_HANGING_SIGN.get(), Ingredient.of(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG.get(), JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_WOOD.get()))
                .unlockedBy(getHasName(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG.get()), has(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG.get()))
                .save(output);

        // Ajay Alder
        //Alanth
        //Albon Willow
        //Alchemythorn Blackwood
        //Aleister Ash
        //Alex Redwood
        //Alexander Hawthorn
        //All Aboard Aspen
        //Allmen Oak
        //Allmighty Ironwood
        //Almirola Walnut
        //Alpha Dominion Oak
        //Alpine Apexwood
        //Amazonstar Ironwood
        //Amber Rosewood
        //Amberchord Honeywood
        //American Dragonwood
        //American Dreamwood
        //Animalfury Ironwood
        //Apokolips Oblivionwood
        //Applebrook
        //Archers Shadowwood
        //Asparagus Alder
        //Aspenthine
        //Astral Grove
        //Astromech Amberwood
        //Astroorbit Starwood
        //Aubryn Hollow
        //Audraflora Oak
        //Aurelia Grove
        //Avalanche Grove
        //Awesomeleaf Hickory
        //Axiom Starwood
        //Aztec Flamewood

        //Baby Redbud
        //Badbat Blackwood
        //Ballwyn
        //Bam Bam Maple
        //Bananaquake Baobab
        //Barkwood Bramble
        //Batshade Yew
        //Batthorn Yew
        //Baylor Stormwood
        //Bayoublush Magnolia
        //Bayoumere
        //Beast Hawthorn
        //Beastbloom Oak
        //Beastbreaker Ironwood
        //Beastforge Redwood
        //Beastveil Ashwood
        //Beautiful Things Birch
        //Bedard Blackicewood
        //Bedrock Bastionwood
        //Bedrock Rosewood
        //Belladonna Grove
        //Bellstorm Hickory
        //Benboi Birchwood
        //Berserker Birch
        //Beskar Ironwood
        //Beskarforge Ironwood
        //Binary Blazewood
        //Bitbloom Birch
        //Biteback Chromeheart
        //Black Abora
        //Black Stallion Hickory
        //Blackroot Vale
        //Blackthorn Davenport
        //Bladewing Sequoia
        //Blastbloom Oak
        //Blastfury Ironwood
        //Blazebark Redwood
        //Blazebloom Redwood
        //Bloodhorn Redwood
        //Bloodmoon Burrowwood
        //Blooming Jacaranda
        //Bluebell Charmwood
        //Blueberry Crumblewood
        //Blueforge Hickory
        //Bo-Lieve Birch
        //Boldheart Ironwood
        //Bourgeois Birch
        //Bowman Pine
        //Bratbloom Birch
        //Breakheart Ironwood
        //Briarcrest Ironwood
        //Briscoe Burnwood
        //Britney Birch
        //Brokechain Hickory
        //Brookstone Sequoia
        //Budweiser Redwood
        //Buescher Bluewood
        //Bunchberry Redwood
        //Burgerbloom Birch
        //Burnspark Maple
        //Burrenbark
        //Butterflybloom Willow
        //Buttonveil Bluewood

        //Canarysong Willow
        //Candied Cherrywood
        //Candyfloss Cottonwood
        //Caravan Olivewood
        //Carebloom Birch
        //Carmine Sanchezwood
        //Carnivalburst Cottonwood
        //Castilian Crownwood
        //Centaurian Starwood
        //Ceres Harvestwood
        //Changelingthorn Darkwood
        //Chaosweave Elderwood
        //Charming Crownwood
        //CheesyPoof Hickory
        //Christmas Fir
        //Cinderstone Ironwood
        //Cinderveil Ashwood
        //Cipherthorn Darkwood
        //Circusblood Crimsonwood
        //Claymore Ironwood
        //Cleves Crownwood
        //Clockwork Copperwood
        //Cloudcrest Cottonwood
        //Cloudrest Grove
        //Cobblepot Alder
        //Cobblepot Hickory
        //Coldwater Grove
        //Colossus Crimsonwood
        //Coluan Mindwood
        //Cookiecrumb Bluewood
        //Copeland Cedar
        //Coralhaven
        //Cosmic Staticwood
        //Creature Powerwood
        //Crimsoncloak Rosewood
        //Crumblethorn
        //Cursed Petal
        //Custer Chromewood

        //Dagobahroot Elderwood
        //Daisybloom Willow
        //Daisyfluff Willow
        //Dalmatianthorn Ebony
        //Darkshadow Ravenwood
        //Davenport Dynamo
        //Daybreak Sentinelwood
        //Deadshot Duskwood
        //Diamondfall Elm
        //Diamondveil Silverwood
        //Dirtydom Duskwood
        //DMD Dogwood
        //Dollhouse Hickory
        //Dowd Oak
        //Dragoncrest Sakura
        //Dragonfist Bamboo
        //Dragonrider Ashwood
        //Dreadflame Thornwood
        //Dreamspire Alder
        //Drowned Willow
        //Dunecrusher Acacia
        //Dunewatch
        //Dynamite Angelwood

        //Eclipse Grove
        //Eclipseheart Moonwood
        //Elder Mysticwood
        //Eliminationthorn Cypress
        //Elwood City Maple
        //Embercoil Cinderwood
        //Emeraldspell Thornwood
        //Emeraldstar Elm
        //Empress Ash
        //EST Glowwood Maple
        //Evercrest Elderwood
        //Extinctionthorn Blackwood

        //Fabflare Maple
        //Fabulous Hudson Hornbeam
        //Fazbloom Cottonwood
        //Fearless Bellawood
        //FedEx Nightfall Hickory
        //Fiestaheart Mahogany
        //Finster Fiddlewood
        //Fireflythorn Willow
        //Flair Maple
        //Flameheart Redwood
        //Flamewing Redwood
        //Flashfire Walnut
        //Flashflux Maple
        //Flayman Hawthorn
        //Forensicshade Cedar
        //Forgeflame Ironwood
        //Fox Willow
        //Foxmere
        //Fracture Birch
        //Frogspell Mosswood
        //Frostspark Aspen
        //Frostveil Silverwood
        //Fullcourt Ashwood

        //Gamma Rosewood
        //Gammaheart Ash
        //Geoheart Ironwood
        //Geysermaw Mangrove
        //Ghostwood Cedar
        //Giantheart Redwood
        //Giantwood Sequoia
        //Glassslipper Willow
        //Gloomwillow Duskwood
        //Glowgrain Aspen
        //Golden Cassidywood
        //Goldenjaguar Bloodwood
        //Goldflash Oak
        //Goodguy Bloodwood
        //Gothakon Gloomwood
        //Goththorn Rosewood
        //Gravehowl Darkwood
        //Griffinwood Elm
        //Grinshade Purpleheart
        //Gronckleforge Amberwood
        //Gruntwild Oak
        //Guardian Hickory
        //Gypsyfire Rosewood

        //Harkness Rowan
        //Hawkeye Hickory
        //Hearthbloom Willow
        //Hellfirethorn Ironwood
        //Hellfirethorn Redwood
        //Hellflame Emberwood
        //Hemric Hickory
        //Hexwood Rowan
        //Hitman Rosewood
        //Hocevar Hickory
        //Hoffergrove
        //Hollowfang Nightwood
        //Honeyhive Acacia
        //Hotmess Jadewood
        //Howlmoon Timber
        //Huddy Hickory
        //Huntress Pine

        //Ilott Ironwood
        //Impalaheart Blackwood
        //Incredible Ironwood
        //Interpol Shadowwood
        //Intimidator Ironwood
        //Ironbelly Bamboo
        //Ironclad Warwood
        //Ironhoof Mahogany
        //Ironjaw Bramblewood

        //Jadedthorn Ebony
        //Jellystone Honeyoak
        //Jesterthorn Birch
        //Jolene Rosewood
        //Jorgenson Blazeheart Hickory
        //Joybell Birch
        //Judas Ironwood

        //Kahndaq Thunderwood
        //Kairostrike Blackwood
        //Killer Frostwood
        //Kon-El Kryptowood
        //Koopaflame Ironwood
        //Kryptonite Redwood
        //Kurose Nightwood

        //LaJoie Lapwood
        //Liberty Grove
        //Liecheat Mahogany
        //Lone Wolf Walnut
        //Longfoot Bramblewood
        //Lunaticthorn Ironwood
        //Lycan Hollow
        //Lyrelm

        //Madking Ironwood
        //Madrigal Magnolia
        //Madrigal Mahogany
        //Magmacrown Ironwood
        //Malukas Turbofir
        //Mapleleaf Sniperwood
        //Marinth Oak
        //Maskthorn Ebony
        //McDavid Swiftwood
        //Midnightglass Willow
        //Midnightpirouette Wisteria
        //Mindspire Walnut
        //Moltenmasquerade Ironwood
        //Monaco Flamewood
        //Monday Night Mayhemwood
        //Monsooncrest Willow
        //Monsterfury Ironwood
        //Moonburrow Silverwood
        //Moonclaw Ash
        //Moonfang Nightwood
        //Moonlight Magnolia
        //Moonlit Hendrickwood
        //Moonlit Magnolia
        //Moonmane Mahogany
        //Moonmane Rosewood
        //Moonveil Aspen
        //Morningstar Magnolia
        //Murphy Ironwood
        //Mystery Orchidwood

        //Nabu's Astralwood
        //Nahasemere
        //Natural Goldheart Oak
        //Necroshade Darkwood
        //Necroshade Yew
        //Neonpulse Cherrywood
        //Nightwing Starwood
        //Nilegold Acacia
        //NoCaped Couturewood
        //Noirglam Rosewood
        //Nothing But Netwood

        //Olympian Rosebloom
        //OneforAll Evergreen
        //Oracle Elm
        //Ordinaryheart Rosewood
        //Ossuary Thornwood
        //Outlaw Hickory
        //Overdrive Ash
        //Owlspire Cedar

        //Paleheart Thornwood
        //Palou Walnut
        //Panama City Pine
        //Paradoxlight Yew
        //Partyhat Blossomwood
        //Peacemaker Ironwood
        //Peacockveil Wisteria
        //Pennyhurst
        //Petropolus Cedar
        //Phantomglow Wisteria
        //Phantomtide Yew
        //Phenombark
        //Phoenix Redwood
        //Pink Ponywood
        //Pinkcloud Cottonwood
        //Pistonrage Ironwood
        //Pixiebolt Willow
        //Pleasant Peachtree
        //Poisonheart Ebony
        //Polaris Ironwood
        //Powerhouse Ebony
        //Prismbloom Amethystwood
        //Prismveil Chameleonwood
        //Prismwood Ash
        //Profiler's Mahogany
        //Prospector's Frostpine
        //Protocolwood Goldleaf
        //Puppetbound Weeping Willow

        //Quahog Quillwood

        //Rageflare Bloodwood
        //Rainshadow Cedar
        //Readstorm Maple
        //Recoverybloom Willow
        //Red Deathwood
        //Redford Redspire
        //Redline Maple
        //Redriot Ironwood
        //Redthorn Grove
        //Renaissance Goldwood
        //Reverseflash Thornwood
        //Ricciardo Cypress
        //Ro'Meave Frostwood
        //Robinwood Rowan
        //Royalcrest Goldwood
        //Rubblewood Bedrock
        //Ruckus Canyon Redwood

        //Sailorstorm Sequoia
        //Sainz Sycamore
        //Sanchez Sandalwood
        //Santiago Speedwood
        //Schuyler Rosewood
        //Seabreeze Driftwood
        //Secondcity Ironwood
        //Serpentcrest Yew
        //Seville Spruce
        //Shadowbolt Spruce
        //Shadowdeal Ebony
        //Shadowflare Blackwood
        //Shadowstrike Mahogany
        //Shatterquake Ironwood
        //Shepherdess Willow
        //Showoff Shimmerwood
        //Silentstalker Darkwood
        //Silkenwhip Willow
        //Silkshadow Willow
        //Silveredge Ironwood
        //Simpsonhurst
        //Skatebloom Maple
        //Skateboard Spruce
        //Skategrave Yew
        //Skybison Cloudwood
        //Skyspike Maple
        //Sleepingbeauty Moonwood
        //Slugspark Copperwood
        //Smithstorm Hickory
        //Snowblossom Maple
        //Snowcourt Birch
        //Sokovian Shadowwood
        //Sonicpulse Wisteria
        //Spearfall Ironwood
        //Specterdrift Willow
        //Spiderlily Birch
        //Spinaroonie Hickory
        //Spineshard Azurewood
        //Sporeveil Mushroomwood
        //Starborn Oak
        //Starforge Grove
        //Starfury Mahogany
        //Starkshock Redwood
        //Starlance Ironwood
        //Starlight Grove
        //Starr Redwood
        //Starstruck Spruce
        //Stormstrike Ironwood
        //Stormwing Silverwood
        //Strangetown Nightshade
        //Strangetown Starbloom
        //Strongbloom Ironwood
        //Sugarthorn
        //Sunbeam Spruce
        //Sunset Valley Hickory
        //Sunsetblush Rosewood
        //Swampgoddess Cypress
        //Swiftfang Duskwillow
        //Symbioteheart Blackwood

        //Tangleveil Willow
        //Tano Hickory
        //Tatooine Ironwood
        //Techsprout Timber
        //Tempestcrest Silverwood
        //Tempestecho Sequoia
        //Thicket Elm
        //Thingstone Oak
        //Thunder Vale
        //Thunderbark Spruce
        //Thunderbloom Cherry
        //Thundercurrent Driftwood
        //Thunderheart Oak
        //Thunderthane Redwood
        //Tidalanchor Oak
        //Tidalmonarch Frostwood
        //Tidebreaker Mangrove
        //Tidescorch Ironwood
        //Titanstar Rowan
        //Treetop Maple
        //Triadfang Bloodwood
        //Tulgeywood
        //Twinflame Emberwood

        //Umbracrest Ebonywood
        //Underworld Obsidianwood
        //Uppercrust Gilded Oak

        //Vampire Rosewood
        //Vampire Vatorewood
        //Van Helsing Yew
        //Vega Royalewood
        //Velvetheart Rosewood
        //Venomclaw Blackthorn
        //Venomscale Blackthorn
        //Venomwood
        //Very Nice Yew
        //Vibewave Redwood
        //Victorybloom Maple
        //Vigilante Hickory
        //Vioak
        //Voltstrike Aspen

        //Wabbitwarden Hickory
        //Wabbitwood Willow
        //Wallerstone
        //Wayne Oak
        //Webslinger Willow
        //Webweaver Willow
        //Wedgiewood Birch
        //Whispering Casita Mahogany
        //Whisperwillow
        //Whoville Starbloom
        //Wickedrose Maple
        //Wiggins Willow
        //Wiggumwood Walnut
        //Wildcat Oak
        //Wildheart Redwood
        //Wilkins Willow
        //Winterguard Yew
        //Wonderbloom Goldenwood
        //Wonderfin Coralwood
        //Wonderland Willow
        //Wookieebark Redwood

        //Yes Oak

        //Zatara Spellwood
        //Zelko Venomwood
    }
}
