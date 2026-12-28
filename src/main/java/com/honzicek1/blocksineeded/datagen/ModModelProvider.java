package com.honzicek1.blocksineeded.datagen;

import com.honzicek1.blocksineeded.BlocksINeeded;
import com.honzicek1.blocksineeded.block.MissingBlocks;
import com.honzicek1.blocksineeded.block.ModBlocks;
import com.honzicek1.blocksineeded.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.core.Holder;
import net.minecraft.data.PackOutput;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.fml.common.Mod;

import java.util.Set;
import java.util.stream.Stream;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, BlocksINeeded.MODID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {





        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.OAK_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.SPRUCE_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.BIRCH_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.DARK_OAK_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.ACACIA_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.JUNGLE_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.MANGROVE_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.BAMBOO_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.CHERRY_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.PALE_OAK_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.POPLAR_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.CRIMSON_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.WARPED_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.family(ModBlocks.CRACKED_RESIN_BRICKS.get())
                .stairs(ModBlocks.CRACKED_RESIN_BRICK_STAIRS.get())
                .slab(ModBlocks.CRACKED_RESIN_BRICK_SLAB.get())
                .wall(ModBlocks.CRACKED_RESIN_BRICK_WALL.get());

        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.RESIN_BRICK_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.family(ModBlocks.CRACKED_MUD_BRICKS.get())
                .stairs(ModBlocks.CRACKED_MUD_BRICK_STAIRS.get())
                .slab(ModBlocks.CRACKED_MUD_BRICK_SLAB.get())
                .wall(ModBlocks.CRACKED_MUD_BRICK_WALL.get());

        blockModels.family(ModBlocks.MUD_TILES.get())
                .stairs(ModBlocks.MUD_TILE_STAIRS.get())
                .slab(ModBlocks.MUD_TILE_SLAB.get())
                .wall(ModBlocks.MUD_TILE_WALL.get());

        blockModels.family(ModBlocks.CRACKED_MUD_TILES.get())
                .stairs(ModBlocks.CRACKED_MUD_TILE_STAIRS.get())
                .slab(ModBlocks.CRACKED_MUD_TILE_SLAB.get())
                .wall(ModBlocks.CRACKED_MUD_TILE_WALL.get());

        blockModels.createTrivialCube(ModBlocks.CHISELED_MUD_BRICKS.get());

        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.MUD_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.family(ModBlocks.FLINT_BLOCK.get())
                .stairs(ModBlocks.FLINT_STAIRS.get())
                .slab(ModBlocks.FLINT_SLAB.get())
                .wall(ModBlocks.FLINT_WALL.get());

        blockModels.family(ModBlocks.POLISHED_FLINT.get())
                .stairs(ModBlocks.POLISHED_FLINT_STAIRS.get())
                .slab(ModBlocks.POLISHED_FLINT_SLAB.get())
                .wall(ModBlocks.POLISHED_FLINT_WALL.get())
                .button(ModBlocks.POLISHED_FLINT_BUTTON.get())
                .pressurePlate(ModBlocks.POLISHED_FLINT_PRESSURE_PLATE.get());

        blockModels.createTrivialCube(ModBlocks.CHISELED_FLINT.get());

        blockModels.family(ModBlocks.FLINT_BRICKS.get())
                .stairs(ModBlocks.FLINT_BRICK_STAIRS.get())
                .slab(ModBlocks.FLINT_BRICK_SLAB.get())
                .wall(ModBlocks.FLINT_BRICK_WALL.get());

        blockModels.family(ModBlocks.CRACKED_FLINT_BRICKS.get())
                .stairs(ModBlocks.CRACKED_FLINT_BRICK_STAIRS.get())
                .slab(ModBlocks.CRACKED_FLINT_BRICK_SLAB.get())
                .wall(ModBlocks.CRACKED_FLINT_BRICK_WALL.get());

        blockModels.family(ModBlocks.FLINT_TILES.get())
                .stairs(ModBlocks.FLINT_TILE_STAIRS.get())
                .slab(ModBlocks.FLINT_TILE_SLAB.get())
                .wall(ModBlocks.FLINT_TILE_WALL.get());

        blockModels.family(ModBlocks.CRACKED_FLINT_TILES.get())
                .stairs(ModBlocks.CRACKED_FLINT_TILE_STAIRS.get())
                .slab(ModBlocks.CRACKED_FLINT_TILE_SLAB.get())
                .wall(ModBlocks.CRACKED_FLINT_TILE_WALL.get());

        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.FLINT_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.family(ModBlocks.SANDSTONE_BRICKS.get())
                .stairs(ModBlocks.SANDSTONE_BRICK_STAIRS.get())
                .slab(ModBlocks.SANDSTONE_BRICK_SLAB.get())
                .wall(ModBlocks.SANDSTONE_BRICK_WALL.get());

        blockModels.family(ModBlocks.CRACKED_SANDSTONE_BRICKS.get())
                .stairs(ModBlocks.CRACKED_SANDSTONE_BRICK_STAIRS.get())
                .slab(ModBlocks.CRACKED_SANDSTONE_BRICK_SLAB.get())
                .wall(ModBlocks.CRACKED_SANDSTONE_BRICK_WALL.get());

        blockModels.family(ModBlocks.SANDSTONE_TILES.get())
                .stairs(ModBlocks.SANDSTONE_TILE_STAIRS.get())
                .slab(ModBlocks.SANDSTONE_TILE_SLAB.get())
                .wall(ModBlocks.SANDSTONE_TILE_WALL.get());

        blockModels.family(ModBlocks.CRACKED_SANDSTONE_TILES.get())
                .stairs(ModBlocks.CRACKED_SANDSTONE_TILE_STAIRS.get())
                .slab(ModBlocks.CRACKED_SANDSTONE_TILE_SLAB.get())
                .wall(ModBlocks.CRACKED_SANDSTONE_TILE_WALL.get());

        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.SANDSTONE_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.family(ModBlocks.RED_SANDSTONE_BRICKS.get())
                .stairs(ModBlocks.RED_SANDSTONE_BRICK_STAIRS.get())
                .slab(ModBlocks.RED_SANDSTONE_BRICK_SLAB.get())
                .wall(ModBlocks.RED_SANDSTONE_BRICK_WALL.get());

        blockModels.family(ModBlocks.CRACKED_RED_SANDSTONE_BRICKS.get())
                .stairs(ModBlocks.CRACKED_RED_SANDSTONE_BRICK_STAIRS.get())
                .slab(ModBlocks.CRACKED_RED_SANDSTONE_BRICK_SLAB.get())
                .wall(ModBlocks.CRACKED_RED_SANDSTONE_BRICK_WALL.get());

        blockModels.family(ModBlocks.RED_SANDSTONE_TILES.get())
                .stairs(ModBlocks.RED_SANDSTONE_TILE_STAIRS.get())
                .slab(ModBlocks.RED_SANDSTONE_TILE_SLAB.get())
                .wall(ModBlocks.RED_SANDSTONE_TILE_WALL.get());

        blockModels.family(ModBlocks.CRACKED_RED_SANDSTONE_TILES.get())
                .stairs(ModBlocks.CRACKED_RED_SANDSTONE_TILE_STAIRS.get())
                .slab(ModBlocks.CRACKED_RED_SANDSTONE_TILE_SLAB.get())
                .wall(ModBlocks.CRACKED_RED_SANDSTONE_TILE_WALL.get());

        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.RED_SANDSTONE_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.family(ModBlocks.STONE_TILES.get())
                .stairs(ModBlocks.STONE_TILE_STAIRS.get())
                .slab(ModBlocks.STONE_TILE_SLAB.get())
                .wall(ModBlocks.STONE_TILE_WALL.get());

        blockModels.family(ModBlocks.CRACKED_STONE_TILES.get())
                .stairs(ModBlocks.CRACKED_STONE_TILE_STAIRS.get())
                .slab(ModBlocks.CRACKED_STONE_TILE_SLAB.get())
                .wall(ModBlocks.CRACKED_STONE_TILE_WALL.get());

        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.STONE_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.DEEPSLATE_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.createTrivialCube(ModBlocks.CHISELED_GRANITE.get());

        blockModels.family(ModBlocks.GRANITE_BRICKS.get())
                .stairs(ModBlocks.GRANITE_BRICK_STAIRS.get())
                .slab(ModBlocks.GRANITE_BRICK_SLAB.get())
                .wall(ModBlocks.GRANITE_BRICK_WALL.get());

        blockModels.family(ModBlocks.CRACKED_GRANITE_BRICKS.get())
                .stairs(ModBlocks.CRACKED_GRANITE_BRICK_STAIRS.get())
                .slab(ModBlocks.CRACKED_GRANITE_BRICK_SLAB.get())
                .wall(ModBlocks.CRACKED_GRANITE_BRICK_WALL.get());

        blockModels.family(ModBlocks.GRANITE_TILES.get())
                .stairs(ModBlocks.GRANITE_TILE_STAIRS.get())
                .slab(ModBlocks.GRANITE_TILE_SLAB.get())
                .wall(ModBlocks.GRANITE_TILE_WALL.get());

        blockModels.family(ModBlocks.CRACKED_GRANITE_TILES.get())
                .stairs(ModBlocks.CRACKED_GRANITE_TILE_STAIRS.get())
                .slab(ModBlocks.CRACKED_GRANITE_TILE_SLAB.get())
                .wall(ModBlocks.CRACKED_GRANITE_TILE_WALL.get());

        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.GRANITE_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.createTrivialCube(ModBlocks.CHISELED_DIORITE.get());

        blockModels.family(ModBlocks.DIORITE_BRICKS.get())
                .stairs(ModBlocks.DIORITE_BRICK_STAIRS.get())
                .slab(ModBlocks.DIORITE_BRICK_SLAB.get())
                .wall(ModBlocks.DIORITE_BRICK_WALL.get());

        blockModels.family(ModBlocks.CRACKED_DIORITE_BRICKS.get())
                .stairs(ModBlocks.CRACKED_DIORITE_BRICK_STAIRS.get())
                .slab(ModBlocks.CRACKED_DIORITE_BRICK_SLAB.get())
                .wall(ModBlocks.CRACKED_DIORITE_BRICK_WALL.get());

        blockModels.family(ModBlocks.DIORITE_TILES.get())
                .stairs(ModBlocks.DIORITE_TILE_STAIRS.get())
                .slab(ModBlocks.DIORITE_TILE_SLAB.get())
                .wall(ModBlocks.DIORITE_TILE_WALL.get());

        blockModels.family(ModBlocks.CRACKED_DIORITE_TILES.get())
                .stairs(ModBlocks.CRACKED_DIORITE_TILE_STAIRS.get())
                .slab(ModBlocks.CRACKED_DIORITE_TILE_SLAB.get())
                .wall(ModBlocks.CRACKED_DIORITE_TILE_WALL.get());

        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.DIORITE_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.createTrivialCube(ModBlocks.CHISELED_ANDESITE.get());

        blockModels.family(ModBlocks.ANDESITE_BRICKS.get())
                .stairs(ModBlocks.ANDESITE_BRICK_STAIRS.get())
                .slab(ModBlocks.ANDESITE_BRICK_SLAB.get())
                .wall(ModBlocks.ANDESITE_BRICK_WALL.get());

        blockModels.family(ModBlocks.CRACKED_ANDESITE_BRICKS.get())
                .stairs(ModBlocks.CRACKED_ANDESITE_BRICK_STAIRS.get())
                .slab(ModBlocks.CRACKED_ANDESITE_BRICK_SLAB.get())
                .wall(ModBlocks.CRACKED_ANDESITE_BRICK_WALL.get());

        blockModels.family(ModBlocks.ANDESITE_TILES.get())
                .stairs(ModBlocks.ANDESITE_TILE_STAIRS.get())
                .slab(ModBlocks.ANDESITE_TILE_SLAB.get())
                .wall(ModBlocks.ANDESITE_TILE_WALL.get());

        blockModels.family(ModBlocks.CRACKED_ANDESITE_TILES.get())
                .stairs(ModBlocks.CRACKED_ANDESITE_TILE_STAIRS.get())
                .slab(ModBlocks.CRACKED_ANDESITE_TILE_SLAB.get())
                .wall(ModBlocks.CRACKED_ANDESITE_TILE_WALL.get());

        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.ANDESITE_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.family(ModBlocks.CRACKED_TUFF_BRICKS.get())
                .stairs(ModBlocks.CRACKED_TUFF_BRICK_STAIRS.get())
                .slab(ModBlocks.CRACKED_TUFF_BRICK_SLAB.get())
                .wall(ModBlocks.CRACKED_TUFF_BRICK_WALL.get());

        blockModels.family(ModBlocks.TUFF_TILES.get())
                .stairs(ModBlocks.TUFF_TILE_STAIRS.get())
                .slab(ModBlocks.TUFF_TILE_SLAB.get())
                .wall(ModBlocks.TUFF_TILE_WALL.get());

        blockModels.family(ModBlocks.CRACKED_TUFF_TILES.get())
                .stairs(ModBlocks.CRACKED_TUFF_TILE_STAIRS.get())
                .slab(ModBlocks.CRACKED_TUFF_TILE_SLAB.get())
                .wall(ModBlocks.CRACKED_TUFF_TILE_WALL.get());

        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.TUFF_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.family(ModBlocks.POLISHED_DRIPSTONE.get())
                .stairs(ModBlocks.POLISHED_DRIPSTONE_STAIRS.get())
                .slab(ModBlocks.POLISHED_DRIPSTONE_SLAB.get())
                .wall(ModBlocks.POLISHED_DRIPSTONE_WALL.get())
                .button(ModBlocks.POLISHED_DRIPSTONE_BUTTON.get())
                .pressurePlate(ModBlocks.POLISHED_DRIPSTONE_PRESSURE_PLATE.get());

        blockModels.createTrivialCube(ModBlocks.CHISELED_DRIPSTONE.get());

        blockModels.family(ModBlocks.DRIPSTONE_BRICKS.get())
                .stairs(ModBlocks.DRIPSTONE_BRICK_STAIRS.get())
                .slab(ModBlocks.DRIPSTONE_BRICK_SLAB.get())
                .wall(ModBlocks.DRIPSTONE_BRICK_WALL.get());

        blockModels.family(ModBlocks.CRACKED_DRIPSTONE_BRICKS.get())
                .stairs(ModBlocks.CRACKED_DRIPSTONE_BRICK_STAIRS.get())
                .slab(ModBlocks.CRACKED_DRIPSTONE_BRICK_SLAB.get())
                .wall(ModBlocks.CRACKED_DRIPSTONE_BRICK_WALL.get());

        blockModels.family(ModBlocks.DRIPSTONE_TILES.get())
                .stairs(ModBlocks.DRIPSTONE_TILE_STAIRS.get())
                .slab(ModBlocks.DRIPSTONE_TILE_SLAB.get())
                .wall(ModBlocks.DRIPSTONE_TILE_WALL.get());

        blockModels.family(ModBlocks.CRACKED_DRIPSTONE_TILES.get())
                .stairs(ModBlocks.CRACKED_DRIPSTONE_TILE_STAIRS.get())
                .slab(ModBlocks.CRACKED_DRIPSTONE_TILE_SLAB.get())
                .wall(ModBlocks.CRACKED_DRIPSTONE_TILE_WALL.get());

        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.DRIPSTONE_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.family(ModBlocks.CRACKED_SULFUR_BRICKS.get())
                .stairs(ModBlocks.CRACKED_SULFUR_BRICK_STAIRS.get())
                .slab(ModBlocks.CRACKED_SULFUR_BRICK_SLAB.get())
                .wall(ModBlocks.CRACKED_SULFUR_BRICK_WALL.get());

        blockModels.family(ModBlocks.SULFUR_TILES.get())
                .stairs(ModBlocks.SULFUR_TILE_STAIRS.get())
                .slab(ModBlocks.SULFUR_TILE_SLAB.get())
                .wall(ModBlocks.SULFUR_TILE_WALL.get());

        blockModels.family(ModBlocks.CRACKED_SULFUR_TILES.get())
                .stairs(ModBlocks.CRACKED_SULFUR_TILE_STAIRS.get())
                .slab(ModBlocks.CRACKED_SULFUR_TILE_SLAB.get())
                .wall(ModBlocks.CRACKED_SULFUR_TILE_WALL.get());

        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.SULFUR_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.family(ModBlocks.CRACKED_CINNABAR_BRICKS.get())
                .stairs(ModBlocks.CRACKED_CINNABAR_BRICK_STAIRS.get())
                .slab(ModBlocks.CRACKED_CINNABAR_BRICK_SLAB.get())
                .wall(ModBlocks.CRACKED_CINNABAR_BRICK_WALL.get());

        blockModels.family(ModBlocks.CINNABAR_TILES.get())
                .stairs(ModBlocks.CINNABAR_TILE_STAIRS.get())
                .slab(ModBlocks.CINNABAR_TILE_SLAB.get())
                .wall(ModBlocks.CINNABAR_TILE_WALL.get());

        blockModels.family(ModBlocks.CRACKED_CINNABAR_TILES.get())
                .stairs(ModBlocks.CRACKED_CINNABAR_TILE_STAIRS.get())
                .slab(ModBlocks.CRACKED_CINNABAR_TILE_SLAB.get())
                .wall(ModBlocks.CRACKED_CINNABAR_TILE_WALL.get());

        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.CINNABAR_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.NETHER_BRICK_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.family(ModBlocks.CRACKED_RED_NETHER_BRICKS.get())
                .stairs(ModBlocks.CRACKED_RED_NETHER_BRICK_STAIRS.get())
                .slab(ModBlocks.CRACKED_RED_NETHER_BRICK_SLAB.get())
                .wall(ModBlocks.CRACKED_RED_NETHER_BRICK_WALL.get());

        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.RED_NETHER_BRICK_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);

        blockModels.createTrivialCube(ModBlocks.CHISELED_RED_NETHER_BRICKS.get());


        blockModels.family(ModBlocks.POLISHED_BLACKSTONE_TILES.get())
                .stairs(ModBlocks.POLISHED_BLACKSTONE_TILE_STAIRS.get())
                .slab(ModBlocks.POLISHED_BLACKSTONE_TILE_SLAB.get())
                .wall(ModBlocks.POLISHED_BLACKSTONE_TILE_WALL.get());

        blockModels.family(ModBlocks.CRACKED_POLISHED_BLACKSTONE_TILES.get())
                .stairs(ModBlocks.CRACKED_POLISHED_BLACKSTONE_TILE_STAIRS.get())
                .slab(ModBlocks.CRACKED_POLISHED_BLACKSTONE_TILE_SLAB.get())
                .wall(ModBlocks.CRACKED_POLISHED_BLACKSTONE_TILE_WALL.get());

        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.POLISHED_BLACKSTONE_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.family(ModBlocks.POLISHED_END_STONE.get())
                .stairs(ModBlocks.POLISHED_END_STONE_STAIRS.get())
                .slab(ModBlocks.POLISHED_END_STONE_SLAB.get())
                .wall(ModBlocks.POLISHED_END_STONE_WALL.get())
                .button(ModBlocks.POLISHED_END_STONE_BUTTON.get())
                .pressurePlate(ModBlocks.POLISHED_END_STONE_PRESSURE_PLATE.get());

        blockModels.family(ModBlocks.CRACKED_END_STONE_BRICKS.get())
                .stairs(ModBlocks.CRACKED_END_STONE_BRICK_STAIRS.get())
                .slab(ModBlocks.CRACKED_END_STONE_BRICK_SLAB.get())
                .wall(ModBlocks.CRACKED_END_STONE_BRICK_WALL.get());

        blockModels.family(ModBlocks.END_STONE_TILES.get())
                .stairs(ModBlocks.END_STONE_TILE_STAIRS.get())
                .slab(ModBlocks.END_STONE_TILE_SLAB.get())
                .wall(ModBlocks.END_STONE_TILE_WALL.get());

        blockModels.family(ModBlocks.CRACKED_END_STONE_TILES.get())
                .stairs(ModBlocks.CRACKED_END_STONE_TILE_STAIRS.get())
                .slab(ModBlocks.CRACKED_END_STONE_TILE_SLAB.get())
                .wall(ModBlocks.CRACKED_END_STONE_TILE_WALL.get());

        blockModels.createTrivialCube(ModBlocks.CHISELED_END_STONE_BRICKS.get());

        blockModels.createRotatedPillarWithHorizontalVariant(ModBlocks.END_STONE_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);


        blockModels.createTrivialCube(ModBlocks.CHISELED_PURPUR.get());

        blockModels.family(ModBlocks.PURPUR_TILES.get())
                .stairs(ModBlocks.PURPUR_TILE_STAIRS.get())
                .slab(ModBlocks.PURPUR_TILE_SLAB.get())
                .wall(ModBlocks.PURPUR_TILE_WALL.get());

        blockModels.family(ModBlocks.CRACKED_PURPUR_TILES.get())
                .stairs(ModBlocks.CRACKED_PURPUR_TILE_STAIRS.get())
                .slab(ModBlocks.CRACKED_PURPUR_TILE_SLAB.get())
                .wall(ModBlocks.CRACKED_PURPUR_TILE_WALL.get());


        blockModels.family(ModBlocks.CRACKED_QUARTZ_BRICKS.get())
                .stairs(ModBlocks.CRACKED_QUARTZ_BRICK_STAIRS.get())
                .slab(ModBlocks.CRACKED_QUARTZ_BRICK_SLAB.get())
                .wall(ModBlocks.CRACKED_QUARTZ_BRICK_WALL.get());

        blockModels.family(ModBlocks.QUARTZ_TILES.get())
                .stairs(ModBlocks.QUARTZ_TILE_STAIRS.get())
                .slab(ModBlocks.QUARTZ_TILE_SLAB.get())
                .wall(ModBlocks.QUARTZ_TILE_WALL.get());

        blockModels.family(ModBlocks.CRACKED_QUARTZ_TILES.get())
                .stairs(ModBlocks.CRACKED_QUARTZ_TILE_STAIRS.get())
                .slab(ModBlocks.CRACKED_QUARTZ_TILE_SLAB.get())
                .wall(ModBlocks.CRACKED_QUARTZ_TILE_WALL.get());


