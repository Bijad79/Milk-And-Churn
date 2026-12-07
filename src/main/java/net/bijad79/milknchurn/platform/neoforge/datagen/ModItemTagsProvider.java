package net.bijad79.milknchurn.platform.neoforge.datagen;

//? if neoforge {
import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.registry.ModItemIds;
import net.bijad79.milknchurn.registry.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {

    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Constants.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(ModTags.Items.MILK_BOTTLES)
                .add(ModItemIds.BOTTLED_WHOLE_MILK)
                .add(ModItemIds.RICH_HIGHLAND_MILK)
                .add(ModItemIds.FRESH_GOAT_MILK);

        tag(ModTags.Items.FLAVORED_MILKS)
                .add(ModItemIds.CHOCOLATE_MILK)
                .add(ModItemIds.BLUEBERRY_MILK)
                .add(ModItemIds.STRAWBERRY_MILK)
                .add(ModItemIds.BANANA_MILK);

        tag(ModTags.Items.BLUEBERRIES).add(ModItemIds.BLUEBERRY);
        tag(ModTags.Items.STRAWBERRIES).add(ModItemIds.STRAWBERRY);
        tag(ModTags.Items.BANANAS).add(ModItemIds.BANANA);

        tag(Tags.Items.DRINKS_MILK)
                .addTag(ModTags.Items.MILK_BOTTLES)
                .addTag(ModTags.Items.FLAVORED_MILKS);

        tag(Tags.Items.FOODS_BERRY)
                .addTag(ModTags.Items.BLUEBERRIES)
                .addTag(ModTags.Items.STRAWBERRIES);

        tag(Tags.Items.FOODS_FRUIT)
                .addTag(ModTags.Items.BLUEBERRIES)
                .addTag(ModTags.Items.STRAWBERRIES)
                .addTag(ModTags.Items.BANANAS);

        tag(ItemTags.FOX_FOOD)
                .add(ModItemIds.BLUEBERRY)
                .add(ModItemIds.STRAWBERRY);
    }
}
//?}