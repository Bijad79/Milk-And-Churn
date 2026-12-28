package net.bijad79.milknchurn.platform.neoforge.datagen.tag;

//? if neoforge && 26.4 {
import net.bijad79.milknchurn.platform.neoforge.datagen.trade.ModVillagerTrades;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.VillagerTradesTagsProvider;
import net.minecraft.tags.VillagerTradeTags;

import java.util.concurrent.CompletableFuture;

public class ModVillagerTradeTagsProvider extends VillagerTradesTagsProvider {
    public ModVillagerTradeTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }
    
    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(VillagerTradeTags.WANDERING_TRADER_UNCOMMON)
                .add(ModVillagerTrades.WANDERING_TRADER_EMERALD_BLUEBERRY)
                .add(ModVillagerTrades.WANDERING_TRADER_EMERALD_STRAWBERRY)
                .add(ModVillagerTrades.WANDERING_TRADER_EMERALD_BANANA);
        
        tag(VillagerTradeTags.WANDERING_TRADER_BUYING)
                .add(ModVillagerTrades.WANDERING_TRADER_BOTTLED_WHOLE_MILK_EMERALD);
        
        tag(VillagerTradeTags.FARMER_LEVEL_2)
                .add(ModVillagerTrades.FARMER_2_BLUEBERRY_EMERALD)
                .add(ModVillagerTrades.FARMER_2_STRAWBERRY_EMERALD);
        
        tag(VillagerTradeTags.FARMER_LEVEL_3)
                .add(ModVillagerTrades.FARMER_3_BANANA_EMERALD);
    }
}
//?}