package net.bijad79.milknchurn.registry;

import com.mojang.serialization.MapCodec;
import net.bijad79.milknchurn.platform.services.Services;
import net.bijad79.milknchurn.worldgen.feature.BananaBunchFeature;

import java.util.function.Supplier;

public class ModFeatureTypes {
    public static final Supplier<MapCodec<BananaBunchFeature>> BANANA_BUNCH = Services.REGISTRY.registerFeatureType("banana_bunch", BananaBunchFeature.CODEC);
    
    public static void init() {}
}