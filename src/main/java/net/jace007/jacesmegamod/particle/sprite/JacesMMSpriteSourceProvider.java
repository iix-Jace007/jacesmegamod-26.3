package net.jace007.jacesmegamod.particle.sprite;

import net.minecraft.client.renderer.texture.atlas.SpriteSources;
import net.minecraft.client.renderer.texture.atlas.sources.SingleFile;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.data.SpriteSourceProvider;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class JacesMMSpriteSourceProvider extends SpriteSourceProvider {

    public JacesMMSpriteSourceProvider(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> lookupProvider
    ) {
        super(output, lookupProvider, "jacesmegamod");
    }

    @Override
    protected void gather() {
        SourceList blocks = atlas(Identifier.withDefaultNamespace("blocks"));

        // Standing sign textures
        blocks.addSource(new SingleFile(
                Identifier.fromNamespaceAndPath("jacesmegamod", "entity/sign/aaron_mulberry_sign"),
                Optional.of(Identifier.fromNamespaceAndPath("jacesmegamod", "block/aaron_mulberry_sign"))));
        blocks.addSource(new SingleFile(
                Identifier.fromNamespaceAndPath("jacesmegamod", "entity/sign/atown_trumphwood_sign"),
                Optional.of(Identifier.fromNamespaceAndPath("jacesmegamod", "block/atown_trumphwood_sign"))));
        blocks.addSource(new SingleFile(
                Identifier.fromNamespaceAndPath("jacesmegamod", "entity/sign/abby_cherry_sign"),
                Optional.of(Identifier.fromNamespaceAndPath("jacesmegamod", "block/abby_cherry_sign"))));
        blocks.addSource(new SingleFile(
                Identifier.fromNamespaceAndPath("jacesmegamod", "entity/sign/abyssal_mangrove_sign"),
                Optional.of(Identifier.fromNamespaceAndPath("jacesmegamod", "block/abyssal_mangrove_sign"))));
        blocks.addSource(new SingleFile(
                Identifier.fromNamespaceAndPath("jacesmegamod", "entity/sign/agrabah_cedar_sign"),
                Optional.of(Identifier.fromNamespaceAndPath("jacesmegamod", "block/agrabah_cedar_sign"))));

        // Hanging sign textures
        blocks.addSource(new SingleFile(
                Identifier.fromNamespaceAndPath("jacesmegamod", "entity/sign/hanging/aaron_mulberry_hanging_sign"),
                Optional.of(Identifier.fromNamespaceAndPath("jacesmegamod", "block/aaron_mulberry_hanging_sign"))));
        blocks.addSource(new SingleFile(
                Identifier.fromNamespaceAndPath("jacesmegamod", "entity/sign/hanging/atown_trumphwood_hanging_sign"),
                Optional.of(Identifier.fromNamespaceAndPath("jacesmegamod", "block/atown_trumphwood_hanging_sign"))));
        blocks.addSource(new SingleFile(
                Identifier.fromNamespaceAndPath("jacesmegamod", "entity/sign/hanging/abby_cherry_hanging_sign"),
                Optional.of(Identifier.fromNamespaceAndPath("jacesmegamod", "block/abby_cherry_hanging_sign"))));
        blocks.addSource(new SingleFile(
                Identifier.fromNamespaceAndPath("jacesmegamod", "entity/sign/hanging/abyssal_mangrove_hanging_sign"),
                Optional.of(Identifier.fromNamespaceAndPath("jacesmegamod", "block/abyssal_mangrove_hanging_sign"))));
        blocks.addSource(new SingleFile(
                Identifier.fromNamespaceAndPath("jacesmegamod", "entity/sign/hanging/agrabah_cedar_hanging_sign"),
                Optional.of(Identifier.fromNamespaceAndPath("jacesmegamod", "block/agrabah_cedar_hanging_sign"))));

    }
}