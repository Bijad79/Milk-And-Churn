package net.bijad79.milknchurn.registry.keys;

import net.bijad79.milknchurn.Constants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public class ModWorldgenKeys {
    public static final ResourceKey<Feature> BLUEBERRY_BUSH = createFeatureKey("blueberry_bush");
    public static final ResourceKey<Feature> STRAWBERRY_PLANT = createFeatureKey("strawberry_plant");
    public static final ResourceKey<Feature> BANANA_BUNCH = createFeatureKey("banana_bunch");
    
    public static final ResourceKey<PlacedFeature> BLUEBERRY_BUSH_PLACED = createPlacedKey("blueberry_bush_placed");
    public static final ResourceKey<PlacedFeature> STRAWBERRY_PLANT_PLACED = createPlacedKey("strawberry_plant_placed");
    public static final ResourceKey<PlacedFeature> BANANA_BUNCH_PLACED = createPlacedKey("banana_bunch_placed");
    
    private static ResourceKey<Feature> createFeatureKey(String path) {
        return ResourceKey.create(Registries.FEATURE, Constants.id(path));
    }
    
    private static ResourceKey<PlacedFeature> createPlacedKey(String path) {
        return ResourceKey.create(Registries.PLACED_FEATURE, Constants.id(path));
    }
}
