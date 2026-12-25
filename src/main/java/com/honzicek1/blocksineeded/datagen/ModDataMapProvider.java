package com.honzicek1.blocksineeded.datagen;

import com.honzicek1.blocksineeded.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.FireBlock;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.Flammable;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

import java.util.concurrent.CompletableFuture;

public class ModDataMapProvider extends DataMapProvider {
    /**
     * Create a new provider.
     *
     * @param packOutput     the output location
     * @param lookupProvider a {@linkplain CompletableFuture} supplying the registries
     */
    public ModDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
        builder (NeoForgeDataMaps.FLAMMABLE)
                .add(ModBlocks.getRK(ModBlocks.ACACIA_PILLAR.get()), new Flammable(FireBlock.IGNITE_HARD, FireBlock.BURN_HARD), true)
                .add(ModBlocks.getRK(ModBlocks.BAMBOO_PILLAR.get()), new Flammable(FireBlock.IGNITE_HARD, FireBlock.BURN_HARD), true)
                .add(ModBlocks.getRK(ModBlocks.BIRCH_PILLAR.get()), new Flammable(FireBlock.IGNITE_HARD, FireBlock.BURN_HARD), true)
                .add(ModBlocks.getRK(ModBlocks.CHERRY_PILLAR.get()), new Flammable(FireBlock.IGNITE_HARD, FireBlock.BURN_HARD), true)
                .add(ModBlocks.getRK(ModBlocks.DARK_OAK_PILLAR.get()), new Flammable(FireBlock.IGNITE_HARD, FireBlock.BURN_HARD), true)
                .add(ModBlocks.getRK(ModBlocks.JUNGLE_PILLAR.get()), new Flammable(FireBlock.IGNITE_HARD, FireBlock.BURN_HARD), true)
                .add(ModBlocks.getRK(ModBlocks.MANGROVE_PILLAR.get()), new Flammable(FireBlock.IGNITE_HARD, FireBlock.BURN_HARD), true)
                .add(ModBlocks.getRK(ModBlocks.OAK_PILLAR.get()), new Flammable(FireBlock.IGNITE_HARD, FireBlock.BURN_HARD), true)
                .add(ModBlocks.getRK(ModBlocks.PALE_OAK_PILLAR.get()), new Flammable(FireBlock.IGNITE_HARD, FireBlock.BURN_HARD), true)
                .add(ModBlocks.getRK(ModBlocks.POPLAR_PILLAR.get()), new Flammable(FireBlock.IGNITE_HARD, FireBlock.BURN_HARD), true)
                .add(ModBlocks.getRK(ModBlocks.SPRUCE_PILLAR.get()), new Flammable(FireBlock.IGNITE_HARD, FireBlock.BURN_HARD), true);
    }
}
