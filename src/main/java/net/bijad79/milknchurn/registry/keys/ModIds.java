package net.bijad79.milknchurn.registry.keys;

import net.bijad79.milknchurn.Constants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModIds {
    public static final ResourceKey<Item> BOTTLED_WHOLE_MILK = createItem("bottled_whole_milk");
    public static final ResourceKey<Item> RICH_HIGHLAND_MILK = createItem("rich_highland_milk");
    public static final ResourceKey<Item> FRESH_GOAT_MILK = createItem("fresh_goat_milk");
    public static final ResourceKey<Item> CHOCOLATE_MILK = createItem("chocolate_milk");
    public static final ResourceKey<Item> BLUEBERRY_MILK = createItem("blueberry_milk");
    public static final ResourceKey<Item> STRAWBERRY_MILK = createItem("strawberry_milk");
    public static final ResourceKey<Item> BANANA_MILK = createItem("banana_milk");
    public static final ResourceKey<Item> BLUEBERRY = createItem("blueberry");
    public static final ResourceKey<Item> STRAWBERRY = createItem("strawberry");
    public static final ResourceKey<Item> BANANA = createItem("banana");
    public static final ResourceKey<Item> SALT = createItem("salt");
    public static final ResourceKey<Item> SKIM_MILK = createItem("skim_milk");
    public static final ResourceKey<Item> BUTTERMILK = createItem("buttermilk");
    public static final ResourceKey<Item> SWEET_CREAM = createItem("sweet_cream");
    public static final ResourceKey<Item> UNSALTED_BUTTER = createItem("unsalted_butter");
    public static final ResourceKey<Item> SALTED_FARMHOUSE_BUTTER = createItem("salted_farmhouse_butter");

    public static final BlockItem WOODEN_MILK_MIXER = createBlockItem("wooden_milk_mixer");
    public static final BlockItem WOODEN_CHURN = createBlockItem("wooden_churn");
    
    public static final ResourceKey<Block> BLUEBERRY_BUSH = createBlock("blueberry_bush");
    public static final ResourceKey<Block> STRAWBERRY_PLANT = createBlock("strawberry_plant");
    public static final ResourceKey<Block> BANANA_BUNCH = createBlock("banana_bunch");

    private static ResourceKey<Item> createItem(String path) {
        return ResourceKey.create(Registries.ITEM, Constants.id(path));
    }

    private static ResourceKey<Block> createBlock(String path) {
        return ResourceKey.create(Registries.BLOCK, Constants.id(path));
    }

    public record BlockItem(ResourceKey<Block> block, ResourceKey<Item> item){}

    private static BlockItem createBlockItem(String path) {
        return new BlockItem(createBlock(path), createItem(path));
    }
}