package net.jace007.jacesmegamod.creativemodetab;

import net.jace007.jacesmegamod.JacesMegaMod;
import net.jace007.jacesmegamod.block.JacesMMBlocks;
import net.jace007.jacesmegamod.item.JaceMMItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class JacesMMCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, JacesMegaMod.MOD_ID);

    public static final Supplier<CreativeModeTab> JMM_ORES_TAB = CREATIVE_MODE_TABS.register("jmm_ores_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(JacesMMBlocks.AARON_MULBERRY_LOG.get()))
                    .title(Component.translatable("creativetab.jacesmegamod.jmm_ores"))
                    .withTabsAfter(Identifier.fromNamespaceAndPath(JacesMegaMod.MOD_ID, "jmm_wood_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        //output.accept(JaceMMItems.BALLOONITE);
                        //output.accept(JacesMMBlocks.BALLOONITE_BLOCK);
                        //output.accept(JacesMMBlocks.BALLOONITE_ORE);
                        //output.accept(JaceMMItems.GOTHITE_INGOT);


                    }).build());


    public static final Supplier<CreativeModeTab> JMM_WOOD_TAB = CREATIVE_MODE_TABS.register("jmm_wood_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(JacesMMBlocks.AARON_MULBERRY_LOG.get()))
                    .title(Component.translatable("creativetab.jacesmegamod.jmm_woods"))
                    .displayItems((itemDisplayParameters, output) -> {

                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_WOOD);
                        output.accept(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG);
                        output.accept(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_WOOD);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_PLANKS);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_STAIRS);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_STAIRS);
                        output.accept(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG_STAIRS);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_SLAB);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_SLAB);
                        output.accept(JacesMMBlocks.STRIPPED_ATOWN_TRUMPHWOOD_LOG_SLAB);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_FENCE);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_FENCE);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_FENCE_GATE);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_FENCE_GATE);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_DOOR);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_TRAPDOOR);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_LOG_TRAPDOOR);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_PRESSUREPLATE);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_BUTTON);
                        output.accept(JaceMMItems.ATOWN_TRUMPHWOOD_SIGN);
                        output.accept(JaceMMItems.ATOWN_TRUMPHWOOD_HANGING_SIGN);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_LEAVES);
                        output.accept(JacesMMBlocks.ATOWN_TRUMPHWOOD_SAPLING);

                        output.accept(JacesMMBlocks.AARON_MULBERRY_LOG);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_WOOD);
                        output.accept(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG);
                        output.accept(JacesMMBlocks.STRIPPED_AARON_MULBERRY_WOOD);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_PLANKS);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_STAIRS);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_LOG_STAIRS);
                        output.accept(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG_STAIRS);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_SLAB);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_LOG_SLAB);
                        output.accept(JacesMMBlocks.STRIPPED_AARON_MULBERRY_LOG_SLAB);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_FENCE);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_LOG_FENCE);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_FENCE_GATE);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_LOG_FENCE_GATE);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_DOOR);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_TRAPDOOR);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_LOG_TRAPDOOR);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_PRESSUREPLATE);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_BUTTON);
                        output.accept(JaceMMItems.AARON_MULBERRY_SIGN);
                        output.accept(JaceMMItems.AARON_MULBERRY_HANGING_SIGN);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_LEAVES);
                        output.accept(JacesMMBlocks.AARON_MULBERRY_SAPLING);

                        output.accept(JacesMMBlocks.ABBY_CHERRY_LOG);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_WOOD);
                        output.accept(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG);
                        output.accept(JacesMMBlocks.STRIPPED_ABBY_CHERRY_WOOD);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_PLANKS);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_STAIRS);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_LOG_STAIRS);
                        output.accept(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG_STAIRS);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_SLAB);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_LOG_SLAB);
                        output.accept(JacesMMBlocks.STRIPPED_ABBY_CHERRY_LOG_SLAB);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_FENCE);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_LOG_FENCE);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_FENCE_GATE);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_LOG_FENCE_GATE);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_DOOR);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_TRAPDOOR);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_LOG_TRAPDOOR);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_PRESSUREPLATE);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_BUTTON);
                        output.accept(JaceMMItems.ABBY_CHERRY_SIGN);
                        output.accept(JaceMMItems.ABBY_CHERRY_HANGING_SIGN);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_LEAVES);
                        output.accept(JacesMMBlocks.ABBY_CHERRY_SAPLING);

                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_LOG);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_WOOD);
                        output.accept(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG);
                        output.accept(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_WOOD);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_PLANKS);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_STAIRS);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_LOG_STAIRS);
                        output.accept(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG_STAIRS);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_SLAB);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_LOG_SLAB);
                        output.accept(JacesMMBlocks.STRIPPED_AGRABAH_CEDAR_LOG_SLAB);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_FENCE);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_LOG_FENCE);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_FENCE_GATE);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_LOG_FENCE_GATE);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_DOOR);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_TRAPDOOR);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_LOG_TRAPDOOR);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_PRESSUREPLATE);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_BUTTON);
                        output.accept(JaceMMItems.AGRABAH_CEDAR_SIGN);
                        output.accept(JaceMMItems.AGRABAH_CEDAR_HANGING_SIGN);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_LEAVES);
                        output.accept(JacesMMBlocks.AGRABAH_CEDAR_SAPLING);

                    }).build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
