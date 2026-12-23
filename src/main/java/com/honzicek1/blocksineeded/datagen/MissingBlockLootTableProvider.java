package com.honzicek1.blocksineeded.datagen;

import com.honzicek1.blocksineeded.block.MissingBlocks;
import com.honzicek1.blocksineeded.block.ModBlocks;
import net.minecraft.core.Holder;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;

import java.util.Set;

public class MissingBlockLootTableProvider extends BlockLootSubProvider {

    public MissingBlockLootTableProvider(Context context) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), context);
    }

    @Override
    protected void generate() {


        dropSelf(MissingBlocks.STONE_WALL.get());


        dropSelf(MissingBlocks.SMOOTH_STONE_STAIRS.get());
        dropSelf(MissingBlocks.SMOOTH_STONE_WALL.get());


        dropSelf(MissingBlocks.CRACKED_STONE_BRICK_STAIRS.get());
        add(MissingBlocks.CRACKED_STONE_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.CRACKED_STONE_BRICK_WALL.get());


        dropSelf(MissingBlocks.POLISHED_GRANITE_WALL.get());


        dropSelf(MissingBlocks.POLISHED_DIORITE_WALL.get());


        dropSelf(MissingBlocks.POLISHED_ANDESITE_WALL.get());


        dropSelf(MissingBlocks.DEEPSLATE_STAIRS.get());
        add(MissingBlocks.DEEPSLATE_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.DEEPSLATE_WALL.get());


        dropSelf(MissingBlocks.CRACKED_DEEPSLATE_BRICK_STAIRS.get());
        add(MissingBlocks.CRACKED_DEEPSLATE_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.CRACKED_DEEPSLATE_BRICK_WALL.get());


        dropSelf(MissingBlocks.CRACKED_DEEPSLATE_TILE_STAIRS.get());
        add(MissingBlocks.CRACKED_DEEPSLATE_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.CRACKED_DEEPSLATE_TILE_WALL.get());


        dropSelf(MissingBlocks.PACKED_MUD_STAIRS.get());
        add(MissingBlocks.PACKED_MUD_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.PACKED_MUD_WALL.get());


        dropSelf(MissingBlocks.SMOOTH_SANDSTONE_WALL.get());

        dropSelf(MissingBlocks.CUT_SANDSTONE_STAIRS.get());
        dropSelf(MissingBlocks.CUT_SANDSTONE_WALL.get());


        dropSelf(MissingBlocks.SMOOTH_RED_SANDSTONE_WALL.get());

        dropSelf(MissingBlocks.CUT_RED_SANDSTONE_STAIRS.get());
        dropSelf(MissingBlocks.CUT_RED_SANDSTONE_WALL.get());


        dropSelf(MissingBlocks.PRISMARINE_BRICK_WALL.get());


        dropSelf(MissingBlocks.DARK_PRISMARINE_WALL.get());


        dropSelf(MissingBlocks.NETHERRACK_STAIRS.get());
        add(MissingBlocks.NETHERRACK_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.NETHERRACK_WALL.get());


        dropSelf(MissingBlocks.CRACKED_NETHER_BRICK_STAIRS.get());
        add(MissingBlocks.CRACKED_NETHER_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.CRACKED_NETHER_BRICK_WALL.get());


        dropSelf(MissingBlocks.RED_NETHER_BRICK_FENCE.get());


        dropSelf(MissingBlocks.BASALT_STAIRS.get());
        add(MissingBlocks.BASALT_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.BASALT_WALL.get());

        dropSelf(MissingBlocks.SMOOTH_BASALT_STAIRS.get());
        add(MissingBlocks.SMOOTH_BASALT_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.SMOOTH_BASALT_WALL.get());

        dropSelf(MissingBlocks.POLISHED_BASALT_STAIRS.get());
        add(MissingBlocks.POLISHED_BASALT_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.POLISHED_BASALT_WALL.get());


        dropSelf(MissingBlocks.CRACKED_POLISHED_BLACKSTONE_BRICK_STAIRS.get());
        add(MissingBlocks.CRACKED_POLISHED_BLACKSTONE_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.CRACKED_POLISHED_BLACKSTONE_BRICK_WALL.get());


        dropSelf(MissingBlocks.GILDED_BLACKSTONE_STAIRS.get());
        add(MissingBlocks.GILDED_BLACKSTONE_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.GILDED_BLACKSTONE_WALL.get());


        dropSelf(MissingBlocks.END_STONE_STAIRS.get());
        add(MissingBlocks.END_STONE_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.END_STONE_WALL.get());


        dropSelf(MissingBlocks.PURPUR_WALL.get());


        dropSelf(MissingBlocks.QUARTZ_WALL.get());


        dropSelf(MissingBlocks.QUARTZ_BRICK_STAIRS.get());
        add(MissingBlocks.QUARTZ_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.QUARTZ_BRICK_WALL.get());


        dropSelf(MissingBlocks.SMOOTH_QUARTZ_WALL.get());


        dropSelf(MissingBlocks.DIRT_STAIRS.get());
        add(MissingBlocks.DIRT_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.DIRT_WALL.get());

        dropSelf(MissingBlocks.COARSE_DIRT_STAIRS.get());
        add(MissingBlocks.COARSE_DIRT_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.COARSE_DIRT_WALL.get());

        dropSelf(MissingBlocks.ROOTED_DIRT_STAIRS.get());
        add(MissingBlocks.ROOTED_DIRT_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.ROOTED_DIRT_WALL.get());


    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return MissingBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }


}
