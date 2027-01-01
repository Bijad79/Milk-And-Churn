package net.bijad79.milknchurn.platform.neoforge.datagen;

//? if neoforge && 26.4 {
import net.bijad79.milknchurn.recipe.builder.CreamSeparatingRecipeBuilder;
import net.bijad79.milknchurn.recipe.builder.MilkMixingRecipeBuilder;
import net.bijad79.milknchurn.registry.ModBlocks;
import net.bijad79.milknchurn.registry.keys.ModTags;
import net.minecraft.advancements.Advancement;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;

import static net.bijad79.milknchurn.registry.ModItems.*;

public class ModRecipeProvider extends RecipeProvider {
    protected ModRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }
    
    @Override
    protected void buildRecipes() {
        milkMixing(Items.COCOA_BEANS, CHOCOLATE_MILK.get(), 0xFF7A4928);
        milkMixing(BLUEBERRY.get(), BLUEBERRY_MILK.get(), 0xFF7B8CE8);
        milkMixing(STRAWBERRY.get(), STRAWBERRY_MILK.get(), 0xFFF59AB0);
        milkMixing(BANANA.get(), BANANA_MILK.get(), 0xFFF7E479);
        
        shaped(RecipeCategory.MISC, ModBlocks.WOODEN_MILK_MIXER.get())
                .pattern("SSS")
                .pattern("PIP")
                .pattern("PPP")
                .define('S', Items.STICK)
                .define('I', Items.IRON_INGOT)
                .define('P', ItemTags.PLANKS)
                .unlockedBy("has_stick", has(Items.STICK))
                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
                .unlockedBy("has_planks", has(ItemTags.PLANKS))
                .save(output);
        
        shaped(RecipeCategory.MISC, ModBlocks.WOODEN_CHURN.get())
                .pattern("LSL")
                .pattern("PIP")
                .pattern("PPP")
                .define('S', Items.STICK)
                .define('L', ItemTags.WOODEN_SLABS)
                .define('I', Items.IRON_INGOT)
                .define('P', ItemTags.PLANKS)
                .unlockedBy("has_stick", has(Items.STICK))
                .unlockedBy("has_wooden_slab", has(ItemTags.WOODEN_SLABS))
                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
                .unlockedBy("has_planks", has(ItemTags.PLANKS))
                .save(output);
        
        shapeless(RecipeCategory.FOOD, SALTED_FARMHOUSE_BUTTER.get())
                .requires(UNSALTED_BUTTER.get())
                .requires(ModTags.Items.SALTS)
                .unlockedBy("has_unsalted_butter", has(UNSALTED_BUTTER.get()))
                .unlockedBy("has_salt", has(ModTags.Items.SALTS))
                .save(output);
        
        CreamSeparatingRecipeBuilder.creamSeparating(RecipeCategory.FOOD, Ingredient.of(BOTTLED_WHOLE_MILK.get()), 2, SWEET_CREAM.get(), 1)
                .secondaryOutput(SKIM_MILK.get(), 1)
                .unlockedBy("has_bottled_whole_milk", has(BOTTLED_WHOLE_MILK.get()))
                .save(output, "milk_and_churn:sweet_cream_from_whole_milk");

        CreamSeparatingRecipeBuilder.creamSeparating(RecipeCategory.FOOD, Ingredient.of(RICH_HIGHLAND_MILK.get()), 1, SWEET_CREAM.get(), 2)
                .emptyBottles(1)
                .unlockedBy("has_rich_highland_milk", has(RICH_HIGHLAND_MILK.get()))
                .save(output, "milk_and_churn:sweet_cream_from_rich_highland_milk");
    }
    
    private void milkMixing(ItemLike flavor, ItemLike result, int liquidColor) {
        Ingredient milk = tag(ModTags.Items.MILK_BOTTLES);
        MilkMixingRecipeBuilder.milkMixing(RecipeCategory.FOOD, milk, Ingredient.of(flavor), result)
                .liquidColor(liquidColor)
                .unlockedBy("has_milk_bottles", has(ModTags.Items.MILK_BOTTLES))
                .unlockedBy(getHasName(flavor), has(flavor))
                .save(output);
    }
}
//?}