//-------------------------------------------------------------------------------------------------------//
//-------------------------------------------------------------------------------------------------------//

        blockModels.familyWithExistingFullBlock(Blocks.STONE)
                .wall(MissingBlocks.STONE_WALL.get());

        
        blockModels.familyWithExistingFullBlock(Blocks.SMOOTH_STONE)
                .stairs(MissingBlocks.SMOOTH_STONE_STAIRS.get())
                .wall(MissingBlocks.SMOOTH_STONE_WALL.get());


        blockModels.familyWithExistingFullBlock(Blocks.CRACKED_STONE_BRICKS)
                .stairs(MissingBlocks.CRACKED_STONE_BRICK_STAIRS.get())
                .slab(MissingBlocks.CRACKED_STONE_BRICK_SLAB.get())
                .wall(MissingBlocks.CRACKED_STONE_BRICK_WALL.get());


        blockModels.familyWithExistingFullBlock(Blocks.POLISHED_GRANITE)
                .wall(MissingBlocks.POLISHED_GRANITE_WALL.get())
                .button(MissingBlocks.POLISHED_GRANITE_BUTTON.get())
                .pressurePlate(MissingBlocks.POLISHED_GRANITE_PRESSURE_PLATE.get());


        blockModels.familyWithExistingFullBlock(Blocks.POLISHED_DIORITE)
                .wall(MissingBlocks.POLISHED_DIORITE_WALL.get())
                .button(MissingBlocks.POLISHED_DIORITE_BUTTON.get())
                .pressurePlate(MissingBlocks.POLISHED_DIORITE_PRESSURE_PLATE.get());


        blockModels.familyWithExistingFullBlock(Blocks.POLISHED_ANDESITE)
                .wall(MissingBlocks.POLISHED_ANDESITE_WALL.get())
                .button(MissingBlocks.POLISHED_ANDESITE_BUTTON.get())
                .pressurePlate(MissingBlocks.POLISHED_ANDESITE_PRESSURE_PLATE.get());


        blockModels.familyWithExistingFullBlock(Blocks.DEEPSLATE)
                //.stairs(MissingBlocks.DEEPSLATE_STAIRS.get())
                //.slab(MissingBlocks.DEEPSLATE_SLAB.get())
                .wall(MissingBlocks.DEEPSLATE_WALL.get());


        blockModels.familyWithExistingFullBlock(Blocks.POLISHED_DEEPSLATE)
                .button(MissingBlocks.POLISHED_DEEPSLATE_BUTTON.get())
                .pressurePlate(MissingBlocks.POLISHED_DEEPSLATE_PRESSURE_PLATE.get());


        blockModels.familyWithExistingFullBlock(Blocks.CRACKED_DEEPSLATE_BRICKS)
                .stairs(MissingBlocks.CRACKED_DEEPSLATE_BRICK_STAIRS.get())
                .slab(MissingBlocks.CRACKED_DEEPSLATE_BRICK_SLAB.get())
                .wall(MissingBlocks.CRACKED_DEEPSLATE_BRICK_WALL.get());


        blockModels.familyWithExistingFullBlock(Blocks.CRACKED_DEEPSLATE_TILES)
                .stairs(MissingBlocks.CRACKED_DEEPSLATE_TILE_STAIRS.get())
                .slab(MissingBlocks.CRACKED_DEEPSLATE_TILE_SLAB.get())
                .wall(MissingBlocks.CRACKED_DEEPSLATE_TILE_WALL.get());


        blockModels.familyWithExistingFullBlock(Blocks.POLISHED_TUFF)
                .button(MissingBlocks.POLISHED_TUFF_BUTTON.get())
                .pressurePlate(MissingBlocks.POLISHED_TUFF_PRESSURE_PLATE.get());


        blockModels.familyWithExistingFullBlock(Blocks.RESIN_BRICKS)
                .button(MissingBlocks.RESIN_BRICK_BUTTON.get())
                .pressurePlate(MissingBlocks.RESIN_BRICK_PRESSURE_PLATE.get());


        blockModels.familyWithExistingFullBlock(Blocks.POLISHED_SULFUR)
                .button(MissingBlocks.POLISHED_SULFUR_BUTTON.get())
                .pressurePlate(MissingBlocks.POLISHED_SULFUR_PRESSURE_PLATE.get());


        blockModels.familyWithExistingFullBlock(Blocks.POLISHED_CINNABAR)
                .button(MissingBlocks.POLISHED_CINNABAR_BUTTON.get())
                .pressurePlate(MissingBlocks.POLISHED_CINNABAR_PRESSURE_PLATE.get());


        blockModels.familyWithExistingFullBlock(Blocks.PRISMARINE_BRICKS)
                .button(MissingBlocks.PRISMARINE_BRICK_BUTTON.get())
                .pressurePlate(MissingBlocks.PRISMARINE_BRICK_PRESSURE_PLATE.get());


        blockModels.familyWithExistingFullBlock(Blocks.NETHER_BRICKS)
                .button(MissingBlocks.NETHER_BRICK_BUTTON.get())
                .pressurePlate(MissingBlocks.NETHER_BRICK_PRESSURE_PLATE.get());


        blockModels.familyWithExistingFullBlock(Blocks.RED_NETHER_BRICKS)
                .button(MissingBlocks.RED_NETHER_BRICK_BUTTON.get())
                .pressurePlate(MissingBlocks.RED_NETHER_BRICK_PRESSURE_PLATE.get());


        blockModels.familyWithExistingFullBlock(Blocks.PACKED_MUD)
                .stairs(MissingBlocks.PACKED_MUD_STAIRS.get())
                .slab(MissingBlocks.PACKED_MUD_SLAB.get())
                .wall(MissingBlocks.PACKED_MUD_WALL.get());


        /*blockModels.familyWithExistingFullBlock(Blocks.SMOOTH_SANDSTONE)
                .wall(MissingBlocks.SMOOTH_SANDSTONE_WALL.get());*/

        blockModels.familyWithExistingFullBlock(Blocks.CUT_SANDSTONE)
                //.stairs(MissingBlocks.CUT_SANDSTONE_STAIRS.get())
                .wall(MissingBlocks.CUT_SANDSTONE_WALL.get());


        /*blockModels.familyWithExistingFullBlock(Blocks.SMOOTH_RED_SANDSTONE)
                .wall(MissingBlocks.SMOOTH_RED_SANDSTONE_WALL.get());*/

        blockModels.familyWithExistingFullBlock(Blocks.CUT_RED_SANDSTONE)
                //.stairs(MissingBlocks.CUT_RED_SANDSTONE_STAIRS.get())
                .wall(MissingBlocks.CUT_RED_SANDSTONE_WALL.get());


        /*blockModels.familyWithExistingFullBlock(Blocks.SMOOTH_SANDSTONE, smoothSandstoneTextureMapping(Blocks.RED_SANDSTONE))
                .wall(MissingBlocks.SMOOTH_SANDSTONE_WALL.get());


        blockModels.familyWithExistingFullBlock(Blocks.CUT_SANDSTONE)
                .wall(MissingBlocks.CUT_SANDSTONE_WALL.get());
        customStairs(blockModels, MissingBlocks.CUT_SANDSTONE_STAIRS.get(), sandstoneTextureMapping(Blocks.CUT_SANDSTONE, Blocks.SANDSTONE));


        blockModels.familyWithExistingFullBlock(Blocks.SMOOTH_RED_SANDSTONE, smoothSandstoneTextureMapping(Blocks.RED_SANDSTONE))
                .wall(MissingBlocks.SMOOTH_RED_SANDSTONE_WALL.get());


        blockModels.familyWithExistingFullBlock(Blocks.CUT_RED_SANDSTONE)
                .wall(MissingBlocks.CUT_RED_SANDSTONE_WALL.get());
        customStairs(blockModels, MissingBlocks.CUT_RED_SANDSTONE_STAIRS.get(), sandstoneTextureMapping(Blocks.CUT_RED_SANDSTONE, Blocks.RED_SANDSTONE));*/


        blockModels.familyWithExistingFullBlock(Blocks.PRISMARINE_BRICKS)
                .wall(MissingBlocks.PRISMARINE_BRICK_WALL.get());


        blockModels.familyWithExistingFullBlock(Blocks.DARK_PRISMARINE)
                .wall(MissingBlocks.DARK_PRISMARINE_WALL.get());


        blockModels.familyWithExistingFullBlock(Blocks.NETHERRACK)
                .stairs(MissingBlocks.NETHERRACK_STAIRS.get())
                .slab(MissingBlocks.NETHERRACK_SLAB.get())
                .wall(MissingBlocks.NETHERRACK_WALL.get());


        blockModels.familyWithExistingFullBlock(Blocks.CRACKED_NETHER_BRICKS)
                .stairs(MissingBlocks.CRACKED_NETHER_BRICK_STAIRS.get())
                .slab(MissingBlocks.CRACKED_NETHER_BRICK_SLAB.get())
                .wall(MissingBlocks.CRACKED_NETHER_BRICK_WALL.get());


        blockModels.familyWithExistingFullBlock(Blocks.RED_NETHER_BRICKS)
                .fence(MissingBlocks.RED_NETHER_BRICK_FENCE.get());


        /*blockModels.familyWithExistingFullBlock(Blocks.BASALT)
                .wall(MissingBlocks.BASALT_WALL.get());*/

        blockModels.familyWithExistingFullBlock(Blocks.SMOOTH_BASALT)
                .stairs(MissingBlocks.SMOOTH_BASALT_STAIRS.get())
                .slab(MissingBlocks.SMOOTH_BASALT_SLAB.get())
                .wall(MissingBlocks.SMOOTH_BASALT_WALL.get())
                .button(MissingBlocks.SMOOTH_BASALT_BUTTON.get())
                .pressurePlate(MissingBlocks.SMOOTH_BASALT_PRESSURE_PLATE.get());

        /*blockModels.familyWithExistingFullBlock(Blocks.POLISHED_BASALT)
                .wall(MissingBlocks.POLISHED_BASALT_WALL.get());*/


        blockModels.familyWithExistingFullBlock(Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS)
                .stairs(MissingBlocks.CRACKED_POLISHED_BLACKSTONE_BRICK_STAIRS.get())
                .slab(MissingBlocks.CRACKED_POLISHED_BLACKSTONE_BRICK_SLAB.get())
                .wall(MissingBlocks.CRACKED_POLISHED_BLACKSTONE_BRICK_WALL.get());


        blockModels.familyWithExistingFullBlock(Blocks.GILDED_BLACKSTONE)
                .stairs(MissingBlocks.GILDED_BLACKSTONE_STAIRS.get())
                .slab(MissingBlocks.GILDED_BLACKSTONE_SLAB.get())
                .wall(MissingBlocks.GILDED_BLACKSTONE_WALL.get());


        blockModels.familyWithExistingFullBlock(Blocks.END_STONE)
                .stairs(MissingBlocks.END_STONE_STAIRS.get())
                .slab(MissingBlocks.END_STONE_SLAB.get())
                .wall(MissingBlocks.END_STONE_WALL.get());


        blockModels.familyWithExistingFullBlock(Blocks.PURPUR_BLOCK)
                .wall(MissingBlocks.PURPUR_WALL.get())
                .button(MissingBlocks.PURPUR_BUTTON.get())
                .pressurePlate(MissingBlocks.PURPUR_PRESSURE_PLATE.get());


        blockModels.familyWithExistingFullBlock(Blocks.AMETHYST_BLOCK)
                .stairs(MissingBlocks.AMETHYST_STAIRS.get())
                .slab(MissingBlocks.AMETHYST_SLAB.get())
                .wall(MissingBlocks.AMETHYST_WALL.get());


        blockModels.familyWithExistingFullBlock(Blocks.QUARTZ_BRICKS)
                .stairs(MissingBlocks.QUARTZ_BRICK_STAIRS.get())
                .slab(MissingBlocks.QUARTZ_BRICK_SLAB.get())
                .wall(MissingBlocks.QUARTZ_BRICK_WALL.get());


        blockModels.familyWithExistingFullBlock(Blocks.IRON_BLOCK)
                .button(MissingBlocks.IRON_BUTTON.get());


        blockModels.createBarsAndItem(MissingBlocks.GOLD_BARS.get());


        //blockModels.createCopperChain(MissingBlocks.GOLD_CHAIN.get(), MissingBlocks.GOLD_CHAIN.get());
        //blockModels.createCopperChainItem(MissingBlocks.GOLD_CHAIN.asItem(), MissingBlocks.GOLD_CHAIN.asItem());


        createChain(blockModels, MissingBlocks.GOLD_CHAIN.get());


        blockModels.familyWithExistingFullBlock(Blocks.GOLD_BLOCK)
                .button(MissingBlocks.GOLD_BUTTON.get());





        blockModels.familyWithExistingFullBlock(Blocks.WOOL.white())
                .wall(MissingBlocks.WOOL_WALL.white().get());

        blockModels.familyWithExistingFullBlock(Blocks.WOOL.lightGray())
                .wall(MissingBlocks.WOOL_WALL.lightGray().get());

        blockModels.familyWithExistingFullBlock(Blocks.WOOL.gray())
                .wall(MissingBlocks.WOOL_WALL.gray().get());

        blockModels.familyWithExistingFullBlock(Blocks.WOOL.black())
                .wall(MissingBlocks.WOOL_WALL.black().get());

        blockModels.familyWithExistingFullBlock(Blocks.WOOL.brown())
                .wall(MissingBlocks.WOOL_WALL.brown().get());

        blockModels.familyWithExistingFullBlock(Blocks.WOOL.red())
                .wall(MissingBlocks.WOOL_WALL.red().get());

        blockModels.familyWithExistingFullBlock(Blocks.WOOL.orange())
                .wall(MissingBlocks.WOOL_WALL.orange().get());

        blockModels.familyWithExistingFullBlock(Blocks.WOOL.yellow())
                .wall(MissingBlocks.WOOL_WALL.yellow().get());

        blockModels.familyWithExistingFullBlock(Blocks.WOOL.lime())
                .wall(MissingBlocks.WOOL_WALL.lime().get());

        blockModels.familyWithExistingFullBlock(Blocks.WOOL.green())
                .wall(MissingBlocks.WOOL_WALL.green().get());

        blockModels.familyWithExistingFullBlock(Blocks.WOOL.cyan())
                .wall(MissingBlocks.WOOL_WALL.cyan().get());

        blockModels.familyWithExistingFullBlock(Blocks.WOOL.lightBlue())
                .wall(MissingBlocks.WOOL_WALL.lightBlue().get());

        blockModels.familyWithExistingFullBlock(Blocks.WOOL.blue())
                .wall(MissingBlocks.WOOL_WALL.blue().get());

        blockModels.familyWithExistingFullBlock(Blocks.WOOL.purple())
                .wall(MissingBlocks.WOOL_WALL.purple().get());

        blockModels.familyWithExistingFullBlock(Blocks.WOOL.magenta())
                .wall(MissingBlocks.WOOL_WALL.magenta().get());

        blockModels.familyWithExistingFullBlock(Blocks.WOOL.pink())
                .wall(MissingBlocks.WOOL_WALL.pink().get());





        blockModels.familyWithExistingFullBlock(Blocks.TERRACOTTA)
                .stairs(MissingBlocks.TERRACOTTA_STAIRS.get())
                .slab(MissingBlocks.TERRACOTTA_SLAB.get())
                .wall(MissingBlocks.TERRACOTTA_WALL.get())
                .button(MissingBlocks.TERRACOTTA_BUTTON.get())
                .pressurePlate(MissingBlocks.TERRACOTTA_PRESSURE_PLATE.get());


        blockModels.familyWithExistingFullBlock(Blocks.DIRT)
                .stairs(MissingBlocks.DIRT_STAIRS.get())
                .slab(MissingBlocks.DIRT_SLAB.get())
                .wall(MissingBlocks.DIRT_WALL.get());

        blockModels.familyWithExistingFullBlock(Blocks.COARSE_DIRT)
                .stairs(MissingBlocks.COARSE_DIRT_STAIRS.get())
                .slab(MissingBlocks.COARSE_DIRT_SLAB.get())
                .wall(MissingBlocks.COARSE_DIRT_WALL.get());

        blockModels.familyWithExistingFullBlock(Blocks.ROOTED_DIRT)
                .stairs(MissingBlocks.ROOTED_DIRT_STAIRS.get())
                .slab(MissingBlocks.ROOTED_DIRT_SLAB.get())
                .wall(MissingBlocks.ROOTED_DIRT_WALL.get());


        blockModels.familyWithExistingFullBlock(Blocks.MUD)
                .stairs(MissingBlocks.MUD_STAIRS.get())
                .slab(MissingBlocks.MUD_SLAB.get())
                .wall(MissingBlocks.MUD_WALL.get());


        blockModels.familyWithExistingFullBlock(Blocks.CLAY)
                .stairs(MissingBlocks.CLAY_STAIRS.get())
                .slab(MissingBlocks.CLAY_SLAB.get())
                .wall(MissingBlocks.CLAY_WALL.get());


        blockModels.familyWithExistingFullBlock(Blocks.PACKED_ICE)
                .stairs(MissingBlocks.PACKED_ICE_STAIRS.get())
                .slab(MissingBlocks.PACKED_ICE_SLAB.get())
                .wall(MissingBlocks.PACKED_ICE_WALL.get());

        blockModels.familyWithExistingFullBlock(Blocks.BLUE_ICE)
                .stairs(MissingBlocks.BLUE_ICE_STAIRS.get())
                .slab(MissingBlocks.BLUE_ICE_SLAB.get())
                .wall(MissingBlocks.BLUE_ICE_WALL.get());


        /*blockModels.familyWithExistingFullBlock(Blocks.SNOW_BLOCK)
                .stairs(MissingBlocks.SNOW_STAIRS.get())
                .slab(MissingBlocks.SNOW_SLAB.get())
                .wall(MissingBlocks.SNOW_WALL.get());*/


        blockModels.familyWithExistingFullBlock(Blocks.DRIPSTONE_BLOCK)
                .stairs(MissingBlocks.DRIPSTONE_STAIRS.get())
                .slab(MissingBlocks.DRIPSTONE_SLAB.get())
                .wall(MissingBlocks.DRIPSTONE_WALL.get());


        blockModels.familyWithExistingFullBlock(Blocks.OBSIDIAN)
                .stairs(MissingBlocks.OBSIDIAN_STAIRS.get())
                .slab(MissingBlocks.OBSIDIAN_SLAB.get())
                .wall(MissingBlocks.OBSIDIAN_WALL.get());

        blockModels.familyWithExistingFullBlock(Blocks.CRYING_OBSIDIAN)
                .stairs(MissingBlocks.CRYING_OBSIDIAN_STAIRS.get())
                .slab(MissingBlocks.CRYING_OBSIDIAN_SLAB.get())
                .wall(MissingBlocks.CRYING_OBSIDIAN_WALL.get());


        blockModels.familyWithExistingFullBlock(Blocks.SOUL_SAND)
                .stairs(MissingBlocks.SOUL_SAND_STAIRS.get())
                .slab(MissingBlocks.SOUL_SAND_SLAB.get())
                .wall(MissingBlocks.SOUL_SAND_WALL.get());


        blockModels.familyWithExistingFullBlock(Blocks.SOUL_SOIL)
                .stairs(MissingBlocks.SOUL_SOIL_STAIRS.get())
                .slab(MissingBlocks.SOUL_SOIL_SLAB.get())
                .wall(MissingBlocks.SOUL_SOIL_WALL.get());


        blockModels.familyWithExistingFullBlock(Blocks.GLOWSTONE)
                .stairs(MissingBlocks.GLOWSTONE_STAIRS.get())
                .slab(MissingBlocks.GLOWSTONE_SLAB.get())
                .wall(MissingBlocks.GLOWSTONE_WALL.get());


        /*blockModels.familyWithExistingFullBlock(Blocks.DRIED_KELP_BLOCK)
                .stairs(MissingBlocks.DRIED_KELP_STAIRS.get())
                .slab(MissingBlocks.DRIED_KELP_SLAB.get())
                .wall(MissingBlocks.DRIED_KELP_WALL.get());*/


        blockModels.familyWithExistingFullBlock(Blocks.HONEYCOMB_BLOCK)
                .stairs(MissingBlocks.HONEYCOMB_STAIRS.get())
                .slab(MissingBlocks.HONEYCOMB_SLAB.get())
                .wall(MissingBlocks.HONEYCOMB_WALL.get());


        blockModels.familyWithExistingFullBlock(Blocks.RESIN_BLOCK)
                .stairs(MissingBlocks.RESIN_STAIRS.get())
                .slab(MissingBlocks.RESIN_SLAB.get())
                .wall(MissingBlocks.RESIN_WALL.get());


        blockModels.familyWithExistingFullBlock(Blocks.SCULK)
                .stairs(MissingBlocks.SCULK_STAIRS.get())
                .slab(MissingBlocks.SCULK_SLAB.get())
                .wall(MissingBlocks.SCULK_WALL.get());






    }

    public static void customStairs(BlockModelGenerators blockModels, Block stairsBlock, TextureMapping mapping) {
        var innerModel = ModelTemplates.STAIRS_INNER.create(stairsBlock, mapping, blockModels.modelOutput);
        var straightModel = ModelTemplates.STAIRS_STRAIGHT.create(stairsBlock, mapping, blockModels.modelOutput);
        var outerModel = ModelTemplates.STAIRS_OUTER.create(stairsBlock, mapping, blockModels.modelOutput);
        blockModels.blockStateOutput.accept(BlockModelGenerators.createStairs(stairsBlock, BlockModelGenerators.plainVariant(innerModel), BlockModelGenerators.plainVariant(straightModel), BlockModelGenerators.plainVariant(outerModel)));
        blockModels.registerSimpleItemModel(stairsBlock, straightModel);



    }

    public static void createChain(BlockModelGenerators blockModels, Block block) {
        blockModels.createAxisAlignedPillarBlockCustomModel(block, BlockModelGenerators.plainVariant(TexturedModel.CHAIN.create(block, blockModels.modelOutput)));
        blockModels.registerSimpleFlatItemModel(block.asItem());
    }

    private static TextureMapping sandstoneTextureMapping(Block side, Block top) {
        return new TextureMapping()
                .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(side))
                .put(TextureSlot.TOP, TextureMapping.getBlockTexture(top, "_top"))
                .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(top, "_top"));
    }

    private static TextureMapping smoothSandstoneTextureMapping(Block side) {
        return new TextureMapping()
                .put(TextureSlot.ALL, TextureMapping.getBlockTexture(side, "_top"));
    }

    @Override
    protected Stream<? extends Holder<Block>> getKnownBlocks() {
        Set<Block> skip = Set.of(

                ModBlocks.SMOOTH_DEEPSLATE.get(),
                ModBlocks.SMOOTH_DEEPSLATE_STAIRS.get(),
                ModBlocks.SMOOTH_DEEPSLATE_SLAB.get(),
                ModBlocks.SMOOTH_DEEPSLATE_WALL.get(),





                MissingBlocks.DEEPSLATE_STAIRS.get(),
                MissingBlocks.DEEPSLATE_SLAB.get(),


                MissingBlocks.SANDSTONE_BUTTON.get(),
                MissingBlocks.SANDSTONE_PRESSURE_PLATE.get(),

                MissingBlocks.SMOOTH_SANDSTONE_WALL.get(),

                MissingBlocks.CUT_SANDSTONE_STAIRS.get(),


                MissingBlocks.RED_SANDSTONE_BUTTON.get(),
                MissingBlocks.RED_SANDSTONE_PRESSURE_PLATE.get(),

                MissingBlocks.SMOOTH_RED_SANDSTONE_WALL.get(),

                MissingBlocks.CUT_RED_SANDSTONE_STAIRS.get(),


                MissingBlocks.BASALT_STAIRS.get(),
                MissingBlocks.BASALT_SLAB.get(),
                MissingBlocks.BASALT_WALL.get(),

                MissingBlocks.POLISHED_BASALT_STAIRS.get(),
                MissingBlocks.POLISHED_BASALT_SLAB.get(),
                MissingBlocks.POLISHED_BASALT_WALL.get(),


                MissingBlocks.QUARTZ_WALL.get(),
                MissingBlocks.QUARTZ_BUTTON.get(),
                MissingBlocks.QUARTZ_PRESSURE_PLATE.get(),


                MissingBlocks.SMOOTH_QUARTZ_WALL.get(),


                MissingBlocks.IRON_GRATE.get(),


                //MissingBlocks.GOLD_CHAIN.get(),


                MissingBlocks.GOLD_GRATE.get(),


                MissingBlocks.SNOW_STAIRS.get(),
                MissingBlocks.SNOW_SLAB.get(),
                MissingBlocks.SNOW_WALL.get(),


                MissingBlocks.MAGMA_STAIRS.get(),
                MissingBlocks.MAGMA_SLAB.get(),
                MissingBlocks.MAGMA_WALL.get(),


                MissingBlocks.BONE_STAIRS.get(),
                MissingBlocks.BONE_SLAB.get(),
                MissingBlocks.BONE_WALL.get(),


                MissingBlocks.DRIED_KELP_STAIRS.get(),
                MissingBlocks.DRIED_KELP_SLAB.get(),
                MissingBlocks.DRIED_KELP_WALL.get(),


                MissingBlocks.HAY_STAIRS.get(),
                MissingBlocks.HAY_SLAB.get(),
                MissingBlocks.HAY_WALL.get()

        );
        return super.getKnownBlocks().filter(holder -> !skip.contains(holder.value()));
    }
}
