package net.bijad79.milknchurn.platform.fabric;

//? if fabric {
/*import net.bijad79.milknchurn.CommonClass;
import net.bijad79.milknchurn.event.BottleMilkingHandler;
import net.bijad79.milknchurn.registry.ModRecipes;
import net.bijad79.milknchurn.registry.keys.ModTags;
import net.bijad79.milknchurn.registry.keys.ModWorldgenKeys;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.recipe.v1.sync.RecipeSynchronization;
import net.minecraft.world.level.levelgen.GenerationStep;

public class FabricEntrypoint implements ModInitializer {

    @Override
    public void onInitialize() {
        CommonClass.init();
        UseEntityCallback.EVENT.register((player, world, hand, entity, _) -> BottleMilkingHandler.tryMilk(player, hand, entity));
        RecipeSynchronization.synchronizeRecipeSerializer(ModRecipes.MILK_MIXING_SERIALIZER.get());
        
        BiomeModifications.addFeature(BiomeSelectors.tag(ModTags.Biomes.HAS_BLUEBERRY_BUSH), GenerationStep.Decoration.VEGETAL_DECORATION, ModWorldgenKeys.BLUEBERRY_BUSH_PLACED);
        BiomeModifications.addFeature(BiomeSelectors.tag(ModTags.Biomes.HAS_STRAWBERRY_PLANT), GenerationStep.Decoration.VEGETAL_DECORATION, ModWorldgenKeys.STRAWBERRY_PLANT_PLACED);
        BiomeModifications.addFeature(BiomeSelectors.tag(ModTags.Biomes.HAS_BANANA_BUNCH), GenerationStep.Decoration.VEGETAL_DECORATION, ModWorldgenKeys.BANANA_BUNCH_PLACED);
    }
}
*///?}