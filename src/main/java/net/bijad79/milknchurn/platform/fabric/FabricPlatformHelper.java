package net.bijad79.milknchurn.platform.fabric;

//? if fabric {
/*import net.bijad79.milknchurn.platform.services.IPlatformHelper;
import net.bijad79.milknchurn.recipe.MilkMixingRecipe;
import net.bijad79.milknchurn.registry.ModRecipes;
import net.fabricmc.fabric.api.recipe.v1.sync.RecipeSynchronization;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;

import java.util.List;

public class FabricPlatformHelper implements IPlatformHelper {

    @Override
    public boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }

    @Override
    public ModLoader loader() {
        return ModLoader.FABRIC;
    }

    @Override
    public String mcVersion() {
        return FabricLoader.getInstance().getRawGameVersion();
    }

    @Override
    public boolean isDevelopmentEnvironment() {
        return FabricLoader.getInstance().isDevelopmentEnvironment();
    }
    
    @Override
    public List<RecipeHolder<MilkMixingRecipe>> getMilkMixingRecipes(Level level) {
        if (level.isClientSide()) {
            return List.copyOf(level.recipeAccess().getSynchronizedRecipes().getAllOfType(ModRecipes.MILK_MIXING_TYPE.get()));
        }
        
        if (level instanceof ServerLevel serverLevel) {
            return List.copyOf(serverLevel.recipeAccess().getAllOfType(ModRecipes.MILK_MIXING_TYPE.get()));
        }
        
        return List.of();
    }
}
*///?}