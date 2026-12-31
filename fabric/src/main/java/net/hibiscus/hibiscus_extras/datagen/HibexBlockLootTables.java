package net.hibiscus.hibiscus_extras.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.hibiscus.hibiscus_extras.block.CandleSconceBlock;
import net.hibiscus.hibiscus_extras.registration.sets.CandleSconceSet;
import net.hibiscus.hibiscus_extras.util.NSBlockHolder;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import static net.hibiscus.hibiscus_extras.datagensets.BlockLootTables.*;
import static net.hibiscus.hibiscus_extras.registration.HibexBlocks.*;

public class HibexBlockLootTables extends FabricBlockLootTableProvider {

    protected HibexBlockLootTables(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    private LootTable.Builder createCandleSconceTable(Block block){
        return LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F))
                .add(this.applyExplosionDecay(block, LootItem.lootTableItem(block).apply(List.of(2, 3), (integer) -> SetItemCountFunction.setCount(ConstantValue.exactly((float)integer)).when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(block).setProperties(net.minecraft.advancements.critereon.StatePropertiesPredicate.Builder.properties().hasProperty(CandleSconceBlock.CANDLES, integer)))))));
    }

    @Override
    public void generate() {
        for(NSBlockHolder<?> b : SELF_LOOT_TABLE) this.dropSelf(b.get());
        for(NSBlockHolder<?> b : SELF_SLAB_LOOT_TABLE) this.add(b.get(), this::createSlabItemTable);

        for(CandleSconceSet css : CANDLE_SCONCES) for(NSBlockHolder<? extends CandleSconceBlock> block : css.getAllBlocks()) this.add(block.get(), this::createCandleSconceTable);
    }
}
