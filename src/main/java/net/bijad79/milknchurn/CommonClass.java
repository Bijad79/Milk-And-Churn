package net.bijad79.milknchurn;

import net.bijad79.milknchurn.registry.ModBlockEntities;
import net.bijad79.milknchurn.registry.ModBlocks;
import net.bijad79.milknchurn.registry.ModCreativeTabs;
import net.bijad79.milknchurn.registry.ModItems;

public class CommonClass {
    public static void init() {
        ModBlocks.init();
        ModBlockEntities.init();
        ModItems.init();
        ModCreativeTabs.init();
    }
}