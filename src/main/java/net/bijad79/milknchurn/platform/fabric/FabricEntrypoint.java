package net.bijad79.milknchurn.platform.fabric;

//? if fabric {
/*import net.bijad79.milknchurn.CommonClass;
import net.bijad79.milknchurn.event.BottleMilkingHandler;
import net.bijad79.milknchurn.registry.ModRecipes;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.recipe.v1.sync.RecipeSynchronization;

public class FabricEntrypoint implements ModInitializer {

    @Override
    public void onInitialize() {
        CommonClass.init();
        UseEntityCallback.EVENT.register((player, world, hand, entity, _) -> BottleMilkingHandler.tryMilk(player, hand, entity));
        RecipeSynchronization.synchronizeRecipeSerializer(ModRecipes.MILK_MIXING_SERIALIZER.get());
    }
}
*///?}