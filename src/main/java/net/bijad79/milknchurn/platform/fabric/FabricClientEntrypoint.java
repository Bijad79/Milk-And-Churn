package net.bijad79.milknchurn.platform.fabric;

//? if fabric && >=26.1 {
import net.bijad79.milknchurn.client.renderer.WoodenMilkMixerRenderer;
import net.bijad79.milknchurn.registry.ModBlockEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;

public class FabricClientEntrypoint implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(WoodenMilkMixerRenderer.LAYER_LOCATION, WoodenMilkMixerRenderer::createLayerDefinition);
        BlockEntityRenderers.register(ModBlockEntities.WOODEN_MILK_MIXER.get(), WoodenMilkMixerRenderer::new);
    }
}
//?}
