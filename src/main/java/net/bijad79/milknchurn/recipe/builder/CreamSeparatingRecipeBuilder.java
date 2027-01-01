package net.bijad79.milknchurn.recipe.builder;

import net.bijad79.milknchurn.recipe.CreamSeparatingRecipe;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeUnlockAdvancementBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

public class CreamSeparatingRecipeBuilder implements RecipeBuilder {
    private final RecipeCategory category;
    private final Ingredient milk;
    private final int milkCount;
    private final ItemStackTemplate result;
    private int emptyBottleCount = 0;
    private Optional<ItemStackTemplate> secondaryOutput = Optional.empty();
    private int manualTime = CreamSeparatingRecipe.DEFAULT_MANUAL_TIME;
    private int autoTime = CreamSeparatingRecipe.DEFAULT_AUTO_TIME;
    private final RecipeUnlockAdvancementBuilder advancementBuilder = new RecipeUnlockAdvancementBuilder();
    
    public CreamSeparatingRecipeBuilder(RecipeCategory category, Ingredient milk, int milkCount, ItemStackTemplate result) {
        this.category = category;
        this.milk = milk;
        this.milkCount = milkCount;
        this.result = result;
    }
    
    public static CreamSeparatingRecipeBuilder creamSeparating(RecipeCategory category, Ingredient milk, int milkCount, ItemLike result, int outputCount) {
        return new CreamSeparatingRecipeBuilder(category, milk, milkCount, new ItemStackTemplate(result.asItem(), outputCount));
    }
    
    public static CreamSeparatingRecipeBuilder creamSeparating(RecipeCategory category, Ingredient milk, int milkCount, ItemLike result) {
        return new CreamSeparatingRecipeBuilder(category, milk, milkCount, new ItemStackTemplate(result.asItem()));
    }
    
    public CreamSeparatingRecipeBuilder emptyBottles(int emptyBottleCount) {
        this.emptyBottleCount = emptyBottleCount;
        return this;
    }
    
    public CreamSeparatingRecipeBuilder secondaryOutput(ItemLike item, int count) {
        this.secondaryOutput = Optional.of(new ItemStackTemplate(item.asItem(), count));
        return this;
    }
    
    public CreamSeparatingRecipeBuilder secondaryOutput(ItemLike item) {
        return secondaryOutput(item, 1);
    }
    
    public CreamSeparatingRecipeBuilder manualTime(int manualTime) {
        this.manualTime = manualTime;
        return this;
    }
    
    public CreamSeparatingRecipeBuilder autoTime(int autoTime) {
        this.autoTime = autoTime;
        return this;
    }
    
    @Override
    public RecipeBuilder unlockedBy(String name, Criterion<?> criterion) {
        advancementBuilder.unlockedBy(name, criterion);
        return this;
    }
    
    @Override
    public RecipeBuilder group(@Nullable String group) {
        return this;
    }
    
    @Override
    public @Nullable ResourceKey<Recipe<?>> defaultId() {
        return RecipeBuilder.getDefaultRecipeId(result);
    }
    
    @Override
    public void save(RecipeOutput output, ResourceKey<Recipe<?>> id) {
        CreamSeparatingRecipe recipe = new CreamSeparatingRecipe(milk, milkCount, emptyBottleCount, result, secondaryOutput, manualTime, autoTime);
        output.accept(id, recipe, advancementBuilder.build(output, id, category));
    }
}
