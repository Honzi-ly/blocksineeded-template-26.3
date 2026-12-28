package com.honzicek1.blocksineeded.datagen;

import com.honzicek1.blocksineeded.block.MissingBlocks;
import com.honzicek1.blocksineeded.block.ModBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    /*
    public ModBlockLootTableProvider(Set<Item> explosionResistant, FeatureFlagSet enabledFeatures, Context output) {
        super(explosionResistant, enabledFeatures, output);
    }

    @Override
    protected void generate() {

    }
    */
    public ModBlockLootTableProvider(LootTableSubProvider.Context context) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), context);
    }

    @Override
    protected void generate() {


        dropSelf(ModBlocks.OAK_PILLAR.get());


        dropSelf(ModBlocks.SPRUCE_PILLAR.get());


        dropSelf(ModBlocks.BIRCH_PILLAR.get());


        dropSelf(ModBlocks.DARK_OAK_PILLAR.get());


        dropSelf(ModBlocks.ACACIA_PILLAR.get());


        dropSelf(ModBlocks.JUNGLE_PILLAR.get());


        dropSelf(ModBlocks.MANGROVE_PILLAR.get());


        dropSelf(ModBlocks.BAMBOO_PILLAR.get());


        dropSelf(ModBlocks.CHERRY_PILLAR.get());


        dropSelf(ModBlocks.PALE_OAK_PILLAR.get());


        dropSelf(ModBlocks.POPLAR_PILLAR.get());


        dropSelf(ModBlocks.CRIMSON_PILLAR.get());


        dropSelf(ModBlocks.WARPED_PILLAR.get());


        dropSelf(ModBlocks.CRACKED_RESIN_BRICKS.get());
        dropSelf(ModBlocks.CRACKED_RESIN_BRICK_STAIRS.get());
        add(ModBlocks.CRACKED_RESIN_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_RESIN_BRICK_WALL.get());

        dropSelf(ModBlocks.RESIN_BRICK_PILLAR.get());


        dropSelf(ModBlocks.CHISELED_MUD_BRICKS.get());

        dropSelf(ModBlocks.CRACKED_MUD_BRICKS.get());
        dropSelf(ModBlocks.CRACKED_MUD_BRICK_STAIRS.get());
        add(ModBlocks.CRACKED_MUD_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_MUD_BRICK_WALL.get());

        dropSelf(ModBlocks.MUD_TILES.get());
        dropSelf(ModBlocks.MUD_TILE_STAIRS.get());
        add(ModBlocks.MUD_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.MUD_TILE_WALL.get());

        dropSelf(ModBlocks.CRACKED_MUD_TILES.get());
        dropSelf(ModBlocks.CRACKED_MUD_TILE_STAIRS.get());
        add(ModBlocks.CRACKED_MUD_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_MUD_TILE_WALL.get());

        dropSelf(ModBlocks.MUD_PILLAR.get());


        dropSelf(ModBlocks.FLINT_BLOCK.get());
        dropSelf(ModBlocks.FLINT_STAIRS.get());
        add(ModBlocks.FLINT_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.FLINT_WALL.get());

        dropSelf(ModBlocks.POLISHED_FLINT.get());
        dropSelf(ModBlocks.POLISHED_FLINT_STAIRS.get());
        add(ModBlocks.POLISHED_FLINT_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.POLISHED_FLINT_WALL.get());
        dropSelf(ModBlocks.POLISHED_FLINT_BUTTON.get());
        dropSelf(ModBlocks.POLISHED_FLINT_PRESSURE_PLATE.get());

        dropSelf(ModBlocks.CHISELED_FLINT.get());

        dropSelf(ModBlocks.FLINT_BRICKS.get());
        dropSelf(ModBlocks.FLINT_BRICK_STAIRS.get());
        add(ModBlocks.FLINT_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.FLINT_BRICK_WALL.get());

        dropSelf(ModBlocks.CRACKED_FLINT_BRICKS.get());
        dropSelf(ModBlocks.CRACKED_FLINT_BRICK_STAIRS.get());
        add(ModBlocks.CRACKED_FLINT_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_FLINT_BRICK_WALL.get());

        dropSelf(ModBlocks.FLINT_TILES.get());
        dropSelf(ModBlocks.FLINT_TILE_STAIRS.get());
        add(ModBlocks.FLINT_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.FLINT_TILE_WALL.get());

        dropSelf(ModBlocks.CRACKED_FLINT_TILES.get());
        dropSelf(ModBlocks.CRACKED_FLINT_TILE_STAIRS.get());
        add(ModBlocks.CRACKED_FLINT_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_FLINT_TILE_WALL.get());

        dropSelf(ModBlocks.FLINT_PILLAR.get());


        dropSelf(ModBlocks.SANDSTONE_BRICKS.get());
        dropSelf(ModBlocks.SANDSTONE_BRICK_STAIRS.get());
        add(ModBlocks.SANDSTONE_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.SANDSTONE_BRICK_WALL.get());

        dropSelf(ModBlocks.CRACKED_SANDSTONE_BRICKS.get());
        dropSelf(ModBlocks.CRACKED_SANDSTONE_BRICK_STAIRS.get());
        add(ModBlocks.CRACKED_SANDSTONE_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_SANDSTONE_BRICK_WALL.get());

        dropSelf(ModBlocks.SANDSTONE_TILES.get());
        dropSelf(ModBlocks.SANDSTONE_TILE_STAIRS.get());
        add(ModBlocks.SANDSTONE_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.SANDSTONE_TILE_WALL.get());

        dropSelf(ModBlocks.CRACKED_SANDSTONE_TILES.get());
        dropSelf(ModBlocks.CRACKED_SANDSTONE_TILE_STAIRS.get());
        add(ModBlocks.CRACKED_SANDSTONE_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_SANDSTONE_TILE_WALL.get());

        dropSelf(ModBlocks.SANDSTONE_PILLAR.get());


        dropSelf(ModBlocks.RED_SANDSTONE_BRICKS.get());
        dropSelf(ModBlocks.RED_SANDSTONE_BRICK_STAIRS.get());
        add(ModBlocks.RED_SANDSTONE_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.RED_SANDSTONE_BRICK_WALL.get());

        dropSelf(ModBlocks.CRACKED_RED_SANDSTONE_BRICKS.get());
        dropSelf(ModBlocks.CRACKED_RED_SANDSTONE_BRICK_STAIRS.get());
        add(ModBlocks.CRACKED_RED_SANDSTONE_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_RED_SANDSTONE_BRICK_WALL.get());

        dropSelf(ModBlocks.RED_SANDSTONE_TILES.get());
        dropSelf(ModBlocks.RED_SANDSTONE_TILE_STAIRS.get());
        add(ModBlocks.RED_SANDSTONE_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.RED_SANDSTONE_TILE_WALL.get());

        dropSelf(ModBlocks.CRACKED_RED_SANDSTONE_TILES.get());
        dropSelf(ModBlocks.CRACKED_RED_SANDSTONE_TILE_STAIRS.get());
        add(ModBlocks.CRACKED_RED_SANDSTONE_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_RED_SANDSTONE_TILE_WALL.get());

        dropSelf(ModBlocks.RED_SANDSTONE_PILLAR.get());


        dropSelf(ModBlocks.STONE_TILES.get());
        dropSelf(ModBlocks.STONE_TILE_STAIRS.get());
        add(ModBlocks.STONE_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.STONE_TILE_WALL.get());

        dropSelf(ModBlocks.CRACKED_STONE_TILES.get());
        dropSelf(ModBlocks.CRACKED_STONE_TILE_STAIRS.get());
        add(ModBlocks.CRACKED_STONE_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_STONE_TILE_WALL.get());

        dropSelf(ModBlocks.STONE_PILLAR.get());


        dropSelf(ModBlocks.DEEPSLATE_PILLAR.get());

        dropSelf(ModBlocks.SMOOTH_DEEPSLATE.get());
        dropSelf(ModBlocks.SMOOTH_DEEPSLATE_STAIRS.get());
        add(ModBlocks.SMOOTH_DEEPSLATE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.SMOOTH_DEEPSLATE_WALL.get());


        dropSelf(ModBlocks.CHISELED_GRANITE.get());

        dropSelf(ModBlocks.GRANITE_BRICKS.get());
        dropSelf(ModBlocks.GRANITE_BRICK_STAIRS.get());
        add(ModBlocks.GRANITE_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.GRANITE_BRICK_WALL.get());

        dropSelf(ModBlocks.CRACKED_GRANITE_BRICKS.get());
        dropSelf(ModBlocks.CRACKED_GRANITE_BRICK_STAIRS.get());
        add(ModBlocks.CRACKED_GRANITE_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_GRANITE_BRICK_WALL.get());

        dropSelf(ModBlocks.GRANITE_TILES.get());
        dropSelf(ModBlocks.GRANITE_TILE_STAIRS.get());
        add(ModBlocks.GRANITE_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.GRANITE_TILE_WALL.get());

        dropSelf(ModBlocks.CRACKED_GRANITE_TILES.get());
        dropSelf(ModBlocks.CRACKED_GRANITE_TILE_STAIRS.get());
        add(ModBlocks.CRACKED_GRANITE_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_GRANITE_TILE_WALL.get());

        dropSelf(ModBlocks.GRANITE_PILLAR.get());


        dropSelf(ModBlocks.CHISELED_DIORITE.get());

        dropSelf(ModBlocks.DIORITE_BRICKS.get());
        dropSelf(ModBlocks.DIORITE_BRICK_STAIRS.get());
        add(ModBlocks.DIORITE_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.DIORITE_BRICK_WALL.get());

        dropSelf(ModBlocks.CRACKED_DIORITE_BRICKS.get());
        dropSelf(ModBlocks.CRACKED_DIORITE_BRICK_STAIRS.get());
        add(ModBlocks.CRACKED_DIORITE_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_DIORITE_BRICK_WALL.get());

        dropSelf(ModBlocks.DIORITE_TILES.get());
        dropSelf(ModBlocks.DIORITE_TILE_STAIRS.get());
        add(ModBlocks.DIORITE_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.DIORITE_TILE_WALL.get());

        dropSelf(ModBlocks.CRACKED_DIORITE_TILES.get());
        dropSelf(ModBlocks.CRACKED_DIORITE_TILE_STAIRS.get());
        add(ModBlocks.CRACKED_DIORITE_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_DIORITE_TILE_WALL.get());

        dropSelf(ModBlocks.DIORITE_PILLAR.get());


        dropSelf(ModBlocks.CHISELED_ANDESITE.get());

        dropSelf(ModBlocks.ANDESITE_BRICKS.get());
        dropSelf(ModBlocks.ANDESITE_BRICK_STAIRS.get());
        add(ModBlocks.ANDESITE_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.ANDESITE_BRICK_WALL.get());

        dropSelf(ModBlocks.CRACKED_ANDESITE_BRICKS.get());
        dropSelf(ModBlocks.CRACKED_ANDESITE_BRICK_STAIRS.get());
        add(ModBlocks.CRACKED_ANDESITE_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_ANDESITE_BRICK_WALL.get());

        dropSelf(ModBlocks.ANDESITE_TILES.get());
        dropSelf(ModBlocks.ANDESITE_TILE_STAIRS.get());
        add(ModBlocks.ANDESITE_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.ANDESITE_TILE_WALL.get());

        dropSelf(ModBlocks.CRACKED_ANDESITE_TILES.get());
        dropSelf(ModBlocks.CRACKED_ANDESITE_TILE_STAIRS.get());
        add(ModBlocks.CRACKED_ANDESITE_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_ANDESITE_TILE_WALL.get());

        dropSelf(ModBlocks.ANDESITE_PILLAR.get());


        dropSelf(ModBlocks.CRACKED_TUFF_BRICKS.get());
        dropSelf(ModBlocks.CRACKED_TUFF_BRICK_STAIRS.get());
        add(ModBlocks.CRACKED_TUFF_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_TUFF_BRICK_WALL.get());

        dropSelf(ModBlocks.TUFF_TILES.get());
        dropSelf(ModBlocks.TUFF_TILE_STAIRS.get());
        add(ModBlocks.TUFF_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.TUFF_TILE_WALL.get());

        dropSelf(ModBlocks.CRACKED_TUFF_TILES.get());
        dropSelf(ModBlocks.CRACKED_TUFF_TILE_STAIRS.get());
        add(ModBlocks.CRACKED_TUFF_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_TUFF_TILE_WALL.get());

        dropSelf(ModBlocks.TUFF_PILLAR.get());


        dropSelf(ModBlocks.POLISHED_DRIPSTONE.get());
        dropSelf(ModBlocks.POLISHED_DRIPSTONE_STAIRS.get());
        add(ModBlocks.POLISHED_DRIPSTONE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.POLISHED_DRIPSTONE_WALL.get());
        dropSelf(ModBlocks.POLISHED_DRIPSTONE_BUTTON.get());
        dropSelf(ModBlocks.POLISHED_DRIPSTONE_PRESSURE_PLATE.get());

        dropSelf(ModBlocks.CHISELED_DRIPSTONE.get());

        dropSelf(ModBlocks.DRIPSTONE_BRICKS.get());
        dropSelf(ModBlocks.DRIPSTONE_BRICK_STAIRS.get());
        add(ModBlocks.DRIPSTONE_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.DRIPSTONE_BRICK_WALL.get());

        dropSelf(ModBlocks.CRACKED_DRIPSTONE_BRICKS.get());
        dropSelf(ModBlocks.CRACKED_DRIPSTONE_BRICK_STAIRS.get());
        add(ModBlocks.CRACKED_DRIPSTONE_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_DRIPSTONE_BRICK_WALL.get());

        dropSelf(ModBlocks.DRIPSTONE_TILES.get());
        dropSelf(ModBlocks.DRIPSTONE_TILE_STAIRS.get());
        add(ModBlocks.DRIPSTONE_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.DRIPSTONE_TILE_WALL.get());

        dropSelf(ModBlocks.CRACKED_DRIPSTONE_TILES.get());
        dropSelf(ModBlocks.CRACKED_DRIPSTONE_TILE_STAIRS.get());
        add(ModBlocks.CRACKED_DRIPSTONE_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_DRIPSTONE_TILE_WALL.get());

        dropSelf(ModBlocks.DRIPSTONE_PILLAR.get());


        dropSelf(ModBlocks.CRACKED_SULFUR_BRICKS.get());
        dropSelf(ModBlocks.CRACKED_SULFUR_BRICK_STAIRS.get());
        add(ModBlocks.CRACKED_SULFUR_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_SULFUR_BRICK_WALL.get());

        dropSelf(ModBlocks.SULFUR_TILES.get());
        dropSelf(ModBlocks.SULFUR_TILE_STAIRS.get());
        add(ModBlocks.SULFUR_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.SULFUR_TILE_WALL.get());

        dropSelf(ModBlocks.CRACKED_SULFUR_TILES.get());
        dropSelf(ModBlocks.CRACKED_SULFUR_TILE_STAIRS.get());
        add(ModBlocks.CRACKED_SULFUR_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_SULFUR_TILE_WALL.get());

        dropSelf(ModBlocks.SULFUR_PILLAR.get());


        dropSelf(ModBlocks.CRACKED_CINNABAR_BRICKS.get());
        dropSelf(ModBlocks.CRACKED_CINNABAR_BRICK_STAIRS.get());
        add(ModBlocks.CRACKED_CINNABAR_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_CINNABAR_BRICK_WALL.get());

        dropSelf(ModBlocks.CINNABAR_TILES.get());
        dropSelf(ModBlocks.CINNABAR_TILE_STAIRS.get());
        add(ModBlocks.CINNABAR_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CINNABAR_TILE_WALL.get());

        dropSelf(ModBlocks.CRACKED_CINNABAR_TILES.get());
        dropSelf(ModBlocks.CRACKED_CINNABAR_TILE_STAIRS.get());
        add(ModBlocks.CRACKED_CINNABAR_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_CINNABAR_TILE_WALL.get());

        dropSelf(ModBlocks.CINNABAR_PILLAR.get());


        dropSelf(ModBlocks.NETHER_BRICK_PILLAR.get());


        dropSelf(ModBlocks.CRACKED_RED_NETHER_BRICKS.get());
        dropSelf(ModBlocks.CRACKED_RED_NETHER_BRICK_STAIRS.get());
        add(ModBlocks.CRACKED_RED_NETHER_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_RED_NETHER_BRICK_WALL.get());

        dropSelf(ModBlocks.RED_NETHER_BRICK_PILLAR.get());

        dropSelf(ModBlocks.CHISELED_RED_NETHER_BRICKS.get());


        dropSelf(ModBlocks.POLISHED_BLACKSTONE_TILES.get());
        dropSelf(ModBlocks.POLISHED_BLACKSTONE_TILE_STAIRS.get());
        add(ModBlocks.POLISHED_BLACKSTONE_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.POLISHED_BLACKSTONE_TILE_WALL.get());

        dropSelf(ModBlocks.CRACKED_POLISHED_BLACKSTONE_TILES.get());
        dropSelf(ModBlocks.CRACKED_POLISHED_BLACKSTONE_TILE_STAIRS.get());
        add(ModBlocks.CRACKED_POLISHED_BLACKSTONE_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_POLISHED_BLACKSTONE_TILE_WALL.get());

        dropSelf(ModBlocks.POLISHED_BLACKSTONE_PILLAR.get());


        dropSelf(ModBlocks.CHISELED_END_STONE_BRICKS.get());

        dropSelf(ModBlocks.POLISHED_END_STONE.get());
        dropSelf(ModBlocks.POLISHED_END_STONE_STAIRS.get());
        add(ModBlocks.POLISHED_END_STONE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.POLISHED_END_STONE_WALL.get());
        dropSelf(ModBlocks.POLISHED_END_STONE_BUTTON.get());
        dropSelf(ModBlocks.POLISHED_END_STONE_PRESSURE_PLATE.get());

        dropSelf(ModBlocks.CRACKED_END_STONE_BRICKS.get());
        dropSelf(ModBlocks.CRACKED_END_STONE_BRICK_STAIRS.get());
        add(ModBlocks.CRACKED_END_STONE_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_END_STONE_BRICK_WALL.get());

        dropSelf(ModBlocks.END_STONE_TILES.get());
        dropSelf(ModBlocks.END_STONE_TILE_STAIRS.get());
        add(ModBlocks.END_STONE_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.END_STONE_TILE_WALL.get());

        dropSelf(ModBlocks.CRACKED_END_STONE_TILES.get());
        dropSelf(ModBlocks.CRACKED_END_STONE_TILE_STAIRS.get());
        add(ModBlocks.CRACKED_END_STONE_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_END_STONE_TILE_WALL.get());

        dropSelf(ModBlocks.END_STONE_PILLAR.get());


        dropSelf(ModBlocks.CHISELED_PURPUR.get());

        dropSelf(ModBlocks.PURPUR_TILES.get());
        dropSelf(ModBlocks.PURPUR_TILE_STAIRS.get());
        add(ModBlocks.PURPUR_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.PURPUR_TILE_WALL.get());

        dropSelf(ModBlocks.CRACKED_PURPUR_TILES.get());
        dropSelf(ModBlocks.CRACKED_PURPUR_TILE_STAIRS.get());
        add(ModBlocks.CRACKED_PURPUR_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_PURPUR_TILE_WALL.get());


        dropSelf(ModBlocks.CRACKED_QUARTZ_BRICKS.get());
        dropSelf(ModBlocks.CRACKED_QUARTZ_BRICK_STAIRS.get());
        add(ModBlocks.CRACKED_QUARTZ_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_QUARTZ_BRICK_WALL.get());

        dropSelf(ModBlocks.QUARTZ_TILES.get());
        dropSelf(ModBlocks.QUARTZ_TILE_STAIRS.get());
        add(ModBlocks.QUARTZ_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.QUARTZ_TILE_WALL.get());

        dropSelf(ModBlocks.CRACKED_QUARTZ_TILES.get());
        dropSelf(ModBlocks.CRACKED_QUARTZ_TILE_STAIRS.get());
        add(ModBlocks.CRACKED_QUARTZ_TILE_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_QUARTZ_TILE_WALL.get());


    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }


}
