package net.bijad79.milknchurn.recipe.builder;

import net.bijad79.milknchurn.block.entity.WoodenMilkMixerBlockEntity;
import net.bijad79.milknchurn.recipe.MilkMixingRecipe;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeUnlockAdvancementBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.ARGB;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import org.jspecify.annotations.Nullable;

public class MilkMixingRecipeBuilder implements RecipeBuilder {
    private final RecipeCategory category;
    private final ItemStackTemplate result;
    private final Ingredient milk;
    private final Ingredient flavor;
    private final RecipeUnlockAdvancementBuilder advancementBuilder = new RecipeUnlockAdvancementBuilder();
    private int liquidColor = WoodenMilkMixerBlockEntity.BASE_MILK_COLOR;
    
    private MilkMixingRecipeBuilder(RecipeCategory category, Ingredient milk, Ingredient flavor, ItemStackTemplate result) {
        this.category = category;
        this.milk = milk;
        this.flavor = flavor;
        this.result = result;
    }
    
    public static MilkMixingRecipeBuilder milkMixingRecipe(RecipeCategory category, Ingredient milk, Ingredient flavor, ItemLike result, int count) {
        return new MilkMixingRecipeBuilder(category, milk, flavor, new ItemStackTemplate(result.asItem(), count));
    }
    
    public static MilkMixingRecipeBuilder milkMixingRecipe(RecipeCategory category, Ingredient milk, Ingredient flavor, ItemLike result) {
        return new MilkMixingRecipeBuilder(category, milk, flavor, new ItemStackTemplate(result.asItem()));
    }
    
    public MilkMixingRecipeBuilder liquidColor(int liquidColor) {
        this.liquidColor = ARGB.opaque(liquidColor);
        return this;
    }
    
    @Override
    public MilkMixingRecipeBuilder unlockedBy(String name, Criterion<?> criterion) {
        advancementBuilder.unlockedBy(name, criterion);
        return this;
    }
    
    @Override
    public MilkMixingRecipeBuilder group(@Nullable String group) {
        return this;
    }
    
    @Override
    public ResourceKey<Recipe<?>> defaultId() {
        return RecipeBuilder.getDefaultRecipeId(result);
    }
    
    @Override
    public void save(RecipeOutput output, ResourceKey<Recipe<?>> id) {
        MilkMixingRecipe recipe = new MilkMixingRecipe(milk, flavor, result, liquidColor);
        output.accept(id, recipe, advancementBuilder.build(output, id, category));
    }
}