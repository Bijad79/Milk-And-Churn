package net.bijad79.milknchurn.platform.neoforge.datagen;

//? if neoforge && 26.4 {
import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.registry.keys.ModTags;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

import static net.bijad79.milknchurn.registry.ModBlocks.*;
import static net.bijad79.milknchurn.registry.ModItems.*;

public class ModLanguageProvider extends LanguageProvider {
    public ModLanguageProvider(PackOutput output) {
        super(output, "en_us");
    }

    @Override
    protected void addTranslations() {
        addItem(BOTTLED_WHOLE_MILK, "Bottled Whole Milk");
        addItem(RICH_HIGHLAND_MILK, "Rich Highland Milk");
        addItem(FRESH_GOAT_MILK, "Fresh Goat Milk");
        addItem(SKIM_MILK, "Skim Milk");
        addItem(BUTTERMILK, "Buttermilk");
        addItem(CHOCOLATE_MILK, "Chocolate Milk");
        addItem(BLUEBERRY_MILK, "Blueberry Milk");
        addItem(STRAWBERRY_MILK, "Strawberry Milk");
        addItem(BANANA_MILK, "Banana Milk");
        addItem(BLUEBERRY, "Blueberry");
        addItem(STRAWBERRY, "Strawberry");
        addItem(BANANA, "Banana");
        addItem(SALT, "Salt");
        addItem(UNSALTED_BUTTER, "Unsalted Butter");
        addItem(SALTED_FARMHOUSE_BUTTER, "Salted Farmhouse Butter");
        addItem(SWEET_CREAM, "Sweet Cream");

        addBlock(WOODEN_MILK_MIXER, "Wooden Milk Mixer");
        addBlock(WOODEN_CHURN, "Wooden Churn");
        addBlock(BLUEBERRY_BUSH, "Blueberry Bush");
        addBlock(STRAWBERRY_PLANT, "Strawberry Plant");
        addBlock(BANANA_BUNCH, "Banana Bunch");

        add("itemGroup." + Constants.MOD_ID + ".main", Constants.MOD_NAME);
        add(ModTags.Items.MILK_BOTTLES, "Milk Bottles");
        add(ModTags.Items.FLAVORED_MILKS, "Flavored Milks");
        add(ModTags.Items.BLUEBERRIES, "Blueberries");
        add(ModTags.Items.STRAWBERRIES, "Strawberries");
        add(ModTags.Items.BANANAS, "Bananas");
        add(ModTags.Items.SALTS, "Salts");
        add(ModTags.Items.BUTTERS, "Butters");
    }
}
//?}