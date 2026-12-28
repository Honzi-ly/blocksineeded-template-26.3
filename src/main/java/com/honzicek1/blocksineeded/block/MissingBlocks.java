package com.honzicek1.blocksineeded.block;

import com.honzicek1.blocksineeded.BlocksINeeded;
import com.honzicek1.blocksineeded.block.blockclasses.*;
import com.honzicek1.blocksineeded.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import com.ametrinstudios.ametrin.world.block.helper.BlockRegisterHelper;

import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class MissingBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(BlocksINeeded.MODID);


    public static final DeferredBlock<Block> STONE_WALL = registerBlock("stone_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));


    public static final DeferredBlock<StairBlock> SMOOTH_STONE_STAIRS = registerBlock("smooth_stone_stairs",
            properties -> new StairBlock(Blocks.SMOOTH_STONE.defaultBlockState(), properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)
            ));
    public static final DeferredBlock<Block> SMOOTH_STONE_WALL = registerBlock("smooth_stone_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)
            ));


    public static final DeferredBlock<StairBlock> CRACKED_STONE_BRICK_STAIRS = registerBlock("cracked_stone_brick_stairs",
            properties -> new StairBlock(Blocks.CRACKED_STONE_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_STONE_BRICK_SLAB = registerBlock("cracked_stone_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_STONE_BRICK_WALL = registerBlock("cracked_stone_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));


    public static final DeferredBlock<Block> POLISHED_GRANITE_WALL = registerBlock("polished_granite_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.DIRT)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> POLISHED_GRANITE_BUTTON = register("polished_granite_button",
            block_properties -> new ButtonBlock(ModBlockSetType.POLISHED_GRANITE, 20, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );
    public static final DeferredBlock<Block> POLISHED_GRANITE_PRESSURE_PLATE = register("polished_granite_pressure_plate",
            block_properties -> new PressurePlateBlock(ModBlockSetType.POLISHED_GRANITE, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );


    public static final DeferredBlock<Block> POLISHED_DIORITE_WALL = registerBlock("polished_diorite_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> POLISHED_DIORITE_BUTTON = register("polished_diorite_button",
            block_properties -> new ButtonBlock(ModBlockSetType.POLISHED_DIORITE, 20, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );
    public static final DeferredBlock<Block> POLISHED_DIORITE_PRESSURE_PLATE = register("polished_diorite_pressure_plate",
            block_properties -> new PressurePlateBlock(ModBlockSetType.POLISHED_DIORITE, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );


    public static final DeferredBlock<Block> POLISHED_ANDESITE_WALL = registerBlock("polished_andesite_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> POLISHED_ANDESITE_BUTTON = register("polished_andesite_button",
            block_properties -> new ButtonBlock(ModBlockSetType.POLISHED_ANDESITE, 20, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );
    public static final DeferredBlock<Block> POLISHED_ANDESITE_PRESSURE_PLATE = register("polished_andesite_pressure_plate",
            block_properties -> new PressurePlateBlock(ModBlockSetType.POLISHED_ANDESITE, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );


    public static final DeferredBlock<StairBlock> DEEPSLATE_STAIRS = registerBlock("deepslate_stairs",
            properties -> new StairBlock(Blocks.DEEPSLATE.defaultBlockState(), properties
                    .mapColor(MapColor.DEEPSLATE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.DEEPSLATE)
            ));
    public static final DeferredBlock<Block> DEEPSLATE_SLAB = registerBlock("deepslate_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.DEEPSLATE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.DEEPSLATE)
            ));
    public static final DeferredBlock<Block> DEEPSLATE_WALL = registerBlock("deepslate_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.DEEPSLATE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.DEEPSLATE)
            ));
    public static final DeferredBlock<Block> POLISHED_DEEPSLATE_BUTTON = register("polished_deepslate_button",
            block_properties -> new ButtonBlock(ModBlockSetType.POLISHED_DEEPSLATE, 20, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );
    public static final DeferredBlock<Block> POLISHED_DEEPSLATE_PRESSURE_PLATE = register("polished_deepslate_pressure_plate",
            block_properties -> new PressurePlateBlock(ModBlockSetType.POLISHED_DEEPSLATE, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );

    public static final DeferredBlock<StairBlock> CRACKED_DEEPSLATE_BRICK_STAIRS = registerBlock("cracked_deepslate_brick_stairs",
            properties -> new StairBlock(Blocks.CRACKED_DEEPSLATE_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.DEEPSLATE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.DEEPSLATE_BRICKS)
            ));
    public static final DeferredBlock<Block> CRACKED_DEEPSLATE_BRICK_SLAB = registerBlock("cracked_deepslate_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.DEEPSLATE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.DEEPSLATE_BRICKS)
            ));
    public static final DeferredBlock<Block> CRACKED_DEEPSLATE_BRICK_WALL = registerBlock("cracked_deepslate_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.DEEPSLATE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.DEEPSLATE_BRICKS)
            ));

    public static final DeferredBlock<StairBlock> CRACKED_DEEPSLATE_TILE_STAIRS = registerBlock("cracked_deepslate_tile_stairs",
            properties -> new StairBlock(Blocks.CRACKED_DEEPSLATE_TILES.defaultBlockState(), properties
                    .mapColor(MapColor.DEEPSLATE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.DEEPSLATE_TILES)
            ));
    public static final DeferredBlock<Block> CRACKED_DEEPSLATE_TILE_SLAB = registerBlock("cracked_deepslate_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.DEEPSLATE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.DEEPSLATE_TILES)
            ));
    public static final DeferredBlock<Block> CRACKED_DEEPSLATE_TILE_WALL = registerBlock("cracked_deepslate_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.DEEPSLATE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.DEEPSLATE_TILES)
            ));


    public static final DeferredBlock<Block> POLISHED_TUFF_BUTTON = register("polished_tuff_button",
            block_properties -> new ButtonBlock(ModBlockSetType.POLISHED_TUFF, 20, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );
    public static final DeferredBlock<Block> POLISHED_TUFF_PRESSURE_PLATE = register("polished_tuff_pressure_plate",
            block_properties -> new PressurePlateBlock(ModBlockSetType.POLISHED_TUFF, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );


    public static final DeferredBlock<Block> RESIN_BRICK_BUTTON = register("resin_brick_button",
            block_properties -> new ButtonBlock(ModBlockSetType.RESIN_BRICKS, 20, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );
    public static final DeferredBlock<Block> RESIN_BRICK_PRESSURE_PLATE = register("resin_brick_pressure_plate",
            block_properties -> new PressurePlateBlock(ModBlockSetType.RESIN_BRICKS, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );


    public static final DeferredBlock<Block> POLISHED_SULFUR_BUTTON = register("polished_sulfur_button",
            block_properties -> new ButtonBlock(ModBlockSetType.POLISHED_SULFUR, 20, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );
    public static final DeferredBlock<Block> POLISHED_SULFUR_PRESSURE_PLATE = register("polished_sulfur_pressure_plate",
            block_properties -> new PressurePlateBlock(ModBlockSetType.POLISHED_SULFUR, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );


    public static final DeferredBlock<Block> POLISHED_CINNABAR_BUTTON = register("polished_cinnabar_button",
            block_properties -> new ButtonBlock(ModBlockSetType.POLISHED_CINNABAR, 20, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );
    public static final DeferredBlock<Block> POLISHED_CINNABAR_PRESSURE_PLATE = register("polished_cinnabar_pressure_plate",
            block_properties -> new PressurePlateBlock(ModBlockSetType.POLISHED_CINNABAR, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );


    public static final DeferredBlock<StairBlock> PACKED_MUD_STAIRS = registerBlock("packed_mud_stairs",
            properties -> new StairBlock(Blocks.PACKED_MUD.defaultBlockState(), properties
                    .mapColor(MapColor.DIRT)
                    .strength(1.0F, 3.0F)
                    .sound(SoundType.PACKED_MUD)
            ));
    public static final DeferredBlock<Block> PACKED_MUD_SLAB = registerBlock("packed_mud_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.DIRT)
                    .strength(1.0F, 3.0F)
                    .sound(SoundType.PACKED_MUD)
            ));
    public static final DeferredBlock<Block> PACKED_MUD_WALL = registerBlock("packed_mud_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.DIRT)
                    .strength(1.0F, 3.0F)
                    .sound(SoundType.PACKED_MUD)
            ));


    public static final DeferredBlock<Block> SANDSTONE_BUTTON = register("sandstone_button",
            block_properties -> new ButtonBlock(ModBlockSetType.SANDSTONE, 20, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );
    public static final DeferredBlock<Block> SANDSTONE_PRESSURE_PLATE = register("sandstone_pressure_plate",
            block_properties -> new PressurePlateBlock(ModBlockSetType.SANDSTONE, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );

    public static final DeferredBlock<Block> SMOOTH_SANDSTONE_WALL = registerBlock("smooth_sandstone_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));

    public static final DeferredBlock<StairBlock> CUT_SANDSTONE_STAIRS = registerBlock("cut_sandstone_stairs",
            properties -> new StairBlock(Blocks.CUT_SANDSTONE.defaultBlockState(), properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> CUT_SANDSTONE_WALL = registerBlock("cut_sandstone_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));


    public static final DeferredBlock<Block> RED_SANDSTONE_BUTTON = register("red_sandstone_button",
            block_properties -> new ButtonBlock(ModBlockSetType.RED_SANDSTONE, 20, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );
    public static final DeferredBlock<Block> RED_SANDSTONE_PRESSURE_PLATE = register("red_sandstone_pressure_plate",
            block_properties -> new PressurePlateBlock(ModBlockSetType.RED_SANDSTONE, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );

    public static final DeferredBlock<Block> SMOOTH_RED_SANDSTONE_WALL = registerBlock("smooth_red_sandstone_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));

    public static final DeferredBlock<StairBlock> CUT_RED_SANDSTONE_STAIRS = registerBlock("cut_red_sandstone_stairs",
            properties -> new StairBlock(Blocks.CUT_SANDSTONE.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> CUT_RED_SANDSTONE_WALL = registerBlock("cut_red_sandstone_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));


    public static final DeferredBlock<Block> PRISMARINE_BRICK_WALL = registerBlock("prismarine_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.DIAMOND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> PRISMARINE_BRICK_BUTTON = register("prismarine_brick_button",
            block_properties -> new ButtonBlock(ModBlockSetType.PRISMARINE_BRICKS, 20, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );
    public static final DeferredBlock<Block> PRISMARINE_BRICK_PRESSURE_PLATE = register("prismarine_brick_pressure_plate",
            block_properties -> new PressurePlateBlock(ModBlockSetType.PRISMARINE_BRICKS, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );


    public static final DeferredBlock<Block> DARK_PRISMARINE_WALL = registerBlock("dark_prismarine_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.DIAMOND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));


    public static final DeferredBlock<StairBlock> NETHERRACK_STAIRS = registerBlock("netherrack_stairs",
            properties -> new StairBlock(Blocks.NETHERRACK.defaultBlockState(), properties
                    .mapColor(MapColor.NETHER)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.4F)
                    .sound(SoundType.NETHERRACK)
            ));
    public static final DeferredBlock<Block> NETHERRACK_SLAB = registerBlock("netherrack_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.NETHER)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.4F)
                    .sound(SoundType.NETHERRACK)
            ));
    public static final DeferredBlock<Block> NETHERRACK_WALL = registerBlock("netherrack_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.NETHER)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.4F)
                    .sound(SoundType.NETHERRACK)
            ));


    public static final DeferredBlock<Block> NETHER_BRICK_BUTTON = register("nether_brick_button",
            block_properties -> new ButtonBlock(ModBlockSetType.NETHER_BRICKS, 20, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );
    public static final DeferredBlock<Block> NETHER_BRICK_PRESSURE_PLATE = register("nether_brick_pressure_plate",
            block_properties -> new PressurePlateBlock(ModBlockSetType.NETHER_BRICKS, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );

    public static final DeferredBlock<StairBlock> CRACKED_NETHER_BRICK_STAIRS = registerBlock("cracked_nether_brick_stairs",
            properties -> new StairBlock(Blocks.CRACKED_NETHER_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.NETHER)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)
                    .sound(SoundType.NETHER_BRICKS)
            ));
    public static final DeferredBlock<Block> CRACKED_NETHER_BRICK_SLAB = registerBlock("cracked_nether_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.NETHER)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)
                    .sound(SoundType.NETHER_BRICKS)
            ));
    public static final DeferredBlock<Block> CRACKED_NETHER_BRICK_WALL = registerBlock("cracked_nether_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.NETHER)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)
                    .sound(SoundType.NETHER_BRICKS)
            ));


    public static final DeferredBlock<Block> RED_NETHER_BRICK_FENCE = registerBlock("red_nether_brick_fence",
            properties -> new FenceBlock(properties
                    .mapColor(MapColor.NETHER)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)
                    .sound(SoundType.NETHER_BRICKS)
            ));
    public static final DeferredBlock<Block> RED_NETHER_BRICK_BUTTON = register("red_nether_brick_button",
            block_properties -> new ButtonBlock(ModBlockSetType.RED_NETHER_BRICKS, 20, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );
    public static final DeferredBlock<Block> RED_NETHER_BRICK_PRESSURE_PLATE = register("red_nether_brick_pressure_plate",
            block_properties -> new PressurePlateBlock(ModBlockSetType.RED_NETHER_BRICKS, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );


    public static final DeferredBlock<StairBlock> BASALT_STAIRS = registerBlock("basalt_stairs",
            properties -> new StairBlock(Blocks.BASALT.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.25F, 4.2F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<Block> BASALT_SLAB = registerBlock("basalt_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.25F, 4.2F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<Block> BASALT_WALL = registerBlock("basalt_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.25F, 4.2F)
                    .sound(SoundType.BASALT)
            ));


    public static final DeferredBlock<StairBlock> SMOOTH_BASALT_STAIRS = registerBlock("smooth_basalt_stairs",
            properties -> new StairBlock(Blocks.SMOOTH_BASALT.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.25F, 4.2F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<Block> SMOOTH_BASALT_SLAB = registerBlock("smooth_basalt_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.25F, 4.2F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<Block> SMOOTH_BASALT_WALL = registerBlock("smooth_basalt_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.25F, 4.2F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<Block> SMOOTH_BASALT_BUTTON = register("smooth_basalt_button",
            block_properties -> new ButtonBlock(ModBlockSetType.SMOOTH_BASALT, 20, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );
    public static final DeferredBlock<Block> SMOOTH_BASALT_PRESSURE_PLATE = register("smooth_basalt_pressure_plate",
            block_properties -> new PressurePlateBlock(ModBlockSetType.SMOOTH_BASALT, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );


    public static final DeferredBlock<StairBlock> POLISHED_BASALT_STAIRS = registerBlock("polished_basalt_stairs",
            properties -> new StairBlock(Blocks.POLISHED_BASALT.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.25F, 4.2F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<Block> POLISHED_BASALT_SLAB = registerBlock("polished_basalt_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.25F, 4.2F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<Block> POLISHED_BASALT_WALL = registerBlock("polished_basalt_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.25F, 4.2F)
                    .sound(SoundType.BASALT)
            ));


    public static final DeferredBlock<StairBlock> CRACKED_POLISHED_BLACKSTONE_BRICK_STAIRS = registerBlock("cracked_polished_blackstone_brick_stairs",
            properties -> new StairBlock(Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_POLISHED_BLACKSTONE_BRICK_SLAB = registerBlock("cracked_polished_blackstone_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_POLISHED_BLACKSTONE_BRICK_WALL = registerBlock("cracked_polished_blackstone_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));


    public static final DeferredBlock<StairBlock> GILDED_BLACKSTONE_STAIRS = registerBlock("gilded_blackstone_stairs",
            properties -> new StairBlock(Blocks.GILDED_BLACKSTONE.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
                    .sound(SoundType.GILDED_BLACKSTONE)
            ));
    public static final DeferredBlock<Block> GILDED_BLACKSTONE_SLAB = registerBlock("gilded_blackstone_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
                    .sound(SoundType.GILDED_BLACKSTONE)
            ));
    public static final DeferredBlock<Block> GILDED_BLACKSTONE_WALL = registerBlock("gilded_blackstone_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
                    .sound(SoundType.GILDED_BLACKSTONE)
            ));


    public static final DeferredBlock<StairBlock> END_STONE_STAIRS = registerBlock("end_stone_stairs",
            properties -> new StairBlock(Blocks.END_STONE.defaultBlockState(), properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F)
            ));
    public static final DeferredBlock<Block> END_STONE_SLAB = registerBlock("end_stone_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F)
            ));
    public static final DeferredBlock<Block> END_STONE_WALL = registerBlock("end_stone_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F)
            ));


    public static final DeferredBlock<Block> PURPUR_WALL = registerBlock("purpur_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_MAGENTA)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> PURPUR_BUTTON = register("purpur_button",
            block_properties -> new ButtonBlock(ModBlockSetType.PURPUR, 20, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );
    public static final DeferredBlock<Block> PURPUR_PRESSURE_PLATE = register("purpur_pressure_plate",
            block_properties -> new PressurePlateBlock(ModBlockSetType.PURPUR, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );


    public static final DeferredBlock<StairBlock> AMETHYST_STAIRS = registerBlock("amethyst_stairs",
            properties -> new StairBlock(Blocks.AMETHYST_BLOCK.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
            ));
    public static final DeferredBlock<Block> AMETHYST_SLAB = registerBlock("amethyst_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
            ));
    public static final DeferredBlock<Block> AMETHYST_WALL = registerBlock("amethyst_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
            ));


    public static final DeferredBlock<Block> QUARTZ_WALL = registerBlock("quartz_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> QUARTZ_BUTTON = register("quartz_button",
            block_properties -> new ButtonBlock(ModBlockSetType.QUARTZ, 15, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );
    public static final DeferredBlock<Block> QUARTZ_PRESSURE_PLATE = register("quartz_pressure_plate",
            block_properties -> new PressurePlateBlock(ModBlockSetType.QUARTZ, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );


    public static final DeferredBlock<StairBlock> QUARTZ_BRICK_STAIRS = registerBlock("quartz_brick_stairs",
            properties -> new StairBlock(Blocks.QUARTZ_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> QUARTZ_BRICK_SLAB = registerBlock("quartz_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> QUARTZ_BRICK_WALL = registerBlock("quartz_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));


    public static final DeferredBlock<Block> SMOOTH_QUARTZ_WALL = registerBlock("smooth_quartz_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)
            ));


    public static final DeferredBlock<Block> IRON_BUTTON = register("iron_button",
            block_properties -> new ButtonBlock(BlockSetType.IRON, 40, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );

    public static final DeferredBlock<Block> IRON_GRATE = registerBlock("iron_grate",
            properties -> new WaterloggedTransparentBlock(properties
                    .mapColor(MapColor.RAW_IRON)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 6.0F)
                    .noOcclusion()
                    .isValidSpawn(Blocks::never)
                    //.isRedstoneConductor(Blocks::never)
                    //.isSuffocating(Blocks::never)
            ));

    public static final DeferredBlock<Block> GOLD_BUTTON = register("gold_button",
            block_properties -> new ButtonBlock(BlockSetType.GOLD, 2, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );

    public static final DeferredBlock<Block> GOLD_BARS = registerBlock("gold_bars",
            properties -> new IronBarsBlock(properties
                    .mapColor(MapColor.GOLD)
                    .requiresCorrectToolForDrops()
                    .strength(5.0F, 6.0F)
                    .sound(SoundType.METAL)
                    .noOcclusion()
            ));

    public static final DeferredBlock<Block> GOLD_CHAIN = registerBlock("gold_chain",
            properties -> new ChainBlock(properties
                    .forceSolidOn()
                    .requiresCorrectToolForDrops()
                    .strength(5.0F, 6.0F)
                    .sound(SoundType.CHAIN)
                    .noOcclusion()
            ));

    public static final DeferredBlock<Block> GOLD_GRATE = registerBlock("gold_grate",
            properties -> new WaterloggedTransparentBlock(properties
                    .mapColor(MapColor.GOLD)
                    .instrument(NoteBlockInstrument.BELL)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 6.0F)
                    .noOcclusion()
                    .isValidSpawn(Blocks::never)
                    //.isRedstoneConductor(Blocks::never)
                    //.isSuffocating(Blocks::never)
            ));


    /*public static final ColorCollection<Block> WOOL_WALL = ColorCollection.registerBlocks(
            ModBlocks.getRK(WOOL_WALL),
            Blocks::register,
            (var0, p) -> new WallBlock(p),
            color -> BlockBehaviour.Properties.of()
                    .mapColor(color.getMapColor())
                    .instrument(NoteBlockInstrument.GUITAR)
                    .strength(0.8F)
                    .sound(SoundType.WOOL)
                    .ignitedByLava()
    );*/

    public static final List<DyeColor> GAMEPLAY_COLOR_ORDER = List.of(
            DyeColor.WHITE,
            DyeColor.LIGHT_GRAY,
            DyeColor.GRAY,
            DyeColor.BLACK,
            DyeColor.BROWN,
            DyeColor.RED,
            DyeColor.ORANGE,
            DyeColor.YELLOW,
            DyeColor.LIME,
            DyeColor.GREEN,
            DyeColor.CYAN,
            DyeColor.LIGHT_BLUE,
            DyeColor.BLUE,
            DyeColor.PURPLE,
            DyeColor.MAGENTA,
            DyeColor.PINK
    );

    public static final ColorCollection<DeferredBlock<WallBlock>> WOOL_WALL = ColorCollection.zipMap(
            Blocks.WOOL, ModBlockItemIds.WOOL_WALL, (base, id) -> registerCollectionMain(id.block().identifier().getPath(), WallBlock::new, base,
                    BlockRegisterHelper::wallProperties,
                    p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOL))
    );

    /*public static final ColorCollection<DeferredBlockFamily> CONCRETE = Blocks.CONCRETE.map(base ->
            BVBlocks.FAMILIES.createForExisting(base, family -> family
                    .with(WALL)
                    .with(stoneButton(BlockSetType.STONE))
                    // manually placed in the creative mode tab
                    .generateStonecutterRecipe()
            )
    );

    public static final DeferredBlockFamily TERRACOTTA = BVBlocks.FAMILIES.createForExisting(Blocks.TERRACOTTA, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .with(stoneButton(BlockSetType.STONE))
            // manually placed in the creative mode tab
            .generateStonecutterRecipe()
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    public static final ColorCollection<DeferredBlockFamily> DYED_TERRACOTTA = Blocks.DYED_TERRACOTTA.map(base ->
            BVBlocks.FAMILIES.createForExisting(base, family -> family
                    .with(STAIRS)
                    .with(SLAB)
                    .with(WALL)
                    .with(stoneButton(BlockSetType.STONE))
                    // manually placed in the creative mode tab
                    .generateStonecutterRecipe()
                    .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
            )
    );

    public static final ColorCollection<DeferredBlockFamily> GLAZED_TERRACOTTA = Blocks.GLAZED_TERRACOTTA.map(base ->
            BVBlocks.FAMILIES.createForExisting(base, family -> family
                    .with(STAIRS)
                    .with(HORIZONTAL_ROTATED_SLAB)
                    .with(WALL)
                    .with(stoneButton(BlockSetType.STONE))
                    // manually placed in the creative mode tab
                    .generateStonecutterRecipe()
                    .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
            )
    );*/


    public static final DeferredBlock<StairBlock> TERRACOTTA_STAIRS = registerBlock("terracotta_stairs",
            properties -> new StairBlock(Blocks.TERRACOTTA.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.25F, 4.2F)
            ));
    public static final DeferredBlock<Block> TERRACOTTA_SLAB = registerBlock("terracotta_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.25F, 4.2F)
            ));
    public static final DeferredBlock<Block> TERRACOTTA_WALL = registerBlock("terracotta_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.25F, 4.2F)
            ));
    public static final DeferredBlock<Block> TERRACOTTA_BUTTON = register("terracotta_button",
            block_properties -> new ButtonBlock(ModBlockSetType.TERRACOTTA, 10, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );
    public static final DeferredBlock<Block> TERRACOTTA_PRESSURE_PLATE = register("terracotta_pressure_plate",
            block_properties -> new PressurePlateBlock(ModBlockSetType.TERRACOTTA, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );


    public static final DeferredBlock<StairBlock> DIRT_STAIRS = registerBlock("dirt_stairs",
            properties -> new StairBlock(Blocks.DIRT.defaultBlockState(), properties
                    .mapColor(MapColor.DIRT)
                    .strength(0.5F)
                    .sound(SoundType.GRAVEL)
            ));
    public static final DeferredBlock<Block> DIRT_SLAB = registerBlock("dirt_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.DIRT)
                    .strength(0.5F)
                    .sound(SoundType.GRAVEL)
            ));
    public static final DeferredBlock<Block> DIRT_WALL = registerBlock("dirt_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.DIRT)
                    .strength(0.5F)
                    .sound(SoundType.GRAVEL)
            ));

    public static final DeferredBlock<StairBlock> COARSE_DIRT_STAIRS = registerBlock("coarse_dirt_stairs",
            properties -> new StairBlock(Blocks.COARSE_DIRT.defaultBlockState(), properties
                    .mapColor(MapColor.DIRT)
                    .strength(0.5F)
                    .sound(SoundType.GRAVEL)
            ));
    public static final DeferredBlock<Block> COARSE_DIRT_SLAB = registerBlock("coarse_dirt_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.DIRT)
                    .strength(0.5F)
                    .sound(SoundType.GRAVEL)
            ));
    public static final DeferredBlock<Block> COARSE_DIRT_WALL = registerBlock("coarse_dirt_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.DIRT)
                    .strength(0.5F)
                    .sound(SoundType.GRAVEL)
            ));

    public static final DeferredBlock<StairBlock> ROOTED_DIRT_STAIRS = registerBlock("rooted_dirt_stairs",
            properties -> new StairBlock(Blocks.ROOTED_DIRT.defaultBlockState(), properties
                    .mapColor(MapColor.DIRT)
                    .strength(0.5F)
                    .sound(SoundType.ROOTED_DIRT)
            ));
    public static final DeferredBlock<Block> ROOTED_DIRT_SLAB = registerBlock("rooted_dirt_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.DIRT)
                    .strength(0.5F)
                    .sound(SoundType.ROOTED_DIRT)
            ));
    public static final DeferredBlock<Block> ROOTED_DIRT_WALL = registerBlock("rooted_dirt_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.DIRT)
                    .strength(0.5F)
                    .sound(SoundType.ROOTED_DIRT)
            ));


    public static final DeferredBlock<StairBlock> MUD_STAIRS = registerBlock("mud_stairs",
            properties -> new MudStairBlock(Blocks.MUD.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_CYAN)
                    .strength(0.5F)
                    //.isSuffocating(Blocks::always)
                    .sound(SoundType.MUD)
            ));
    public static final DeferredBlock<Block> MUD_SLAB = registerBlock("mud_slab",
            properties -> new MudSlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_CYAN)
                    .strength(0.5F)
                    //.isSuffocating(Blocks::always)
                    .sound(SoundType.MUD)
            ));
    public static final DeferredBlock<Block> MUD_WALL = registerBlock("mud_wall",
            properties -> new MudWallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_CYAN)
                    .strength(0.5F)
                    //.isSuffocating(Blocks::always)
                    .sound(SoundType.MUD)
            ));


    public static final DeferredBlock<StairBlock> CLAY_STAIRS = registerBlock("clay_stairs",
            properties -> new StairBlock(Blocks.CLAY.defaultBlockState(), properties
                    .mapColor(MapColor.CLAY)
                    .instrument(NoteBlockInstrument.FLUTE)
                    .strength(0.6F)
                    .sound(SoundType.GRAVEL)
            ));
    public static final DeferredBlock<Block> CLAY_SLAB = registerBlock("clay_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.CLAY)
                    .instrument(NoteBlockInstrument.FLUTE)
                    .strength(0.6F)
                    .sound(SoundType.GRAVEL)
            ));
    public static final DeferredBlock<Block> CLAY_WALL = registerBlock("clay_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.CLAY)
                    .instrument(NoteBlockInstrument.FLUTE)
                    .strength(0.6F)
                    .sound(SoundType.GRAVEL)
            ));


    public static final DeferredBlock<StairBlock> PACKED_ICE_STAIRS = registerBlock("packed_ice_stairs",
            properties -> new StairBlock(Blocks.PACKED_ICE.defaultBlockState(), properties
                    .mapColor(MapColor.ICE)
                    .instrument(NoteBlockInstrument.CHIME)
                    .friction(0.98F).strength(0.5F)
                    .sound(SoundType.GLASS)
                    .requiresCorrectToolForDrops()
            ));
    public static final DeferredBlock<Block> PACKED_ICE_SLAB = registerBlock("packed_ice_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.ICE)
                    .instrument(NoteBlockInstrument.CHIME)
                    .friction(0.98F).strength(0.5F)
                    .sound(SoundType.GLASS)
                    .requiresCorrectToolForDrops()
            ));
    public static final DeferredBlock<Block> PACKED_ICE_WALL = registerBlock("packed_ice_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.ICE)
                    .instrument(NoteBlockInstrument.CHIME)
                    .friction(0.98F).strength(0.5F)
                    .sound(SoundType.GLASS)
                    .requiresCorrectToolForDrops()
            ));

    public static final DeferredBlock<StairBlock> BLUE_ICE_STAIRS = registerBlock("blue_ice_stairs",
            properties -> new StairBlock(Blocks.BLUE_ICE.defaultBlockState(), properties
                    .mapColor(MapColor.ICE)
                    .strength(2.8F)
                    .friction(0.989F)
                    .sound(SoundType.GLASS)
                    .requiresCorrectToolForDrops()
            ));
    public static final DeferredBlock<Block> BLUE_ICE_SLAB = registerBlock("blue_ice_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.ICE)
                    .strength(2.8F)
                    .friction(0.989F)
                    .sound(SoundType.GLASS)
                    .requiresCorrectToolForDrops()
            ));
    public static final DeferredBlock<Block> BLUE_ICE_WALL = registerBlock("blue_ice_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.ICE)
                    .strength(2.8F)
                    .friction(0.989F)
                    .sound(SoundType.GLASS)
                    .requiresCorrectToolForDrops()
            ));


    public static final DeferredBlock<StairBlock> SNOW_STAIRS = registerBlock("snow_stairs",
            properties -> new StairBlock(Blocks.SNOW_BLOCK.defaultBlockState(), properties
                    .mapColor(MapColor.SNOW)
                    .requiresCorrectToolForDrops()
                    .strength(0.2F)
                    .sound(SoundType.SNOW)
            ));
    public static final DeferredBlock<Block> SNOW_SLAB = registerBlock("snow_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.SNOW)
                    .requiresCorrectToolForDrops()
                    .strength(0.2F)
                    .sound(SoundType.SNOW)
            ));
    public static final DeferredBlock<Block> SNOW_WALL = registerBlock("snow_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.SNOW)
                    .requiresCorrectToolForDrops()
                    .strength(0.2F)
                    .sound(SoundType.SNOW)
            ));


    public static final DeferredBlock<StairBlock> DRIPSTONE_STAIRS = registerBlock("dripstone_stairs",
            properties -> new StairBlock(Blocks.DRIPSTONE_BLOCK.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 1.0F)
            ));
    public static final DeferredBlock<Block> DRIPSTONE_SLAB = registerBlock("dripstone_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 1.0F)
            ));
    public static final DeferredBlock<Block> DRIPSTONE_WALL = registerBlock("dripstone_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 1.0F)
            ));


    public static final DeferredBlock<StairBlock> MAGMA_STAIRS = registerBlock("magma_stairs",
            properties -> new MagmaStairBlock(Blocks.MAGMA_BLOCK.defaultBlockState(), properties
                    .mapColor(MapColor.NETHER)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .lightLevel(state -> 3)
                    .strength(0.5F)
                    //.postProcess(Blocks::postProcessAbove)
                    .emissiveRendering(var0 -> true)
            ));
    public static final DeferredBlock<Block> MAGMA_SLAB = registerBlock("magma_slab",
            properties -> new MagmaSlabBlock(properties
                    .mapColor(MapColor.NETHER)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .lightLevel(state -> 3)
                    .strength(0.5F)
                    //.postProcess(Blocks::postProcessAbove)
                    .emissiveRendering(var0 -> true)
            ));
    public static final DeferredBlock<Block> MAGMA_WALL = registerBlock("magma_wall",
            properties -> new MagmaWallBlock(properties
                    .mapColor(MapColor.NETHER)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .lightLevel(state -> 3)
                    .strength(0.5F)
                    //.postProcess(Blocks::postProcessAbove)
                    .emissiveRendering(var0 -> true)
            ));


    public static final DeferredBlock<StairBlock> OBSIDIAN_STAIRS = registerBlock("obsidian_stairs",
            properties -> new StairBlock(Blocks.OBSIDIAN.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(50.0F, 1200.0F)
                    .pushReaction(PushReaction.IMMOVEABLE)
            ));
    public static final DeferredBlock<Block> OBSIDIAN_SLAB = registerBlock("obsidian_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(50.0F, 1200.0F)
                    .pushReaction(PushReaction.IMMOVEABLE)
            ));
    public static final DeferredBlock<Block> OBSIDIAN_WALL = registerBlock("obsidian_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(50.0F, 1200.0F)
                    .pushReaction(PushReaction.IMMOVEABLE)
            ));

    public static final DeferredBlock<StairBlock> CRYING_OBSIDIAN_STAIRS = registerBlock("crying_obsidian_stairs",
            properties -> new StairBlock(Blocks.CRYING_OBSIDIAN.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(50.0F, 1200.0F)
                    .lightLevel(state -> 10)
                    .pushReaction(PushReaction.IMMOVEABLE)
            ));
    public static final DeferredBlock<Block> CRYING_OBSIDIAN_SLAB = registerBlock("crying_obsidian_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(50.0F, 1200.0F)
                    .lightLevel(state -> 10)
                    .pushReaction(PushReaction.IMMOVEABLE)
            ));
    public static final DeferredBlock<Block> CRYING_OBSIDIAN_WALL = registerBlock("crying_obsidian_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(50.0F, 1200.0F)
                    .lightLevel(state -> 10)
                    .pushReaction(PushReaction.IMMOVEABLE)
            ));


    public static final DeferredBlock<StairBlock> SOUL_SAND_STAIRS = registerBlock("soul_sand_stairs",
            properties -> new SoulSandStairBlock(Blocks.SOUL_SAND.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_BROWN)
                    .instrument(NoteBlockInstrument.COW_BELL)
                    .strength(0.5F)
                    .speedFactor(0.4F)
                    .sound(SoundType.SOUL_SAND)
                    //.isSuffocating(Blocks::always)
                    //.postProcess(Blocks::postProcessAbove)
            ));
    public static final DeferredBlock<Block> SOUL_SAND_SLAB = registerBlock("soul_sand_slab",
            properties -> new SoulSandSlabBlock(properties
                    .mapColor(MapColor.COLOR_BROWN)
                    .instrument(NoteBlockInstrument.COW_BELL)
                    .strength(0.5F)
                    .speedFactor(0.4F)
                    .sound(SoundType.SOUL_SAND)
                    //.isSuffocating(Blocks::always)
                    //.postProcess(Blocks::postProcessAbove)
            ));
    public static final DeferredBlock<Block> SOUL_SAND_WALL = registerBlock("soul_sand_wall",
            properties -> new SoulSandWallBlock(properties
                    .mapColor(MapColor.COLOR_BROWN)
                    .instrument(NoteBlockInstrument.COW_BELL)
                    .strength(0.5F)
                    .speedFactor(0.4F)
                    .sound(SoundType.SOUL_SAND)
                    //.isSuffocating(Blocks::always)
                    //.postProcess(Blocks::postProcessAbove)
            ));

    public static final DeferredBlock<StairBlock> SOUL_SOIL_STAIRS = registerBlock("soul_soil_stairs",
            properties -> new StairBlock(Blocks.SOUL_SOIL.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(0.5F)
                    .sound(SoundType.SOUL_SOIL)
            ));
    public static final DeferredBlock<Block> SOUL_SOIL_SLAB = registerBlock("soul_soil_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(0.5F)
                    .sound(SoundType.SOUL_SOIL)
            ));
    public static final DeferredBlock<Block> SOUL_SOIL_WALL = registerBlock("soul_soil_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(0.5F)
                    .sound(SoundType.SOUL_SOIL)
            ));


    public static final DeferredBlock<StairBlock> BONE_STAIRS = registerBlock("bone_stairs",
            properties -> new StairBlock(Blocks.BONE_BLOCK.defaultBlockState(), properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.XYLOPHONE)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F)
                    .sound(SoundType.BONE_BLOCK)
            ));
    public static final DeferredBlock<Block> BONE_SLAB = registerBlock("bone_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.XYLOPHONE)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F)
                    .sound(SoundType.BONE_BLOCK)
            ));
    public static final DeferredBlock<Block> BONE_WALL = registerBlock("bone_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.XYLOPHONE)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F)
                    .sound(SoundType.BONE_BLOCK)
            ));


    public static final DeferredBlock<StairBlock> GLOWSTONE_STAIRS = registerBlock("glowstone_stairs",
            properties -> new StairBlock(Blocks.GLOWSTONE.defaultBlockState(), properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.PLING)
                    .strength(0.3F)
                    .sound(SoundType.GLASS)
                    .lightLevel(state -> 15)
                    .requiresCorrectToolForDrops()
            ));
    public static final DeferredBlock<Block> GLOWSTONE_SLAB = registerBlock("glowstone_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.PLING)
                    .strength(0.3F)
                    .sound(SoundType.GLASS)
                    .lightLevel(state -> 15)
                    .requiresCorrectToolForDrops()
            ));
    public static final DeferredBlock<Block> GLOWSTONE_WALL = registerBlock("glowstone_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.PLING)
                    .strength(0.3F)
                    .sound(SoundType.GLASS)
                    .lightLevel(state -> 15)
                    .requiresCorrectToolForDrops()
            ));


    public static final DeferredBlock<StairBlock> DRIED_KELP_STAIRS = registerBlock("dried_kelp_stairs",
            properties -> new StairBlock(Blocks.DRIED_KELP_BLOCK.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_GREEN)
                    .strength(0.5F, 2.5F)
                    .sound(SoundType.GRASS)
            ));
    public static final DeferredBlock<Block> DRIED_KELP_SLAB = registerBlock("dried_kelp_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_GREEN)
                    .strength(0.5F, 2.5F)
                    .sound(SoundType.GRASS)
            ));
    public static final DeferredBlock<Block> DRIED_KELP_WALL = registerBlock("dried_kelp_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_GREEN)
                    .strength(0.5F, 2.5F)
                    .sound(SoundType.GRASS)
            ));


    public static final DeferredBlock<StairBlock> HAY_STAIRS = registerBlock("hay_stairs",
            properties -> new HayStairBlock(Blocks.HAY_BLOCK.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_YELLOW)
                    .instrument(NoteBlockInstrument.BANJO)
                    .strength(0.5F)
                    .sound(SoundType.GRASS)
            ));
    public static final DeferredBlock<Block> HAY_SLAB = registerBlock("hay_slab",
            properties -> new HaySlabBlock(properties
                    .mapColor(MapColor.COLOR_YELLOW)
                    .instrument(NoteBlockInstrument.BANJO)
                    .strength(0.5F)
                    .sound(SoundType.GRASS)
            ));
    public static final DeferredBlock<Block> HAY_WALL = registerBlock("hay_wall",
            properties -> new HayWallBlock(properties
                    .mapColor(MapColor.COLOR_YELLOW)
                    .instrument(NoteBlockInstrument.BANJO)
                    .strength(0.5F)
                    .sound(SoundType.GRASS)
            ));


    public static final DeferredBlock<StairBlock> HONEYCOMB_STAIRS = registerBlock("honeycomb_stairs",
            properties -> new StairBlock(Blocks.HONEYCOMB_BLOCK.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(0.6F)
                    .sound(SoundType.CORAL_BLOCK)
            ));
    public static final DeferredBlock<Block> HONEYCOMB_SLAB = registerBlock("honeycomb_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(0.6F)
                    .sound(SoundType.CORAL_BLOCK)
            ));
    public static final DeferredBlock<Block> HONEYCOMB_WALL = registerBlock("honeycomb_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(0.6F)
                    .sound(SoundType.CORAL_BLOCK)
            ));


    public static final DeferredBlock<StairBlock> RESIN_STAIRS = registerBlock("resin_stairs",
            properties -> new StairBlock(Blocks.RESIN_BLOCK.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.RESIN)
            ));
    public static final DeferredBlock<Block> RESIN_SLAB = registerBlock("resin_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.RESIN)
            ));
    public static final DeferredBlock<Block> RESIN_WALL = registerBlock("resin_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.RESIN)
            ));


    public static final DeferredBlock<StairBlock> SCULK_STAIRS = registerBlock("sculk_stairs",
            properties -> new StairBlock(Blocks.SCULK.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(0.2F)
                    .sound(SoundType.SCULK)
            ));
    public static final DeferredBlock<Block> SCULK_SLAB = registerBlock("sculk_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(0.2F)
                    .sound(SoundType.SCULK)
            ));
    public static final DeferredBlock<Block> SCULK_WALL = registerBlock("sculk_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(0.2F)
                    .sound(SoundType.SCULK)
            ));





    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.registerItem(name, properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));
    }

    protected static <T extends Block> DeferredBlock<T> register(String name, Function<BlockBehaviour.Properties, T> block, Supplier<BlockBehaviour.Properties> properties, UnaryOperator<Item.Properties> itemProperties) {
        var registryObject = BLOCKS.registerBlock(name, block, properties);
        ModItems.ITEMS.registerSimpleBlockItem(registryObject, itemProperties);
        return registryObject;
    }





    private static <T extends Block> DeferredBlock<T> registerCollectionMain(String name, Function<BlockBehaviour.Properties, T> block, Block base, Function<Block, BlockBehaviour.Properties> properties, UnaryOperator<Item.Properties> itemProperties) {
        return registerCollectionBase(name, block, () -> properties.apply(base), itemProperties);
    }

    private static <T extends Block> DeferredBlock<T> registerCollectionBase(String name, Function<BlockBehaviour.Properties, T> block, Supplier<BlockBehaviour.Properties> properties, UnaryOperator<Item.Properties> itemProperties) {
        var registryObject = REGISTER.registerBlock(name, block, properties);
        ModItems.REGISTER.registerSimpleBlockItem(registryObject, itemProperties);
        return registryObject;
    }

    public static final DeferredRegister.Blocks REGISTER = DeferredRegister.createBlocks(BlocksINeeded.MODID);

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
