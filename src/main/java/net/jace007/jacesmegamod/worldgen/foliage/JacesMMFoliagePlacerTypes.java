package net.jace007.jacesmegamod.worldgen.foliage;

import net.jace007.jacesmegamod.JacesMegaMod;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class JacesMMFoliagePlacerTypes {

    public static final DeferredRegister<FoliagePlacerType<?>> FOLIAGE_PLACER_TYPES =
            DeferredRegister.create(
                    BuiltInRegistries.FOLIAGE_PLACER_TYPE,
                    JacesMegaMod.MOD_ID
            );

    public static final DeferredHolder<
                FoliagePlacerType<?>,
                FoliagePlacerType<JacesMMNarrowFoliagePlacer>
                > NARROW = FOLIAGE_PLACER_TYPES.register(
            "narrow_foliage_placer",
            () -> new FoliagePlacerType<>(
                    JacesMMNarrowFoliagePlacer.CODEC
            )
    );
}