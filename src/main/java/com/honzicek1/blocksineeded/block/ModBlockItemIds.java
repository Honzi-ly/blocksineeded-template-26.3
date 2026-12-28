package com.honzicek1.blocksineeded.block;

import com.honzicek1.blocksineeded.BlocksINeeded;
import net.minecraft.references.BlockItemId;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ColorCollection;
import net.neoforged.neoforge.registries.DeferredBlock;

public class ModBlockItemIds {

    public static final ColorCollection<BlockItemId> WOOL_WALL = ColorCollection.prefixWithColor(ColorCollection.create("wool_wall")).map(ModBlockItemIds::create);
    /*public static final ColorCollection<BlockItemId> CONCRETE_WALL = ColorCollection.prefixWithColor(ColorCollection.create("concrete_wall")).map(ModBlockItemIds::create);

    public static final ColorCollection<BlockItemId> DYED_TERRACOTTA_STAIRS = ColorCollection.prefixWithColor(ColorCollection.create("terracotta_stairs")).map(ModBlockItemIds::create);
    public static final ColorCollection<BlockItemId> DYED_TERRACOTTA_SLAB = ColorCollection.prefixWithColor(ColorCollection.create("terracotta_slab")).map(ModBlockItemIds::create);
    public static final ColorCollection<BlockItemId> DYED_TERRACOTTA_WALL = ColorCollection.prefixWithColor(ColorCollection.create("terracotta_wall")).map(ModBlockItemIds::create);
    public static final ColorCollection<BlockItemId> GLAZED_TERRACOTTA_STAIRS = ColorCollection.prefixWithColor(ColorCollection.create("glazed_terracotta_stairs")).map(ModBlockItemIds::create);
    public static final ColorCollection<BlockItemId> GLAZED_TERRACOTTA_SLAB = ColorCollection.prefixWithColor(ColorCollection.create("glazed_terracotta_slab")).map(ModBlockItemIds::create);
    public static final ColorCollection<BlockItemId> GLAZED_TERRACOTTA_WALL = ColorCollection.prefixWithColor(ColorCollection.create("glazed_terracotta_wall")).map(ModBlockItemIds::create);*/

    static BlockItemId create(String name) {
        var id = BlocksINeeded.locate(name);
        return BlockItemId.create(id, id);
    }

    static BlockItemId create(DeferredBlock<? extends Block> block) {
        return BlockItemId.create(block.getId(), block.getId());
    }
}
