package net.bijad79.milknchurn.platform.neoforge.datagen.tag;

//? if neoforge && 26.4 {
import net.bijad79.milknchurn.registry.keys.ModIds;
import net.bijad79.milknchurn.registry.keys.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {
    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(ModTags.Items.MILK_BOTTLES)
                .add(ModIds.BOTTLED_WHOLE_MILK)
                .add(ModIds.RICH_HIGHLAND_MILK)
                .add(ModIds.FRESH_GOAT_MILK)
                .add(ModIds.SKIM_MILK);

        tag(ModTags.Items.FLAVORED_MILKS)
                .add(ModIds.CHOCOLATE_MILK)
                .add(ModIds.BLUEBERRY_MILK)
                .add(ModIds.STRAWBERRY_MILK)
                .add(ModIds.BANANA_MILK);

        tag(ModTags.Items.BLUEBERRIES).add(ModIds.BLUEBERRY);
        tag(ModTags.Items.STRAWBERRIES).add(ModIds.STRAWBERRY);
        tag(ModTags.Items.BANANAS).add(ModIds.BANANA);
        
        tag(ModTags.Items.SALTS).add(ModIds.SALT);
        
        tag(ModTags.Items.BUTTERS)
                .add(ModIds.UNSALTED_BUTTER)
                .add(ModIds.SALTED_FARMHOUSE_BUTTER);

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
                .add(ModIds.BLUEBERRY)
                .add(ModIds.STRAWBERRY);
    }
}
//?}