package net.bijad79.milknchurn.platform.fabric;

//? if fabric && >=26.1 {
import net.bijad79.milknchurn.client.renderer.WoodenMilkMixerRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
//? if >=26.4 {
import net.bijad79.milknchurn.block.WoodenMilkMixerBlockEntity;
import net.bijad79.milknchurn.registry.ModIds;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Registry;
//?} else {
/*import net.bijad79.milknchurn.registry.ModBlockEntities;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
*///?}

public class FabricClientEntrypoint implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(WoodenMilkMixerRenderer.LAYER_LOCATION, WoodenMilkMixerRenderer::createLayerDefinition);
        //? if >=26.4 {
        BlockEntityRendererProvider<WoodenMilkMixerBlockEntity, WoodenMilkMixerRenderer.State> provider = WoodenMilkMixerRenderer::new;
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModIds.WOODEN_MILK_MIXER.block().identifier(), provider);
        //?} else {
        /*BlockEntityRenderers.register(ModBlockEntities.WOODEN_MILK_MIXER.get(), WoodenMilkMixerRenderer::new);
        *///?}
    }
}
//?}
