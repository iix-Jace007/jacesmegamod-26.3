
package net.jace007.jacesmegamod.models.boats;

import net.jace007.jacesmegamod.JacesMegaMod;
import net.jace007.jacesmegamod.entities.JacesMMEntities;
import net.jace007.jacesmegamod.models.JacesMMModelLayers;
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

        event.registerLayerDefinition(
                JacesMMModelLayers.ATOWN_TRUMPHWOOD_BOAT, BoatModel::createBoatModel);
        event.registerLayerDefinition(
                JacesMMModelLayers.ATOWN_TRUMPHWOOD_CHEST_BOAT, BoatModel::createChestBoatModel);
        event.registerLayerDefinition(
                JacesMMModelLayers.AARON_MULBERRY_BOAT, BoatModel::createBoatModel);
        event.registerLayerDefinition(
                JacesMMModelLayers.AARON_MULBERRY_CHEST_BOAT, BoatModel::createChestBoatModel);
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

        // Agrabah Cedar
        event.registerEntityRenderer(
                JacesMMEntities.AGRABAH_CEDAR_BOAT.get(),
                context -> new BoatRenderer(context, JacesMMModelLayers.AGRABAH_CEDAR_BOAT));

        event.registerEntityRenderer(
                JacesMMEntities.AGRABAH_CEDAR_CHEST_BOAT.get(),
                context -> new BoatRenderer(context, JacesMMModelLayers.AGRABAH_CEDAR_CHEST_BOAT));
    }
}
