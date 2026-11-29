package net.jace007.jacesmegamod.block;

import net.jace007.jacesmegamod.JacesMegaMod;
import net.jace007.jacesmegamod.block.custom.JacesFRPBlock;
import net.jace007.jacesmegamod.block.custom.JacesMMLeaves;
import net.jace007.jacesmegamod.block.custom.JacesMMPlanks;
import net.jace007.jacesmegamod.item.JaceMMItems;
import net.jace007.jacesmegamod.other.JacesMMSignRegistration;
import net.jace007.jacesmegamod.other.JacesMMWoodTypes;
import net.jace007.jacesmegamod.particle.JacesMMParticleTypes;
import net.jace007.jacesmegamod.worldgen.tree.JacesMMTreeGrower;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;
import java.util.function.UnaryOperator;

public class JacesMMBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(JacesMegaMod.MOD_ID);

    // Ore Test
    //    public static final DeferredBlock<Block> BALLOONITE_BLOCK =
    //                registerBlock("balloonite_block",
    //                        properties -> new Block(properties.strength(4f)
    //                        .requiresCorrectToolForDrops().sound(SoundType.AMETHYST)));
    //    public static final DeferredBlock<Block> BALLOONITE_ORE =
    //                registerBlock("balloonite_ore",
    //                        properties -> new Block(properties.strength(4f)
    //                        .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    // A-Town Trumphwood

    public static final DeferredBlock<Block> ATOWN_TRUMPHWOOD_LOG =
                registerBlock("atown_trumphwood_log",
                        JacesFRPBlock::new,
                        properties -> (BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)));
    public static final DeferredBlock<Block> STRIPPED_ATOWN_TRUMPHWOOD_LOG =
                registerBlock("stripped_atown_trumphwood_log",
                        JacesFRPBlock::new,
                        properties ->(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG)));
    public static final DeferredBlock<Block> ATOWN_TRUMPHWOOD_WOOD =
                registerBlock("atown_trumphwood_wood",
                        JacesFRPBlock::new,
                        properties -> (BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD)));
    public static final DeferredBlock<Block> STRIPPED_ATOWN_TRUMPHWOOD_WOOD =
                registerBlock("stripped_atown_trumphwood_wood",
                        JacesFRPBlock::new,
                        properties -> (BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD)));
    public static final DeferredBlock<Block> ATOWN_TRUMPHWOOD_PLANKS =
                registerBlock("atown_trumphwood_planks",
                        JacesMMPlanks::new,
                        properties -> (BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final DeferredBlock<StairBlock> ATOWN_TRUMPHWOOD_STAIRS =
                registerBlock("atown_trumphwood_stairs",
                        properties -> new StairBlock(ATOWN_TRUMPHWOOD_PLANKS.get().defaultBlockState(), properties),
                        p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS));
    public static final DeferredBlock<StairBlock> ATOWN_TRUMPHWOOD_LOG_STAIRS =
                registerBlock("atown_trumphwood_log_stairs",
                        properties -> new StairBlock(ATOWN_TRUMPHWOOD_LOG.get().defaultBlockState(), properties),
                        p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS));
    public static final DeferredBlock<StairBlock> STRIPPED_ATOWN_TRUMPHWOOD_LOG_STAIRS =
                registerBlock("stripped_atown_trumphwood_log_stairs",
                        properties -> new StairBlock(STRIPPED_ATOWN_TRUMPHWOOD_LOG.get().defaultBlockState(), properties),
                        p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS));
    public static final DeferredBlock<SlabBlock> ATOWN_TRUMPHWOOD_SLAB =
                registerBlock("atown_trumphwood_slab", SlabBlock::new,
                        properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB));
    public static final DeferredBlock<SlabBlock> ATOWN_TRUMPHWOOD_LOG_SLAB =
                registerBlock("atown_trumphwood_log_slab", SlabBlock::new,
                        properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB));
    public static final DeferredBlock<SlabBlock> STRIPPED_ATOWN_TRUMPHWOOD_LOG_SLAB =
                registerBlock("stripped_atown_trumphwood_log_slab", SlabBlock::new,
                        properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB));
    public static final DeferredBlock<FenceBlock> ATOWN_TRUMPHWOOD_FENCE =
                registerBlock("atown_trumphwood_fence", FenceBlock::new,
                        properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE));
    public static final DeferredBlock<FenceBlock> ATOWN_TRUMPHWOOD_LOG_FENCE =
                registerBlock("atown_trumphwood_log_fence", FenceBlock::new,
                        properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE));
    public static final DeferredBlock<FenceGateBlock> ATOWN_TRUMPHWOOD_FENCE_GATE =
                registerBlock("atown_trumphwood_fence_gate",
                        properties -> new FenceGateBlock(WoodType.OAK, properties),
                        p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE));
    public static final DeferredBlock<FenceGateBlock> ATOWN_TRUMPHWOOD_LOG_FENCE_GATE =
                registerBlock("atown_trumphwood_log_fence_gate",
                        properties -> new FenceGateBlock(WoodType.OAK, properties),
                        p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE));
    public static final DeferredBlock<DoorBlock> ATOWN_TRUMPHWOOD_DOOR =
                registerBlock("atown_trumphwood_door",
                        properties -> new DoorBlock(BlockSetType.OAK, properties),
                        p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR));
    public static final DeferredBlock<TrapDoorBlock> ATOWN_TRUMPHWOOD_TRAPDOOR =
                registerBlock("atown_trumphwood_trapdoor",
                        properties -> new TrapDoorBlock(BlockSetType.OAK, properties),
                        properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR));
    public static final DeferredBlock<TrapDoorBlock> ATOWN_TRUMPHWOOD_LOG_TRAPDOOR =
                registerBlock("atown_trumphwood_log_trapdoor",
                        properties -> new TrapDoorBlock(BlockSetType.OAK, properties),
                        properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR));
    public static final DeferredBlock<ButtonBlock> ATOWN_TRUMPHWOOD_BUTTON =
                registerBlock("atown_trumphwood_button",
                        properties -> new ButtonBlock(BlockSetType.OAK, 15, properties),
                        properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON));
    public static final DeferredBlock<PressurePlateBlock> ATOWN_TRUMPHWOOD_PRESSUREPLATE =
                registerBlock("atown_trumphwood_pressureplate",
                        properties -> new PressurePlateBlock(BlockSetType.OAK, properties),
                        properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PRESSURE_PLATE));
    public static final DeferredBlock<Block> ATOWN_TRUMPHWOOD_LEAVES =
                registerBlock("atown_trumphwood_leaves",properties -> new JacesMMLeaves(
                        0.01f, ParticleTypes.CHERRY_LEAVES, properties),
                        p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES));
    public static final DeferredBlock<Block> ATOWN_TRUMPHWOOD_SAPLING =
                registerBlock("atown_trumphwood_sapling",
                        properties -> new SaplingBlock(JacesMMTreeGrower.ATOWN_TRUMPHWOOD, properties),
                        p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING));
    public static final DeferredBlock<FlowerPotBlock> POTTED_ATOWN_TRUMPHWOOD_SAPLING =
            BLOCKS.registerBlock("potted_atown_trumphwood_sapling",
                    properties -> new FlowerPotBlock(
                            () -> (FlowerPotBlock) Blocks.FLOWER_POT,
                            ATOWN_TRUMPHWOOD_SAPLING, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_OAK_SAPLING));

    public static final DeferredBlock<StandingSignBlock> ATOWN_TRUMPHWOOD_SIGN =
            BLOCKS.registerBlock("atown_trumphwood_sign",
                    properties -> new StandingSignBlock(
                            JacesMMWoodTypes.ATOWN_TRUMPHWOOD, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN));
    public static final DeferredBlock<WallSignBlock> ATOWN_TRUMPHWOOD_WALL_SIGN =
            BLOCKS.registerBlock("atown_trumphwood_wall_sign",
                    properties -> new WallSignBlock(
                            JacesMMWoodTypes.ATOWN_TRUMPHWOOD, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN));
    public static final DeferredBlock<CeilingHangingSignBlock> ATOWN_TRUMPHWOOD_HANGING_SIGN =
            BLOCKS.registerBlock("atown_trumphwood_hanging_sign",
                    properties -> new CeilingHangingSignBlock(
                            JacesMMWoodTypes.ATOWN_TRUMPHWOOD, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN));
    public static final DeferredBlock<WallHangingSignBlock> ATOWN_TRUMPHWOOD_WALL_HANGING_SIGN =
            BLOCKS.registerBlock("atown_trumphwood_wall_hanging_sign",
                    properties -> new WallHangingSignBlock(
                            JacesMMWoodTypes.ATOWN_TRUMPHWOOD, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN));

    // Aaron Mulberry
    public static final DeferredBlock<Block> AARON_MULBERRY_LOG  =
            registerBlock("aaron_mulberry_log",
                    JacesFRPBlock::new,
                    properties -> (BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)));
    public static final DeferredBlock<Block> STRIPPED_AARON_MULBERRY_LOG =
            registerBlock("stripped_aaron_mulberry_log",
                    JacesFRPBlock::new,
                    properties -> (BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG)));
    public static final DeferredBlock<Block> AARON_MULBERRY_WOOD =
            registerBlock("aaron_mulberry_wood",
                    JacesFRPBlock::new,
                    properties -> (BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD)));
    public static final DeferredBlock<Block> STRIPPED_AARON_MULBERRY_WOOD =
            registerBlock("stripped_aaron_mulberry_wood",
                    JacesFRPBlock::new,
                    properties -> (BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD)));
    public static final DeferredBlock<Block> AARON_MULBERRY_PLANKS =
            registerBlock("aaron_mulberry_planks",
                    JacesMMPlanks::new,
                    properties -> (BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final DeferredBlock<StairBlock> AARON_MULBERRY_STAIRS =
            registerBlock("aaron_mulberry_stairs",
                    properties -> new StairBlock(AARON_MULBERRY_PLANKS.get().defaultBlockState(), properties),
                    p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS));
    public static final DeferredBlock<StairBlock> AARON_MULBERRY_LOG_STAIRS =
            registerBlock("aaron_mulberry_log_stairs",
                    properties -> new StairBlock(AARON_MULBERRY_LOG.get().defaultBlockState(), properties),
                    p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS));
    public static final DeferredBlock<StairBlock> STRIPPED_AARON_MULBERRY_LOG_STAIRS =
            registerBlock("stripped_aaron_mulberry_log_stairs",
                    properties -> new StairBlock(STRIPPED_AARON_MULBERRY_LOG.get().defaultBlockState(), properties),
                    p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS));
    public static final DeferredBlock<SlabBlock> AARON_MULBERRY_SLAB =
            registerBlock("aaron_mulberry_slab", SlabBlock::new,
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB));
    public static final DeferredBlock<SlabBlock> AARON_MULBERRY_LOG_SLAB =
            registerBlock("aaron_mulberry_log_slab", SlabBlock::new,
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB));
    public static final DeferredBlock<SlabBlock> STRIPPED_AARON_MULBERRY_LOG_SLAB =
            registerBlock("stripped_aaron_mulberry_log_slab", SlabBlock::new,
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB));
    public static final DeferredBlock<FenceBlock> AARON_MULBERRY_FENCE =
            registerBlock("aaron_mulberry_fence", FenceBlock::new,
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE));
    public static final DeferredBlock<FenceBlock> AARON_MULBERRY_LOG_FENCE =
            registerBlock("aaron_mulberry_log_fence", FenceBlock::new,
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE));
    public static final DeferredBlock<FenceGateBlock> AARON_MULBERRY_FENCE_GATE =
            registerBlock("aaron_mulberry_fence_gate",
                    properties -> new FenceGateBlock(WoodType.OAK, properties),
                    p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE));
    public static final DeferredBlock<FenceGateBlock> AARON_MULBERRY_LOG_FENCE_GATE =
            registerBlock("aaron_mulberry_log_fence_gate",
                    properties -> new FenceGateBlock(WoodType.OAK, properties),
                    p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE));
    public static final DeferredBlock<DoorBlock> AARON_MULBERRY_DOOR =
            registerBlock("aaron_mulberry_door",
                    properties -> new DoorBlock(BlockSetType.OAK, properties),
                    p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR));
    public static final DeferredBlock<TrapDoorBlock> AARON_MULBERRY_TRAPDOOR =
            registerBlock("aaron_mulberry_trapdoor",
                    properties -> new TrapDoorBlock(BlockSetType.OAK, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR));
    public static final DeferredBlock<TrapDoorBlock> AARON_MULBERRY_LOG_TRAPDOOR =
            registerBlock("aaron_mulberry_log_trapdoor",
                    properties -> new TrapDoorBlock(BlockSetType.OAK, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR));
    public static final DeferredBlock<ButtonBlock> AARON_MULBERRY_BUTTON =
            registerBlock("aaron_mulberry_button",
                    properties -> new ButtonBlock(BlockSetType.OAK, 15, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON));
    public static final DeferredBlock<PressurePlateBlock> AARON_MULBERRY_PRESSUREPLATE =
            registerBlock("aaron_mulberry_pressureplate",
                    properties -> new PressurePlateBlock(BlockSetType.OAK, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PRESSURE_PLATE));
    public static final DeferredBlock<Block> AARON_MULBERRY_LEAVES =
            registerBlock("aaron_mulberry_leaves",properties -> new JacesMMLeaves(
                            0.01f, ParticleTypes.CHERRY_LEAVES, properties),
                    p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES));
    public static final DeferredBlock<Block> AARON_MULBERRY_SAPLING =
            registerBlock("aaron_mulberry_sapling",
                    properties -> new SaplingBlock(JacesMMTreeGrower.AARON_MULBERRY, properties),
                    p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING));
    public static final DeferredBlock<FlowerPotBlock> POTTED_AARON_MULBERRY_SAPLING =
            registerBlock("potted_aaron_mulberry_sapling",
                    properties -> new FlowerPotBlock(
                            () -> (FlowerPotBlock) Blocks.FLOWER_POT,
                            AARON_MULBERRY_SAPLING, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_OAK_SAPLING));

    public static final DeferredBlock<StandingSignBlock> AARON_MULBERRY_SIGN =
            BLOCKS.registerBlock("aaron_mulberry_sign",
                    properties -> new StandingSignBlock(
                            JacesMMWoodTypes.AARON_MULBERRY, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN));
    public static final DeferredBlock<WallSignBlock> AARON_MULBERRY_WALL_SIGN =
            BLOCKS.registerBlock("aaron_mulberry_wall_sign",
                    properties -> new WallSignBlock(
                            JacesMMWoodTypes.AARON_MULBERRY, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN));
    public static final DeferredBlock<CeilingHangingSignBlock> AARON_MULBERRY_HANGING_SIGN =
            BLOCKS.registerBlock("aaron_mulberry_hanging_sign",
                    properties -> new CeilingHangingSignBlock(
                            JacesMMWoodTypes.AARON_MULBERRY, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN));
    public static final DeferredBlock<WallHangingSignBlock> AARON_MULBERRY_WALL_HANGING_SIGN =
            BLOCKS.registerBlock("aaron_mulberry_wall_hanging_sign",
                    properties -> new WallHangingSignBlock(
                            JacesMMWoodTypes.AARON_MULBERRY, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN));

    // Abby Cherry
    // Abyssal Mangrove
    // Ace Blackwood
    // Adrian Sycamore
    // Agatha Cypress
    // Agrabah Cedar
    public static final DeferredBlock<Block> AGRABAH_CEDAR_LOG  =
            registerBlock("agrabah_cedar_log",
                    JacesFRPBlock::new,
                    properties -> (BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)));
    public static final DeferredBlock<Block> STRIPPED_AGRABAH_CEDAR_LOG =
            registerBlock("stripped_agrabah_cedar_log",
                    JacesFRPBlock::new,
                    properties -> (BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG)));
    public static final DeferredBlock<Block> AGRABAH_CEDAR_WOOD =
            registerBlock("agrabah_cedar_wood",
                    JacesFRPBlock::new,
                    properties -> (BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD)));
    public static final DeferredBlock<Block> STRIPPED_AGRABAH_CEDAR_WOOD =
            registerBlock("stripped_agrabah_cedar_wood",
                    JacesFRPBlock::new,
                    properties -> (BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD)));
    public static final DeferredBlock<Block> AGRABAH_CEDAR_PLANKS =
            registerBlock("agrabah_cedar_planks",
                    JacesMMPlanks::new,
                    properties -> (BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final DeferredBlock<StairBlock> AGRABAH_CEDAR_STAIRS =
            registerBlock("agrabah_cedar_stairs",
                    properties -> new StairBlock(AGRABAH_CEDAR_PLANKS.get().defaultBlockState(), properties),
                    p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS));
    public static final DeferredBlock<StairBlock> AGRABAH_CEDAR_LOG_STAIRS =
            registerBlock("agrabah_cedar_log_stairs",
                    properties -> new StairBlock(AGRABAH_CEDAR_LOG.get().defaultBlockState(), properties),
                    p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS));
    public static final DeferredBlock<StairBlock> STRIPPED_AGRABAH_CEDAR_LOG_STAIRS =
            registerBlock("stripped_agrabah_cedar_log_stairs",
                    properties -> new StairBlock(STRIPPED_AGRABAH_CEDAR_LOG.get().defaultBlockState(), properties),
                    p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS));
    public static final DeferredBlock<SlabBlock> AGRABAH_CEDAR_SLAB =
            registerBlock("agrabah_cedar_slab", SlabBlock::new,
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB));
    public static final DeferredBlock<SlabBlock> AGRABAH_CEDAR_LOG_SLAB =
            registerBlock("agrabah_cedar_log_slab", SlabBlock::new,
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB));
    public static final DeferredBlock<SlabBlock> STRIPPED_AGRABAH_CEDAR_LOG_SLAB =
            registerBlock("stripped_agrabah_cedar_log_slab", SlabBlock::new,
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB));
    public static final DeferredBlock<FenceBlock> AGRABAH_CEDAR_FENCE =
            registerBlock("agrabah_cedar_fence", FenceBlock::new,
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE));
    public static final DeferredBlock<FenceBlock> AGRABAH_CEDAR_LOG_FENCE =
            registerBlock("agrabah_cedar_log_fence", FenceBlock::new,
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE));
    public static final DeferredBlock<FenceGateBlock> AGRABAH_CEDAR_FENCE_GATE =
            registerBlock("agrabah_cedar_fence_gate",
                    properties -> new FenceGateBlock(WoodType.OAK, properties),
                    p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE));
    public static final DeferredBlock<FenceGateBlock> AGRABAH_CEDAR_LOG_FENCE_GATE =
            registerBlock("agrabah_cedar_log_fence_gate",
                    properties -> new FenceGateBlock(WoodType.OAK, properties),
                    p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE));
    public static final DeferredBlock<DoorBlock> AGRABAH_CEDAR_DOOR =
            registerBlock("agrabah_cedar_door",
                    properties -> new DoorBlock(BlockSetType.OAK, properties),
                    p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR));
    public static final DeferredBlock<TrapDoorBlock> AGRABAH_CEDAR_TRAPDOOR =
            registerBlock("agrabah_cedar_trapdoor",
                    properties -> new TrapDoorBlock(BlockSetType.OAK, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR));
    public static final DeferredBlock<TrapDoorBlock> AGRABAH_CEDAR_LOG_TRAPDOOR =
            registerBlock("agrabah_cedar_log_trapdoor",
                    properties -> new TrapDoorBlock(BlockSetType.OAK, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR));
    public static final DeferredBlock<ButtonBlock> AGRABAH_CEDAR_BUTTON =
            registerBlock("agrabah_cedar_button",
                    properties -> new ButtonBlock(BlockSetType.OAK, 15, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON));
    public static final DeferredBlock<PressurePlateBlock> AGRABAH_CEDAR_PRESSUREPLATE =
            registerBlock("agrabah_cedar_pressureplate",
                    properties -> new PressurePlateBlock(BlockSetType.OAK, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PRESSURE_PLATE));
    public static final DeferredBlock<Block> AGRABAH_CEDAR_LEAVES =
            registerBlock("agrabah_cedar_leaves",properties -> new JacesMMLeaves(
                            0.01f, JacesMMParticleTypes.AGRABAH_CEDAR_LEAF.get(), properties),
                    p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES));
    public static final DeferredBlock<Block> AGRABAH_CEDAR_SAPLING =
            registerBlock("agrabah_cedar_sapling",
                    properties -> new SaplingBlock(JacesMMTreeGrower.AGRABAH_CEDAR, properties),
                    p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING));
    public static final DeferredBlock<FlowerPotBlock> POTTED_AGRABAH_CEDAR_SAPLING =
            BLOCKS.registerBlock("potted_agrabah_cedar_sapling",
                    properties -> new FlowerPotBlock(
                            () -> (FlowerPotBlock) Blocks.FLOWER_POT,
                            AGRABAH_CEDAR_SAPLING, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_OAK_SAPLING));

    public static final DeferredBlock<StandingSignBlock> AGRABAH_CEDAR_SIGN =
            BLOCKS.registerBlock("agrabah_cedar_sign",
                    properties -> new StandingSignBlock(
                            JacesMMWoodTypes.AGRABAH_CEDAR, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN));
    public static final DeferredBlock<WallSignBlock> AGRABAH_CEDAR_WALL_SIGN =
            BLOCKS.registerBlock("agrabah_cedar_wall_sign",
                    properties -> new WallSignBlock(
                            JacesMMWoodTypes.AGRABAH_CEDAR, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN));
    public static final DeferredBlock<CeilingHangingSignBlock> AGRABAH_CEDAR_HANGING_SIGN =
            BLOCKS.registerBlock("agrabah_cedar_hanging_sign",
                    properties -> new CeilingHangingSignBlock(
                            JacesMMWoodTypes.AGRABAH_CEDAR, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN));
    public static final DeferredBlock<WallHangingSignBlock> AGRABAH_CEDAR_WALL_HANGING_SIGN =
            BLOCKS.registerBlock("agrabah_cedar_wall_hanging_sign",
                    properties -> new WallHangingSignBlock(
                            JacesMMWoodTypes.AGRABAH_CEDAR, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN));

    // Ajay Loner
    // Alanth
    // Albon Willow
    // Aleister Ash
    // Alex Redwood
    // Alexander Hawthorn
    // All Aboard Aspen
    // Allmen Oak
    // Allmighty Ironwood
    // Almirola Walnut
    // Amazonstar Ironwood
    // Amber Rosewood
    // American Dragonwood
    // American Dreamwood
    // Animalfury Ironwood
    // Applebrook
    // Archers Shadowwood
    // Asparagus Alder
    // Aspenthine
    // Astral Grove
    // Astromech Amberwood
    // Aubryn Hollow
    // Audraflora Oak
    // Aurelia Grove
    // Avalanche Grove
    // Awsomeleaf Starwood
    // Axiom Starwood
    // Aztec Flamewood



    private static <T extends Block> DeferredBlock<T> registerBlock(
            String name,
            Function<BlockBehaviour.Properties, T> function) {

        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn);
        return toReturn;
    }
    private static <T extends Block> DeferredBlock<T> registerBlock(
            String name,
            Function<BlockBehaviour.Properties, T> function,
            UnaryOperator<BlockBehaviour.Properties> properties) {

        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function, properties);
        registerBlockItem(name, toReturn);
        return toReturn;
    }
    public static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();

    }
        private static <T extends Block> void  registerBlockItem(String name, DeferredBlock<T> block) {
        JaceMMItems.ITEMS.registerItem(name, properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);

        eventBus.addListener(
                JacesMMSignRegistration::registerSignBlocks
        );
    }
}
