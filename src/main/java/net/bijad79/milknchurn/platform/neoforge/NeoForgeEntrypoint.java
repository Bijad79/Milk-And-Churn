package net.bijad79.milknchurn.platform.neoforge;

//? if neoforge {
import net.bijad79.milknchurn.CommonClass;
import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.event.MilkEventInteraction;
import net.bijad79.milknchurn.platform.neoforge.datagen.NeoForgeDatagen;
import net.minecraft.world.InteractionResult;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@Mod(Constants.MOD_ID)
public class NeoForgeEntrypoint {
    public NeoForgeEntrypoint(IEventBus eventBus) {
        CommonClass.init();
        NeoForgeRegistryHelper.register(eventBus);
        eventBus.addListener(NeoForgeDatagen::gatherData);
        NeoForge.EVENT_BUS.addListener(NeoForgeEntrypoint::onBottleMilk);
    }

    private static void onBottleMilk(PlayerInteractEvent.EntityInteract event) {
        InteractionResult result = MilkEventInteraction.onBottleMilk(event.getEntity(), event.getHand(), event.getTarget());

        if (result.consumesAction()) {
            event.setCancellationResult(result);
            event.setCanceled(true);
        }
    }
}
//?}