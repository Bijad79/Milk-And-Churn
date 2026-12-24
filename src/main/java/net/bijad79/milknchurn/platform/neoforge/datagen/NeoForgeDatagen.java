package net.bijad79.milknchurn.platform.neoforge.datagen;

//? if neoforge && 26.4 {
import net.neoforged.neoforge.data.event.GatherDataEvent;

public class NeoForgeDatagen {
    public static void gatherData(GatherDataEvent.Client event) {
        event.addProvider(ModLanguageProvider::new);
        event.addProvider(ModModelProvider::new);
        event.addProvider(ModItemTagsProvider::new);
    }

    public static void init(){}
}
//?}