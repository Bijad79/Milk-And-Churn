package net.bijad79.milknchurn.platform.fabric;

//? if fabric && >=26.1 {
import net.bijad79.milknchurn.CommonClass;
import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.event.MilkInteractionHandler;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;

public class FabricEntrypoint implements ModInitializer {
    @Override
    public void onInitialize() {
        Constants.LOG.info("Hello Fabric world!");
        CommonClass.init();
        UseEntityCallback.EVENT.register((player, world, hand, entity, _) -> MilkInteractionHandler.tryBottleMilk(player, hand, entity));
    }
}
//?}
