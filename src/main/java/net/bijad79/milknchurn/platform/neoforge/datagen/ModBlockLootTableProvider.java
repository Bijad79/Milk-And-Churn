package net.bijad79.milknchurn.platform.neoforge.datagen;

//? if neoforge && 26.4 {
import net.bijad79.milknchurn.block.plant.BananaBunchBlock;
import net.bijad79.milknchurn.block.plant.BerryBushBlock;
import net.bijad79.milknchurn.platform.neoforge.NeoForgeRegistryHelper;
import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.Holder;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.MatchBlock;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.Set;

import static net.bijad79.milknchurn.registry.ModBlocks.*;
import static net.bijad79.milknchurn.registry.ModItems.*;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    public ModBlockLootTableProvider(Context output) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), output);
    }

    @Override
    protected void generate() {
        dropSelf(WOODEN_MILK_MIXER.get());
        
        createBerryBushDrop(BLUEBERRY_BUSH.get(), BLUEBERRY.get());
        createBerryBushDrop(STRAWBERRY_PLANT.get(), STRAWBERRY.get());
        add(BANANA_BUNCH.get(),
                block -> LootTable.lootTable()
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(ContextIntProviders.exactly(1))
                                        .when(
                                                MatchBlock.blockMatches(
                                                        this.blocks,
                                                        block,
                                                        StatePropertiesPredicate.Builder.properties()
                                                                .hasProperty(BananaBunchBlock.AGE, 2)
                                                )
                                        )
                                        .add(
                                                this.applyExplosionDecay(
                                                        block,
                                                        LootItem.lootTableItem(BANANA.get())
                                                                .apply(
                                                                        SetItemCountFunction.setCount(
                                                                                ContextIntProviders.between(2, 4)
                                                                        )
                                                                )
                                                )
                                        )
                        )
        );
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return NeoForgeRegistryHelper.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
    
    private void createBerryBushDrop(Block bush, Item berry) {
        add(bush,
                block -> this.applyExplosionDecay(
                        block,
                        LootTable.lootTable()
                                .withPool(
                                        LootPool.lootPool()
                                                .when(
                                                        MatchBlock.blockMatches(
                                                                this.blocks, bush, StatePropertiesPredicate.Builder.properties().hasProperty(BerryBushBlock.AGE, 3)
                                                        )
                                                )
                                                .add(LootItem.lootTableItem(berry))
                                                .apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 3)))
                                                .apply(ApplyBonusCount.addUniformBonusCount(this.enchantments.getOrThrow(Enchantments.FORTUNE)))
                                )
                                .withPool(
                                        LootPool.lootPool()
                                                .when(
                                                        MatchBlock.blockMatches(
                                                                this.blocks, bush, StatePropertiesPredicate.Builder.properties().hasProperty(BerryBushBlock.AGE, 2)
                                                        )
                                                )
                                                .add(LootItem.lootTableItem(berry))
                                                .apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 2)))
                                                .apply(ApplyBonusCount.addUniformBonusCount(this.enchantments.getOrThrow(Enchantments.FORTUNE)))
                                )
                )
        );
    }
}
//?}