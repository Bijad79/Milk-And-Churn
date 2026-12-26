package net.bijad79.milknchurn.platform.neoforge;

//? if neoforge {
import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.block.renderer.WoodenMilkMixerRenderer;
import net.bijad79.milknchurn.recipe.cache.ClientMilkMixingRecipes;
import net.bijad79.milknchurn.registry.ModRecipes;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RecipesReceivedEvent;
//? if >=26.4 {
import net.bijad79.milknchurn.block.entity.WoodenMilkMixerBlockEntity;
import net.bijad79.milknchurn.registry.keys.ModIds;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.neoforged.neoforge.registries.RegisterEvent;
//?} else {
/*import net.bijad79.milknchurn.registry.ModBlockEntities;
 *///?}

import java.util.List;

@EventBusSubscriber(modid = Constants.MOD_ID, value = Dist.CLIENT)
public final class NeoForgeClientEvents {
    
    @SubscribeEvent
    public static void onRecipesReceived(RecipesReceivedEvent event) {
        if (event.getRecipeTypes().contains(ModRecipes.MILK_MIXING_TYPE.get())) {
            ClientMilkMixingRecipes.update(List.copyOf(event.getRecipeMap().byType(ModRecipes.MILK_MIXING_TYPE.get())));
        }
    }
    
    @SubscribeEvent
    public static void onRegisterLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(WoodenMilkMixerRenderer.LAYER_LOCATION, WoodenMilkMixerRenderer::createBodyLayer);
    }
    
    //? if >=26.4 {
    @SubscribeEvent
    public static void onRegisterClient(RegisterEvent event) {
        BlockEntityRendererProvider<WoodenMilkMixerBlockEntity, WoodenMilkMixerRenderer.WoodenMilkMixerRendererState> provider = WoodenMilkMixerRenderer::new;
        event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, ModIds.WOODEN_MILK_MIXER.block().identifier(), () -> provider);
    }
    //?} else {
    /*@SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ModBlockEntities.WOODEN_MILK_MIXER.get(), WoodenMilkMixerRenderer::new);
    }
    *///?}
    
    @SubscribeEvent
    public static void onLoggingOut(ClientPlayerNetworkEvent.LoggingOut event) {
        ClientMilkMixingRecipes.clear();
    }
}
//?}