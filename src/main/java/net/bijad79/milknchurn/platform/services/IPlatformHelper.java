package net.bijad79.milknchurn.platform.services;

import net.bijad79.milknchurn.recipe.MilkMixingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;

import java.util.List;

public interface IPlatformHelper {
    boolean isModLoaded(String modId);

    ModLoader loader();

    String mcVersion();

    boolean isDevelopmentEnvironment();

    default boolean isDebug() {
        return isDevelopmentEnvironment();
    }

    enum ModLoader {
        FABRIC, NEOFORGE, FORGE
    }
    
    List<RecipeHolder<MilkMixingRecipe>> getMilkMixingRecipes(Level level);
}