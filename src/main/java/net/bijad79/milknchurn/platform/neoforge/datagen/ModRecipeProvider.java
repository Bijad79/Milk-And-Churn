package net.bijad79.milknchurn.platform.neoforge.datagen;

//? if neoforge {
import net.bijad79.milknchurn.recipe.builder.MilkMixingRecipeBuilder;
import net.bijad79.milknchurn.registry.ModItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;


public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    @Override
    protected void buildRecipes() {
        Ingredient wholeMilk = Ingredient.of(ModItems.BOTTLED_WHOLE_MILK.get());

        MilkMixingRecipeBuilder.milkMixingRecipe(RecipeCategory.FOOD, wholeMilk, Ingredient.of(Items.COCOA_BEANS), ModItems.CHOCOLATE_MILK.get())
                .unlockedBy("has_bottled_whole_milk", this.has(ModItems.BOTTLED_WHOLE_MILK.get()))
                .save(this.output);

        MilkMixingRecipeBuilder.milkMixingRecipe(RecipeCategory.FOOD, wholeMilk, Ingredient.of(ModItems.BLUEBERRY.get()), ModItems.BLUEBERRY_MILK.get())
                .unlockedBy("has_blueberry", this.has(ModItems.BLUEBERRY.get()))
                .save(this.output);

        MilkMixingRecipeBuilder.milkMixingRecipe(RecipeCategory.FOOD, wholeMilk, Ingredient.of(ModItems.STRAWBERRY.get()), ModItems.STRAWBERRY_MILK.get())
                .unlockedBy("has_strawberry", this.has(ModItems.STRAWBERRY.get()))
                .save(this.output);

        MilkMixingRecipeBuilder.milkMixingRecipe(RecipeCategory.FOOD, wholeMilk, Ingredient.of(ModItems.BANANA.get()), ModItems.BANANA_MILK.get())
                .unlockedBy("has_banana", this.has(ModItems.BANANA.get()))
                .save(this.output);
    }
}
//?}