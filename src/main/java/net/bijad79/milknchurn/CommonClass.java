package net.bijad79.milknchurn;

import net.bijad79.milknchurn.platform.Services;
import net.bijad79.milknchurn.registry.ModBlocks;
import net.bijad79.milknchurn.registry.ModCreativeTabs;
import net.bijad79.milknchurn.registry.ModDataComponents;
import net.bijad79.milknchurn.registry.ModItems;

public class CommonClass {

    public static void init() {
        Constants.LOG.info("Hello from Common init on {}! we are currently in a {} environment!", Services.PLATFORM.getPlatformName(), Services.PLATFORM.getEnvironmentName());
        ModDataComponents.init();
        ModBlocks.init();
        ModItems.init();
        ModCreativeTabs.init();
    }
}
