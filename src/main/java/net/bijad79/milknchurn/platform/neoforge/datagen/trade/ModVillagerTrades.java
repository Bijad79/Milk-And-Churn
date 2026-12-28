package net.bijad79.milknchurn.platform.neoforge.datagen.trade;

//? if neoforge && 26.4 {
import net.bijad79.milknchurn.Constants;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.trading.TradeCost;
import net.minecraft.world.item.trading.VillagerTrade;
import net.minecraft.world.item.trading.VillagerTrades;

import static net.bijad79.milknchurn.registry.ModItems.*;
import static net.minecraft.world.item.Items.*;

public class ModVillagerTrades {
    public static final ResourceKey<VillagerTrade> WANDERING_TRADER_EMERALD_BLUEBERRY = createTradeKey("wandering_trader/emerald_blueberry");
    public static final ResourceKey<VillagerTrade> WANDERING_TRADER_EMERALD_STRAWBERRY = createTradeKey("wandering_trader/emerald_strawberry");
    public static final ResourceKey<VillagerTrade> WANDERING_TRADER_EMERALD_BANANA = createTradeKey("wandering_trader/emerald_banana");
    public static final ResourceKey<VillagerTrade> WANDERING_TRADER_BOTTLED_WHOLE_MILK_EMERALD = createTradeKey("wandering_trader/bottled_whole_milk_emerald");
    public static final ResourceKey<VillagerTrade> FARMER_2_BLUEBERRY_EMERALD = createTradeKey("farmer/2/blueberry_emerald");
    public static final ResourceKey<VillagerTrade> FARMER_2_STRAWBERRY_EMERALD = createTradeKey("farmer/2/strawberry_emerald");
    public static final ResourceKey<VillagerTrade> FARMER_3_BANANA_EMERALD = createTradeKey("farmer/3/banana_emerald");
    
    public static void bootstrap(BootstrapContext<VillagerTrade> context) {
        VillagerTrades.register(context, WANDERING_TRADER_EMERALD_BLUEBERRY, VillagerTrade.builder(
                new TradeCost(EMERALD, 1), new ItemStackTemplate(BLUEBERRY.get(), 2),
                6, 0, 0.0f).build());
        
        VillagerTrades.register(context, WANDERING_TRADER_EMERALD_STRAWBERRY, VillagerTrade.builder(
                new TradeCost(EMERALD, 1), new ItemStackTemplate(STRAWBERRY.get(), 2),
                6, 0, 0.0f).build());
        
        VillagerTrades.register(context, WANDERING_TRADER_EMERALD_BANANA, VillagerTrade.builder(
                new TradeCost(EMERALD, 2), new ItemStackTemplate(BANANA.get(), 2),
                6, 0, 0.0f).build());
        
        VillagerTrades.register(context, WANDERING_TRADER_BOTTLED_WHOLE_MILK_EMERALD, VillagerTrade.builder(
                new TradeCost(BOTTLED_WHOLE_MILK.get(), 2), new ItemStackTemplate(EMERALD, 1),
                2, 0, 0.0f).build());
        
        VillagerTrades.register(context, FARMER_2_BLUEBERRY_EMERALD, VillagerTrade.builder(
                new TradeCost(BLUEBERRY.get(), 10), new ItemStackTemplate(EMERALD, 1),
                12, 10, 0.05f).build());
        
        VillagerTrades.register(context, FARMER_2_STRAWBERRY_EMERALD, VillagerTrade.builder(
                new TradeCost(STRAWBERRY.get(), 10), new ItemStackTemplate(EMERALD, 1),
                12, 10, 0.05f).build());
        
        VillagerTrades.register(context, FARMER_3_BANANA_EMERALD, VillagerTrade.builder(
                new TradeCost(BANANA.get(), 8), new ItemStackTemplate(EMERALD, 1),
                12, 15, 0.05f).build());
    }
    
    private static ResourceKey<VillagerTrade> createTradeKey(String id) {
        return ResourceKey.create(Registries.VILLAGER_TRADE, Constants.id(id));
    }
}
//?}