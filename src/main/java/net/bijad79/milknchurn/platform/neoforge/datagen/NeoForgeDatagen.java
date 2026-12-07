package net.bijad79.milknchurn.platform.neoforge.datagen;

//? if neoforge {
import net.neoforged.neoforge.data.event.GatherDataEvent;

public class NeoForgeDatagen {

    private NeoForgeDatagen() {}

    public static void gatherData(GatherDataEvent.Client event) {
        event.createProvider(ModLanguageProvider::new);
        event.createProvider(ModModelProvider::new);
        event.createProvider(ModItemTagsProvider::new);
    }
}
//?}
