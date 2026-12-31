package net.bijad79.milknchurn.platform.neoforge.datagen;

//? if neoforge && 26.4 {
import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.block.WoodenChurnBlock;
import net.bijad79.milknchurn.block.plant.BananaBunchBlock;
import net.bijad79.milknchurn.block.plant.BerryBushBlock;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;

import java.util.function.Function;

import static net.bijad79.milknchurn.registry.ModBlocks.*;
import static net.bijad79.milknchurn.registry.ModItems.*;
import static net.minecraft.client.data.models.BlockModelGenerators.ROTATION_HORIZONTAL_FACING;
import static net.minecraft.client.data.models.BlockModelGenerators.plainVariant;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModels.generateFlatItem(BOTTLED_WHOLE_MILK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(RICH_HIGHLAND_MILK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(FRESH_GOAT_MILK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(SKIM_MILK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(BUTTERMILK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(CHOCOLATE_MILK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(BLUEBERRY_MILK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(STRAWBERRY_MILK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(BANANA_MILK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(BLUEBERRY.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(STRAWBERRY.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(BANANA.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(SALT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(UNSALTED_BUTTER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(SALTED_FARMHOUSE_BUTTER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(SWEET_CREAM.get(), ModelTemplates.FLAT_ITEM);

        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(WOODEN_MILK_MIXER.get(),
                plainVariant(ModelLocationUtils.getModelLocation(WOODEN_MILK_MIXER.get()))).with(ROTATION_HORIZONTAL_FACING));
        
        itemModels.itemModelOutput.accept(WOODEN_CHURN.get().asItem(), ItemModelUtils.plainModel(Constants.id("block/wooden_churn_down")));
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(WOODEN_CHURN.get())
                        .with(BlockModelGenerators.createBooleanModelDispatch(
                                WoodenChurnBlock.PLUNGER_UP,
                                BlockModelGenerators.plainVariant(Constants.id("block/wooden_churn")),
                                BlockModelGenerators.plainVariant(Constants.id("block/wooden_churn_down"))))
                        .with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
        
        registerBerryBush(blockModels, BLUEBERRY_BUSH.get(), ModelTemplates.CROSS, TextureMapping::cross);
        registerBerryBush(blockModels, STRAWBERRY_PLANT.get(), ModelTemplates.CROSS, TextureMapping::cross);
        registerBananaBunch(blockModels, BANANA_BUNCH.get());
    }
    
    private static void registerBerryBush(BlockModelGenerators blockModels, Block bush, ModelTemplate modelTemplate, Function<Material, TextureMapping> textureMapping) {
        blockModels.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(bush)
                        .with(PropertyDispatch.initial(BerryBushBlock.AGE)
                                .generate(age -> BlockModelGenerators.plainVariant(
                                        blockModels.createSuffixedVariant(bush, "_stage" + age, modelTemplate, textureMapping)))));
    }
    
    private static void registerBananaBunch(BlockModelGenerators blockModels, Block bunch) {
        blockModels.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(bunch)
                        .with(PropertyDispatch.initial(BananaBunchBlock.AGE).generate(age -> BlockModelGenerators.plainVariant(
                                ModelLocationUtils.getModelLocation(bunch, "_stage" + age)))).with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING_ALT));
    }
}
//?}