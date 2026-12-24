package net.bijad79.milknchurn.platform.fabric;

//? if fabric {
/*import net.bijad79.milknchurn.platform.services.IPlatformHelper;
import net.fabricmc.loader.api.FabricLoader;

public class FabricPlatformHelper implements IPlatformHelper {

    @Override
    public boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }

    @Override
    public ModLoader loader() {
        return ModLoader.FABRIC;
    }

    @Override
    public String mcVersion() {
        return FabricLoader.getInstance().getRawGameVersion();
    }

    @Override
    public boolean isDevelopmentEnvironment() {
        return FabricLoader.getInstance().isDevelopmentEnvironment();
    }
}
*///?}