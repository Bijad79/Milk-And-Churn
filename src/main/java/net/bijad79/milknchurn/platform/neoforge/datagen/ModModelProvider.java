package net.bijad79.milknchurn.platform.neoforge.datagen;

//? if neoforge && 26.4 {
import net.bijad79.milknchurn.registry.ModBlocks;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;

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
        itemModels.generateFlatItem(CHOCOLATE_MILK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(BLUEBERRY_MILK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(STRAWBERRY_MILK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(BANANA_MILK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(BLUEBERRY.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(STRAWBERRY.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(BANANA.get(), ModelTemplates.FLAT_ITEM);

        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(ModBlocks.WOODEN_MILK_MIXER.get(),
                plainVariant(ModelLocationUtils.getModelLocation(ModBlocks.WOODEN_MILK_MIXER.get()))).with(ROTATION_HORIZONTAL_FACING));
    }
}
//?}