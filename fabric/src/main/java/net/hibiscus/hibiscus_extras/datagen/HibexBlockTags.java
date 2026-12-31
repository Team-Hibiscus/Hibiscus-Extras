package net.hibiscus.hibiscus_extras.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.hibiscus.hibiscus_extras.block.CandleSconceBlock;
import net.hibiscus.hibiscus_extras.registration.sets.BlockSet;
import net.hibiscus.hibiscus_extras.registration.sets.CandleSconceSet;
import net.hibiscus.hibiscus_extras.registration.sets.ColouredBlockSet;
import net.hibiscus.hibiscus_extras.util.NSBlockHolder;
import net.hibiscus.hibiscus_extras.util.NSBlockItemHolder;
import net.hibiscus.hibiscus_extras.util.NSColours;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

import static net.hibiscus.hibiscus_extras.datagensets.LangSets.*;
import static net.hibiscus.hibiscus_extras.registration.HibexBlocks.*;

public class HibexBlockTags extends FabricTagProvider.BlockTagProvider {
    public HibexBlockTags(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }


    private void addBlockSetTags(BlockSet bs){
        for(NSBlockItemHolder<? extends Block> holder : bs.getAllBlocks()){
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(holder.getKey());
        }
        for(BlockSet.Variant v : bs.getVariants()) {
            if (bs.hasWall(v)) tag(BlockTags.WALLS).add(bs.getWall(v).getKey());
            if (bs.hasSlab(v)) tag(BlockTags.SLABS).add(bs.getSlab(v).getKey());
            if (bs.hasStairs(v)) tag(BlockTags.STAIRS).add(bs.getStairs(v).getKey());
        }
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        for (BlockSet bs : ALL_BLOCK_SHAPESETS){
            addBlockSetTags(bs);
        }

        for (ColouredBlockSet cbs : ALL_COLOURED_SHAPESETS) {
            for(NSColours.Color c : NSColours.COLORS){
                addBlockSetTags(cbs.getColour(c));
            }
        }

        for(CandleSconceSet css : CANDLE_SCONCES) {
            for(NSBlockHolder<? extends CandleSconceBlock> block : css.getAllBlocks()) tag(BlockTags.CANDLES).add(block.getKey());
        }

        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(LARGE_LANTERN.getKey());
        tag(BlockTags.HOGLIN_REPELLENTS).add(LARGE_SOUL_LANTERN.getKey());
        tag(BlockTags.PIGLIN_REPELLENTS).add(LARGE_SOUL_LANTERN.getKey());
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(LARGE_SOUL_LANTERN.getKey());
    }
}
