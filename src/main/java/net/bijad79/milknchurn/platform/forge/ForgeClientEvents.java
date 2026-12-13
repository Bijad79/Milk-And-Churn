package net.bijad79.milknchurn.platform.forge;

//? if forge && >=26.1 {
import net.bijad79.milknchurn.client.renderer.WoodenMilkMixerRenderer;
import net.bijad79.milknchurn.registry.ModBlockEntities;
import net.minecraftforge.client.event.EntityRenderersEvent;

final class ForgeClientEvents {
    static void register() {
        EntityRenderersEvent.RegisterLayerDefinitions.BUS.addListener(event ->
                event.registerLayerDefinition(WoodenMilkMixerRenderer.LAYER_LOCATION, WoodenMilkMixerRenderer::createLayerDefinition));

        EntityRenderersEvent.RegisterRenderers.BUS.addListener(event ->
                event.registerBlockEntityRenderer(ModBlockEntities.WOODEN_MILK_MIXER.get(), WoodenMilkMixerRenderer::new));
    }

    private ForgeClientEvents() {}
}
//?}
