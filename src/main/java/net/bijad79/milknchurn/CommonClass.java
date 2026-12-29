package net.bijad79.milknchurn;

import net.bijad79.milknchurn.registry.*;

public class CommonClass {
    public static void init() {
        ModBlocks.init();
        ModFeatureTypes.init();
        ModBlockEntities.init();
        ModItems.init();
        ModCreativeTabs.init();
        ModRecipes.init();
    }
}