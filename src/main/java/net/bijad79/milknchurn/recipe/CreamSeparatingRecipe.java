package net.bijad79.milknchurn.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.bijad79.milknchurn.recipe.input.CreamSeparatingRecipeInput;
import net.bijad79.milknchurn.registry.ModRecipes;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;

import java.util.Optional;

public record CreamSeparatingRecipe(Ingredient milk, int milkCount, int emptyBottleCount, ItemStackTemplate output,
                                    Optional<ItemStackTemplate> secondaryOutput, int manualTime, int autoTime) implements Recipe<CreamSeparatingRecipeInput> {
    public static final int DEFAULT_MANUAL_TIME = 60;
    public static final int DEFAULT_AUTO_TIME = 200;
    
    public static final MapCodec<CreamSeparatingRecipe> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Ingredient.CODEC.fieldOf("milk").forGetter(CreamSeparatingRecipe::milk),
            ExtraCodecs.POSITIVE_INT.optionalFieldOf("milk_count", 1).forGetter(CreamSeparatingRecipe::milkCount),
            ExtraCodecs.NON_NEGATIVE_INT.optionalFieldOf("empty_bottle_count", 0).forGetter(CreamSeparatingRecipe::emptyBottleCount),
            ItemStackTemplate.CODEC.fieldOf("output").forGetter(CreamSeparatingRecipe::output),
            ItemStackTemplate.CODEC.optionalFieldOf("secondary_output").forGetter(CreamSeparatingRecipe::secondaryOutput),
            ExtraCodecs.POSITIVE_INT.optionalFieldOf("manual_time", DEFAULT_MANUAL_TIME).forGetter(CreamSeparatingRecipe::manualTime),
            ExtraCodecs.POSITIVE_INT.optionalFieldOf("auto_time", DEFAULT_AUTO_TIME).forGetter(CreamSeparatingRecipe::autoTime)).apply(instance, CreamSeparatingRecipe::new)
    );
    
    public static final StreamCodec<RegistryFriendlyByteBuf, CreamSeparatingRecipe> STREAM_CODEC = StreamCodec.composite(
            Ingredient.CONTENTS_STREAM_CODEC, CreamSeparatingRecipe::milk,
            ByteBufCodecs.VAR_INT, CreamSeparatingRecipe::milkCount,
            ByteBufCodecs.VAR_INT, CreamSeparatingRecipe::emptyBottleCount,
            ItemStackTemplate.STREAM_CODEC, CreamSeparatingRecipe::output,
            ByteBufCodecs.optional(ItemStackTemplate.STREAM_CODEC), CreamSeparatingRecipe::secondaryOutput,
            ByteBufCodecs.VAR_INT, CreamSeparatingRecipe::manualTime,
            ByteBufCodecs.VAR_INT, CreamSeparatingRecipe::autoTime,
            CreamSeparatingRecipe::new
    );
    
    @Override
    public boolean matches(CreamSeparatingRecipeInput input, Level level) {
        return milk.test(input.milk()) && input.milk().getCount() >= milkCount &&
                (emptyBottleCount == 0 || input.bottles().is(Items.GLASS_BOTTLE) && input.bottles().getCount() >= emptyBottleCount);
    }
    
    @Override
    public ItemStack assemble(CreamSeparatingRecipeInput input) {
        return output.create();
    }
    
    public ItemStack assembleSecondary() {
        return secondaryOutput.map(ItemStackTemplate::create).orElse(ItemStack.EMPTY);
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
    public RecipeSerializer<? extends Recipe<CreamSeparatingRecipeInput>> getSerializer() {
        return ModRecipes.CREAM_SEPARATING_SERIALIZER.get();
    }
    
    @Override
    public RecipeType<? extends Recipe<CreamSeparatingRecipeInput>> getType() {
        return ModRecipes.CREAM_SEPARATING_TYPE.get();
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
