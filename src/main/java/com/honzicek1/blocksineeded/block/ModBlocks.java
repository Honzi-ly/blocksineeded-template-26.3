package com.honzicek1.blocksineeded.block;

import com.ametrinstudios.ametrin.world.block.helper.BlockRegisterHelper;
import com.honzicek1.blocksineeded.BlocksINeeded;
import com.honzicek1.blocksineeded.item.ModItems;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Util;
import net.minecraft.world.entity.SulfurCubeArchetypes;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.SulfurCubeContent;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.StairsShape;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(BlocksINeeded.MODID);


    public static final DeferredBlock<Block> OAK_PILLAR = register("oak_pillar",
            block_properties -> new RotatedPillarBlock(block_properties
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS), item_properties -> item_properties
                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    .useBlockDescriptionPrefix()
    );


    public static final DeferredBlock<Block> SPRUCE_PILLAR = register("spruce_pillar",
            block_properties -> new RotatedPillarBlock(block_properties
                    .mapColor(MapColor.PODZOL)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS), item_properties -> item_properties
                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    .useBlockDescriptionPrefix()
    );


    public static final DeferredBlock<Block> BIRCH_PILLAR = register("birch_pillar",
            block_properties -> new RotatedPillarBlock(block_properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS), item_properties -> item_properties
                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    .useBlockDescriptionPrefix()
    );


    public static final DeferredBlock<Block> DARK_OAK_PILLAR = register("dark_oak_pillar",
            block_properties -> new RotatedPillarBlock(block_properties
                    .mapColor(MapColor.COLOR_BROWN)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS), item_properties -> item_properties
                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    .useBlockDescriptionPrefix()
    );


    public static final DeferredBlock<Block> ACACIA_PILLAR = register("acacia_pillar",
            block_properties -> new RotatedPillarBlock(block_properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS), item_properties -> item_properties
                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    .useBlockDescriptionPrefix()
    );


    public static final DeferredBlock<Block> JUNGLE_PILLAR = register("jungle_pillar",
            block_properties -> new RotatedPillarBlock(block_properties
                    .mapColor(MapColor.DIRT)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS), item_properties -> item_properties
                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    .useBlockDescriptionPrefix()
    );


    public static final DeferredBlock<Block> MANGROVE_PILLAR = register("mangrove_pillar",
            block_properties -> new RotatedPillarBlock(block_properties
                    .mapColor(MapColor.COLOR_RED)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS), item_properties -> item_properties
                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    .useBlockDescriptionPrefix()
    );


    public static final DeferredBlock<Block> BAMBOO_PILLAR = register("bamboo_pillar",
            block_properties -> new RotatedPillarBlock(block_properties
                    .mapColor(MapColor.COLOR_YELLOW)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.BAMBOO_WOOD)
                    .ignitedByLava()
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS), item_properties -> item_properties
                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    .useBlockDescriptionPrefix()
    );


    public static final DeferredBlock<Block> CHERRY_PILLAR = register("cherry_pillar",
            block_properties -> new RotatedPillarBlock(block_properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.CHERRY_WOOD)
                    .ignitedByLava()
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS), item_properties -> item_properties
                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    .useBlockDescriptionPrefix()
    );


    public static final DeferredBlock<Block> PALE_OAK_PILLAR = register("pale_oak_pillar",
            block_properties -> new RotatedPillarBlock(block_properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.PALE_OAK_PLANKS), item_properties -> item_properties
                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    .useBlockDescriptionPrefix()
    );


    public static final DeferredBlock<Block> POPLAR_PILLAR = register("poplar_pillar",
            block_properties -> new RotatedPillarBlock(block_properties
                    .mapColor(MapColor.COLOR_LIGHT_GRAY)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.POPLAR_PLANKS), item_properties -> item_properties
                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    .useBlockDescriptionPrefix()
    );


    public static final DeferredBlock<Block> CRIMSON_PILLAR = register("crimson_pillar",
            block_properties -> new RotatedPillarBlock(block_properties
                    .mapColor(MapColor.CRIMSON_STEM)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.NETHER_WOOD)
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS), item_properties -> item_properties
                    .useBlockDescriptionPrefix()
    );


    public static final DeferredBlock<Block> WARPED_PILLAR = register("warped_pillar",
            block_properties -> new RotatedPillarBlock(block_properties
                    .mapColor(MapColor.WARPED_STEM)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.NETHER_WOOD)
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS), item_properties -> item_properties
                    .useBlockDescriptionPrefix()
    );


    public static final DeferredBlock<Block> CRACKED_RESIN_BRICKS = registerBlock("cracked_resin_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.RESIN_BRICKS)
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_RESIN_BRICK_STAIRS = registerBlock("cracked_resin_brick_stairs",
            properties -> new StairBlock(CRACKED_RESIN_BRICKS.get().defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.RESIN_BRICKS)
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_RESIN_BRICK_SLAB = registerBlock("cracked_resin_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.RESIN_BRICKS)
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_RESIN_BRICK_WALL = registerBlock("cracked_resin_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.RESIN_BRICKS)
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> RESIN_BRICK_PILLAR = registerBlock("resin_brick_pillar",
            properties -> new RotatedPillarBlock(properties
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.RESIN_BRICKS)
                    .strength(1.5F, 6.0F)
            ));


    public static final DeferredBlock<Block> CRACKED_MUD_BRICKS = registerBlock("cracked_mud_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.MUD_BRICKS)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_MUD_BRICK_STAIRS = registerBlock("cracked_mud_brick_stairs",
            properties -> new StairBlock(CRACKED_MUD_BRICKS.get().defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.MUD_BRICKS)
            ));
    public static final DeferredBlock<Block> CRACKED_MUD_BRICK_SLAB = registerBlock("cracked_mud_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.MUD_BRICKS)
            ));
    public static final DeferredBlock<Block> CRACKED_MUD_BRICK_WALL = registerBlock("cracked_mud_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.MUD_BRICKS)
            ));

    public static final DeferredBlock<Block> MUD_TILES = registerBlock("mud_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.MUD_BRICKS)
            ));
    public static final DeferredBlock<StairBlock> MUD_TILE_STAIRS = registerBlock("mud_tile_stairs",
            properties -> new StairBlock(MUD_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.MUD_BRICKS)
            ));
    public static final DeferredBlock<Block> MUD_TILE_SLAB = registerBlock("mud_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.MUD_BRICKS)
            ));
    public static final DeferredBlock<Block> MUD_TILE_WALL = registerBlock("mud_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.MUD_BRICKS)
            ));

    public static final DeferredBlock<Block> CRACKED_MUD_TILES = registerBlock("cracked_mud_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.MUD_BRICKS)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_MUD_TILE_STAIRS = registerBlock("cracked_mud_tile_stairs",
            properties -> new StairBlock(CRACKED_MUD_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.MUD_BRICKS)
            ));
    public static final DeferredBlock<Block> CRACKED_MUD_TILE_SLAB = registerBlock("cracked_mud_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.MUD_BRICKS)
            ));
    public static final DeferredBlock<Block> CRACKED_MUD_TILE_WALL = registerBlock("cracked_mud_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.MUD_BRICKS)
            ));

    public static final DeferredBlock<Block> CHISELED_MUD_BRICKS = registerBlock("chiseled_mud_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.MUD_BRICKS)
            ));

    public static final DeferredBlock<Block> MUD_PILLAR = registerBlock("mud_pillar",
            properties -> new RotatedPillarBlock(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.MUD_BRICKS)
            ));


    public static final DeferredBlock<Block> FLINT_BLOCK = registerBlock("flint_block",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<StairBlock> FLINT_STAIRS = registerBlock("flint_stairs",
            properties -> new StairBlock(FLINT_BLOCK.get().defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<Block> FLINT_SLAB = registerBlock("flint_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<Block> FLINT_WALL = registerBlock("flint_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));

    public static final DeferredBlock<Block> POLISHED_FLINT = registerBlock("polished_flint",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<StairBlock> POLISHED_FLINT_STAIRS = registerBlock("polished_flint_stairs",
            properties -> new StairBlock(POLISHED_FLINT.get().defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<Block> POLISHED_FLINT_SLAB = registerBlock("polished_flint_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<Block> POLISHED_FLINT_WALL = registerBlock("polished_flint_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<Block> POLISHED_FLINT_BUTTON = register("polished_flint_button",
            block_properties -> new ButtonBlock(ModBlockSetType.POLISHED_FLINT, 20, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );
    public static final DeferredBlock<Block> POLISHED_FLINT_PRESSURE_PLATE = register("polished_flint_pressure_plate",
            block_properties -> new PressurePlateBlock(ModBlockSetType.POLISHED_FLINT, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );


    public static final DeferredBlock<Block> CHISELED_FLINT = registerBlock("chiseled_flint",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));

    public static final DeferredBlock<Block> FLINT_BRICKS = registerBlock("flint_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<StairBlock> FLINT_BRICK_STAIRS = registerBlock("flint_brick_stairs",
            properties -> new StairBlock(FLINT_BRICKS.get().defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<Block> FLINT_BRICK_SLAB = registerBlock("flint_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<Block> FLINT_BRICK_WALL = registerBlock("flint_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));

    public static final DeferredBlock<Block> CRACKED_FLINT_BRICKS = registerBlock("cracked_flint_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_FLINT_BRICK_STAIRS = registerBlock("cracked_flint_brick_stairs",
            properties -> new StairBlock(CRACKED_FLINT_BRICKS.get().defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<Block> CRACKED_FLINT_BRICK_SLAB = registerBlock("cracked_flint_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<Block> CRACKED_FLINT_BRICK_WALL = registerBlock("cracked_flint_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));

    public static final DeferredBlock<Block> FLINT_TILES = registerBlock("flint_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<StairBlock> FLINT_TILE_STAIRS = registerBlock("flint_tile_stairs",
            properties -> new StairBlock(FLINT_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<Block> FLINT_TILE_SLAB = registerBlock("flint_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<Block> FLINT_TILE_WALL = registerBlock("flint_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));

    public static final DeferredBlock<Block> CRACKED_FLINT_TILES = registerBlock("cracked_flint_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_FLINT_TILE_STAIRS = registerBlock("cracked_flint_tile_stairs",
            properties -> new StairBlock(CRACKED_FLINT_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<Block> CRACKED_FLINT_TILE_SLAB = registerBlock("cracked_flint_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));
    public static final DeferredBlock<Block> CRACKED_FLINT_TILE_WALL = registerBlock("cracked_flint_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));

    public static final DeferredBlock<Block> FLINT_PILLAR = registerBlock("flint_pillar",
            properties -> new RotatedPillarBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 3.0F)
                    .sound(SoundType.BASALT)
            ));


    public static final DeferredBlock<Block> SANDSTONE_BRICKS = registerBlock("sandstone_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<StairBlock> SANDSTONE_BRICK_STAIRS = registerBlock("sandstone_brick_stairs",
            properties -> new StairBlock(SANDSTONE_BRICKS.get().defaultBlockState(), properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> SANDSTONE_BRICK_SLAB = registerBlock("sandstone_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> SANDSTONE_BRICK_WALL = registerBlock("sandstone_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));

    public static final DeferredBlock<Block> CRACKED_SANDSTONE_BRICKS = registerBlock("cracked_sandstone_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_SANDSTONE_BRICK_STAIRS = registerBlock("cracked_sandstone_brick_stairs",
            properties -> new StairBlock(CRACKED_SANDSTONE_BRICKS.get().defaultBlockState(), properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> CRACKED_SANDSTONE_BRICK_SLAB = registerBlock("cracked_sandstone_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> CRACKED_SANDSTONE_BRICK_WALL = registerBlock("cracked_sandstone_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));

    public static final DeferredBlock<Block> SANDSTONE_TILES = registerBlock("sandstone_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<StairBlock> SANDSTONE_TILE_STAIRS = registerBlock("sandstone_tile_stairs",
            properties -> new StairBlock(SANDSTONE_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> SANDSTONE_TILE_SLAB = registerBlock("sandstone_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> SANDSTONE_TILE_WALL = registerBlock("sandstone_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));

    public static final DeferredBlock<Block> CRACKED_SANDSTONE_TILES = registerBlock("cracked_sandstone_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_SANDSTONE_TILE_STAIRS = registerBlock("cracked_sandstone_tile_stairs",
            properties -> new StairBlock(CRACKED_SANDSTONE_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> CRACKED_SANDSTONE_TILE_SLAB = registerBlock("cracked_sandstone_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> CRACKED_SANDSTONE_TILE_WALL = registerBlock("cracked_sandstone_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));

    public static final DeferredBlock<Block> SANDSTONE_PILLAR = registerBlock("sandstone_pillar",
            properties -> new RotatedPillarBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));


    public static final DeferredBlock<Block> RED_SANDSTONE_BRICKS = registerBlock("red_sandstone_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<StairBlock> RED_SANDSTONE_BRICK_STAIRS = registerBlock("red_sandstone_brick_stairs",
            properties -> new StairBlock(SANDSTONE_BRICKS.get().defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> RED_SANDSTONE_BRICK_SLAB = registerBlock("red_sandstone_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> RED_SANDSTONE_BRICK_WALL = registerBlock("red_sandstone_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));

    public static final DeferredBlock<Block> CRACKED_RED_SANDSTONE_BRICKS = registerBlock("cracked_red_sandstone_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_RED_SANDSTONE_BRICK_STAIRS = registerBlock("cracked_red_sandstone_brick_stairs",
            properties -> new StairBlock(CRACKED_RED_SANDSTONE_BRICKS.get().defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> CRACKED_RED_SANDSTONE_BRICK_SLAB = registerBlock("cracked_red_sandstone_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> CRACKED_RED_SANDSTONE_BRICK_WALL = registerBlock("cracked_red_sandstone_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));

    public static final DeferredBlock<Block> RED_SANDSTONE_TILES = registerBlock("red_sandstone_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<StairBlock> RED_SANDSTONE_TILE_STAIRS = registerBlock("red_sandstone_tile_stairs",
            properties -> new StairBlock(RED_SANDSTONE_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> RED_SANDSTONE_TILE_SLAB = registerBlock("red_sandstone_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> RED_SANDSTONE_TILE_WALL = registerBlock("red_sandstone_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));

    public static final DeferredBlock<Block> CRACKED_RED_SANDSTONE_TILES = registerBlock("cracked_red_sandstone_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_RED_SANDSTONE_TILE_STAIRS = registerBlock("cracked_red_sandstone_tile_stairs",
            properties -> new StairBlock(CRACKED_RED_SANDSTONE_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> CRACKED_RED_SANDSTONE_TILE_SLAB = registerBlock("cracked_red_sandstone_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> CRACKED_RED_SANDSTONE_TILE_WALL = registerBlock("cracked_red_sandstone_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));

    public static final DeferredBlock<Block> RED_SANDSTONE_PILLAR = registerBlock("red_sandstone_pillar",
            properties -> new RotatedPillarBlock(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));


    public static final DeferredBlock<Block> STONE_TILES = registerBlock("stone_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> STONE_TILE_STAIRS = registerBlock("stone_tile_stairs",
            properties -> new StairBlock(STONE_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> STONE_TILE_SLAB = registerBlock("stone_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> STONE_TILE_WALL = registerBlock("stone_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> CRACKED_STONE_TILES = registerBlock("cracked_stone_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_STONE_TILE_STAIRS = registerBlock("cracked_stone_tile_stairs",
            properties -> new StairBlock(CRACKED_STONE_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_STONE_TILE_SLAB = registerBlock("cracked_stone_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_STONE_TILE_WALL = registerBlock("cracked_stone_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> STONE_PILLAR = registerBlock("stone_pillar",
            properties -> new RotatedPillarBlock(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));


    public static final DeferredBlock<Block> DEEPSLATE_PILLAR = registerBlock("deepslate_pillar",
            properties -> new RotatedPillarBlock(properties
                    .mapColor(MapColor.DEEPSLATE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.DEEPSLATE_BRICKS)
            ));

    public static final DeferredBlock<Block> SMOOTH_DEEPSLATE = registerBlock("smooth_deepslate",
            properties -> new Block(properties
                    .mapColor(MapColor.DEEPSLATE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.DEEPSLATE)
            ));
    public static final DeferredBlock<StairBlock> SMOOTH_DEEPSLATE_STAIRS = registerBlock("smooth_deepslate_stairs",
            properties -> new StairBlock(SMOOTH_DEEPSLATE.get().defaultBlockState(), properties
                    .mapColor(MapColor.DEEPSLATE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.DEEPSLATE)
            ));
    public static final DeferredBlock<Block> SMOOTH_DEEPSLATE_SLAB = registerBlock("smooth_deepslate_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.DEEPSLATE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.DEEPSLATE)
            ));
    public static final DeferredBlock<Block> SMOOTH_DEEPSLATE_WALL = registerBlock("smooth_deepslate_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.DEEPSLATE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.DEEPSLATE)
            ));


    public static final DeferredBlock<Block> GRANITE_BRICKS = registerBlock("granite_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.DIRT)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> GRANITE_BRICK_STAIRS = registerBlock("granite_brick_stairs",
            properties -> new StairBlock(GRANITE_BRICKS.get().defaultBlockState(), properties
                    .mapColor(MapColor.DIRT)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> GRANITE_BRICK_SLAB = registerBlock("granite_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.DIRT)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> GRANITE_BRICK_WALL = registerBlock("granite_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.DIRT)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> CRACKED_GRANITE_BRICKS = registerBlock("cracked_granite_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.DIRT)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_GRANITE_BRICK_STAIRS = registerBlock("cracked_granite_brick_stairs",
            properties -> new StairBlock(CRACKED_GRANITE_BRICKS.get().defaultBlockState(), properties
                    .mapColor(MapColor.DIRT)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_GRANITE_BRICK_SLAB = registerBlock("cracked_granite_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.DIRT)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_GRANITE_BRICK_WALL = registerBlock("cracked_granite_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.DIRT)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> GRANITE_TILES = registerBlock("granite_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.DIRT)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> GRANITE_TILE_STAIRS = registerBlock("granite_tile_stairs",
            properties -> new StairBlock(GRANITE_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.DIRT)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> GRANITE_TILE_SLAB = registerBlock("granite_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.DIRT)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> GRANITE_TILE_WALL = registerBlock("granite_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.DIRT)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> CRACKED_GRANITE_TILES = registerBlock("cracked_granite_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.DIRT)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_GRANITE_TILE_STAIRS = registerBlock("cracked_granite_tile_stairs",
            properties -> new StairBlock(CRACKED_GRANITE_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.DIRT)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_GRANITE_TILE_SLAB = registerBlock("cracked_granite_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.DIRT)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_GRANITE_TILE_WALL = registerBlock("cracked_granite_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.DIRT)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> CHISELED_GRANITE = registerBlock("chiseled_granite",
            properties -> new Block(properties
                    .mapColor(MapColor.DIRT)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> GRANITE_PILLAR = registerBlock("granite_pillar",
            properties -> new RotatedPillarBlock(properties
                    .mapColor(MapColor.DIRT)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));


    public static final DeferredBlock<Block> DIORITE_BRICKS = registerBlock("diorite_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> DIORITE_BRICK_STAIRS = registerBlock("diorite_brick_stairs",
            properties -> new StairBlock(DIORITE_BRICKS.get().defaultBlockState(), properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> DIORITE_BRICK_SLAB = registerBlock("diorite_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> DIORITE_BRICK_WALL = registerBlock("diorite_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> CRACKED_DIORITE_BRICKS = registerBlock("cracked_diorite_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_DIORITE_BRICK_STAIRS = registerBlock("cracked_diorite_brick_stairs",
            properties -> new StairBlock(CRACKED_DIORITE_BRICKS.get().defaultBlockState(), properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_DIORITE_BRICK_SLAB = registerBlock("cracked_diorite_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_DIORITE_BRICK_WALL = registerBlock("cracked_diorite_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> DIORITE_TILES = registerBlock("diorite_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> DIORITE_TILE_STAIRS = registerBlock("diorite_tile_stairs",
            properties -> new StairBlock(DIORITE_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> DIORITE_TILE_SLAB = registerBlock("diorite_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> DIORITE_TILE_WALL = registerBlock("diorite_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> CRACKED_DIORITE_TILES = registerBlock("cracked_diorite_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_DIORITE_TILE_STAIRS = registerBlock("cracked_diorite_tile_stairs",
            properties -> new StairBlock(CRACKED_DIORITE_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_DIORITE_TILE_SLAB = registerBlock("cracked_diorite_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_DIORITE_TILE_WALL = registerBlock("cracked_diorite_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> CHISELED_DIORITE = registerBlock("chiseled_diorite",
            properties -> new Block(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> DIORITE_PILLAR = registerBlock("diorite_pillar",
            properties -> new RotatedPillarBlock(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));


    public static final DeferredBlock<Block> ANDESITE_BRICKS = registerBlock("andesite_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> ANDESITE_BRICK_STAIRS = registerBlock("andesite_brick_stairs",
            properties -> new StairBlock(ANDESITE_BRICKS.get().defaultBlockState(), properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> ANDESITE_BRICK_SLAB = registerBlock("andesite_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> ANDESITE_BRICK_WALL = registerBlock("andesite_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> CRACKED_ANDESITE_BRICKS = registerBlock("cracked_andesite_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_ANDESITE_BRICK_STAIRS = registerBlock("cracked_andesite_brick_stairs",
            properties -> new StairBlock(CRACKED_ANDESITE_BRICKS.get().defaultBlockState(), properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_ANDESITE_BRICK_SLAB = registerBlock("cracked_andesite_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_ANDESITE_BRICK_WALL = registerBlock("cracked_andesite_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> ANDESITE_TILES = registerBlock("andesite_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> ANDESITE_TILE_STAIRS = registerBlock("andesite_tile_stairs",
            properties -> new StairBlock(ANDESITE_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> ANDESITE_TILE_SLAB = registerBlock("andesite_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> ANDESITE_TILE_WALL = registerBlock("andesite_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> CRACKED_ANDESITE_TILES = registerBlock("cracked_andesite_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_ANDESITE_TILE_STAIRS = registerBlock("cracked_andesite_tile_stairs",
            properties -> new StairBlock(CRACKED_ANDESITE_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_ANDESITE_TILE_SLAB = registerBlock("cracked_andesite_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_ANDESITE_TILE_WALL = registerBlock("cracked_andesite_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> CHISELED_ANDESITE = registerBlock("chiseled_andesite",
            properties -> new Block(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> ANDESITE_PILLAR = registerBlock("andesite_pillar",
            properties -> new RotatedPillarBlock(properties
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));


    public static final DeferredBlock<Block> CRACKED_TUFF_BRICKS = registerBlock("cracked_tuff_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.TUFF_BRICKS)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_TUFF_BRICK_STAIRS = registerBlock("cracked_tuff_brick_stairs",
            properties -> new StairBlock(CRACKED_TUFF_BRICKS.get().defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.TUFF_BRICKS)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_TUFF_BRICK_SLAB = registerBlock("cracked_tuff_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.TUFF_BRICKS)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_TUFF_BRICK_WALL = registerBlock("cracked_tuff_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.TUFF_BRICKS)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> TUFF_TILES = registerBlock("tuff_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.TUFF_BRICKS)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> TUFF_TILE_STAIRS = registerBlock("tuff_tile_stairs",
            properties -> new StairBlock(TUFF_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.TUFF_BRICKS)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> TUFF_TILE_SLAB = registerBlock("tuff_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.TUFF_BRICKS)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> TUFF_TILE_WALL = registerBlock("tuff_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.TUFF_BRICKS)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> CRACKED_TUFF_TILES = registerBlock("cracked_tuff_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.TUFF_BRICKS)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_TUFF_TILE_STAIRS = registerBlock("cracked_tuff_tile_stairs",
            properties -> new StairBlock(CRACKED_TUFF_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.TUFF_BRICKS)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_TUFF_TILE_SLAB = registerBlock("cracked_tuff_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.TUFF_BRICKS)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_TUFF_TILE_WALL = registerBlock("cracked_tuff_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.TUFF_BRICKS)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> TUFF_PILLAR = registerBlock("tuff_pillar",
            properties -> new RotatedPillarBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.TUFF_BRICKS)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));


    public static final DeferredBlock<Block> POLISHED_DRIPSTONE = registerBlock("polished_dripstone",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 1.0F)
            ));
    public static final DeferredBlock<StairBlock> POLISHED_DRIPSTONE_STAIRS = registerBlock("polished_dripstone_stairs",
            properties -> new StairBlock(POLISHED_DRIPSTONE.get().defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 1.0F)
            ));
    public static final DeferredBlock<Block> POLISHED_DRIPSTONE_SLAB = registerBlock("polished_dripstone_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 1.0F)
            ));
    public static final DeferredBlock<Block> POLISHED_DRIPSTONE_WALL = registerBlock("polished_dripstone_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 1.0F)
            ));
    public static final DeferredBlock<Block> POLISHED_DRIPSTONE_BUTTON = register("polished_dripstone_button",
            block_properties -> new ButtonBlock(ModBlockSetType.POLISHED_DRIPSTONE, 20, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );
    public static final DeferredBlock<Block> POLISHED_DRIPSTONE_PRESSURE_PLATE = register("polished_dripstone_pressure_plate",
            block_properties -> new PressurePlateBlock(ModBlockSetType.POLISHED_DRIPSTONE, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );

    public static final DeferredBlock<Block> CHISELED_DRIPSTONE = registerBlock("chiseled_dripstone",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 1.0F)
            ));

    public static final DeferredBlock<Block> DRIPSTONE_BRICKS = registerBlock("dripstone_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 1.0F)
            ));
    public static final DeferredBlock<StairBlock> DRIPSTONE_BRICK_STAIRS = registerBlock("dripstone_brick_stairs",
            properties -> new StairBlock(DRIPSTONE_BRICKS.get().defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 1.0F)
            ));
    public static final DeferredBlock<Block> DRIPSTONE_BRICK_SLAB = registerBlock("dripstone_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 1.0F)
            ));
    public static final DeferredBlock<Block> DRIPSTONE_BRICK_WALL = registerBlock("dripstone_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 1.0F)
            ));

    public static final DeferredBlock<Block> CRACKED_DRIPSTONE_BRICKS = registerBlock("cracked_dripstone_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 1.0F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_DRIPSTONE_BRICK_STAIRS = registerBlock("cracked_dripstone_brick_stairs",
            properties -> new StairBlock(CRACKED_DRIPSTONE_BRICKS.get().defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 1.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_DRIPSTONE_BRICK_SLAB = registerBlock("cracked_dripstone_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 1.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_DRIPSTONE_BRICK_WALL = registerBlock("cracked_dripstone_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 1.0F)
            ));

    public static final DeferredBlock<Block> DRIPSTONE_TILES = registerBlock("dripstone_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 1.0F)
            ));
    public static final DeferredBlock<StairBlock> DRIPSTONE_TILE_STAIRS = registerBlock("dripstone_tile_stairs",
            properties -> new StairBlock(DRIPSTONE_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 1.0F)
            ));
    public static final DeferredBlock<Block> DRIPSTONE_TILE_SLAB = registerBlock("dripstone_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 1.0F)
            ));
    public static final DeferredBlock<Block> DRIPSTONE_TILE_WALL = registerBlock("dripstone_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 1.0F)
            ));

    public static final DeferredBlock<Block> CRACKED_DRIPSTONE_TILES = registerBlock("cracked_dripstone_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 1.0F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_DRIPSTONE_TILE_STAIRS = registerBlock("cracked_dripstone_tile_stairs",
            properties -> new StairBlock(CRACKED_DRIPSTONE_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 1.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_DRIPSTONE_TILE_SLAB = registerBlock("cracked_dripstone_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 1.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_DRIPSTONE_TILE_WALL = registerBlock("cracked_dripstone_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 1.0F)
            ));

    public static final DeferredBlock<Block> DRIPSTONE_PILLAR = registerBlock("dripstone_pillar",
            properties -> new RotatedPillarBlock(properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .sound(SoundType.DRIPSTONE_BLOCK)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 1.0F)
            ));


    public static final DeferredBlock<Block> CRACKED_SULFUR_BRICKS = registerBlock("cracked_sulfur_bricks",
            properties -> new Block(properties
                    .sound(SoundType.SULFUR)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_SULFUR_BRICK_STAIRS = registerBlock("cracked_sulfur_brick_stairs",
            properties -> new StairBlock(CRACKED_SULFUR_BRICKS.get().defaultBlockState(), properties
                    .sound(SoundType.SULFUR)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_SULFUR_BRICK_SLAB = registerBlock("cracked_sulfur_brick_slab",
            properties -> new SlabBlock(properties
                    .sound(SoundType.SULFUR)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_SULFUR_BRICK_WALL = registerBlock("cracked_sulfur_brick_wall",
            properties -> new WallBlock(properties
                    .sound(SoundType.SULFUR)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> SULFUR_TILES = registerBlock("sulfur_tiles",
            properties -> new Block(properties
                    .sound(SoundType.SULFUR)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> SULFUR_TILE_STAIRS = registerBlock("sulfur_tile_stairs",
            properties -> new StairBlock(SULFUR_TILES.get().defaultBlockState(), properties
                    .sound(SoundType.SULFUR)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> SULFUR_TILE_SLAB = registerBlock("sulfur_tile_slab",
            properties -> new SlabBlock(properties
                    .sound(SoundType.SULFUR)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> SULFUR_TILE_WALL = registerBlock("sulfur_tile_wall",
            properties -> new WallBlock(properties
                    .sound(SoundType.SULFUR)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> CRACKED_SULFUR_TILES = registerBlock("cracked_sulfur_tiles",
            properties -> new Block(properties
                    .sound(SoundType.SULFUR)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_SULFUR_TILE_STAIRS = registerBlock("cracked_sulfur_tile_stairs",
            properties -> new StairBlock(CRACKED_SULFUR_TILES.get().defaultBlockState(), properties
                    .sound(SoundType.SULFUR)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_SULFUR_TILE_SLAB = registerBlock("cracked_sulfur_tile_slab",
            properties -> new SlabBlock(properties
                    .sound(SoundType.SULFUR)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_SULFUR_TILE_WALL = registerBlock("cracked_sulfur_tile_wall",
            properties -> new WallBlock(properties
                    .sound(SoundType.SULFUR)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> SULFUR_PILLAR = registerBlock("sulfur_pillar",
            properties -> new RotatedPillarBlock(properties
                    .sound(SoundType.SULFUR)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));


    public static final DeferredBlock<Block> CRACKED_CINNABAR_BRICKS = registerBlock("cracked_cinnabar_bricks",
            properties -> new Block(properties
                    .sound(SoundType.CINNABAR)
                    .mapColor(MapColor.COLOR_RED)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_CINNABAR_BRICK_STAIRS = registerBlock("cracked_cinnabar_brick_stairs",
            properties -> new StairBlock(CRACKED_CINNABAR_BRICKS.get().defaultBlockState(), properties
                    .sound(SoundType.CINNABAR)
                    .mapColor(MapColor.COLOR_RED)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_CINNABAR_BRICK_SLAB = registerBlock("cracked_cinnabar_brick_slab",
            properties -> new SlabBlock(properties
                    .sound(SoundType.CINNABAR)
                    .mapColor(MapColor.COLOR_RED)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_CINNABAR_BRICK_WALL = registerBlock("cracked_cinnabar_brick_wall",
            properties -> new WallBlock(properties
                    .sound(SoundType.CINNABAR)
                    .mapColor(MapColor.COLOR_RED)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> CINNABAR_TILES = registerBlock("cinnabar_tiles",
            properties -> new Block(properties
                    .sound(SoundType.CINNABAR)
                    .mapColor(MapColor.COLOR_RED)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> CINNABAR_TILE_STAIRS = registerBlock("cinnabar_tile_stairs",
            properties -> new StairBlock(CINNABAR_TILES.get().defaultBlockState(), properties
                    .sound(SoundType.CINNABAR)
                    .mapColor(MapColor.COLOR_RED)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CINNABAR_TILE_SLAB = registerBlock("cinnabar_tile_slab",
            properties -> new SlabBlock(properties
                    .sound(SoundType.CINNABAR)
                    .mapColor(MapColor.COLOR_RED)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CINNABAR_TILE_WALL = registerBlock("cinnabar_tile_wall",
            properties -> new WallBlock(properties
                    .sound(SoundType.CINNABAR)
                    .mapColor(MapColor.COLOR_RED)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> CRACKED_CINNABAR_TILES = registerBlock("cracked_cinnabar_tiles",
            properties -> new Block(properties
                    .sound(SoundType.CINNABAR)
                    .mapColor(MapColor.COLOR_RED)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_CINNABAR_TILE_STAIRS = registerBlock("cracked_cinnabar_tile_stairs",
            properties -> new StairBlock(CRACKED_CINNABAR_TILES.get().defaultBlockState(), properties
                    .sound(SoundType.CINNABAR)
                    .mapColor(MapColor.COLOR_RED)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_CINNABAR_TILE_SLAB = registerBlock("cracked_cinnabar_tile_slab",
            properties -> new SlabBlock(properties
                    .sound(SoundType.CINNABAR)
                    .mapColor(MapColor.COLOR_RED)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_CINNABAR_TILE_WALL = registerBlock("cracked_cinnabar_tile_wall",
            properties -> new WallBlock(properties
                    .sound(SoundType.CINNABAR)
                    .mapColor(MapColor.COLOR_RED)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> CINNABAR_PILLAR = registerBlock("cinnabar_pillar",
            properties -> new RotatedPillarBlock(properties
                    .sound(SoundType.CINNABAR)
                    .mapColor(MapColor.COLOR_RED)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));


    public static final DeferredBlock<Block> NETHER_BRICK_PILLAR = registerBlock("nether_brick_pillar",
            properties -> new RotatedPillarBlock(properties
                    .mapColor(MapColor.NETHER)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)
                    .sound(SoundType.NETHER_BRICKS)
            ));


    public static final DeferredBlock<Block> CRACKED_RED_NETHER_BRICKS = registerBlock("cracked_red_nether_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.NETHER)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)
                    .sound(SoundType.NETHER_BRICKS)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_RED_NETHER_BRICK_STAIRS = registerBlock("cracked_red_nether_brick_stairs",
            properties -> new StairBlock(CRACKED_RED_NETHER_BRICKS.get().defaultBlockState(), properties
                    .mapColor(MapColor.NETHER)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)
                    .sound(SoundType.NETHER_BRICKS)
            ));
    public static final DeferredBlock<Block> CRACKED_RED_NETHER_BRICK_SLAB = registerBlock("cracked_red_nether_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.NETHER)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)
                    .sound(SoundType.NETHER_BRICKS)
            ));
    public static final DeferredBlock<Block> CRACKED_RED_NETHER_BRICK_WALL = registerBlock("cracked_red_nether_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.NETHER)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)
                    .sound(SoundType.NETHER_BRICKS)
            ));

    public static final DeferredBlock<Block> RED_NETHER_BRICK_PILLAR = registerBlock("red_nether_brick_pillar",
            properties -> new RotatedPillarBlock(properties
                    .mapColor(MapColor.NETHER)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)
                    .sound(SoundType.NETHER_BRICKS)
            ));


    public static final DeferredBlock<Block> CHISELED_RED_NETHER_BRICKS = registerBlock("chiseled_red_nether_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.NETHER)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)
                    .sound(SoundType.NETHER_BRICKS)
            ));


    public static final DeferredBlock<Block> POLISHED_BLACKSTONE_TILES = registerBlock("polished_blackstone_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> POLISHED_BLACKSTONE_TILE_STAIRS = registerBlock("polished_blackstone_tile_stairs",
            properties -> new StairBlock(POLISHED_BLACKSTONE_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> POLISHED_BLACKSTONE_TILE_SLAB = registerBlock("polished_blackstone_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> POLISHED_BLACKSTONE_TILE_WALL = registerBlock("polished_blackstone_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> CRACKED_POLISHED_BLACKSTONE_TILES = registerBlock("cracked_polished_blackstone_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_POLISHED_BLACKSTONE_TILE_STAIRS = registerBlock("cracked_polished_blackstone_tile_stairs",
            properties -> new StairBlock(CRACKED_POLISHED_BLACKSTONE_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_POLISHED_BLACKSTONE_TILE_SLAB = registerBlock("cracked_polished_blackstone_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_POLISHED_BLACKSTONE_TILE_WALL = registerBlock("cracked_polished_blackstone_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> POLISHED_BLACKSTONE_PILLAR = registerBlock("polished_blackstone_pillar",
            properties -> new RotatedPillarBlock(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));


    public static final DeferredBlock<Block> POLISHED_END_STONE = registerBlock("polished_end_stone",
            properties -> new Block(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F)
            ));
    public static final DeferredBlock<StairBlock> POLISHED_END_STONE_STAIRS = registerBlock("polished_end_stone_stairs",
            properties -> new StairBlock(POLISHED_END_STONE.get().defaultBlockState(), properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F)
            ));
    public static final DeferredBlock<Block> POLISHED_END_STONE_SLAB = registerBlock("polished_end_stone_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F)
            ));
    public static final DeferredBlock<Block> POLISHED_END_STONE_WALL = registerBlock("polished_end_stone_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F)
            ));
    public static final DeferredBlock<Block> POLISHED_END_STONE_BUTTON = register("polished_end_stone_button",
            block_properties -> new ButtonBlock(ModBlockSetType.POLISHED_END_STONE, 20, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );
    public static final DeferredBlock<Block> POLISHED_END_STONE_PRESSURE_PLATE = register("polished_end_stone_pressure_plate",
            block_properties -> new PressurePlateBlock(ModBlockSetType.POLISHED_END_STONE, block_properties
            ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BUTTON), item_properties -> item_properties
    );

    public static final DeferredBlock<Block> CRACKED_END_STONE_BRICKS = registerBlock("cracked_end_stone_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_END_STONE_BRICK_STAIRS = registerBlock("cracked_end_stone_brick_stairs",
            properties -> new StairBlock(CRACKED_END_STONE_BRICKS.get().defaultBlockState(), properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_END_STONE_BRICK_SLAB = registerBlock("cracked_end_stone_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_END_STONE_BRICK_WALL = registerBlock("cracked_end_stone_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F)
            ));

    public static final DeferredBlock<Block> END_STONE_TILES = registerBlock("end_stone_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F)
            ));
    public static final DeferredBlock<StairBlock> END_STONE_TILE_STAIRS = registerBlock("end_stone_tile_stairs",
            properties -> new StairBlock(END_STONE_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F)
            ));
    public static final DeferredBlock<Block> END_STONE_TILE_SLAB = registerBlock("end_stone_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F)
            ));
    public static final DeferredBlock<Block> END_STONE_TILE_WALL = registerBlock("end_stone_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F)
            ));

    public static final DeferredBlock<Block> CRACKED_END_STONE_TILES = registerBlock("cracked_end_stone_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_END_STONE_TILE_STAIRS = registerBlock("cracked_end_stone_tile_stairs",
            properties -> new StairBlock(CRACKED_END_STONE_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_END_STONE_TILE_SLAB = registerBlock("cracked_end_stone_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_END_STONE_TILE_WALL = registerBlock("cracked_end_stone_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F)
            ));

    public static final DeferredBlock<Block> CHISELED_END_STONE_BRICKS = registerBlock("chiseled_end_stone_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F)
            ));

    public static final DeferredBlock<Block> END_STONE_PILLAR = registerBlock("end_stone_pillar",
            properties -> new RotatedPillarBlock(properties
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F)
            ));


    public static final DeferredBlock<Block> PURPUR_TILES = registerBlock("purpur_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.COLOR_MAGENTA)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> PURPUR_TILE_STAIRS = registerBlock("purpur_tile_stairs",
            properties -> new StairBlock(PURPUR_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_MAGENTA)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> PURPUR_TILE_SLAB = registerBlock("purpur_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_MAGENTA)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> PURPUR_TILE_WALL = registerBlock("purpur_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_MAGENTA)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));

    public static final DeferredBlock<Block> CRACKED_PURPUR_TILES = registerBlock("cracked_purpur_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.COLOR_MAGENTA)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_PURPUR_TILE_STAIRS = registerBlock("cracked_purpur_tile_stairs",
            properties -> new StairBlock(CRACKED_PURPUR_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_MAGENTA)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_PURPUR_TILE_SLAB = registerBlock("cracked_purpur_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_MAGENTA)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));
    public static final DeferredBlock<Block> CRACKED_PURPUR_TILE_WALL = registerBlock("cracked_purpur_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_MAGENTA)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));


    public static final DeferredBlock<Block> CHISELED_PURPUR = registerBlock("chiseled_purpur",
            properties -> new Block(properties
                    .mapColor(MapColor.COLOR_MAGENTA)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
            ));


    public static final DeferredBlock<Block> CRACKED_QUARTZ_BRICKS = registerBlock("cracked_quartz_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_QUARTZ_BRICK_STAIRS = registerBlock("cracked_quartz_brick_stairs",
            properties -> new StairBlock(CRACKED_QUARTZ_BRICKS.get().defaultBlockState(), properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> CRACKED_QUARTZ_BRICK_SLAB = registerBlock("cracked_quartz_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> CRACKED_QUARTZ_BRICK_WALL = registerBlock("cracked_quartz_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));

    public static final DeferredBlock<Block> QUARTZ_TILES = registerBlock("quartz_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<StairBlock> QUARTZ_TILE_STAIRS = registerBlock("quartz_tile_stairs",
            properties -> new StairBlock(QUARTZ_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> QUARTZ_TILE_SLAB = registerBlock("quartz_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> QUARTZ_TILE_WALL = registerBlock("quartz_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));

    public static final DeferredBlock<Block> CRACKED_QUARTZ_TILES = registerBlock("cracked_quartz_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<StairBlock> CRACKED_QUARTZ_TILE_STAIRS = registerBlock("cracked_quartz_tile_stairs",
            properties -> new StairBlock(QUARTZ_TILES.get().defaultBlockState(), properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> CRACKED_QUARTZ_TILE_SLAB = registerBlock("cracked_quartz_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));
    public static final DeferredBlock<Block> CRACKED_QUARTZ_TILE_WALL = registerBlock("cracked_quartz_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8F)
            ));







    public static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.registerItem(name, properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }

    protected static <T extends Block> DeferredBlock<T> register(String name, Function<BlockBehaviour.Properties, T> block, Supplier<BlockBehaviour.Properties> properties, UnaryOperator<Item.Properties> itemProperties) {
        var registryObject = BLOCKS.registerBlock(name, block, properties);
        ModItems.ITEMS.registerSimpleBlockItem(registryObject, itemProperties);
        return registryObject;
    }





}
