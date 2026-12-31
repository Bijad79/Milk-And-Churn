package net.bijad79.milknchurn.platform.neoforge.datagen;

//? if neoforge && 26.4 {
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
        Ingredient wholeMilk = Ingredient.of(BOTTLED_WHOLE_MILK.get());
        
        milkMixing(wholeMilk, Items.COCOA_BEANS, CHOCOLATE_MILK.get(), 0xFF7A4928,
                "has_bottled_whole_milk", BOTTLED_WHOLE_MILK.get());
        milkMixing(wholeMilk, BLUEBERRY.get(), BLUEBERRY_MILK.get(), 0xFF7B8CE8,
                "has_blueberry", BLUEBERRY.get());
        milkMixing(wholeMilk, STRAWBERRY.get(), STRAWBERRY_MILK.get(), 0xFFF59AB0,
                "has_strawberry", STRAWBERRY.get());
        milkMixing(wholeMilk, BANANA.get(), BANANA_MILK.get(), 0xFFF7E479,
                "has_banana", BANANA.get());
        
        shaped(RecipeCategory.MISC, ModBlocks.WOODEN_MILK_MIXER.get())
                .pattern("S S")
                .pattern("PIP")
                .pattern("PPP")
                .define('P', ItemTags.PLANKS)
                .define('S', Items.STICK)
                .define('I', Items.IRON_INGOT)
                .unlockedBy("has_planks", has(ItemTags.PLANKS))
                .unlockedBy("has_sticks", has(Items.STICK))
                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
                .save(output);
        
        shapeless(RecipeCategory.FOOD, SALTED_FARMHOUSE_BUTTER.get())
                .requires(UNSALTED_BUTTER.get())
                .requires(ModTags.Items.SALTS)
                .unlockedBy("has_unsalted_butter", has(UNSALTED_BUTTER.get()))
                .unlockedBy("has_salt", has(ModTags.Items.SALTS))
                .save(output);
    }
    
    private void milkMixing(Ingredient milk, ItemLike flavor, ItemLike result, int liquidColor, String unlockName, ItemLike unlockItem) {
        MilkMixingRecipeBuilder.milkMixingRecipe(RecipeCategory.FOOD, milk, Ingredient.of(flavor), result)
                .liquidColor(liquidColor)
                .unlockedBy(unlockName, has(unlockItem))
                .save(output);
    }
}
//?}