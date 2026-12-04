package net.jace007.jacesmegamod.particle;

import net.jace007.jacesmegamod.particle.custom.JacesMMFallingLeavesParticle;
import net.minecraft.client.particle.FallingLeavesParticle;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;


public class JacesMMParticleRegistration {

    public static void registerParticles(RegisterParticleProvidersEvent event) {

        event.registerSpriteSet(
                JacesMMParticleTypes.ATOWN_TRUMPHWOOD_LEAF.get(),
                sprites -> new JacesMMFallingLeavesParticle.Provider(
                        sprites, 3.0F));

        event.registerSpriteSet(
                JacesMMParticleTypes.AARON_MULBERRY_LEAF.get(),
                sprites -> new JacesMMFallingLeavesParticle.Provider(
                        sprites, 3.0F));

        event.registerSpriteSet(
                JacesMMParticleTypes.ABBY_CHERRY_LEAF.get(),
                sprites -> new JacesMMFallingLeavesParticle.Provider(
                        sprites, 3.0F));

        event.registerSpriteSet(
                JacesMMParticleTypes.AGRABAH_CEDAR_LEAF.get(),
                sprites -> new JacesMMFallingLeavesParticle.Provider(
                        sprites, 3.0F));
    }
}