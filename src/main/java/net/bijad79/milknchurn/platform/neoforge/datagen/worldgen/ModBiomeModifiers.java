package net.bijad79.milknchurn.platform.neoforge.datagen.worldgen;

//? if neoforge && 26.4 {
import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.registry.keys.ModTags;
import net.bijad79.milknchurn.registry.keys.ModWorldgenKeys;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ModBiomeModifiers {
    public static final ResourceKey<BiomeModifier> ADD_BLUEBERRY_BUSH = createBiomeKey("add_blueberry_bush");
    public static final ResourceKey<BiomeModifier> ADD_STRAWBERRY_PLANT = createBiomeKey("add_strawberry_plant");
    public static final ResourceKey<BiomeModifier> ADD_BANANA_BUNCH = createBiomeKey("add_banana_bunch");
    
    public static void bootstrap(BootstrapContext<BiomeModifier> context) {
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        HolderGetter<PlacedFeature> placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        
        context.register(ADD_BLUEBERRY_BUSH, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(ModTags.Biomes.HAS_BLUEBERRY_BUSH),
                HolderSet.direct(placedFeatures.getOrThrow(ModWorldgenKeys.BLUEBERRY_BUSH_PLACED)),
                GenerationStep.Decoration.VEGETAL_DECORATION));
        
        context.register(ADD_STRAWBERRY_PLANT, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(ModTags.Biomes.HAS_STRAWBERRY_PLANT),
                HolderSet.direct(placedFeatures.getOrThrow(ModWorldgenKeys.STRAWBERRY_PLANT_PLACED)),
                GenerationStep.Decoration.VEGETAL_DECORATION));
        
        context.register(ADD_BANANA_BUNCH, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(ModTags.Biomes.HAS_BANANA_BUNCH),
                HolderSet.direct(placedFeatures.getOrThrow(ModWorldgenKeys.BANANA_BUNCH_PLACED)),
                GenerationStep.Decoration.VEGETAL_DECORATION));
    }
    
    private static ResourceKey<BiomeModifier> createBiomeKey(String path) {
        return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, Constants.id(path));
    }
}
//?}