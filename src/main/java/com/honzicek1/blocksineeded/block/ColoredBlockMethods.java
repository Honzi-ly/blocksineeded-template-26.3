package com.honzicek1.blocksineeded.block;

import net.minecraft.world.level.block.Block;
import com.honzicek1.blocksineeded.block.ModBlocks;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.function.Consumer;
import java.util.function.Function;

public class ColoredBlockMethods {









    public static void registerColoredVariantsOf (DeferredBlock<Block> whiteVariantOfBlock, boolean hasNonColoredVariant  ) {


        /*Consumer<DeferredBlock<Block>> registerColored = (whiteVariantOfBlock) -> {

        };


        /*public static final DeferredBlock<Block> WARPED_PILLAR = ModBlocks.register("warped_pillar",
                block_properties -> new RotatedPillarBlock(block_properties
                        .mapColor(MapColor.WARPED_STEM)
                        .instrument(NoteBlockInstrument.BASS)
                        .strength(2.0F, 3.0F)
                        .sound(SoundType.NETHER_WOOD)
                ), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS), item_properties -> item_properties
                        .useBlockDescriptionPrefix()
        );*/
    }


















}
