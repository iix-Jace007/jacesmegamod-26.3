package net.jace007.jacesmegamod.other;

import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.model.generators.template.ExtendedModelTemplate;
import net.neoforged.neoforge.client.model.generators.template.ExtendedModelTemplateBuilder;

public class JacesMMSignTemplates {

    public static final ExtendedModelTemplate STANDING_SIGN =
            ExtendedModelTemplateBuilder.builder()
                    .parent(Identifier.withDefaultNamespace("block/block"))
                    .requiredTextureSlot(TextureSlot.ALL)
                    .requiredTextureSlot(TextureSlot.PARTICLE)
                    .ambientOcclusion(false)

                    // Sign post
                    .element(e -> e
                            .from(7.33333f, 0, 7.33333f)
                            .to(8.66667f, 9.33333f, 8.66667f)

                            .face(Direction.NORTH, f -> f
                                    .uvs(0, 8, 1, 15)
                                    .texture(TextureSlot.ALL))

                            .face(Direction.EAST, f -> f
                                    .uvs(1, 8, 2, 15)
                                    .texture(TextureSlot.ALL))

                            .face(Direction.SOUTH, f -> f
                                    .uvs(0, 8, 1, 15)
                                    .texture(TextureSlot.ALL))

                            .face(Direction.WEST, f -> f
                                    .uvs(1, 8, 2, 15)
                                    .texture(TextureSlot.ALL))

                            .face(Direction.DOWN, f -> f
                                    .uvs(1, 15, 2, 16)
                                    .texture(TextureSlot.ALL)
                                    .cullface(Direction.DOWN))
                    )

                    // Sign board
                    .element(e -> e
                            .from(0, 9.33333f, 7.33333f)
                            .to(16, 17.33333f, 8.66667f)

                            .face(Direction.NORTH, f -> f
                                    .uvs(0, 1, 12, 7)
                                    .texture(TextureSlot.ALL))

                            .face(Direction.EAST, f -> f
                                    .uvs(12, 1, 13, 7)
                                    .texture(TextureSlot.ALL))

                            .face(Direction.SOUTH, f -> f
                                    .uvs(0, 1, 12, 7)
                                    .texture(TextureSlot.ALL))

                            .face(Direction.WEST, f -> f
                                    .uvs(12, 1, 13, 7)
                                    .texture(TextureSlot.ALL))

                            .face(Direction.UP, f -> f
                                    .uvs(0, 0, 12, 1)
                                    .texture(TextureSlot.ALL))

                            .face(Direction.DOWN, f -> f
                                    .uvs(0, 14, 12, 15)
                                    .texture(TextureSlot.ALL))
                    )

                    .build();

    public static final ExtendedModelTemplate HANGING_SIGN =
            ExtendedModelTemplateBuilder.builder()
                    .parent(Identifier.withDefaultNamespace("block/block"))
                    .requiredTextureSlot(TextureSlot.ALL)
                    .requiredTextureSlot(TextureSlot.PARTICLE)
                    .ambientOcclusion(false)

                    // Hanging sign board
                    .element(e -> e
                            .from(1, 0, 7)
                            .to(15, 10, 9)

                            // Front
                            .face(Direction.NORTH, f -> f
                                    .uvs(0, 6, 7, 11)
                                    .texture(TextureSlot.ALL))

                            // Back: same existing artwork
                            .face(Direction.SOUTH, f -> f
                                    .uvs(0, 6, 7, 11)
                                    .texture(TextureSlot.ALL))

                            // Side edges
                            .face(Direction.EAST, f -> f
                                    .uvs(7, 6, 8, 11)
                                    .texture(TextureSlot.ALL))

                            .face(Direction.WEST, f -> f
                                    .uvs(7, 6, 8, 11)
                                    .texture(TextureSlot.ALL))

                            // Top and bottom edges
                            .face(Direction.UP, f -> f
                                    .uvs(0, 5, 7, 6)
                                    .texture(TextureSlot.ALL))

                            .face(Direction.DOWN, f -> f
                                    .uvs(0, 11, 7, 12)
                                    .texture(TextureSlot.ALL))
                    )
                    .build();


    public static final ExtendedModelTemplate ATTACHED_HANGING_SIGN =
            ExtendedModelTemplateBuilder.builder()
                    .parent(Identifier.withDefaultNamespace("block/block"))
                    .requiredTextureSlot(TextureSlot.ALL)
                    .requiredTextureSlot(TextureSlot.PARTICLE)
                    .ambientOcclusion(false)

                    // Attached hanging sign board
                    .element(e -> e
                            .from(1, 0, 7)
                            .to(15, 10, 9)

                            .face(Direction.NORTH, f -> f
                                    .uvs(0, 6, 7, 11)
                                    .texture(TextureSlot.ALL))

                            .face(Direction.SOUTH, f -> f
                                    .uvs(0, 6, 7, 11)
                                    .texture(TextureSlot.ALL))

                            .face(Direction.EAST, f -> f
                                    .uvs(7, 6, 8, 11)
                                    .texture(TextureSlot.ALL))

                            .face(Direction.WEST, f -> f
                                    .uvs(7, 6, 8, 11)
                                    .texture(TextureSlot.ALL))

                            .face(Direction.UP, f -> f
                                    .uvs(0, 5, 7, 6)
                                    .texture(TextureSlot.ALL))

                            .face(Direction.DOWN, f -> f
                                    .uvs(0, 11, 7, 12)
                                    .texture(TextureSlot.ALL))
                    )
                    .build();

}