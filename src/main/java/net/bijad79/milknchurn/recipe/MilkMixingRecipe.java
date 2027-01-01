package net.bijad79.milknchurn.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.bijad79.milknchurn.block.entity.WoodenMilkMixerBlockEntity;
import net.bijad79.milknchurn.recipe.input.MilkMixingRecipeInput;
import net.bijad79.milknchurn.registry.ModRecipes;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ARGB;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;

public record MilkMixingRecipe(Ingredient milk, Ingredient flavor, ItemStackTemplate output, int liquidColor) implements Recipe<MilkMixingRecipeInput> {
    public static final MapCodec<MilkMixingRecipe> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Ingredient.CODEC.fieldOf("milk").forGetter(MilkMixingRecipe::milk),
            Ingredient.CODEC.fieldOf("flavor").forGetter(MilkMixingRecipe::flavor),
            ItemStackTemplate.CODEC.fieldOf("output").forGetter(MilkMixingRecipe::output),
            ExtraCodecs.STRING_RGB_COLOR.optionalFieldOf("liquid_color", WoodenMilkMixerBlockEntity.BASE_MILK_COLOR).forGetter(MilkMixingRecipe::liquidColor)).apply(instance, MilkMixingRecipe::new)
    );
    
    public static final StreamCodec<RegistryFriendlyByteBuf, MilkMixingRecipe> STREAM_CODEC = StreamCodec.composite(
            Ingredient.CONTENTS_STREAM_CODEC, MilkMixingRecipe::milk,
            Ingredient.CONTENTS_STREAM_CODEC, MilkMixingRecipe::flavor,
            ItemStackTemplate.STREAM_CODEC, MilkMixingRecipe::output,
            ByteBufCodecs.INT, MilkMixingRecipe::liquidColor,
            MilkMixingRecipe::new
    );
    
    public MilkMixingRecipe {
        liquidColor = ARGB.opaque(liquidColor);
    }
    
    public MilkMixingRecipe(Ingredient milk, Ingredient flavor, ItemStackTemplate output) {
        this(milk, flavor, output, WoodenMilkMixerBlockEntity.BASE_MILK_COLOR);
    }
    
    @Override
    public boolean matches(MilkMixingRecipeInput input, Level level) {
        return milk.test(input.milk()) && flavor.test(input.flavor());
    }
    
    @Override
    public ItemStack assemble(MilkMixingRecipeInput input) {
        return output.create();
    }
    
    @Override
    public boolean showNotification() {
        return false;
    }
    
    @Override
    public String group() {
        return "";
    }
    
    @Override
    public RecipeSerializer<? extends Recipe<MilkMixingRecipeInput>> getSerializer() {
        return ModRecipes.MILK_MIXING_SERIALIZER.get();
    }
    
    @Override
    public RecipeType<? extends Recipe<MilkMixingRecipeInput>> getType() {
        return ModRecipes.MILK_MIXING_TYPE.get();
    }
    
    @Override
    public PlacementInfo placementInfo() {
        return PlacementInfo.NOT_PLACEABLE;
    }
    
    @Override
    public RecipeBookCategory recipeBookCategory() {
        return RecipeBookCategories.CRAFTING_MISC;
    }
    
    @Override
    public boolean isSpecial() {
        return true;
    }
}