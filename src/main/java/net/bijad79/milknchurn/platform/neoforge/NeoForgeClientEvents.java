package net.bijad79.milknchurn.platform.neoforge;

//? if neoforge {
import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.recipe.cache.ClientMilkMixingRecipes;
import net.bijad79.milknchurn.registry.ModRecipes;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.RecipesReceivedEvent;

import java.util.List;

@EventBusSubscriber(modid = Constants.MOD_ID, value = Dist.CLIENT)
public final class NeoForgeClientEvents {
    
    @SubscribeEvent
    public static void onRecipesReceived(RecipesReceivedEvent event) {
        if (event.getRecipeTypes().contains(ModRecipes.MILK_MIXING_TYPE.get())) {
            ClientMilkMixingRecipes.update(List.copyOf(event.getRecipeMap().byType(ModRecipes.MILK_MIXING_TYPE.get())));
        }
    }
    
    @SubscribeEvent
    public static void onLoggingOut(ClientPlayerNetworkEvent.LoggingOut event) {
        ClientMilkMixingRecipes.clear();
    }
}
//?}