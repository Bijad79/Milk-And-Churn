package net.bijad79.milknchurn.recipe.input;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;

public record CreamSeparatingRecipeInput(ItemStack milk, ItemStack bottles) implements RecipeInput {
    @Override
    public ItemStack getItem(int index) {
        return switch (index) {
            case 0 -> milk;
            case 1 -> bottles;
            default -> throw new IllegalArgumentException("Recipe does not contain slot " + index);
        };
    }
    
    @Override
    public int size() {
        return 2;
    }
}
