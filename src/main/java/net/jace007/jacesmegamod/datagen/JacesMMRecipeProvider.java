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
    }
}
