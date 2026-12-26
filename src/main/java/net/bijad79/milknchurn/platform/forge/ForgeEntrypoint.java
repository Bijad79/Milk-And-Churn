package net.bijad79.milknchurn.platform.forge;

//? if forge {
/*import net.bijad79.milknchurn.CommonClass;
import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.event.BottleMilkingHandler;
import net.bijad79.milknchurn.platform.forge.network.CustomForgeNetwork;
import net.bijad79.milknchurn.platform.forge.network.SyncMilkMixingRecipesPacket;
import net.bijad79.milknchurn.platform.services.Services;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.InteractionResult;
import net.minecraftforge.event.OnDatapackSyncEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Constants.MOD_ID)
public class ForgeEntrypoint {
    public ForgeEntrypoint(FMLJavaModLoadingContext context) {
        CommonClass.init();
        var modBusGroup = context.getModBusGroup();
        ForgeRegistryHelper.register(modBusGroup);
        PlayerInteractEvent.EntityInteractSpecific.BUS.addListener(ForgeEntrypoint::onBottleMilk);
        CustomForgeNetwork.init();
        OnDatapackSyncEvent.BUS.addListener(ForgeEntrypoint::onDatapackSync);
    }

    private static boolean onBottleMilk(PlayerInteractEvent.EntityInteractSpecific event) {
        InteractionResult result = BottleMilkingHandler.tryMilk(event.getEntity(), event.getHand(), event.getTarget());

        if (result.consumesAction()) {
            event.setCancellationResult(result);
            return true;
        }
        return false;
    }
    
    private static void onDatapackSync(OnDatapackSyncEvent event) {
        MinecraftServer server = event.getPlayerList().getServer();
        var recipes = Services.PLATFORM.getMilkMixingRecipes(server.overworld());
        var packet = new SyncMilkMixingRecipesPacket(recipes);
        
        if (event.getPlayer() != null) {
            CustomForgeNetwork.sendToPlayer(event.getPlayer(), packet);
        } else {
            CustomForgeNetwork.sendToAll(packet);
        }
    }
}
*///?}