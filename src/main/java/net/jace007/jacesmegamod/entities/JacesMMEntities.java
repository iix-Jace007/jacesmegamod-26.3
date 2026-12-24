package net.jace007.jacesmegamod.entities;

import net.jace007.jacesmegamod.JacesMegaMod;
import net.jace007.jacesmegamod.item.JaceMMItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.boat.ChestBoat;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class JacesMMEntities {

    public static final DeferredRegister.Entities ENTITY_TYPES =
            DeferredRegister.createEntities(JacesMegaMod.MOD_ID);

    // A-Town Trumphwood
    public static final DeferredHolder<EntityType<?>, EntityType<Boat>> ATOWN_TRUMPHWOOD_BOAT =
            registerBoat("atown_trumphwood_boat",
                    (type, level) -> new Boat(type, level,
                            () -> JaceMMItems.ATOWN_TRUMPHWOOD_BOAT.get()));
    public static final DeferredHolder<EntityType<?>, EntityType<ChestBoat>> ATOWN_TRUMPHWOOD_CHEST_BOAT =
            registerChestBoat("atown_trumphwood_chest_boat",
                    (type, level) -> new ChestBoat(type, level,
                            () -> JaceMMItems.ATOWN_TRUMPHWOOD_CHEST_BOAT.get()));

    // Aaron Mulberry
    public static final DeferredHolder<EntityType<?>, EntityType<Boat>> AARON_MULBERRY_BOAT =
            registerBoat("aaron_mulberry_boat",
                    (type, level) -> new Boat(type, level,
                            () -> JaceMMItems.AARON_MULBERRY_BOAT.get()));
    public static final DeferredHolder<EntityType<?>, EntityType<ChestBoat>> AARON_MULBERRY_CHEST_BOAT =
            registerChestBoat("aaron_mulberry_chest_boat",
                    (type, level) -> new ChestBoat(type, level,
                            () -> JaceMMItems.AARON_MULBERRY_CHEST_BOAT.get()));

    // Abby Cherry
    public static final DeferredHolder<EntityType<?>, EntityType<Boat>> ABBY_CHERRY_BOAT =
            registerBoat("abby_cherry_boat",
                    (type, level) -> new Boat(type, level,
                            () -> JaceMMItems.ABBY_CHERRY_BOAT.get()));
    public static final DeferredHolder<EntityType<?>, EntityType<ChestBoat>> ABBY_CHERRY_CHEST_BOAT =
            registerChestBoat("abby_cherry_chest_boat",
                    (type, level) -> new ChestBoat(type, level,
                            () -> JaceMMItems.ABBY_CHERRY_CHEST_BOAT.get()));

    // Abyssal Mangrove
    public static final DeferredHolder<EntityType<?>, EntityType<Boat>> ABYSSAL_MANGROVE_BOAT =
            registerBoat("abyssal_mangrove_boat",
                    (type, level) -> new Boat(type, level,
                            () -> JaceMMItems.ABYSSAL_MANGROVE_BOAT.get()));
    public static final DeferredHolder<EntityType<?>, EntityType<ChestBoat>> ABYSSAL_MANGROVE_CHEST_BOAT =
            registerChestBoat("abyssal_mangrove_chest_boat",
                    (type, level) -> new ChestBoat(type, level,
                            () -> JaceMMItems.ABYSSAL_MANGROVE_CHEST_BOAT.get()));

    // Agrabah Cedar
    public static final DeferredHolder<EntityType<?>, EntityType<Boat>> AGRABAH_CEDAR_BOAT =
            registerBoat("agrabah_cedar_boat",
                    (type, level) -> new Boat(type, level,
                            () -> JaceMMItems.AGRABAH_CEDAR_BOAT.get()));

    public static final DeferredHolder<EntityType<?>, EntityType<ChestBoat>> AGRABAH_CEDAR_CHEST_BOAT =
            registerChestBoat("agrabah_cedar_chest_boat",
                    (type, level) -> new ChestBoat(type, level,
                            () -> JaceMMItems.AGRABAH_CEDAR_CHEST_BOAT.get()));

    // Registration helpers
    private static DeferredHolder<EntityType<?>, EntityType<Boat>> registerBoat(
            String name, EntityType.EntityFactory<Boat> factory) {

        return ENTITY_TYPES.register(name, () ->
                EntityType.Builder.of(factory, MobCategory.MISC)
                        .noLootTable()
                        .sized(1.375F, 0.5625F)
                        .eyeHeight(0.5625F)
                        .clientTrackingRange(10)
                        .build(ResourceKey.create(
                                Registries.ENTITY_TYPE,
                                Identifier.fromNamespaceAndPath(JacesMegaMod.MOD_ID, name))));
    }

    private static DeferredHolder<EntityType<?>, EntityType<ChestBoat>> registerChestBoat(
            String name, EntityType.EntityFactory<ChestBoat> factory) {

        return ENTITY_TYPES.register(name, () ->
                EntityType.Builder.of(factory, MobCategory.MISC)
                        .noLootTable()
                        .sized(1.375F, 0.5625F)
                        .eyeHeight(0.5625F)
                        .clientTrackingRange(10)
                        .build(ResourceKey.create(
                                Registries.ENTITY_TYPE,
                                Identifier.fromNamespaceAndPath(JacesMegaMod.MOD_ID, name))));
    }

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}