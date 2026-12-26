package net.bijad79.milknchurn.platform.neoforge;

//? if neoforge {
import net.bijad79.milknchurn.CommonClass;
import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.event.BottleMilkingHandler;
//? if 26.4
import net.bijad79.milknchurn.platform.neoforge.datagen.NeoForgeDatagen;
import net.bijad79.milknchurn.registry.ModRecipes;
import net.minecraft.world.InteractionResult;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.OnDatapackSyncEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@Mod(Constants.MOD_ID)
public class NeoForgeEntrypoint {
    public NeoForgeEntrypoint(IEventBus eventBus) {
        CommonClass.init();
        NeoForgeRegistryHelper.register(eventBus);
        //? if 26.4
        NeoForgeDatagen.register(eventBus);
        NeoForge.EVENT_BUS.addListener(NeoForgeEntrypoint::onBottleMilk);
        NeoForge.EVENT_BUS.addListener((OnDatapackSyncEvent event) -> event.sendRecipes(ModRecipes.MILK_MIXING_TYPE.get()));
    }

    private static void onBottleMilk(PlayerInteractEvent.EntityInteract event) {
        InteractionResult result = BottleMilkingHandler.tryMilk(event.getEntity(), event.getHand(), event.getTarget());

        if (result.consumesAction()) {
            event.setCancellationResult(result);
            event.setCanceled(true);
        }
    }
}
//?}