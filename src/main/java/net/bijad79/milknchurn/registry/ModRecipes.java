package net.bijad79.milknchurn.registry;

import net.bijad79.milknchurn.platform.Services;
import net.bijad79.milknchurn.recipe.MilkMixingRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;

import java.util.function.Supplier;

public final class ModRecipes {
    public static final Supplier<RecipeSerializer<MilkMixingRecipe>> MILK_MIXING_SERIALIZER =
            Services.REGISTRY.registerRecipeSerializer("milk_mixing",
                    () -> new RecipeSerializer<>(MilkMixingRecipe.CODEC, MilkMixingRecipe.STREAM_CODEC));
    public static final Supplier<RecipeType<MilkMixingRecipe>> MILK_MIXING_TYPE =
            Services.REGISTRY.registerRecipeType("milk_mixing");

    public static void init() {}
    private ModRecipes() {}
}
