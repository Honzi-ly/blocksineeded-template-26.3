package com.honzicek1.blocksineeded.datagen;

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
        dropSelf(ModBlocks.CRACKED_TUFF_BRICKS.get());
        dropSelf(ModBlocks.CRACKED_TUFF_BRICK_STAIRS.get());
        add(ModBlocks.CRACKED_TUFF_BRICK_SLAB.get(), this::createSlabItemTable);
        dropSelf(ModBlocks.CRACKED_TUFF_BRICK_WALL.get());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }


}
