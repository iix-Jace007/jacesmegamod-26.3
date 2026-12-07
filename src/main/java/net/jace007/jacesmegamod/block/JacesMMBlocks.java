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
    public static final DeferredBlock<Block> ABBY_CHERRY_LOG  =
            registerBlock("abby_cherry_log",
                    JacesFRPBlock::new,
                    properties -> (BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)));
    public static final DeferredBlock<Block> STRIPPED_ABBY_CHERRY_LOG =
            registerBlock("stripped_abby_cherry_log",
                    JacesFRPBlock::new,
                    properties -> (BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG)));
    public static final DeferredBlock<Block> ABBY_CHERRY_WOOD =
            registerBlock("abby_cherry_wood",
                    JacesFRPBlock::new,
                    properties -> (BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD)));
    public static final DeferredBlock<Block> STRIPPED_ABBY_CHERRY_WOOD =
            registerBlock("stripped_abby_cherry_wood",
                    JacesFRPBlock::new,
                    properties -> (BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD)));
    public static final DeferredBlock<Block> ABBY_CHERRY_PLANKS =
            registerBlock("abby_cherry_planks",
                    JacesMMPlanks::new,
                    properties -> (BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final DeferredBlock<StairBlock> ABBY_CHERRY_STAIRS =
            registerBlock("abby_cherry_stairs",
                    properties -> new StairBlock(ABBY_CHERRY_PLANKS.get().defaultBlockState(), properties),
                    p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS));
    public static final DeferredBlock<StairBlock> ABBY_CHERRY_LOG_STAIRS =
            registerBlock("abby_cherry_log_stairs",
                    properties -> new StairBlock(ABBY_CHERRY_LOG.get().defaultBlockState(), properties),
                    p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS));
    public static final DeferredBlock<StairBlock> STRIPPED_ABBY_CHERRY_LOG_STAIRS =
            registerBlock("stripped_abby_cherry_log_stairs",
                    properties -> new StairBlock(STRIPPED_AARON_MULBERRY_LOG.get().defaultBlockState(), properties),
                    p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS));
    public static final DeferredBlock<SlabBlock> ABBY_CHERRY_SLAB =
            registerBlock("abby_cherry_slab", SlabBlock::new,
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB));
    public static final DeferredBlock<SlabBlock> ABBY_CHERRY_LOG_SLAB =
            registerBlock("abby_cherry_log_slab", SlabBlock::new,
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB));
    public static final DeferredBlock<SlabBlock> STRIPPED_ABBY_CHERRY_LOG_SLAB =
            registerBlock("stripped_abby_cherry_log_slab", SlabBlock::new,
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB));
    public static final DeferredBlock<FenceBlock> ABBY_CHERRY_FENCE =
            registerBlock("abby_cherry_fence", FenceBlock::new,
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE));
    public static final DeferredBlock<FenceBlock> ABBY_CHERRY_LOG_FENCE =
            registerBlock("abby_cherry_log_fence", FenceBlock::new,
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE));
    public static final DeferredBlock<FenceGateBlock> ABBY_CHERRY_FENCE_GATE =
            registerBlock("abby_cherry_fence_gate",
                    properties -> new FenceGateBlock(WoodType.OAK, properties),
                    p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE));
    public static final DeferredBlock<FenceGateBlock> ABBY_CHERRY_LOG_FENCE_GATE =
            registerBlock("abby_cherry_log_fence_gate",
                    properties -> new FenceGateBlock(WoodType.OAK, properties),
                    p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE));
    public static final DeferredBlock<DoorBlock> ABBY_CHERRY_DOOR =
            registerBlock("abby_cherry_door",
                    properties -> new DoorBlock(BlockSetType.OAK, properties),
                    p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR));
    public static final DeferredBlock<TrapDoorBlock> ABBY_CHERRY_TRAPDOOR =
            registerBlock("abby_cherry_trapdoor",
                    properties -> new TrapDoorBlock(BlockSetType.OAK, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR));
    public static final DeferredBlock<TrapDoorBlock> ABBY_CHERRY_LOG_TRAPDOOR =
            registerBlock("abby_cherry_log_trapdoor",
                    properties -> new TrapDoorBlock(BlockSetType.OAK, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR));
    public static final DeferredBlock<ButtonBlock> ABBY_CHERRY_BUTTON =
            registerBlock("abby_cherry_button",
                    properties -> new ButtonBlock(BlockSetType.OAK, 15, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON));
    public static final DeferredBlock<PressurePlateBlock> ABBY_CHERRY_PRESSUREPLATE =
            registerBlock("abby_cherry_pressureplate",
                    properties -> new PressurePlateBlock(BlockSetType.OAK, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PRESSURE_PLATE));
    public static final DeferredBlock<Block> ABBY_CHERRY_LEAVES =
            registerBlock("abby_cherry_leaves",properties -> new JacesMMLeaves(
                            0.01f, ParticleTypes.CHERRY_LEAVES, properties),
                    p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES));
    public static final DeferredBlock<Block> ABBY_CHERRY_SAPLING =
            registerBlock("abby_cherry_sapling",
                    properties -> new SaplingBlock(JacesMMTreeGrower.ABBY_CHERRY, properties),
                    p -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING));
    public static final DeferredBlock<FlowerPotBlock> POTTED_ABBY_CHERRY_SAPLING =
            registerBlock("potted_abby_cherry_sapling",
                    properties -> new FlowerPotBlock(
                            () -> (FlowerPotBlock) Blocks.FLOWER_POT,
                            ABBY_CHERRY_SAPLING, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_OAK_SAPLING));
    public static final DeferredBlock<StandingSignBlock> ABBY_CHERRY_SIGN =
            BLOCKS.registerBlock("abby_cherry_sign",
                    properties -> new StandingSignBlock(
                            JacesMMWoodTypes.ABBY_CHERRY, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN));
    public static final DeferredBlock<WallSignBlock> ABBY_CHERRY_WALL_SIGN =
            BLOCKS.registerBlock("abby_cherry_wall_sign",
                    properties -> new WallSignBlock(
                            JacesMMWoodTypes.ABBY_CHERRY, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN));
    public static final DeferredBlock<CeilingHangingSignBlock> ABBY_CHERRY_HANGING_SIGN =
            BLOCKS.registerBlock("abby_cherry_hanging_sign",
                    properties -> new CeilingHangingSignBlock(
                            JacesMMWoodTypes.ABBY_CHERRY, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN));
    public static final DeferredBlock<WallHangingSignBlock> ABBY_CHERRY_WALL_HANGING_SIGN =
            BLOCKS.registerBlock("abby_cherry_wall_hanging_sign",
                    properties -> new WallHangingSignBlock(
                            JacesMMWoodTypes.ABBY_CHERRY, properties),
                    properties -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN));

    // Abyssal Mangrove
    // Abysssmaw Deepwood
    // Ace Blackwood
    // Adrian Sycamore
    // Aegiscrest Olivewood
    // Aftonveil Ashwood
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

    // Ajay Alder
    //Alanth
    //Albon Willow
    //Alchemythorn Blackwood
    //Aleister Ash
    //Alex Redwood
    //Alexander Hawthorn
    //All Aboard Aspen
    //Allmen Oak
    //Allmighty Ironwood
    //Almirola Walnut
    //Alpha Dominion Oak
    //Alpine Apexwood
    //Amazonstar Ironwood
    //Amber Rosewood
    //Amberchord Honeywood
    //American Dragonwood
    //American Dreamwood
    //Animalfury Ironwood
    //Apokolips Oblivionwood
    //Applebrook
    //Archers Shadowwood
    //Asparagus Alder
    //Aspenthine
    //Astral Grove
    //Astromech Amberwood
    //Astroorbit Starwood
    //Aubryn Hollow
    //Audraflora Oak
    //Aurelia Grove
    //Avalanche Grove
    //Awesomeleaf Hickory
    //Axiom Starwood
    //Aztec Flamewood

    //Baby Redbud
    //Badbat Blackwood
    //Ballwyn
    //Bam Bam Maple
    //Bananaquake Baobab
    //Barkwood Bramble
    //Batshade Yew
    //Batthorn Yew
    //Baylor Stormwood
    //Bayoublush Magnolia
    //Bayoumere
    //Beast Hawthorn
    //Beastbloom Oak
    //Beastbreaker Ironwood
    //Beastforge Redwood
    //Beastveil Ashwood
    //Beautiful Things Birch
    //Bedard Blackicewood
    //Bedrock Bastionwood
    //Bedrock Rosewood
    //Belladonna Grove
    //Bellstorm Hickory
    //Benboi Birchwood
    //Berserker Birch
    //Beskar Ironwood
    //Beskarforge Ironwood
    //Binary Blazewood
    //Bitbloom Birch
    //Biteback Chromeheart
    //Black Abora
    //Black Stallion Hickory
    //Blackroot Vale
    //Blackthorn Davenport
    //Bladewing Sequoia
    //Blastbloom Oak
    //Blastfury Ironwood
    //Blazebark Redwood
    //Blazebloom Redwood
    //Bloodhorn Redwood
    //Bloodmoon Burrowwood
    //Blooming Jacaranda
    //Bluebell Charmwood
    //Blueberry Crumblewood
    //Blueforge Hickory
    //Bo-Lieve Birch
    //Boldheart Ironwood
    //Bourgeois Birch
    //Bowman Pine
    //Bratbloom Birch
    //Breakheart Ironwood
    //Briarcrest Ironwood
    //Briscoe Burnwood
    //Britney Birch
    //Brokechain Hickory
    //Brookstone Sequoia
    //Budweiser Redwood
    //Buescher Bluewood
    //Bunchberry Redwood
    //Burgerbloom Birch
    //Burnspark Maple
    //Burrenbark
    //Butterflybloom Willow
    //Buttonveil Bluewood

    //Canarysong Willow
    //Candied Cherrywood
    //Candyfloss Cottonwood
    //Caravan Olivewood
    //Carebloom Birch
    //Carmine Sanchezwood
    //Carnivalburst Cottonwood
    //Castilian Crownwood
    //Centaurian Starwood
    //Ceres Harvestwood
    //Changelingthorn Darkwood
    //Chaosweave Elderwood
    //Charming Crownwood
    //CheesyPoof Hickory
    //Christmas Fir
    //Cinderstone Ironwood
    //Cinderveil Ashwood
    //Cipherthorn Darkwood
    //Circusblood Crimsonwood
    //Claymore Ironwood
    //Cleves Crownwood
    //Clockwork Copperwood
    //Cloudcrest Cottonwood
    //Cloudrest Grove
    //Cobblepot Alder
    //Cobblepot Hickory
    //Coldwater Grove
    //Colossus Crimsonwood
    //Coluan Mindwood
    //Cookiecrumb Bluewood
    //Copeland Cedar
    //Coralhaven
    //Cosmic Staticwood
    //Creature Powerwood
    //Crimsoncloak Rosewood
    //Crumblethorn
    //Cursed Petal
    //Custer Chromewood

    //Dagobahroot Elderwood
    //Daisybloom Willow
    //Daisyfluff Willow
    //Dalmatianthorn Ebony
    //Darkshadow Ravenwood
    //Davenport Dynamo
    //Daybreak Sentinelwood
    //Deadshot Duskwood
    //Diamondfall Elm
    //Diamondveil Silverwood
    //Dirtydom Duskwood
    //DMD Dogwood
    //Dollhouse Hickory
    //Dowd Oak
    //Dragoncrest Sakura
    //Dragonfist Bamboo
    //Dragonrider Ashwood
    //Dreadflame Thornwood
    //Dreamspire Alder
    //Drowned Willow
    //Dunecrusher Acacia
    //Dunewatch
    //Dynamite Angelwood

    //Eclipse Grove
    //Eclipseheart Moonwood
    //Elder Mysticwood
    //Eliminationthorn Cypress
    //Elwood City Maple
    //Embercoil Cinderwood
    //Emeraldspell Thornwood
    //Emeraldstar Elm
    //Empress Ash
    //EST Glowwood Maple
    //Evercrest Elderwood
    //Extinctionthorn Blackwood

    //Fabflare Maple
    //Fabulous Hudson Hornbeam
    //Fazbloom Cottonwood
    //Fearless Bellawood
    //FedEx Nightfall Hickory
    //Fiestaheart Mahogany
    //Finster Fiddlewood
    //Fireflythorn Willow
    //Flair Maple
    //Flameheart Redwood
    //Flamewing Redwood
    //Flashfire Walnut
    //Flashflux Maple
    //Flayman Hawthorn
    //Forensicshade Cedar
    //Forgeflame Ironwood
    //Fox Willow
    //Foxmere
    //Fracture Birch
    //Frogspell Mosswood
    //Frostspark Aspen
    //Frostveil Silverwood
    //Fullcourt Ashwood

    //Gamma Rosewood
    //Gammaheart Ash
    //Geoheart Ironwood
    //Geysermaw Mangrove
    //Ghostwood Cedar
    //Giantheart Redwood
    //Giantwood Sequoia
    //Glassslipper Willow
    //Gloomwillow Duskwood
    //Glowgrain Aspen
    //Golden Cassidywood
    //Goldenjaguar Bloodwood
    //Goldflash Oak
    //Goodguy Bloodwood
    //Gothakon Gloomwood
    //Goththorn Rosewood
    //Gravehowl Darkwood
    //Griffinwood Elm
    //Grinshade Purpleheart
    //Gronckleforge Amberwood
    //Gruntwild Oak
    //Guardian Hickory
    //Gypsyfire Rosewood

    //Harkness Rowan
    //Hawkeye Hickory
    //Hearthbloom Willow
    //Hellfirethorn Ironwood
    //Hellfirethorn Redwood
    //Hellflame Emberwood
    //Hemric Hickory
    //Hexwood Rowan
    //Hitman Rosewood
    //Hocevar Hickory
    //Hoffergrove
    //Hollowfang Nightwood
    //Honeyhive Acacia
    //Hotmess Jadewood
    //Howlmoon Timber
    //Huddy Hickory
    //Huntress Pine

    //Ilott Ironwood
    //Impalaheart Blackwood
    //Incredible Ironwood
    //Interpol Shadowwood
    //Intimidator Ironwood
    //Ironbelly Bamboo
    //Ironclad Warwood
    //Ironhoof Mahogany
    //Ironjaw Bramblewood

    //Jadedthorn Ebony
    //Jellystone Honeyoak
    //Jesterthorn Birch
    //Jolene Rosewood
    //Jorgenson Blazeheart Hickory
    //Joybell Birch
    //Judas Ironwood

    //Kahndaq Thunderwood
    //Kairostrike Blackwood
    //Killer Frostwood
    //Kon-El Kryptowood
    //Koopaflame Ironwood
    //Kryptonite Redwood
    //Kurose Nightwood

    //LaJoie Lapwood
    //Liberty Grove
    //Liecheat Mahogany
    //Lone Wolf Walnut
    //Longfoot Bramblewood
    //Lunaticthorn Ironwood
    //Lycan Hollow
    //Lyrelm

    //Madking Ironwood
    //Madrigal Magnolia
    //Madrigal Mahogany
    //Magmacrown Ironwood
    //Malukas Turbofir
    //Mapleleaf Sniperwood
    //Marinth Oak
    //Maskthorn Ebony
    //McDavid Swiftwood
    //Midnightglass Willow
    //Midnightpirouette Wisteria
    //Mindspire Walnut
    //Moltenmasquerade Ironwood
    //Monaco Flamewood
    //Monday Night Mayhemwood
    //Monsooncrest Willow
    //Monsterfury Ironwood
    //Moonburrow Silverwood
    //Moonclaw Ash
    //Moonfang Nightwood
    //Moonlight Magnolia
    //Moonlit Hendrickwood
    //Moonlit Magnolia
    //Moonmane Mahogany
    //Moonmane Rosewood
    //Moonveil Aspen
    //Morningstar Magnolia
    //Murphy Ironwood
    //Mystery Orchidwood

    //Nabu's Astralwood
    //Nahasemere
    //Natural Goldheart Oak
    //Necroshade Darkwood
    //Necroshade Yew
    //Neonpulse Cherrywood
    //Nightwing Starwood
    //Nilegold Acacia
    //NoCaped Couturewood
    //Noirglam Rosewood
    //Nothing But Netwood

    //Olympian Rosebloom
    //OneforAll Evergreen
    //Oracle Elm
    //Ordinaryheart Rosewood
    //Ossuary Thornwood
    //Outlaw Hickory
    //Overdrive Ash
    //Owlspire Cedar

    //Paleheart Thornwood
    //Palou Walnut
    //Panama City Pine
    //Paradoxlight Yew
    //Partyhat Blossomwood
    //Peacemaker Ironwood
    //Peacockveil Wisteria
    //Pennyhurst
    //Petropolus Cedar
    //Phantomglow Wisteria
    //Phantomtide Yew
    //Phenombark
    //Phoenix Redwood
    //Pink Ponywood
    //Pinkcloud Cottonwood
    //Pistonrage Ironwood
    //Pixiebolt Willow
    //Pleasant Peachtree
    //Poisonheart Ebony
    //Polaris Ironwood
    //Powerhouse Ebony
    //Prismbloom Amethystwood
    //Prismveil Chameleonwood
    //Prismwood Ash
    //Profiler's Mahogany
    //Prospector's Frostpine
    //Protocolwood Goldleaf
    //Puppetbound Weeping Willow

    //Quahog Quillwood

    //Rageflare Bloodwood
    //Rainshadow Cedar
    //Readstorm Maple
    //Recoverybloom Willow
    //Red Deathwood
    //Redford Redspire
    //Redline Maple
    //Redriot Ironwood
    //Redthorn Grove
    //Renaissance Goldwood
    //Reverseflash Thornwood
    //Ricciardo Cypress
    //Ro'Meave Frostwood
    //Robinwood Rowan
    //Royalcrest Goldwood
    //Rubblewood Bedrock
    //Ruckus Canyon Redwood

    //Sailorstorm Sequoia
    //Sainz Sycamore
    //Sanchez Sandalwood
    //Santiago Speedwood
    //Schuyler Rosewood
    //Seabreeze Driftwood
    //Secondcity Ironwood
    //Serpentcrest Yew
    //Seville Spruce
    //Shadowbolt Spruce
    //Shadowdeal Ebony
    //Shadowflare Blackwood
    //Shadowstrike Mahogany
    //Shatterquake Ironwood
    //Shepherdess Willow
    //Showoff Shimmerwood
    //Silentstalker Darkwood
    //Silkenwhip Willow
    //Silkshadow Willow
    //Silveredge Ironwood
    //Simpsonhurst
    //Skatebloom Maple
    //Skateboard Spruce
    //Skategrave Yew
    //Skybison Cloudwood
    //Skyspike Maple
    //Sleepingbeauty Moonwood
    //Slugspark Copperwood
    //Smithstorm Hickory
    //Snowblossom Maple
    //Snowcourt Birch
    //Sokovian Shadowwood
    //Sonicpulse Wisteria
    //Spearfall Ironwood
    //Specterdrift Willow
    //Spiderlily Birch
    //Spinaroonie Hickory
    //Spineshard Azurewood
    //Sporeveil Mushroomwood
    //Starborn Oak
    //Starforge Grove
    //Starfury Mahogany
    //Starkshock Redwood
    //Starlance Ironwood
    //Starlight Grove
    //Starr Redwood
    //Starstruck Spruce
    //Stormstrike Ironwood
    //Stormwing Silverwood
    //Strangetown Nightshade
    //Strangetown Starbloom
    //Strongbloom Ironwood
    //Sugarthorn
    //Sunbeam Spruce
    //Sunset Valley Hickory
    //Sunsetblush Rosewood
    //Swampgoddess Cypress
    //Swiftfang Duskwillow
    //Symbioteheart Blackwood

    //Tangleveil Willow
    //Tano Hickory
    //Tatooine Ironwood
    //Techsprout Timber
    //Tempestcrest Silverwood
    //Tempestecho Sequoia
    //Thicket Elm
    //Thingstone Oak
    //Thunder Vale
    //Thunderbark Spruce
    //Thunderbloom Cherry
    //Thundercurrent Driftwood
    //Thunderheart Oak
    //Thunderthane Redwood
    //Tidalanchor Oak
    //Tidalmonarch Frostwood
    //Tidebreaker Mangrove
    //Tidescorch Ironwood
    //Titanstar Rowan
    //Treetop Maple
    //Triadfang Bloodwood
    //Tulgeywood
    //Twinflame Emberwood

    //Umbracrest Ebonywood
    //Underworld Obsidianwood
    //Uppercrust Gilded Oak

    //Vampire Rosewood
    //Vampire Vatorewood
    //Van Helsing Yew
    //Vega Royalewood
    //Velvetheart Rosewood
    //Venomclaw Blackthorn
    //Venomscale Blackthorn
    //Venomwood
    //Very Nice Yew
    //Vibewave Redwood
    //Victorybloom Maple
    //Vigilante Hickory
    //Vioak
    //Voltstrike Aspen

    //Wabbitwarden Hickory
    //Wabbitwood Willow
    //Wallerstone
    //Wayne Oak
    //Webslinger Willow
    //Webweaver Willow
    //Wedgiewood Birch
    //Whispering Casita Mahogany
    //Whisperwillow
    //Whoville Starbloom
    //Wickedrose Maple
    //Wiggins Willow
    //Wiggumwood Walnut
    //Wildcat Oak
    //Wildheart Redwood
    //Wilkins Willow
    //Winterguard Yew
    //Wonderbloom Goldenwood
    //Wonderfin Coralwood
    //Wonderland Willow
    //Wookieebark Redwood

    //Yes Oak

    //Zatara Spellwood
    //Zelko Venomwood

    private static <T extends Block> DeferredBlock<T> registerBlock(
            String name, Function<BlockBehaviour.Properties, T> function) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn);
        return toReturn;
    }
    private static <T extends Block> DeferredBlock<T> registerBlock(
            String name, Function<BlockBehaviour.Properties, T> function,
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
        eventBus.addListener(JacesMMSignRegistration::registerSignBlocks);
    }
}
