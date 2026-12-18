package net.bijad79.milknchurn.platform.forge;

//? if forge && >=26.1 {
import net.bijad79.milknchurn.client.renderer.WoodenMilkMixerRenderer;
import net.minecraftforge.client.event.EntityRenderersEvent;
//? if >=26.4 {
import net.bijad79.milknchurn.block.WoodenMilkMixerBlockEntity;
import net.bijad79.milknchurn.registry.ModIds;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.RegisterEvent;
//?} else {
/*import net.bijad79.milknchurn.registry.ModBlockEntities;
*///?}

final class ForgeClientEvents {
    //? if >=26.4 {
    static void register(BusGroup modBusGroup) {
        EntityRenderersEvent.RegisterLayerDefinitions.BUS.addListener(event ->
                event.registerLayerDefinition(WoodenMilkMixerRenderer.LAYER_LOCATION, WoodenMilkMixerRenderer::createLayerDefinition));

        BlockEntityRendererProvider<WoodenMilkMixerBlockEntity, WoodenMilkMixerRenderer.State> provider = WoodenMilkMixerRenderer::new;
        RegisterEvent.getBus(modBusGroup).addListener(event ->
                event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, ModIds.WOODEN_MILK_MIXER.block().identifier(), () -> provider));
    }
    //?} else {
    /*static void register() {
        EntityRenderersEvent.RegisterLayerDefinitions.BUS.addListener(event ->
                event.registerLayerDefinition(WoodenMilkMixerRenderer.LAYER_LOCATION, WoodenMilkMixerRenderer::createLayerDefinition));

        EntityRenderersEvent.RegisterRenderers.BUS.addListener(event ->
                event.registerBlockEntityRenderer(ModBlockEntities.WOODEN_MILK_MIXER.get(), WoodenMilkMixerRenderer::new));
    }
    *///?}

    private ForgeClientEvents() {}
}
//?}
