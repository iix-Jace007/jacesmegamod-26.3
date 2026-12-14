package net.jace007.jacesmegamod.models;

import net.jace007.jacesmegamod.JacesMegaMod;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;

public class JacesMMModelLayers {

    // A-Town Trumphwood
    public static final ModelLayerLocation ATOWN_TRUMPHWOOD_BOAT =
            register("boat/atown_trumphwood");

    public static final ModelLayerLocation ATOWN_TRUMPHWOOD_CHEST_BOAT =
            register("chest_boat/atown_trumphwood");

    // Aaron Mulberry
    public static final ModelLayerLocation AARON_MULBERRY_BOAT =
            register("boat/aaron_mulberry");

    public static final ModelLayerLocation AARON_MULBERRY_CHEST_BOAT =
            register("chest_boat/aaron_mulberry");

    // Agrabah Cedar
    public static final ModelLayerLocation AGRABAH_CEDAR_BOAT =
            register("boat/agrabah_cedar");

    public static final ModelLayerLocation AGRABAH_CEDAR_CHEST_BOAT =
            register("chest_boat/agrabah_cedar");

    private static ModelLayerLocation register(String name) {
        return new ModelLayerLocation(
                Identifier.fromNamespaceAndPath(JacesMegaMod.MOD_ID, name),
                "main"
        );
    }
}