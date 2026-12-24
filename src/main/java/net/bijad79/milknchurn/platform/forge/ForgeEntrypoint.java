package net.bijad79.milknchurn.platform.forge;

//? if forge {
/*import net.bijad79.milknchurn.CommonClass;
import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.event.MilkEventInteraction;
import net.minecraft.world.InteractionResult;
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
    }

    private static boolean onBottleMilk(PlayerInteractEvent.EntityInteractSpecific event) {
        InteractionResult result = MilkEventInteraction.onBottleMilk(event.getEntity(), event.getHand(), event.getTarget());

        if (result.consumesAction()) {
            event.setCancellationResult(result);
            return true;
        }
        return false;
    }
}
*///?}