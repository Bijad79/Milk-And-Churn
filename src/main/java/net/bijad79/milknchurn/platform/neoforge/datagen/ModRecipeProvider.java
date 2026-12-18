package net.bijad79.milknchurn.platform.neoforge.datagen;

//? if neoforge && <26.4 {
import net.bijad79.milknchurn.recipe.builder.MilkMixingRecipeBuilder;
import net.bijad79.milknchurn.registry.ModBlocks;
import net.bijad79.milknchurn.registry.ModItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    @Override
    protected void buildRecipes() {
        Ingredient wholeMilk = Ingredient.of(ModItems.BOTTLED_WHOLE_MILK.get());

        milkMixing(wholeMilk, Items.COCOA_BEANS, ModItems.CHOCOLATE_MILK.get(), 0xFF7A4928,
                "has_bottled_whole_milk", ModItems.BOTTLED_WHOLE_MILK.get());
        milkMixing(wholeMilk, ModItems.BLUEBERRY.get(), ModItems.BLUEBERRY_MILK.get(), 0xFF7B8CE8,
                "has_blueberry", ModItems.BLUEBERRY.get());
        milkMixing(wholeMilk, ModItems.STRAWBERRY.get(), ModItems.STRAWBERRY_MILK.get(), 0xFFF59AB0,
                "has_strawberry", ModItems.STRAWBERRY.get());
        milkMixing(wholeMilk, ModItems.BANANA.get(), ModItems.BANANA_MILK.get(), 0xFFF7E479,
                "has_banana", ModItems.BANANA.get());

        shaped(RecipeCategory.MISC, ModBlocks.WOODEN_MILK_MIXER.get())
                .pattern("S S")
                .pattern("PIP")
                .pattern("PPP")
                .define('P', ItemTags.PLANKS)
                .define('S', Items.STICK)
                .define('I', Items.IRON_INGOT)
                .unlockedBy("has_planks", this.has(ItemTags.PLANKS))
                .unlockedBy("has_sticks", this.has(Items.STICK))
                .unlockedBy("has_iron_ingot", this.has(Items.IRON_INGOT))
                .save(this.output);
    }

    private void milkMixing(Ingredient milk, ItemLike flavor, ItemLike result, int liquidColor, String unlockName, ItemLike unlockItem) {
        MilkMixingRecipeBuilder.milkMixingRecipe(RecipeCategory.FOOD, milk, Ingredient.of(flavor), result)
                .liquidColor(liquidColor)
                .unlockedBy(unlockName, this.has(unlockItem))
                .save(this.output);
    }
}
//?}