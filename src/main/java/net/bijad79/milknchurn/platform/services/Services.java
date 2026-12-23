package net.bijad79.milknchurn.platform.services;

//? if fabric {
/*import net.bijad79.milknchurn.platform.fabric.FabricPlatformHelper;
import net.bijad79.milknchurn.platform.fabric.FabricRegistryHelper;
*///?} elif neoforge {
import net.bijad79.milknchurn.platform.neoforge.NeoForgePlatformHelper;
import net.bijad79.milknchurn.platform.neoforge.NeoForgeRegistryHelper;
 //?} elif forge {
/*import net.bijad79.milknchurn.platform.forge.ForgePlatformHelper;
import net.bijad79.milknchurn.platform.forge.ForgeRegistryHelper;
 *///?}

public final class Services {
    public static final IPlatformHelper PLATFORM = createPlatformHelper();
    public static final IRegistryHelper REGISTRY = createRegistryHelper();

    private static IPlatformHelper createPlatformHelper() {
        //? if fabric {
        /*return new FabricPlatformHelper();
        *///?} elif neoforge {
        return new NeoForgePlatformHelper();
         //?} elif forge {
        /*return new ForgePlatformHelper();
         *///?}
    }

    private static IRegistryHelper createRegistryHelper() {
        //? if fabric {
        /*return new FabricRegistryHelper();
        *///?} elif neoforge {
        return new NeoForgeRegistryHelper();
         //?} elif forge {
        /*return new ForgeRegistryHelper();
         *///?}
    }
}