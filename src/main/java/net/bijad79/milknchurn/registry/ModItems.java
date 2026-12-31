package net.bijad79.milknchurn.registry;

import net.bijad79.milknchurn.registry.keys.ModIds;
import net.bijad79.milknchurn.platform.services.Services;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.level.block.Block;

import java.util.List;
import java.util.function.Supplier;

public class ModItems {
    public static final Supplier<Item> BOTTLED_WHOLE_MILK = registerDrink(ModIds.BOTTLED_WHOLE_MILK, 2, 0.2F);
    public static final Supplier<Item> RICH_HIGHLAND_MILK = registerDrink(ModIds.RICH_HIGHLAND_MILK, 3, 0.3F);
    public static final Supplier<Item> FRESH_GOAT_MILK = registerDrink(ModIds.FRESH_GOAT_MILK, 2, 0.25F);

    public static final Supplier<Item> CHOCOLATE_MILK = registerDrink(ModIds.CHOCOLATE_MILK, 4, 0.3F);
    public static final Supplier<Item> BLUEBERRY_MILK = registerDrink(ModIds.BLUEBERRY_MILK, 4, 0.3F);
    public static final Supplier<Item> STRAWBERRY_MILK = registerDrink(ModIds.STRAWBERRY_MILK, 4, 0.3F);
    public static final Supplier<Item> BANANA_MILK = registerDrink(ModIds.BANANA_MILK, 4, 0.35F);
    
    public static final Supplier<Item> SKIM_MILK = registerDrink(ModIds.SKIM_MILK, 2, 0.2F);
    public static final Supplier<Item> BUTTERMILK = registerDrink(ModIds.BUTTERMILK, 3, 0.3F);
    
    public static final Supplier<Item> BLUEBERRY = registerBlockFood(ModIds.BLUEBERRY, ModBlocks.BLUEBERRY_BUSH, 2, 0.1F);
    public static final Supplier<Item> STRAWBERRY = registerBlockFood(ModIds.STRAWBERRY, ModBlocks.STRAWBERRY_PLANT, 2, 0.15F);
    public static final Supplier<Item> BANANA = registerBlockFood(ModIds.BANANA, ModBlocks.BANANA_BUNCH, 3, 0.25F);
    
    public static final Supplier<Item> UNSALTED_BUTTER = registerFood(ModIds.UNSALTED_BUTTER, 2, 0.4F, Consumable.builder()
            .onConsume(new ApplyStatusEffectsConsumeEffect(List.of(new MobEffectInstance(MobEffects.NAUSEA, 140), new MobEffectInstance(MobEffects.SLOWNESS, 140)), 0.30F)).build());
    public static final Supplier<Item> SALTED_FARMHOUSE_BUTTER = registerFood(ModIds.SALTED_FARMHOUSE_BUTTER, 3, 0.5F, Consumable.builder()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.NAUSEA, 140, 0), 0.15F)).build());
    
    public static final Supplier<Item> SALT = Services.REGISTRY.registerItem(ModIds.SALT.identifier().getPath(), Item::new, () -> new Item.Properties().setId(ModIds.SALT));
    public static final Supplier<Item> SWEET_CREAM = Services.REGISTRY.registerItem(ModIds.SWEET_CREAM.identifier().getPath(), Item::new, () -> new Item.Properties().setId(ModIds.SWEET_CREAM));

    private static Supplier<Item> registerDrink(ResourceKey<Item> id, int nutrition, float saturation) {
        return Services.REGISTRY.registerItem(id.identifier().getPath(), Item::new, () -> new Item.Properties()
                .setId(id).stacksTo(16).usingConvertsTo(Items.GLASS_BOTTLE)
                .food(new FoodProperties.Builder()
                        .nutrition(nutrition).saturationModifier(saturation).alwaysEdible().build(), Consumables.DEFAULT_DRINK));
    }
    
    private static Supplier<Item> registerFood(ResourceKey<Item> id, int nutrition, float saturation) {
        return registerFood(id, nutrition, saturation, Consumables.DEFAULT_FOOD);
    }
    
    private static Supplier<Item> registerFood(ResourceKey<Item> id, int nutrition, float saturation, Consumable consumable) {
        return Services.REGISTRY.registerItem(id.identifier().getPath(), Item::new, () -> new Item.Properties()
                .setId(id)
                .food(new FoodProperties.Builder()
                        .nutrition(nutrition).saturationModifier(saturation).build(), consumable));
    }
    
    private static Supplier<Item> registerBlockFood(ResourceKey<Item> id, Supplier<? extends Block> block, int nutrition, float saturationModifier) {
        return Services.REGISTRY.registerItem(id.identifier().getPath(), properties -> new BlockItem(block.get(), properties), () -> new Item.Properties()
                .setId(id)
                .useItemDescriptionPrefix()
                .food(new FoodProperties.Builder()
                        .nutrition(nutrition).saturationModifier(saturationModifier).build())
        );
    }

    public static void init() {}
}
