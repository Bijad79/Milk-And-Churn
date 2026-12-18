package net.bijad79.milknchurn.platform.neoforge;

//? if neoforge {
import net.bijad79.milknchurn.CommonClass;
import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.event.MilkInteractionHandler;
//? if <26.4 {
import net.bijad79.milknchurn.platform.neoforge.datagen.NeoForgeDatagen;
//?}
import net.minecraft.world.InteractionResult;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@Mod(Constants.MOD_ID)
public class NeoForgeEntrypoint {
    public NeoForgeEntrypoint(IEventBus eventBus) {
        Constants.LOG.info("Hello NeoForge world!");
        CommonClass.init();
        NeoForgeRegistryHelper.register(eventBus);
        //? if <26.4 {
        NeoForgeDatagen.register(eventBus);
        //?}
        NeoForge.EVENT_BUS.addListener(NeoForgeEntrypoint::onEntityInteract);
    }

    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        InteractionResult result = MilkInteractionHandler.tryBottleMilk(event.getEntity(), event.getHand(), event.getTarget());

        if (result.consumesAction()) {
            event.setCanceled(true);
            event.setCancellationResult(result);
        }
    }
}
//?}
