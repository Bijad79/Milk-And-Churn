package net.bijad79.milknchurn.platform.neoforge;

//? if neoforge {
import net.bijad79.milknchurn.platform.services.IPlatformHelper;
import net.bijad79.milknchurn.recipe.MilkMixingRecipe;
import net.bijad79.milknchurn.recipe.cache.ClientMilkMixingRecipes;
import net.bijad79.milknchurn.registry.ModRecipes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLLoader;

import java.util.List;

public class NeoForgePlatformHelper implements IPlatformHelper {

    @Override
    public boolean isModLoaded(String modId) {
        return ModList.get().isLoaded(modId);
    }

    @Override
    public ModLoader loader() {
        return ModLoader.NEOFORGE;
    }

    @Override
    public String mcVersion() {
        return FMLLoader.getCurrent().getVersionInfo().mcVersion();
    }

    @Override
    public boolean isDevelopmentEnvironment() {
        return !FMLLoader.getCurrent().isProduction();
    }
    
    @Override
    public List<RecipeHolder<MilkMixingRecipe>> getMilkMixingRecipes(Level level) {
        if (level.isClientSide()) {
            return ClientMilkMixingRecipes.get();
        }
        
        if (level instanceof ServerLevel serverLevel) {
            return List.copyOf(serverLevel.recipeAccess().recipeMap().byType(ModRecipes.MILK_MIXING_TYPE.get()));
        }
        
        return List.of();
    }
}
//?}