package net.bijad79.milknchurn.registry.keys;

import net.bijad79.milknchurn.Constants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Items {
        public static final TagKey<Item> MILK_BOTTLES = modTag("milk_bottles");
        public static final TagKey<Item> FLAVORED_MILKS = modTag("flavored_milks");
        public static final TagKey<Item> BLUEBERRIES = commonTag("fruits/blueberry");
        public static final TagKey<Item> STRAWBERRIES = commonTag("fruits/strawberry");
        public static final TagKey<Item> BANANAS = commonTag("fruits/banana");

        private static TagKey<Item> modTag(String path) {
            return TagKey.create(Registries.ITEM, Constants.id(path));
        }

        private static TagKey<Item> commonTag(String path) {
            return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", path));
        }
    }
    
    public static class Blocks {
        public static final TagKey<Block> BANANA_LOGS = modTag("banana_logs");
        
        private static TagKey<Block> modTag(String path) {
            return TagKey.create(Registries.BLOCK, Constants.id(path));
        }
    }
}