package net.bijad79.milknchurn.platform.neoforge.datagen;

//? if neoforge {
import net.bijad79.milknchurn.Constants;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

import static net.bijad79.milknchurn.registry.ModItems.*;
import static net.bijad79.milknchurn.registry.ModBlocks.*;

public class ModLanguageProvider extends LanguageProvider {
    public ModLanguageProvider(PackOutput output, String locale) {
        super(output, Constants.MOD_ID, locale);
    }

    @Override
    protected void addTranslations() {
        add("itemGroup." + Constants.MOD_ID + ".main", "Milk & Churn");

        addItem(BOTTLED_WHOLE_MILK, "Bottled Whole Milk");
        addItem(RICH_HIGHLAND_MILK, "Rich Highland Milk");
        addItem(FRESH_GOAT_MILK, "Fresh Goat Milk");
        addItem(CHOCOLATE_MILK, "Chocolate Milk");
        addItem(BLUEBERRY_MILK, "Blueberry Milk");
        addItem(STRAWBERRY_MILK, "Strawberry Milk");
        addItem(BANANA_MILK, "Banana Milk");
        addItem(BLUEBERRY, "Blueberry");
        addItem(STRAWBERRY, "Strawberry");
        addItem(BANANA, "Banana");
        addBlock(MILK_MIXER, "Milk Mixer");
    }
}
//?}