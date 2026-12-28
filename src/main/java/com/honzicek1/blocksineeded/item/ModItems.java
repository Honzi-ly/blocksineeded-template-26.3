package com.honzicek1.blocksineeded.item;

import com.honzicek1.blocksineeded.BlocksINeeded;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(BlocksINeeded.MODID);





    public static ResourceKey<Item> getRK(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }

    public static final DeferredRegister.Items REGISTER = DeferredRegister.createItems(BlocksINeeded.MODID);

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
