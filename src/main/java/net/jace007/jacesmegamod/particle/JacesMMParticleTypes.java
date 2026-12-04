package net.jace007.jacesmegamod.particle;

import net.jace007.jacesmegamod.JacesMegaMod;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class JacesMMParticleTypes {

    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES =
            DeferredRegister.create(
                    BuiltInRegistries.PARTICLE_TYPE,
                    JacesMegaMod.MOD_ID);

    public static final Supplier<SimpleParticleType> ATOWN_TRUMPHWOOD_LEAF =
            PARTICLE_TYPES.register(
                    "atown_trumphwood_leaf",
                    () -> new SimpleParticleType(false));

    public static final Supplier<SimpleParticleType> AARON_MULBERRY_LEAF =
            PARTICLE_TYPES.register(
                    "aaron_mulberry_leaf",
                    () -> new SimpleParticleType(false));

    public static final Supplier<SimpleParticleType> ABBY_CHERRY_LEAF =
            PARTICLE_TYPES.register(
                    "abby_cherry_leaf",
                    () -> new SimpleParticleType(false));

    public static final Supplier<SimpleParticleType> AGRABAH_CEDAR_LEAF =
            PARTICLE_TYPES.register(
                    "agrabah_cedar_leaf",
                    () -> new SimpleParticleType(false));
}