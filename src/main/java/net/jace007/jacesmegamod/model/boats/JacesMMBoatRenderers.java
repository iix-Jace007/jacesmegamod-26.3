
package net.jace007.jacesmegamod.model.boats;

import net.jace007.jacesmegamod.JacesMegaMod;
import net.jace007.jacesmegamod.entities.JacesMMEntities;
import net.jace007.jacesmegamod.model.JacesMMModelLayers;
import net.minecraft.client.model.object.boat.BoatModel;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(
        modid = JacesMegaMod.MOD_ID,
        value = Dist.CLIENT)

public class JacesMMBoatRenderers {

    // Register boat model layers
    @SubscribeEvent
    public static void registerLayerDefinitions(
            EntityRenderersEvent.RegisterLayerDefinitions event) {

        // A-Town Trumphwood
        event.registerLayerDefinition(
                JacesMMModelLayers.ATOWN_TRUMPHWOOD_BOAT, BoatModel::createBoatModel);
        event.registerLayerDefinition(
                JacesMMModelLayers.ATOWN_TRUMPHWOOD_CHEST_BOAT, BoatModel::createChestBoatModel);

        // Aaron Mulberry
        event.registerLayerDefinition(
                JacesMMModelLayers.AARON_MULBERRY_BOAT, BoatModel::createBoatModel);
        event.registerLayerDefinition(
                JacesMMModelLayers.AARON_MULBERRY_CHEST_BOAT, BoatModel::createChestBoatModel);

        // Abby Cherry
        event.registerLayerDefinition(
                JacesMMModelLayers.ABBY_CHERRY_BOAT, BoatModel::createBoatModel);
        event.registerLayerDefinition(
                JacesMMModelLayers.ABBY_CHERRY_CHEST_BOAT, BoatModel::createChestBoatModel);

        // Abyssal Mangrove
        event.registerLayerDefinition(
                JacesMMModelLayers.ABYSSAL_MANGROVE_BOAT, BoatModel::createBoatModel);
        event.registerLayerDefinition(
                JacesMMModelLayers.ABYSSAL_MANGROVE_CHEST_BOAT, BoatModel::createChestBoatModel);

        // Agrabah Cedar
        event.registerLayerDefinition(
                JacesMMModelLayers.AGRABAH_CEDAR_BOAT, BoatModel::createBoatModel);
        event.registerLayerDefinition(
                JacesMMModelLayers.AGRABAH_CEDAR_CHEST_BOAT, BoatModel::createChestBoatModel);
    }

    // Register boat renderers
    @SubscribeEvent
    public static void registerRenderers(
            EntityRenderersEvent.RegisterRenderers event) {

        // A-Town Trumphwood
        event.registerEntityRenderer(
                JacesMMEntities.ATOWN_TRUMPHWOOD_BOAT.get(),
                context -> new BoatRenderer(context, JacesMMModelLayers.ATOWN_TRUMPHWOOD_BOAT));
        event.registerEntityRenderer(
                JacesMMEntities.ATOWN_TRUMPHWOOD_CHEST_BOAT.get(),
                context -> new BoatRenderer(context, JacesMMModelLayers.ATOWN_TRUMPHWOOD_CHEST_BOAT));

        // Aaron Mulberry
        event.registerEntityRenderer(
                JacesMMEntities.AARON_MULBERRY_BOAT.get(),
                context -> new BoatRenderer(context, JacesMMModelLayers.AARON_MULBERRY_BOAT));
        event.registerEntityRenderer(
                JacesMMEntities.AARON_MULBERRY_CHEST_BOAT.get(),
                context -> new BoatRenderer(context, JacesMMModelLayers.AARON_MULBERRY_CHEST_BOAT));

        // Abby Cherry
        event.registerEntityRenderer(
                JacesMMEntities.ABBY_CHERRY_BOAT.get(),
                context -> new BoatRenderer(context, JacesMMModelLayers.ABBY_CHERRY_BOAT));
        event.registerEntityRenderer(
                JacesMMEntities.ABBY_CHERRY_CHEST_BOAT.get(),
                context -> new BoatRenderer(context, JacesMMModelLayers.ABBY_CHERRY_CHEST_BOAT));

        // Abyssal Mangrove
        event.registerEntityRenderer(
                JacesMMEntities.ABYSSAL_MANGROVE_BOAT.get(),
                context -> new BoatRenderer(context, JacesMMModelLayers.ABYSSAL_MANGROVE_BOAT));
        event.registerEntityRenderer(
                JacesMMEntities.ABYSSAL_MANGROVE_CHEST_BOAT.get(),
                context -> new BoatRenderer(context, JacesMMModelLayers.ABYSSAL_MANGROVE_CHEST_BOAT));

        // Agrabah Cedar
        event.registerEntityRenderer(
                JacesMMEntities.AGRABAH_CEDAR_BOAT.get(),
                context -> new BoatRenderer(context, JacesMMModelLayers.AGRABAH_CEDAR_BOAT));

        event.registerEntityRenderer(
                JacesMMEntities.AGRABAH_CEDAR_CHEST_BOAT.get(),
                context -> new BoatRenderer(context, JacesMMModelLayers.AGRABAH_CEDAR_CHEST_BOAT));
    }
}
