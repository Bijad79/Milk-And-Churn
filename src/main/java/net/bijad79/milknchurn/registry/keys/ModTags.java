package net.bijad79.milknchurn.registry.keys;

import net.bijad79.milknchurn.Constants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Items {
        public static final TagKey<Item> MILK_BOTTLES = modItemTag("milk_bottles");
        public static final TagKey<Item> FLAVORED_MILKS = modItemTag("flavored_milks");
        public static final TagKey<Item> BLUEBERRIES = commonItemTag("fruits/blueberry");
        public static final TagKey<Item> STRAWBERRIES = commonItemTag("fruits/strawberry");
        public static final TagKey<Item> BANANAS = commonItemTag("fruits/banana");
        public static final TagKey<Item> SALTS = commonItemTag("salts");
        public static final TagKey<Item> BUTTERS = commonItemTag("butters");

        private static TagKey<Item> modItemTag(String path) {
            return TagKey.create(Registries.ITEM, Constants.id(path));
        }

        private static TagKey<Item> commonItemTag(String path) {
            return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", path));
        }
    }
    
    public static class Blocks {
        public static final TagKey<Block> BANANA_LOGS = modBlockTag("banana_logs");
        public static final TagKey<Block> CAULDRON_HEAT_SOURCES = modBlockTag("cauldron_heat_sources");
        
        private static TagKey<Block> modBlockTag(String path) {
            return TagKey.create(Registries.BLOCK, Constants.id(path));
        }
    }
    
    public static class Biomes {
        public static final TagKey<Biome> HAS_BLUEBERRY_BUSH = modBiomeTag("has_blueberry_bush");
        public static final TagKey<Biome> HAS_STRAWBERRY_PLANT = modBiomeTag("has_strawberry_plant");
        public static final TagKey<Biome> HAS_BANANA_BUNCH = modBiomeTag("has_banana_bunch");
        
        private static TagKey<Biome> modBiomeTag(String path) {
            return TagKey.create(Registries.BIOME, Constants.id(path));
        }
    }
}