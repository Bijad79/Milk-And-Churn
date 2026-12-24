package net.bijad79.milknchurn.platform.fabric;

//? if fabric {
/*import net.bijad79.milknchurn.CommonClass;
import net.bijad79.milknchurn.event.BottleMilkingHandler;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;

public class FabricEntrypoint implements ModInitializer {

    @Override
    public void onInitialize() {
        CommonClass.init();
        UseEntityCallback.EVENT.register((player, world, hand, entity, _) -> BottleMilkingHandler.tryMilk(player, hand, entity));
    }
}
*///?}