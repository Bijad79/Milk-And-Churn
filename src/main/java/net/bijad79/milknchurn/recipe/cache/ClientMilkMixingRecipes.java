package net.bijad79.milknchurn.recipe.cache;

import net.bijad79.milknchurn.recipe.MilkMixingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import java.util.List;

public class ClientMilkMixingRecipes {
    private static List<RecipeHolder<MilkMixingRecipe>> recipes = List.of();
    
    public static List<RecipeHolder<MilkMixingRecipe>> get() {
        return recipes;
    }
    
    public static void update(List<RecipeHolder<MilkMixingRecipe>> recipes) {
        ClientMilkMixingRecipes.recipes = List.copyOf(recipes);
    }
    
    public static void clear() {
        recipes = List.of();
    }
}