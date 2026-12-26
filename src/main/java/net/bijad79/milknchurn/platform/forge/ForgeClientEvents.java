package net.bijad79.milknchurn.platform.forge;

//? if forge {
/*import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.recipe.cache.ClientMilkMixingRecipes;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Constants.MOD_ID, value = Dist.CLIENT)
public final class ForgeClientEvents {
    @SubscribeEvent
    public static void onLoggingOut(ClientPlayerNetworkEvent.LoggingOut event) {
        ClientMilkMixingRecipes.clear();
    }
}
*///?}