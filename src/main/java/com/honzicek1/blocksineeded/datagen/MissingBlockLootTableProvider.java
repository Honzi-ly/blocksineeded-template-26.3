package com.honzicek1.blocksineeded.datagen;

import com.honzicek1.blocksineeded.block.MissingBlocks;
import com.honzicek1.blocksineeded.block.ModBlocks;
import net.minecraft.core.Holder;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.DyeColor;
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
        dropSelf(MissingBlocks.SMOOTH_BASALT_BUTTON.get());
        dropSelf(MissingBlocks.SMOOTH_BASALT_PRESSURE_PLATE.get());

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


        dropSelf(MissingBlocks.AMETHYST_STAIRS.get());
        add(MissingBlocks.AMETHYST_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.AMETHYST_WALL.get());


        dropSelf(MissingBlocks.QUARTZ_WALL.get());


        dropSelf(MissingBlocks.QUARTZ_BRICK_STAIRS.get());
        add(MissingBlocks.QUARTZ_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.QUARTZ_BRICK_WALL.get());


        dropSelf(MissingBlocks.SMOOTH_QUARTZ_WALL.get());


        dropSelf(MissingBlocks.IRON_GRATE.get());


        dropSelf(MissingBlocks.GOLD_BARS.get());

        dropSelf(MissingBlocks.GOLD_CHAIN.get());

        dropSelf(MissingBlocks.GOLD_GRATE.get());


        dropSelf(MissingBlocks.WOOL_WALL.white().get());dropSelf(MissingBlocks.WOOL_WALL.lightGray().get());
        dropSelf(MissingBlocks.WOOL_WALL.gray().get());dropSelf(MissingBlocks.WOOL_WALL.black().get());
        dropSelf(MissingBlocks.WOOL_WALL.brown().get());dropSelf(MissingBlocks.WOOL_WALL.red().get());
        dropSelf(MissingBlocks.WOOL_WALL.orange().get());dropSelf(MissingBlocks.WOOL_WALL.yellow().get());
        dropSelf(MissingBlocks.WOOL_WALL.lime().get());dropSelf(MissingBlocks.WOOL_WALL.green().get());
        dropSelf(MissingBlocks.WOOL_WALL.cyan().get());dropSelf(MissingBlocks.WOOL_WALL.lightBlue().get());
        dropSelf(MissingBlocks.WOOL_WALL.blue().get());dropSelf(MissingBlocks.WOOL_WALL.purple().get());
        dropSelf(MissingBlocks.WOOL_WALL.magenta().get());dropSelf(MissingBlocks.WOOL_WALL.pink().get());


        dropSelf(MissingBlocks.TERRACOTTA_STAIRS.get());
        add(MissingBlocks.TERRACOTTA_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.TERRACOTTA_WALL.get());


        dropSelf(MissingBlocks.DIRT_STAIRS.get());
        add(MissingBlocks.DIRT_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.DIRT_WALL.get());

        dropSelf(MissingBlocks.COARSE_DIRT_STAIRS.get());
        add(MissingBlocks.COARSE_DIRT_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.COARSE_DIRT_WALL.get());

        dropSelf(MissingBlocks.ROOTED_DIRT_STAIRS.get());
        add(MissingBlocks.ROOTED_DIRT_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.ROOTED_DIRT_WALL.get());


        dropSelf(MissingBlocks.MUD_STAIRS.get());
        add(MissingBlocks.MUD_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.MUD_WALL.get());


        dropSelf(MissingBlocks.CLAY_STAIRS.get());
        add(MissingBlocks.CLAY_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.CLAY_WALL.get());


        dropSelf(MissingBlocks.PACKED_ICE_STAIRS.get());
        add(MissingBlocks.PACKED_ICE_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.PACKED_ICE_WALL.get());

        dropSelf(MissingBlocks.BLUE_ICE_STAIRS.get());
        add(MissingBlocks.BLUE_ICE_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.BLUE_ICE_WALL.get());


        dropSelf(MissingBlocks.SNOW_STAIRS.get());
        add(MissingBlocks.SNOW_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.SNOW_WALL.get());


        dropSelf(MissingBlocks.DRIPSTONE_STAIRS.get());
        add(MissingBlocks.DRIPSTONE_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.DRIPSTONE_WALL.get());


        dropSelf(MissingBlocks.MAGMA_STAIRS.get());
        add(MissingBlocks.MAGMA_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.MAGMA_WALL.get());


        dropSelf(MissingBlocks.OBSIDIAN_STAIRS.get());
        add(MissingBlocks.OBSIDIAN_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.OBSIDIAN_WALL.get());

        dropSelf(MissingBlocks.CRYING_OBSIDIAN_STAIRS.get());
        add(MissingBlocks.CRYING_OBSIDIAN_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.CRYING_OBSIDIAN_WALL.get());


        dropSelf(MissingBlocks.SOUL_SAND_STAIRS.get());
        add(MissingBlocks.SOUL_SAND_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.SOUL_SAND_WALL.get());


        dropSelf(MissingBlocks.SOUL_SOIL_STAIRS.get());
        add(MissingBlocks.SOUL_SOIL_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.SOUL_SOIL_WALL.get());


        dropSelf(MissingBlocks.BONE_STAIRS.get());
        add(MissingBlocks.BONE_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.BONE_WALL.get());


        dropSelf(MissingBlocks.GLOWSTONE_STAIRS.get());
        add(MissingBlocks.GLOWSTONE_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.GLOWSTONE_WALL.get());


        dropSelf(MissingBlocks.DRIED_KELP_STAIRS.get());
        add(MissingBlocks.DRIED_KELP_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.DRIED_KELP_WALL.get());


        dropSelf(MissingBlocks.HAY_STAIRS.get());
        add(MissingBlocks.HAY_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.HAY_WALL.get());


        dropSelf(MissingBlocks.HONEYCOMB_STAIRS.get());
        add(MissingBlocks.HONEYCOMB_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.HONEYCOMB_WALL.get());


        dropSelf(MissingBlocks.RESIN_STAIRS.get());
        add(MissingBlocks.RESIN_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.RESIN_WALL.get());


        dropSelf(MissingBlocks.SCULK_STAIRS.get());
        add(MissingBlocks.SCULK_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.SCULK_WALL.get());





        dropSelf(MissingBlocks.POLISHED_GRANITE_BUTTON.get());
        dropSelf(MissingBlocks.POLISHED_DIORITE_BUTTON.get());
        dropSelf(MissingBlocks.POLISHED_ANDESITE_BUTTON.get());
        dropSelf(MissingBlocks.POLISHED_DEEPSLATE_BUTTON.get());
        dropSelf(MissingBlocks.POLISHED_TUFF_BUTTON.get());
        dropSelf(MissingBlocks.RESIN_BRICK_BUTTON.get());
        dropSelf(MissingBlocks.POLISHED_SULFUR_BUTTON.get());
        dropSelf(MissingBlocks.POLISHED_CINNABAR_BUTTON.get());
        dropSelf(MissingBlocks.SANDSTONE_BUTTON.get());
        dropSelf(MissingBlocks.RED_SANDSTONE_BUTTON.get());
        dropSelf(MissingBlocks.PRISMARINE_BRICK_BUTTON.get());
        dropSelf(MissingBlocks.NETHER_BRICK_BUTTON.get());
        dropSelf(MissingBlocks.RED_NETHER_BRICK_BUTTON.get());
        dropSelf(MissingBlocks.PURPUR_BUTTON.get());

        dropSelf(MissingBlocks.QUARTZ_BUTTON.get());
        dropSelf(MissingBlocks.IRON_BUTTON.get());
        dropSelf(MissingBlocks.GOLD_BUTTON.get());

        dropSelf(MissingBlocks.TERRACOTTA_BUTTON.get());


        dropSelf(MissingBlocks.POLISHED_GRANITE_PRESSURE_PLATE.get());
        dropSelf(MissingBlocks.POLISHED_DIORITE_PRESSURE_PLATE.get());
        dropSelf(MissingBlocks.POLISHED_ANDESITE_PRESSURE_PLATE.get());
        dropSelf(MissingBlocks.POLISHED_DEEPSLATE_PRESSURE_PLATE.get());
        dropSelf(MissingBlocks.POLISHED_TUFF_PRESSURE_PLATE.get());
        dropSelf(MissingBlocks.RESIN_BRICK_PRESSURE_PLATE.get());
        dropSelf(MissingBlocks.POLISHED_SULFUR_PRESSURE_PLATE.get());
        dropSelf(MissingBlocks.POLISHED_CINNABAR_PRESSURE_PLATE.get());
        dropSelf(MissingBlocks.SANDSTONE_PRESSURE_PLATE.get());
        dropSelf(MissingBlocks.RED_SANDSTONE_PRESSURE_PLATE.get());
        dropSelf(MissingBlocks.PRISMARINE_BRICK_PRESSURE_PLATE.get());
        dropSelf(MissingBlocks.NETHER_BRICK_PRESSURE_PLATE.get());
        dropSelf(MissingBlocks.RED_NETHER_BRICK_PRESSURE_PLATE.get());
        dropSelf(MissingBlocks.PURPUR_PRESSURE_PLATE.get());

        dropSelf(MissingBlocks.QUARTZ_PRESSURE_PLATE.get());

        dropSelf(MissingBlocks.TERRACOTTA_PRESSURE_PLATE.get());





    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return MissingBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }


}
