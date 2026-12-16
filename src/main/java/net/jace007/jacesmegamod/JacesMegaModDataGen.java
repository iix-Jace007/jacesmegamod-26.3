package net.jace007.jacesmegamod;

import net.jace007.jacesmegamod.datagen.*;
import net.jace007.jacesmegamod.particle.sprite.JacesMMSpriteSourceProvider;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = JacesMegaMod.MOD_ID)
public class JacesMegaModDataGen {
    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event) {

        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        var lookupProvider = event.getReloadableLookupProvider();

        event.createWorldRegistryObjects(JacesMMDatapackProvider.WORLD_BUILDER);
        event.createReloadableRegistryObjects(JacesMMDatapackProvider.RELOADABLE_BUILDER);

        generator.addProvider(true, new JacesMMModelProvider(packOutput));
        generator.addProvider(true, new JacesMMBlockTagsProvider(packOutput, lookupProvider));
        //generator.addProvider(true, new LootTableProvider(packOutput, Collections.emptySet(),
        //        List.of(
        //                new LootTableProvider.SubProviderEntry(JacesMMBlockLootTableProvider::new, LootContextParamSets.BLOCK)
        //        ), lookupProvider));
        //generator.addProvider(true, new JacesMMRecipeProvider.Runner(packOutput, lookupProvider));
        generator.addProvider(true, new JacesMMDataMapProvider(packOutput, lookupProvider));
        generator.addProvider(true, new JacesMMItemTagsProvider(packOutput, lookupProvider));
        generator.addProvider(true,
                new JacesMMSpriteSourceProvider(packOutput, lookupProvider));

        //generator.addProvider(true, new JacesMMDatapackProvider(packOutput, lookupProvider));
    }
}
