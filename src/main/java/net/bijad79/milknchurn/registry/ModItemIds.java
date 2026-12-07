package net.bijad79.milknchurn.registry;

import net.bijad79.milknchurn.Constants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItemIds {

    public static final ResourceKey<Item> BOTTLED_WHOLE_MILK = create("bottled_whole_milk");
    public static final ResourceKey<Item> RICH_HIGHLAND_MILK = create("rich_highland_milk");
    public static final ResourceKey<Item> FRESH_GOAT_MILK = create("fresh_goat_milk");
    public static final ResourceKey<Item> CHOCOLATE_MILK = create("chocolate_milk");
    public static final ResourceKey<Item> BLUEBERRY_MILK = create("blueberry_milk");
    public static final ResourceKey<Item> STRAWBERRY_MILK = create("strawberry_milk");
    public static final ResourceKey<Item> BANANA_MILK = create("banana_milk");
    public static final ResourceKey<Item> BLUEBERRY = create("blueberry");
    public static final ResourceKey<Item> STRAWBERRY = create("strawberry");
    public static final ResourceKey<Item> BANANA = create("banana");

    private static ResourceKey<Item> create(String name) {
        return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Constants.MOD_ID,  name));
    }
}
