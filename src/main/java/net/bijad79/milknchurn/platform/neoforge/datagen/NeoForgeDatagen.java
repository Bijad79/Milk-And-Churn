package net.bijad79.milknchurn.platform.neoforge.datagen;

//? if neoforge && 26.4 {
import net.bijad79.milknchurn.platform.neoforge.datagen.tag.ModBlockTagsProvider;
import net.bijad79.milknchurn.platform.neoforge.datagen.tag.ModItemTagsProvider;
import net.bijad79.milknchurn.platform.neoforge.datagen.tag.ModVillagerTradeTagsProvider;
import net.bijad79.milknchurn.platform.neoforge.datagen.trade.ModVillagerTrades;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

public class NeoForgeDatagen {
    public static void gatherData(GatherDataEvent.Client event) {
        event.addProvider(ModLanguageProvider::new);
        event.addProvider(ModModelProvider::new);
        event.addProvider(ModItemTagsProvider::new);
        event.addProvider(ModBlockTagsProvider::new);
        event.addProvider(ModVillagerTradeTagsProvider::new);
    }

    public static void gatherRegistryEntries(GatherDataRegistryEntriesEvent event) {
        event.lootTable(new LootTableProvider.SubProviderEntry(ModBlockLootTableProvider::new, LootContextParamSets.BLOCK))
                .recipe(ModRecipeProvider::new)
                .add(Registries.VILLAGER_TRADE, ModVillagerTrades::bootstrap);
    }

    public static void register(IEventBus eventBus) {
        eventBus.addListener(NeoForgeDatagen::gatherData);
        eventBus.addListener(NeoForgeDatagen::gatherRegistryEntries);
    }
}
//?}