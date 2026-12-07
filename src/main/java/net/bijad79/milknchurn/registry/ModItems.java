package net.bijad79.milknchurn.registry;

import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.platform.Services;
//? if >=1.21.2 {
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
//?}
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Consumables;

import java.util.function.Supplier;

public final class ModItems {

    public static final Supplier<Item> BOTTLED_WHOLE_MILK = registerDrink(ModItemIds.BOTTLED_WHOLE_MILK, 2, 0.2F);
    public static final Supplier<Item> RICH_HIGHLAND_MILK = registerDrink(ModItemIds.RICH_HIGHLAND_MILK, 3, 0.3F);
    public static final Supplier<Item> FRESH_GOAT_MILK = registerDrink(ModItemIds.FRESH_GOAT_MILK, 2, 0.25F);

    public static final Supplier<Item> CHOCOLATE_MILK = registerDrink(ModItemIds.CHOCOLATE_MILK, 4, 0.3F);
    public static final Supplier<Item> BLUEBERRY_MILK = registerDrink(ModItemIds.BLUEBERRY_MILK, 4, 0.3F);
    public static final Supplier<Item> STRAWBERRY_MILK = registerDrink(ModItemIds.STRAWBERRY_MILK, 4, 0.3F);
    public static final Supplier<Item> BANANA_MILK = registerDrink(ModItemIds.BANANA_MILK, 4, 0.35F);

    public static final Supplier<Item> BLUEBERRY = registerFood(ModItemIds.BLUEBERRY, 2, 0.1F);
    public static final Supplier<Item> STRAWBERRY = registerFood(ModItemIds.STRAWBERRY, 2, 0.15F);
    public static final Supplier<Item> BANANA = registerFood(ModItemIds.BANANA, 3, 0.25F);

    private ModItems() {}

    private static Supplier<Item> registerDrink (ResourceKey<Item> id, int nutrition, float saturationModifier) {
        return Services.REGISTRY.registerItem(
                id.identifier().getPath(),
                Item::new,
                () -> new Item.Properties()
                        .setId(id)
                        .stacksTo(16)
                        .usingConvertsTo(Items.GLASS_BOTTLE)
                        .food(
                                new FoodProperties.Builder()
                                        .nutrition(nutrition)
                                        .saturationModifier(saturationModifier)
                                        .alwaysEdible()
                                        .build(),
                                Consumables.DEFAULT_DRINK
                        )
        );
    }

    private static Supplier<Item> registerFood (ResourceKey<Item> id, int nutrition, float saturationModifier) {
        return Services.REGISTRY.registerItem(
                id.identifier().getPath(),
                Item::new,
                () -> new Item.Properties()
                        .setId(id)
                        .food(
                                new FoodProperties.Builder()
                                        .nutrition(nutrition)
                                        .saturationModifier(saturationModifier)
                                        .build()
                        )
        );
    }

    public static void init() {}
}
