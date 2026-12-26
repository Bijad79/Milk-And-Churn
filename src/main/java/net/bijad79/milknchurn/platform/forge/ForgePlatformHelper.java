package net.bijad79.milknchurn.platform.forge;

//? if forge {
/*import net.bijad79.milknchurn.platform.services.IPlatformHelper;
import net.bijad79.milknchurn.recipe.MilkMixingRecipe;
import net.bijad79.milknchurn.recipe.cache.ClientMilkMixingRecipes;
import net.bijad79.milknchurn.registry.ModRecipes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLLoader;

import java.util.List;

public class ForgePlatformHelper implements IPlatformHelper {

    @Override
    public boolean isModLoaded(String modId) {
        return ModList.isLoaded(modId);
    }

    @Override
    public ModLoader loader() {
        return ModLoader.FORGE;
    }

    @Override
    public String mcVersion() {
        return FMLLoader.versionInfo().mcVersion();
    }

    @Override
    public boolean isDevelopmentEnvironment() {
        return !FMLLoader.isProduction();
    }
    
    @SuppressWarnings("unchecked")
    @Override
    public List<RecipeHolder<MilkMixingRecipe>> getMilkMixingRecipes(Level level) {
        if (level.isClientSide()) {
            return ClientMilkMixingRecipes.get();
        }
        if (level instanceof ServerLevel serverLevel) {
            return serverLevel.recipeAccess().getRecipes().stream()
                    .filter(holder -> holder.value().getType() == ModRecipes.MILK_MIXING_TYPE.get())
                    .map(holder -> (RecipeHolder<MilkMixingRecipe>) holder)
                    .toList();
        }
        return List.of();
    }
}
*///?}