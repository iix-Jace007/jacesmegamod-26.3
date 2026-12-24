package net.jace007.jacesmegamod.model.signs;

import net.jace007.jacesmegamod.block.JacesMMBlocks;
import net.jace007.jacesmegamod.other.JacesMMSignTemplates;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;

public class JacesMMSignModelGenerator {

    public static void register(BlockModelGenerators blockModels) {

        // A-Town Trumphwood
        registerSignModels(
                blockModels,
                JacesMMBlocks.ATOWN_TRUMPHWOOD_SIGN.get(),
                JacesMMBlocks.ATOWN_TRUMPHWOOD_WALL_SIGN.get(),
                JacesMMBlocks.ATOWN_TRUMPHWOOD_HANGING_SIGN.get(),
                JacesMMBlocks.ATOWN_TRUMPHWOOD_WALL_HANGING_SIGN.get());

        // Aaron Mulberry
        registerSignModels(
                blockModels,
                JacesMMBlocks.AARON_MULBERRY_SIGN.get(),
                JacesMMBlocks.AARON_MULBERRY_WALL_SIGN.get(),
                JacesMMBlocks.AARON_MULBERRY_HANGING_SIGN.get(),
                JacesMMBlocks.AARON_MULBERRY_WALL_HANGING_SIGN.get());

        // Abby Cherry
        registerSignModels(
                blockModels,
                JacesMMBlocks.ABBY_CHERRY_SIGN.get(),
                JacesMMBlocks.ABBY_CHERRY_WALL_SIGN.get(),
                JacesMMBlocks.ABBY_CHERRY_HANGING_SIGN.get(),
                JacesMMBlocks.ABBY_CHERRY_WALL_HANGING_SIGN.get());

        // Abyssal Mangrove
        registerSignModels(
                blockModels,
                JacesMMBlocks.ABYSSAL_MANGROVE_SIGN.get(),
                JacesMMBlocks.ABYSSAL_MANGROVE_WALL_SIGN.get(),
                JacesMMBlocks.ABYSSAL_MANGROVE_HANGING_SIGN.get(),
                JacesMMBlocks.ABYSSAL_MANGROVE_WALL_HANGING_SIGN.get());

        // Agrabah Cedar
        registerSignModels(
                blockModels,
                JacesMMBlocks.AGRABAH_CEDAR_SIGN.get(),
                JacesMMBlocks.AGRABAH_CEDAR_WALL_SIGN.get(),
                JacesMMBlocks.AGRABAH_CEDAR_HANGING_SIGN.get(),
                JacesMMBlocks.AGRABAH_CEDAR_WALL_HANGING_SIGN.get());

    }

    private static TextureMapping signTexture(Material material) {
        return new TextureMapping()
                .put(TextureSlot.ALL, material)
                .put(TextureSlot.PARTICLE, material);
    }

    private static TextureMapping signTexture(Block block) {
        return signTexture(TextureMapping.getBlockTexture(block));
    }

    private static void registerSignModels(
            BlockModelGenerators blockModels,
            Block sign,
            Block wallSign,
            Block hangingSign,
            Block wallHangingSign
    ) {

        // Standing sign
        var sign0 = BlockModelGenerators.plainVariant(
                blockModels.createSuffixedVariant(
                        sign, "_0",
                        JacesMMSignTemplates.STANDING_SIGN,
                        ignored -> signTexture(sign)));

        var sign1 = BlockModelGenerators.plainVariant(
                blockModels.createSuffixedVariant(
                        sign, "_1",
                        JacesMMSignTemplates.STANDING_SIGN,
                        ignored -> signTexture(sign)));

        var sign2 = BlockModelGenerators.plainVariant(
                blockModels.createSuffixedVariant(
                        sign, "_2",
                        JacesMMSignTemplates.STANDING_SIGN,
                        ignored -> signTexture(sign)));

        var sign3 = BlockModelGenerators.plainVariant(
                blockModels.createSuffixedVariant(
                        sign, "_3",
                        JacesMMSignTemplates.STANDING_SIGN,
                        ignored -> signTexture(sign)));


        // Wall sign
        Identifier wallSignModel = blockModels.createSuffixedVariant(
                wallSign,
                "",
                ModelTemplates.WALL_SIGN,
                material -> signTexture(sign)
        );

        blockModels.createRotatedVariantBlock(wallSign, wallSignModel);


        // Hanging sign
        var hanging0 = BlockModelGenerators.plainVariant(
                blockModels.createSuffixedVariant(
                        hangingSign, "_0", JacesMMSignTemplates.HANGING_SIGN,
                        ignored -> signTexture(hangingSign)));

        var hanging1 = BlockModelGenerators.plainVariant(
                blockModels.createSuffixedVariant(
                        hangingSign, "_1", JacesMMSignTemplates.HANGING_SIGN,
                        ignored -> signTexture(hangingSign)));

        var hanging2 = BlockModelGenerators.plainVariant(
                blockModels.createSuffixedVariant(
                        hangingSign, "_2", JacesMMSignTemplates.HANGING_SIGN,
                        ignored -> signTexture(hangingSign)));

        var hanging3 = BlockModelGenerators.plainVariant(
                blockModels.createSuffixedVariant(
                        hangingSign, "_3", JacesMMSignTemplates.HANGING_SIGN,
                        ignored -> signTexture(hangingSign)));

        // Attached hanging sign
        var attached0 = BlockModelGenerators.plainVariant(
                blockModels.createSuffixedVariant(
                        hangingSign, "_attached_0", JacesMMSignTemplates.ATTACHED_HANGING_SIGN,
                        ignored -> signTexture(hangingSign)));

        var attached1 = BlockModelGenerators.plainVariant(
                blockModels.createSuffixedVariant(
                        hangingSign, "_attached_1", JacesMMSignTemplates.ATTACHED_HANGING_SIGN,
                        ignored -> signTexture(hangingSign)));

        var attached2 = BlockModelGenerators.plainVariant(
                blockModels.createSuffixedVariant(
                        hangingSign, "_attached_2", JacesMMSignTemplates.ATTACHED_HANGING_SIGN,
                        ignored -> signTexture(hangingSign)));

        var attached3 = BlockModelGenerators.plainVariant(
                blockModels.createSuffixedVariant(
                        hangingSign, "_attached_3", JacesMMSignTemplates.ATTACHED_HANGING_SIGN,
                        ignored -> signTexture(hangingSign)));


        // Wall hanging sign
        Identifier wallHangingSignModel = blockModels.createSuffixedVariant(
                wallHangingSign, "", ModelTemplates.WALL_HANGING_SIGN,
                ignored -> signTexture(hangingSign));

        blockModels.createRotatedVariantBlock(wallHangingSign, wallHangingSignModel);

        // Register standing sign blockstate
        blockModels.blockStateOutput.accept(
                BlockModelGenerators.createSign(
                        sign,
                        sign0, sign1, sign2, sign3));

        // Register hanging sign blockstate
        blockModels.blockStateOutput.accept(
                BlockModelGenerators.createHangingSign(
                        hangingSign,
                        hanging0, hanging1, hanging2, hanging3,
                        attached0, attached1, attached2, attached3));
    }
}