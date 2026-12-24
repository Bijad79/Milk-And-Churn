package net.bijad79.milknchurn.platform.forge;

//? if forge {
/*import net.bijad79.milknchurn.platform.services.IPlatformHelper;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLLoader;

public class ForgePlatformHelper implements IPlatformHelper {

    @Override
    public boolean isModLoaded(String modId) {
        return ModList.isLoaded(modId);
    }

    @Override
    public ModLoader loader() {
        return ModLoader.FORGE;
    }

    @Override
    public String mcVersion() {
        return FMLLoader.versionInfo().mcVersion();
    }

    @Override
    public boolean isDevelopmentEnvironment() {
        return !FMLLoader.isProduction();
    }
}
*///?}