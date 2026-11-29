package net.jace007.jacesmegamod.particle.custom;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.FallingLeavesParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;

public class JacesMMFallingLeavesParticle extends FallingLeavesParticle {

    public JacesMMFallingLeavesParticle(
            ClientLevel level,
            double x,
            double y,
            double z,
            SpriteSet sprites,
            RandomSource random,
            float scale
    ) {
        super(
                level,
                x,
                y,
                z,
                sprites.get(random),
                0.07F,
                10.0F,
                true,
                false,
                scale,
                0.021F
        );
    }

    public static class Provider implements net.minecraft.client.particle.ParticleProvider<SimpleParticleType> {

        private final SpriteSet sprites;
        private final float scale;

        public Provider(SpriteSet sprites, float scale) {
            this.sprites = sprites;
            this.scale = scale;
        }

        @Override
        public net.minecraft.client.particle.Particle createParticle(
                SimpleParticleType options,
                ClientLevel level,
                double x,
                double y,
                double z,
                double xAux,
                double yAux,
                double zAux,
                RandomSource random
        ) {
            return new JacesMMFallingLeavesParticle(
                    level, x, y, z, sprites, random, scale
            );
        }
    }
}