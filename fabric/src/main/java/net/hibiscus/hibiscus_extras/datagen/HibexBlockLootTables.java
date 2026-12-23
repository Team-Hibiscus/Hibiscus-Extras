package net.hibiscus.hibiscus_extras.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.hibiscus.hibiscus_extras.util.NSBlockHolder;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

import static net.hibiscus.hibiscus_extras.datagensets.BlockLootTables.*;

public class HibexBlockLootTables extends FabricBlockLootTableProvider {

    protected HibexBlockLootTables(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        for(NSBlockHolder<?> b : SELF_LOOT_TABLE) this.dropSelf(b.get());
        for(NSBlockHolder<?> b : SELF_SLAB_LOOT_TABLE) this.add(b.get(), this::createSlabItemTable);
    }
}
