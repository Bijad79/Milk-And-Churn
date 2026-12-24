package net.bijad79.milknchurn;

import net.bijad79.milknchurn.registry.ModCreativeTabs;
import net.bijad79.milknchurn.registry.ModItems;

public class CommonClass {
    public static void init() {
        ModItems.init();
        ModCreativeTabs.init();
    }
}