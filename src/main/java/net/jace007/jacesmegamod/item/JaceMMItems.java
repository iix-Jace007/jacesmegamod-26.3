package net.jace007.jacesmegamod.item;

import net.jace007.jacesmegamod.JacesMegaMod;
import net.jace007.jacesmegamod.block.JacesMMBlocks;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.HangingSignItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class JaceMMItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(JacesMegaMod.MOD_ID);

    //public static final DeferredItem<Item> GOTHITE_INGOT = ITEMS.registerSimpleItem("gothite_ingot");
    //public static final DeferredItem<Item> BALLOONITE = ITEMS.registerSimpleItem("balloonite");

    public static final DeferredItem<StandingAndWallBlockItem> ATOWN_TRUMPHWOOD_SIGN =
            ITEMS.registerItem("atown_trumphwood_sign",
                    properties -> new StandingAndWallBlockItem(
                            JacesMMBlocks.ATOWN_TRUMPHWOOD_SIGN.get(),
                            JacesMMBlocks.ATOWN_TRUMPHWOOD_WALL_SIGN.get(),
                            Direction.DOWN,
                            properties));
    public static final DeferredItem<HangingSignItem> ATOWN_TRUMPHWOOD_HANGING_SIGN =
            ITEMS.registerItem("atown_trumphwood_hanging_sign",
                    properties -> new HangingSignItem(
                            JacesMMBlocks.ATOWN_TRUMPHWOOD_HANGING_SIGN.get(),
                            JacesMMBlocks.ATOWN_TRUMPHWOOD_WALL_HANGING_SIGN.get(),
                            properties));

    public static final DeferredItem<StandingAndWallBlockItem> AARON_MULBERRY_SIGN =
            ITEMS.registerItem("aaron_mulberry_sign",
                    properties -> new StandingAndWallBlockItem(
                            JacesMMBlocks.AARON_MULBERRY_SIGN.get(),
                            JacesMMBlocks.AARON_MULBERRY_WALL_SIGN.get(),
                            Direction.DOWN,
                            properties));
    public static final DeferredItem<HangingSignItem> AARON_MULBERRY_HANGING_SIGN =
            ITEMS.registerItem("aaron_mulberry_hanging_sign",
                    properties -> new HangingSignItem(
                            JacesMMBlocks.AARON_MULBERRY_HANGING_SIGN.get(),
                            JacesMMBlocks.AARON_MULBERRY_WALL_HANGING_SIGN.get(),
                            properties));

    public static final DeferredItem<StandingAndWallBlockItem> ABBY_CHERRY_SIGN =
            ITEMS.registerItem("abby_cherry_sign",
                    properties -> new StandingAndWallBlockItem(
                            JacesMMBlocks.ABBY_CHERRY_SIGN.get(),
                            JacesMMBlocks.ABBY_CHERRY_WALL_SIGN.get(),
                            Direction.DOWN,
                            properties));
    public static final DeferredItem<HangingSignItem> ABBY_CHERRY_HANGING_SIGN =
            ITEMS.registerItem("abby_cherry_hanging_sign",
                    properties -> new HangingSignItem(
                            JacesMMBlocks.ABBY_CHERRY_HANGING_SIGN.get(),
                            JacesMMBlocks.ABBY_CHERRY_WALL_HANGING_SIGN.get(),
                            properties));

    public static final DeferredItem<StandingAndWallBlockItem> AGRABAH_CEDAR_SIGN =
            ITEMS.registerItem("agrabah_cedar_sign",
                    properties -> new StandingAndWallBlockItem(
                            JacesMMBlocks.AGRABAH_CEDAR_SIGN.get(),
                            JacesMMBlocks.AGRABAH_CEDAR_WALL_SIGN.get(),
                            Direction.DOWN,
                            properties));
    public static final DeferredItem<HangingSignItem> AGRABAH_CEDAR_HANGING_SIGN =
            ITEMS.registerItem("agrabah_cedar_hanging_sign",
                    properties -> new HangingSignItem(
                            JacesMMBlocks.AGRABAH_CEDAR_HANGING_SIGN.get(),
                            JacesMMBlocks.AGRABAH_CEDAR_WALL_HANGING_SIGN.get(),
                            properties));

    public static ResourceKey<Item> getRK(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
