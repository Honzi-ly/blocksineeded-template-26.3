package com.honzicek1.blocksineeded;

import com.honzicek1.blocksineeded.datagen.MissingBlockLootTableProvider;
import com.honzicek1.blocksineeded.datagen.ModBlockLootTableProvider;
import com.honzicek1.blocksineeded.datagen.ModDataMapProvider;
import com.honzicek1.blocksineeded.datagen.ModModelProvider;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = BlocksINeeded.MODID)
public class BlocksINeededDataGen {

    @SubscribeEvent
    public static void GatherDataRegistryEntries(GatherDataRegistryEntriesEvent event) {

        event.lootTable(new LootTableProvider.SubProviderEntry(ModBlockLootTableProvider::new, LootContextParamSets.BLOCK));
        event.lootTable(new LootTableProvider.SubProviderEntry(MissingBlockLootTableProvider::new, LootContextParamSets.BLOCK));

        /*
        generator.addProvider(true, new LootTableProvider(packOutput, Collections.emptySet(),

        List.of(
                new LootTableProvider.SubProviderEntry(ModBlockLootTableProvider::new, LootContextParamSets.BLOCK)
        ), lookupProvider));

         */

    }


    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();

    generator.addProvider(true, new ModModelProvider(packOutput));
        event.createProvider(ModDataMapProvider::new);
    }
}
