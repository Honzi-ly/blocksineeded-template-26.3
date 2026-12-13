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


        dropSelf(MissingBlocks.NETHERRACK_STAIRS.get());
        add(MissingBlocks.NETHERRACK_SLAB.get(), this::createSlabItemTable);
        dropSelf(MissingBlocks.NETHERRACK_WALL.get());


    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return MissingBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }


}
