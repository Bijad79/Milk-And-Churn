package net.bijad79.milknchurn.platform.fabric;

//? if fabric {
import net.bijad79.milknchurn.CommonClass;
import net.fabricmc.api.ModInitializer;

public class FabricEntrypoint implements ModInitializer {

    @Override
    public void onInitialize() {
        CommonClass.init();
    }
}
//?}