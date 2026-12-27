package com.honzicek1.blocksineeded.datagen;

import com.ametrinstudios.ametrin.data.provider.ExtendedRecipeProvider;
import com.honzicek1.blocksineeded.BlocksINeeded;
import net.minecraft.advancements.Advancement;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.crafting.Recipe;

import java.util.Map;
import java.util.stream.Stream;

public class ModRecipeProvider extends ExtendedRecipeProvider {
    public ModRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(BlocksINeeded.MODID, recipeOutput, advancementOutput, Map.of());
    }

    @Override
    protected void buildRecipes() {

    }
}
