package com.honzicek1.blocksineeded.creativemodetab;

import com.honzicek1.blocksineeded.BlocksINeeded;
import com.honzicek1.blocksineeded.block.MissingBlocks;
import com.honzicek1.blocksineeded.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, BlocksINeeded.MODID);

    public static final Supplier<CreativeModeTab> BLOCKSINEEDED_TAB = CREATIVE_MODE_TABS.register("blocksineeded_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.CRACKED_TUFF_BRICKS.get()))
                    .title(Component.translatable("creativemodetab.blocksineeded.blocksineeded"))
                    .displayItems(((itemDisplayParameters, output) -> {


                        output.accept(ModBlocks.OAK_PILLAR);


                        output.accept(ModBlocks.SPRUCE_PILLAR);


                        output.accept(ModBlocks.BIRCH_PILLAR);


                        output.accept(ModBlocks.DARK_OAK_PILLAR);


                        output.accept(ModBlocks.ACACIA_PILLAR);


                        output.accept(ModBlocks.JUNGLE_PILLAR);


                        output.accept(ModBlocks.MANGROVE_PILLAR);


                        output.accept(ModBlocks.BAMBOO_PILLAR);


                        output.accept(ModBlocks.CHERRY_PILLAR);


                        output.accept(ModBlocks.PALE_OAK_PILLAR);


                        output.accept(ModBlocks.POPLAR_PILLAR);


                        output.accept(ModBlocks.CRIMSON_PILLAR);


                        output.accept(ModBlocks.WARPED_PILLAR);


                        output.accept(ModBlocks.CRACKED_RESIN_BRICKS);
                        output.accept(ModBlocks.CRACKED_RESIN_BRICK_STAIRS);
                        output.accept(ModBlocks.CRACKED_RESIN_BRICK_SLAB);
                        output.accept(ModBlocks.CRACKED_RESIN_BRICK_WALL);

                        output.accept(ModBlocks.RESIN_BRICK_PILLAR);


                        output.accept(ModBlocks.CRACKED_MUD_BRICKS);
                        output.accept(ModBlocks.CRACKED_MUD_BRICK_STAIRS);
                        output.accept(ModBlocks.CRACKED_MUD_BRICK_SLAB);
                        output.accept(ModBlocks.CRACKED_MUD_BRICK_WALL);

                        output.accept(ModBlocks.MUD_TILES);
                        output.accept(ModBlocks.MUD_TILE_STAIRS);
                        output.accept(ModBlocks.MUD_TILE_SLAB);
                        output.accept(ModBlocks.MUD_TILE_WALL);

                        output.accept(ModBlocks.CRACKED_MUD_TILES);
                        output.accept(ModBlocks.CRACKED_MUD_TILE_STAIRS);
                        output.accept(ModBlocks.CRACKED_MUD_TILE_SLAB);
                        output.accept(ModBlocks.CRACKED_MUD_TILE_WALL);

                        output.accept(ModBlocks.CHISELED_MUD_BRICKS);

                        output.accept(ModBlocks.MUD_PILLAR);


                        output.accept(ModBlocks.FLINT_BLOCK);
                        output.accept(ModBlocks.FLINT_STAIRS);
                        output.accept(ModBlocks.FLINT_SLAB);
                        output.accept(ModBlocks.FLINT_WALL);

                        output.accept(ModBlocks.POLISHED_FLINT);
                        output.accept(ModBlocks.POLISHED_FLINT_STAIRS);
                        output.accept(ModBlocks.POLISHED_FLINT_SLAB);
                        output.accept(ModBlocks.POLISHED_FLINT_WALL);
                        output.accept(ModBlocks.POLISHED_FLINT_BUTTON);
                        output.accept(ModBlocks.POLISHED_FLINT_PRESSURE_PLATE);

                        output.accept(ModBlocks.CHISELED_FLINT);

                        output.accept(ModBlocks.FLINT_BRICKS);
                        output.accept(ModBlocks.FLINT_BRICK_STAIRS);
                        output.accept(ModBlocks.FLINT_BRICK_SLAB);
                        output.accept(ModBlocks.FLINT_BRICK_WALL);

                        output.accept(ModBlocks.CRACKED_FLINT_BRICKS);
                        output.accept(ModBlocks.CRACKED_FLINT_BRICK_STAIRS);
                        output.accept(ModBlocks.CRACKED_FLINT_BRICK_SLAB);
                        output.accept(ModBlocks.CRACKED_FLINT_BRICK_WALL);

                        output.accept(ModBlocks.FLINT_TILES);
                        output.accept(ModBlocks.FLINT_TILE_STAIRS);
                        output.accept(ModBlocks.FLINT_TILE_SLAB);
                        output.accept(ModBlocks.FLINT_TILE_WALL);

                        output.accept(ModBlocks.CRACKED_FLINT_TILES);
                        output.accept(ModBlocks.CRACKED_FLINT_TILE_STAIRS);
                        output.accept(ModBlocks.CRACKED_FLINT_TILE_SLAB);
                        output.accept(ModBlocks.CRACKED_FLINT_TILE_WALL);

                        output.accept(ModBlocks.FLINT_PILLAR);


                        output.accept(ModBlocks.SANDSTONE_BRICKS);
                        output.accept(ModBlocks.SANDSTONE_BRICK_STAIRS);
                        output.accept(ModBlocks.SANDSTONE_BRICK_SLAB);
                        output.accept(ModBlocks.SANDSTONE_BRICK_WALL);

                        output.accept(ModBlocks.CRACKED_SANDSTONE_BRICKS);
                        output.accept(ModBlocks.CRACKED_SANDSTONE_BRICK_STAIRS);
                        output.accept(ModBlocks.CRACKED_SANDSTONE_BRICK_SLAB);
                        output.accept(ModBlocks.CRACKED_SANDSTONE_BRICK_WALL);

                        output.accept(ModBlocks.SANDSTONE_TILES);
                        output.accept(ModBlocks.SANDSTONE_TILE_STAIRS);
                        output.accept(ModBlocks.SANDSTONE_TILE_SLAB);
                        output.accept(ModBlocks.SANDSTONE_TILE_WALL);

                        output.accept(ModBlocks.CRACKED_SANDSTONE_TILES);
                        output.accept(ModBlocks.CRACKED_SANDSTONE_TILE_STAIRS);
                        output.accept(ModBlocks.CRACKED_SANDSTONE_TILE_SLAB);
                        output.accept(ModBlocks.CRACKED_SANDSTONE_TILE_WALL);

                        output.accept(ModBlocks.SANDSTONE_PILLAR);


                        output.accept(ModBlocks.RED_SANDSTONE_BRICKS);
                        output.accept(ModBlocks.RED_SANDSTONE_BRICK_STAIRS);
                        output.accept(ModBlocks.RED_SANDSTONE_BRICK_SLAB);
                        output.accept(ModBlocks.RED_SANDSTONE_BRICK_WALL);

                        output.accept(ModBlocks.CRACKED_RED_SANDSTONE_BRICKS);
                        output.accept(ModBlocks.CRACKED_RED_SANDSTONE_BRICK_STAIRS);
                        output.accept(ModBlocks.CRACKED_RED_SANDSTONE_BRICK_SLAB);
                        output.accept(ModBlocks.CRACKED_RED_SANDSTONE_BRICK_WALL);

                        output.accept(ModBlocks.RED_SANDSTONE_TILES);
                        output.accept(ModBlocks.RED_SANDSTONE_TILE_STAIRS);
                        output.accept(ModBlocks.RED_SANDSTONE_TILE_SLAB);
                        output.accept(ModBlocks.RED_SANDSTONE_TILE_WALL);

                        output.accept(ModBlocks.CRACKED_RED_SANDSTONE_TILES);
                        output.accept(ModBlocks.CRACKED_RED_SANDSTONE_TILE_STAIRS);
                        output.accept(ModBlocks.CRACKED_RED_SANDSTONE_TILE_SLAB);
                        output.accept(ModBlocks.CRACKED_RED_SANDSTONE_TILE_WALL);

                        output.accept(ModBlocks.RED_SANDSTONE_PILLAR);


                        output.accept(ModBlocks.STONE_TILES);
                        output.accept(ModBlocks.STONE_TILE_STAIRS);
                        output.accept(ModBlocks.STONE_TILE_SLAB);
                        output.accept(ModBlocks.STONE_TILE_WALL);

                        output.accept(ModBlocks.CRACKED_STONE_TILES);
                        output.accept(ModBlocks.CRACKED_STONE_TILE_STAIRS);
                        output.accept(ModBlocks.CRACKED_STONE_TILE_SLAB);
                        output.accept(ModBlocks.CRACKED_STONE_TILE_WALL);

                        output.accept(ModBlocks.STONE_PILLAR);


                        output.accept(ModBlocks.DEEPSLATE_PILLAR);

                        output.accept(ModBlocks.SMOOTH_DEEPSLATE);
                        output.accept(ModBlocks.SMOOTH_DEEPSLATE_STAIRS);
                        output.accept(ModBlocks.SMOOTH_DEEPSLATE_SLAB);
                        output.accept(ModBlocks.SMOOTH_DEEPSLATE_WALL);


                        output.accept(ModBlocks.CHISELED_GRANITE);

                        output.accept(ModBlocks.GRANITE_BRICKS);
                        output.accept(ModBlocks.GRANITE_BRICK_STAIRS);
                        output.accept(ModBlocks.GRANITE_BRICK_SLAB);
                        output.accept(ModBlocks.GRANITE_BRICK_WALL);

                        output.accept(ModBlocks.CRACKED_GRANITE_BRICKS);
                        output.accept(ModBlocks.CRACKED_GRANITE_BRICK_STAIRS);
                        output.accept(ModBlocks.CRACKED_GRANITE_BRICK_SLAB);
                        output.accept(ModBlocks.CRACKED_GRANITE_BRICK_WALL);

                        output.accept(ModBlocks.GRANITE_TILES);
                        output.accept(ModBlocks.GRANITE_TILE_STAIRS);
                        output.accept(ModBlocks.GRANITE_TILE_SLAB);
                        output.accept(ModBlocks.GRANITE_TILE_WALL);

                        output.accept(ModBlocks.CRACKED_GRANITE_TILES);
                        output.accept(ModBlocks.CRACKED_GRANITE_TILE_STAIRS);
                        output.accept(ModBlocks.CRACKED_GRANITE_TILE_SLAB);
                        output.accept(ModBlocks.CRACKED_GRANITE_TILE_WALL);

                        output.accept(ModBlocks.GRANITE_PILLAR);


                        output.accept(ModBlocks.CHISELED_DIORITE);

                        output.accept(ModBlocks.DIORITE_BRICKS);
                        output.accept(ModBlocks.DIORITE_BRICK_STAIRS);
                        output.accept(ModBlocks.DIORITE_BRICK_SLAB);
                        output.accept(ModBlocks.DIORITE_BRICK_WALL);

                        output.accept(ModBlocks.CRACKED_DIORITE_BRICKS);
                        output.accept(ModBlocks.CRACKED_DIORITE_BRICK_STAIRS);
                        output.accept(ModBlocks.CRACKED_DIORITE_BRICK_SLAB);
                        output.accept(ModBlocks.CRACKED_DIORITE_BRICK_WALL);

                        output.accept(ModBlocks.DIORITE_TILES);
                        output.accept(ModBlocks.DIORITE_TILE_STAIRS);
                        output.accept(ModBlocks.DIORITE_TILE_SLAB);
                        output.accept(ModBlocks.DIORITE_TILE_WALL);

                        output.accept(ModBlocks.CRACKED_DIORITE_TILES);
                        output.accept(ModBlocks.CRACKED_DIORITE_TILE_STAIRS);
                        output.accept(ModBlocks.CRACKED_DIORITE_TILE_SLAB);
                        output.accept(ModBlocks.CRACKED_DIORITE_TILE_WALL);

                        output.accept(ModBlocks.DIORITE_PILLAR);


                        output.accept(ModBlocks.CHISELED_ANDESITE);

                        output.accept(ModBlocks.ANDESITE_BRICKS);
                        output.accept(ModBlocks.ANDESITE_BRICK_STAIRS);
                        output.accept(ModBlocks.ANDESITE_BRICK_SLAB);
                        output.accept(ModBlocks.ANDESITE_BRICK_WALL);

                        output.accept(ModBlocks.CRACKED_ANDESITE_BRICKS);
                        output.accept(ModBlocks.CRACKED_ANDESITE_BRICK_STAIRS);
                        output.accept(ModBlocks.CRACKED_ANDESITE_BRICK_SLAB);
                        output.accept(ModBlocks.CRACKED_ANDESITE_BRICK_WALL);

                        output.accept(ModBlocks.ANDESITE_TILES);
                        output.accept(ModBlocks.ANDESITE_TILE_STAIRS);
                        output.accept(ModBlocks.ANDESITE_TILE_SLAB);
                        output.accept(ModBlocks.ANDESITE_TILE_WALL);

                        output.accept(ModBlocks.CRACKED_ANDESITE_TILES);
                        output.accept(ModBlocks.CRACKED_ANDESITE_TILE_STAIRS);
                        output.accept(ModBlocks.CRACKED_ANDESITE_TILE_SLAB);
                        output.accept(ModBlocks.CRACKED_ANDESITE_TILE_WALL);

                        output.accept(ModBlocks.ANDESITE_PILLAR);


                        output.accept(ModBlocks.CRACKED_TUFF_BRICKS);
                        output.accept(ModBlocks.CRACKED_TUFF_BRICK_STAIRS);
                        output.accept(ModBlocks.CRACKED_TUFF_BRICK_SLAB);
                        output.accept(ModBlocks.CRACKED_TUFF_BRICK_WALL);

                        output.accept(ModBlocks.TUFF_TILES);
                        output.accept(ModBlocks.TUFF_TILE_STAIRS);
                        output.accept(ModBlocks.TUFF_TILE_SLAB);
                        output.accept(ModBlocks.TUFF_TILE_WALL);

                        output.accept(ModBlocks.CRACKED_TUFF_TILES);
                        output.accept(ModBlocks.CRACKED_TUFF_TILE_STAIRS);
                        output.accept(ModBlocks.CRACKED_TUFF_TILE_SLAB);
                        output.accept(ModBlocks.CRACKED_TUFF_TILE_WALL);

                        output.accept(ModBlocks.TUFF_PILLAR);


                        output.accept(ModBlocks.POLISHED_DRIPSTONE);
                        output.accept(ModBlocks.POLISHED_DRIPSTONE_STAIRS);
                        output.accept(ModBlocks.POLISHED_DRIPSTONE_SLAB);
                        output.accept(ModBlocks.POLISHED_DRIPSTONE_WALL);
                        output.accept(ModBlocks.POLISHED_DRIPSTONE_BUTTON);
                        output.accept(ModBlocks.POLISHED_DRIPSTONE_PRESSURE_PLATE);

                        output.accept(ModBlocks.CHISELED_DRIPSTONE);

                        output.accept(ModBlocks.DRIPSTONE_BRICKS);
                        output.accept(ModBlocks.DRIPSTONE_BRICK_STAIRS);
                        output.accept(ModBlocks.DRIPSTONE_BRICK_SLAB);
                        output.accept(ModBlocks.DRIPSTONE_BRICK_WALL);

                        output.accept(ModBlocks.CRACKED_DRIPSTONE_BRICKS);
                        output.accept(ModBlocks.CRACKED_DRIPSTONE_BRICK_STAIRS);
                        output.accept(ModBlocks.CRACKED_DRIPSTONE_BRICK_SLAB);
                        output.accept(ModBlocks.CRACKED_DRIPSTONE_BRICK_WALL);

                        output.accept(ModBlocks.DRIPSTONE_TILES);
                        output.accept(ModBlocks.DRIPSTONE_TILE_STAIRS);
                        output.accept(ModBlocks.DRIPSTONE_TILE_SLAB);
                        output.accept(ModBlocks.DRIPSTONE_TILE_WALL);

                        output.accept(ModBlocks.CRACKED_DRIPSTONE_TILES);
                        output.accept(ModBlocks.CRACKED_DRIPSTONE_TILE_STAIRS);
                        output.accept(ModBlocks.CRACKED_DRIPSTONE_TILE_SLAB);
                        output.accept(ModBlocks.CRACKED_DRIPSTONE_TILE_WALL);

                        output.accept(ModBlocks.DRIPSTONE_PILLAR);


                        output.accept(ModBlocks.CRACKED_SULFUR_BRICKS);
                        output.accept(ModBlocks.CRACKED_SULFUR_BRICK_STAIRS);
                        output.accept(ModBlocks.CRACKED_SULFUR_BRICK_SLAB);
                        output.accept(ModBlocks.CRACKED_SULFUR_BRICK_WALL);

                        output.accept(ModBlocks.SULFUR_TILES);
                        output.accept(ModBlocks.SULFUR_TILE_STAIRS);
                        output.accept(ModBlocks.SULFUR_TILE_SLAB);
                        output.accept(ModBlocks.SULFUR_TILE_WALL);

                        output.accept(ModBlocks.CRACKED_SULFUR_TILES);
                        output.accept(ModBlocks.CRACKED_SULFUR_TILE_STAIRS);
                        output.accept(ModBlocks.CRACKED_SULFUR_TILE_SLAB);
                        output.accept(ModBlocks.CRACKED_SULFUR_TILE_WALL);

                        output.accept(ModBlocks.SULFUR_PILLAR);


                        output.accept(ModBlocks.CRACKED_CINNABAR_BRICKS);
                        output.accept(ModBlocks.CRACKED_CINNABAR_BRICK_STAIRS);
                        output.accept(ModBlocks.CRACKED_CINNABAR_BRICK_SLAB);
                        output.accept(ModBlocks.CRACKED_CINNABAR_BRICK_WALL);

                        output.accept(ModBlocks.CINNABAR_TILES);
                        output.accept(ModBlocks.CINNABAR_TILE_STAIRS);
                        output.accept(ModBlocks.CINNABAR_TILE_SLAB);
                        output.accept(ModBlocks.CINNABAR_TILE_WALL);

                        output.accept(ModBlocks.CRACKED_CINNABAR_TILES);
                        output.accept(ModBlocks.CRACKED_CINNABAR_TILE_STAIRS);
                        output.accept(ModBlocks.CRACKED_CINNABAR_TILE_SLAB);
                        output.accept(ModBlocks.CRACKED_CINNABAR_TILE_WALL);

                        output.accept(ModBlocks.CINNABAR_PILLAR);


                        output.accept(ModBlocks.NETHER_BRICK_PILLAR);


                        output.accept(ModBlocks.CRACKED_RED_NETHER_BRICKS);
                        output.accept(ModBlocks.CRACKED_RED_NETHER_BRICK_STAIRS);
                        output.accept(ModBlocks.CRACKED_RED_NETHER_BRICK_SLAB);
                        output.accept(ModBlocks.CRACKED_RED_NETHER_BRICK_WALL);

                        output.accept(ModBlocks.RED_NETHER_BRICK_PILLAR);

                        output.accept(ModBlocks.CHISELED_RED_NETHER_BRICKS);


                        output.accept(ModBlocks.POLISHED_BLACKSTONE_TILES);
                        output.accept(ModBlocks.POLISHED_BLACKSTONE_TILE_STAIRS);
                        output.accept(ModBlocks.POLISHED_BLACKSTONE_TILE_SLAB);
                        output.accept(ModBlocks.POLISHED_BLACKSTONE_TILE_WALL);

                        output.accept(ModBlocks.CRACKED_POLISHED_BLACKSTONE_TILES);
                        output.accept(ModBlocks.CRACKED_POLISHED_BLACKSTONE_TILE_STAIRS);
                        output.accept(ModBlocks.CRACKED_POLISHED_BLACKSTONE_TILE_SLAB);
                        output.accept(ModBlocks.CRACKED_POLISHED_BLACKSTONE_TILE_WALL);

                        output.accept(ModBlocks.POLISHED_BLACKSTONE_PILLAR);


                        output.accept(ModBlocks.POLISHED_END_STONE);
                        output.accept(ModBlocks.POLISHED_END_STONE_STAIRS);
                        output.accept(ModBlocks.POLISHED_END_STONE_SLAB);
                        output.accept(ModBlocks.POLISHED_END_STONE_WALL);
                        output.accept(ModBlocks.POLISHED_END_STONE_BUTTON);
                        output.accept(ModBlocks.POLISHED_END_STONE_PRESSURE_PLATE);

                        output.accept(ModBlocks.CRACKED_END_STONE_BRICKS);
                        output.accept(ModBlocks.CRACKED_END_STONE_BRICK_STAIRS);
                        output.accept(ModBlocks.CRACKED_END_STONE_BRICK_SLAB);
                        output.accept(ModBlocks.CRACKED_END_STONE_BRICK_WALL);

                        output.accept(ModBlocks.END_STONE_TILES);
                        output.accept(ModBlocks.END_STONE_TILE_STAIRS);
                        output.accept(ModBlocks.END_STONE_TILE_SLAB);
                        output.accept(ModBlocks.END_STONE_TILE_WALL);

                        output.accept(ModBlocks.CRACKED_END_STONE_TILES);
                        output.accept(ModBlocks.CRACKED_END_STONE_TILE_STAIRS);
                        output.accept(ModBlocks.CRACKED_END_STONE_TILE_SLAB);
                        output.accept(ModBlocks.CRACKED_END_STONE_TILE_WALL);

                        output.accept(ModBlocks.CHISELED_END_STONE_BRICKS);

                        output.accept(ModBlocks.END_STONE_PILLAR);


                        output.accept(ModBlocks.CHISELED_PURPUR);

                        output.accept(ModBlocks.PURPUR_TILES);
                        output.accept(ModBlocks.PURPUR_TILE_STAIRS);
                        output.accept(ModBlocks.PURPUR_TILE_SLAB);
                        output.accept(ModBlocks.PURPUR_TILE_WALL);

                        output.accept(ModBlocks.CRACKED_PURPUR_TILES);
                        output.accept(ModBlocks.CRACKED_PURPUR_TILE_STAIRS);
                        output.accept(ModBlocks.CRACKED_PURPUR_TILE_SLAB);
                        output.accept(ModBlocks.CRACKED_PURPUR_TILE_WALL);


                        output.accept(ModBlocks.CRACKED_QUARTZ_BRICKS);
                        output.accept(ModBlocks.CRACKED_QUARTZ_BRICK_STAIRS);
                        output.accept(ModBlocks.CRACKED_QUARTZ_BRICK_SLAB);
                        output.accept(ModBlocks.CRACKED_QUARTZ_BRICK_WALL);

                        output.accept(ModBlocks.QUARTZ_TILES);
                        output.accept(ModBlocks.QUARTZ_TILE_STAIRS);
                        output.accept(ModBlocks.QUARTZ_TILE_SLAB);
                        output.accept(ModBlocks.QUARTZ_TILE_WALL);

                        output.accept(ModBlocks.CRACKED_QUARTZ_TILES);
                        output.accept(ModBlocks.CRACKED_QUARTZ_TILE_STAIRS);
                        output.accept(ModBlocks.CRACKED_QUARTZ_TILE_SLAB);
                        output.accept(ModBlocks.CRACKED_QUARTZ_TILE_WALL);

                    }))
                    .build());

    public static final Supplier<CreativeModeTab> MISSINGBLOCKSINEEDED_TAB = CREATIVE_MODE_TABS.register("missingblocksineeded_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(MissingBlocks.NETHERRACK_STAIRS.get()))
                    .title(Component.translatable("creativemodetab.blocksineeded.missingblocksineeded"))
                    .displayItems(((itemDisplayParameters, output) -> {


                        output.accept(MissingBlocks.STONE_WALL);


                        output.accept(MissingBlocks.SMOOTH_STONE_STAIRS);
                        output.accept(MissingBlocks.SMOOTH_STONE_WALL);


                        output.accept(MissingBlocks.CRACKED_STONE_BRICK_STAIRS);
                        output.accept(MissingBlocks.CRACKED_STONE_BRICK_SLAB);
                        output.accept(MissingBlocks.CRACKED_STONE_BRICK_WALL);


                        output.accept(MissingBlocks.POLISHED_GRANITE_WALL);
                        output.accept(MissingBlocks.POLISHED_GRANITE_BUTTON);
                        output.accept(MissingBlocks.POLISHED_GRANITE_PRESSURE_PLATE);


                        output.accept(MissingBlocks.POLISHED_DIORITE_WALL);
                        output.accept(MissingBlocks.POLISHED_DIORITE_BUTTON);
                        output.accept(MissingBlocks.POLISHED_DIORITE_PRESSURE_PLATE);


                        output.accept(MissingBlocks.POLISHED_ANDESITE_WALL);
                        output.accept(MissingBlocks.POLISHED_ANDESITE_BUTTON);
                        output.accept(MissingBlocks.POLISHED_ANDESITE_PRESSURE_PLATE);


                        output.accept(MissingBlocks.DEEPSLATE_STAIRS);
                        output.accept(MissingBlocks.DEEPSLATE_SLAB);
                        output.accept(MissingBlocks.DEEPSLATE_WALL);

                        output.accept(MissingBlocks.POLISHED_DEEPSLATE_BUTTON);
                        output.accept(MissingBlocks.POLISHED_DEEPSLATE_PRESSURE_PLATE);

                        output.accept(MissingBlocks.CRACKED_DEEPSLATE_BRICK_STAIRS);
                        output.accept(MissingBlocks.CRACKED_DEEPSLATE_BRICK_SLAB);
                        output.accept(MissingBlocks.CRACKED_DEEPSLATE_BRICK_WALL);

                        output.accept(MissingBlocks.CRACKED_DEEPSLATE_TILE_STAIRS);
                        output.accept(MissingBlocks.CRACKED_DEEPSLATE_TILE_SLAB);
                        output.accept(MissingBlocks.CRACKED_DEEPSLATE_TILE_WALL);


                        output.accept(MissingBlocks.POLISHED_TUFF_BUTTON);
                        output.accept(MissingBlocks.POLISHED_TUFF_PRESSURE_PLATE);


                        output.accept(MissingBlocks.RESIN_BRICK_BUTTON);
                        output.accept(MissingBlocks.RESIN_BRICK_PRESSURE_PLATE);


                        output.accept(MissingBlocks.POLISHED_SULFUR_BUTTON);
                        output.accept(MissingBlocks.POLISHED_SULFUR_PRESSURE_PLATE);


                        output.accept(MissingBlocks.POLISHED_CINNABAR_BUTTON);
                        output.accept(MissingBlocks.POLISHED_CINNABAR_PRESSURE_PLATE);


                        output.accept(MissingBlocks.PACKED_MUD_STAIRS);
                        output.accept(MissingBlocks.PACKED_MUD_SLAB);
                        output.accept(MissingBlocks.PACKED_MUD_WALL);


                        output.accept(MissingBlocks.SANDSTONE_BUTTON);
                        output.accept(MissingBlocks.SANDSTONE_PRESSURE_PLATE);

                        output.accept(MissingBlocks.SMOOTH_SANDSTONE_WALL);

                        output.accept(MissingBlocks.CUT_SANDSTONE_STAIRS);
                        output.accept(MissingBlocks.CUT_SANDSTONE_WALL);


                        output.accept(MissingBlocks.RED_SANDSTONE_BUTTON);
                        output.accept(MissingBlocks.RED_SANDSTONE_PRESSURE_PLATE);

                        output.accept(MissingBlocks.SMOOTH_RED_SANDSTONE_WALL);

                        output.accept(MissingBlocks.CUT_RED_SANDSTONE_STAIRS);
                        output.accept(MissingBlocks.CUT_RED_SANDSTONE_WALL);


                        output.accept(MissingBlocks.PRISMARINE_BRICK_WALL);
                        output.accept(MissingBlocks.PRISMARINE_BRICK_BUTTON);
                        output.accept(MissingBlocks.PRISMARINE_BRICK_PRESSURE_PLATE);

                        output.accept(MissingBlocks.DARK_PRISMARINE_WALL);


                        output.accept(MissingBlocks.NETHERRACK_STAIRS);
                        output.accept(MissingBlocks.NETHERRACK_SLAB);
                        output.accept(MissingBlocks.NETHERRACK_WALL);


                        output.accept(MissingBlocks.NETHER_BRICK_BUTTON);
                        output.accept(MissingBlocks.NETHER_BRICK_PRESSURE_PLATE);

                        output.accept(MissingBlocks.CRACKED_NETHER_BRICK_STAIRS);
                        output.accept(MissingBlocks.CRACKED_NETHER_BRICK_SLAB);
                        output.accept(MissingBlocks.CRACKED_NETHER_BRICK_WALL);


                        output.accept(MissingBlocks.RED_NETHER_BRICK_FENCE);
                        output.accept(MissingBlocks.RED_NETHER_BRICK_BUTTON);
                        output.accept(MissingBlocks.RED_NETHER_BRICK_PRESSURE_PLATE);


                        output.accept(MissingBlocks.BASALT_STAIRS);
                        output.accept(MissingBlocks.BASALT_SLAB);
                        output.accept(MissingBlocks.BASALT_WALL);

                        output.accept(MissingBlocks.SMOOTH_BASALT_STAIRS);
                        output.accept(MissingBlocks.SMOOTH_BASALT_SLAB);
                        output.accept(MissingBlocks.SMOOTH_BASALT_WALL);
                        output.accept(MissingBlocks.SMOOTH_BASALT_BUTTON);
                        output.accept(MissingBlocks.SMOOTH_BASALT_PRESSURE_PLATE);

                        output.accept(MissingBlocks.POLISHED_BASALT_STAIRS);
                        output.accept(MissingBlocks.POLISHED_BASALT_SLAB);
                        output.accept(MissingBlocks.POLISHED_BASALT_WALL);


                        output.accept(MissingBlocks.CRACKED_POLISHED_BLACKSTONE_BRICK_STAIRS);
                        output.accept(MissingBlocks.CRACKED_POLISHED_BLACKSTONE_BRICK_SLAB);
                        output.accept(MissingBlocks.CRACKED_POLISHED_BLACKSTONE_BRICK_WALL);


                        output.accept(MissingBlocks.GILDED_BLACKSTONE_STAIRS);
                        output.accept(MissingBlocks.GILDED_BLACKSTONE_SLAB);
                        output.accept(MissingBlocks.GILDED_BLACKSTONE_WALL);


                        output.accept(MissingBlocks.END_STONE_STAIRS);
                        output.accept(MissingBlocks.END_STONE_SLAB);
                        output.accept(MissingBlocks.END_STONE_WALL);


                        output.accept(MissingBlocks.PURPUR_WALL);
                        output.accept(MissingBlocks.PURPUR_BUTTON);
                        output.accept(MissingBlocks.PURPUR_PRESSURE_PLATE);


                        output.accept(MissingBlocks.AMETHYST_STAIRS);
                        output.accept(MissingBlocks.AMETHYST_SLAB);
                        output.accept(MissingBlocks.AMETHYST_WALL);


                        output.accept(MissingBlocks.QUARTZ_WALL);
                        output.accept(MissingBlocks.QUARTZ_BUTTON);
                        output.accept(MissingBlocks.QUARTZ_PRESSURE_PLATE);


                        output.accept(MissingBlocks.QUARTZ_BRICK_STAIRS);
                        output.accept(MissingBlocks.QUARTZ_BRICK_SLAB);
                        output.accept(MissingBlocks.QUARTZ_BRICK_WALL);


                        output.accept(MissingBlocks.SMOOTH_QUARTZ_WALL);


                        output.accept(MissingBlocks.IRON_BUTTON);
                        output.accept(MissingBlocks.IRON_GRATE);


                        output.accept(MissingBlocks.GOLD_BUTTON);
                        output.accept(MissingBlocks.GOLD_BARS);
                        output.accept(MissingBlocks.GOLD_CHAIN);
                        output.accept(MissingBlocks.GOLD_GRATE);


                        output.accept(MissingBlocks.WOOL_WALL.white());     output.accept(MissingBlocks.WOOL_WALL.lightGray());
                        output.accept(MissingBlocks.WOOL_WALL.gray());      output.accept(MissingBlocks.WOOL_WALL.black());
                        output.accept(MissingBlocks.WOOL_WALL.brown());     output.accept(MissingBlocks.WOOL_WALL.red());
                        output.accept(MissingBlocks.WOOL_WALL.orange());    output.accept(MissingBlocks.WOOL_WALL.yellow());
                        output.accept(MissingBlocks.WOOL_WALL.lime());      output.accept(MissingBlocks.WOOL_WALL.green());
                        output.accept(MissingBlocks.WOOL_WALL.cyan());      output.accept(MissingBlocks.WOOL_WALL.lightBlue());
                        output.accept(MissingBlocks.WOOL_WALL.blue());      output.accept(MissingBlocks.WOOL_WALL.purple());
                        output.accept(MissingBlocks.WOOL_WALL.magenta());   output.accept(MissingBlocks.WOOL_WALL.pink());


                        output.accept(MissingBlocks.TERRACOTTA_STAIRS);
                        output.accept(MissingBlocks.TERRACOTTA_SLAB);
                        output.accept(MissingBlocks.TERRACOTTA_WALL);
                        output.accept(MissingBlocks.TERRACOTTA_BUTTON);
                        output.accept(MissingBlocks.TERRACOTTA_PRESSURE_PLATE);


                        output.accept(MissingBlocks.DIRT_STAIRS);
                        output.accept(MissingBlocks.DIRT_SLAB);
                        output.accept(MissingBlocks.DIRT_WALL);

                        output.accept(MissingBlocks.COARSE_DIRT_STAIRS);
                        output.accept(MissingBlocks.COARSE_DIRT_SLAB);
                        output.accept(MissingBlocks.COARSE_DIRT_WALL);

                        output.accept(MissingBlocks.ROOTED_DIRT_STAIRS);
                        output.accept(MissingBlocks.ROOTED_DIRT_SLAB);
                        output.accept(MissingBlocks.ROOTED_DIRT_WALL);


                        output.accept(MissingBlocks.MUD_STAIRS);
                        output.accept(MissingBlocks.MUD_SLAB);
                        output.accept(MissingBlocks.MUD_WALL);


                        output.accept(MissingBlocks.CLAY_STAIRS);
                        output.accept(MissingBlocks.CLAY_SLAB);
                        output.accept(MissingBlocks.CLAY_WALL);


                        output.accept(MissingBlocks.PACKED_ICE_STAIRS);
                        output.accept(MissingBlocks.PACKED_ICE_SLAB);
                        output.accept(MissingBlocks.PACKED_ICE_WALL);

                        output.accept(MissingBlocks.BLUE_ICE_STAIRS);
                        output.accept(MissingBlocks.BLUE_ICE_SLAB);
                        output.accept(MissingBlocks.BLUE_ICE_WALL);


                        output.accept(MissingBlocks.SNOW_STAIRS);
                        output.accept(MissingBlocks.SNOW_SLAB);
                        output.accept(MissingBlocks.SNOW_WALL);


                        output.accept(MissingBlocks.DRIPSTONE_STAIRS);
                        output.accept(MissingBlocks.DRIPSTONE_SLAB);
                        output.accept(MissingBlocks.DRIPSTONE_WALL);


                        output.accept(MissingBlocks.MAGMA_STAIRS);
                        output.accept(MissingBlocks.MAGMA_SLAB);
                        output.accept(MissingBlocks.MAGMA_WALL);


                        output.accept(MissingBlocks.OBSIDIAN_STAIRS);
                        output.accept(MissingBlocks.OBSIDIAN_SLAB);
                        output.accept(MissingBlocks.OBSIDIAN_WALL);

                        output.accept(MissingBlocks.CRYING_OBSIDIAN_STAIRS);
                        output.accept(MissingBlocks.CRYING_OBSIDIAN_SLAB);
                        output.accept(MissingBlocks.CRYING_OBSIDIAN_WALL);


                        output.accept(MissingBlocks.SOUL_SAND_STAIRS);
                        output.accept(MissingBlocks.SOUL_SAND_SLAB);
                        output.accept(MissingBlocks.SOUL_SAND_WALL);


                        output.accept(MissingBlocks.SOUL_SOIL_STAIRS);
                        output.accept(MissingBlocks.SOUL_SOIL_SLAB);
                        output.accept(MissingBlocks.SOUL_SOIL_WALL);


                        output.accept(MissingBlocks.BONE_STAIRS);
                        output.accept(MissingBlocks.BONE_SLAB);
                        output.accept(MissingBlocks.BONE_WALL);


                        output.accept(MissingBlocks.GLOWSTONE_STAIRS);
                        output.accept(MissingBlocks.GLOWSTONE_SLAB);
                        output.accept(MissingBlocks.GLOWSTONE_WALL);


                        output.accept(MissingBlocks.DRIED_KELP_STAIRS);
                        output.accept(MissingBlocks.DRIED_KELP_SLAB);
                        output.accept(MissingBlocks.DRIED_KELP_WALL);


                        output.accept(MissingBlocks.HAY_STAIRS);
                        output.accept(MissingBlocks.HAY_SLAB);
                        output.accept(MissingBlocks.HAY_WALL);


                        output.accept(MissingBlocks.HONEYCOMB_STAIRS);
                        output.accept(MissingBlocks.HONEYCOMB_SLAB);
                        output.accept(MissingBlocks.HONEYCOMB_WALL);


                        output.accept(MissingBlocks.RESIN_STAIRS);
                        output.accept(MissingBlocks.RESIN_SLAB);
                        output.accept(MissingBlocks.RESIN_WALL);


                        output.accept(MissingBlocks.SCULK_STAIRS);
                        output.accept(MissingBlocks.SCULK_SLAB);
                        output.accept(MissingBlocks.SCULK_WALL);


                    }))
                    .build());




    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
