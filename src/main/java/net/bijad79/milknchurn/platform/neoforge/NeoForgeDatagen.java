package net.bijad79.milknchurn.platform.neoforge;

import net.bijad79.milknchurn.Constants;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public class NeoForgeDatagen {

    private NeoForgeDatagen() {}

    public static void gatherData(GatherDataEvent.Client event) {
        Constants.LOG.info("Running {} datagen", Constants.MOD_NAME);
        // Phase 2+ model, recipe, tag, loot table, and advancement providers register here
    }
}
