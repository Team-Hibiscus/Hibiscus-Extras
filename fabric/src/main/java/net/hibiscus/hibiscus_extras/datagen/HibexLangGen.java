package net.hibiscus.hibiscus_extras.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.hibiscus.hibiscus_extras.block.CandleSconceBlock;
import net.hibiscus.hibiscus_extras.item.CandleSconceItem;
import net.hibiscus.hibiscus_extras.registration.HibexBlocks;
import net.hibiscus.hibiscus_extras.registration.sets.BlockSet;
import net.hibiscus.hibiscus_extras.registration.sets.CandleSconceSet;
import net.hibiscus.hibiscus_extras.registration.sets.ColouredBlockSet;
import net.hibiscus.hibiscus_extras.util.NSBlockHolder;
import net.hibiscus.hibiscus_extras.util.NSColours;
import net.hibiscus.hibiscus_extras.util.NSHolder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.concurrent.CompletableFuture;

import static net.hibiscus.hibiscus_extras.datagensets.LangSets.*;
import static net.hibiscus.hibiscus_extras.registration.HibexBlocks.*;
import static net.hibiscus.hibiscus_extras.registration.HibexItems.*;

public class HibexLangGen extends FabricLanguageProvider {
    protected HibexLangGen(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    private static String capitalizeString(String string) {
        char[] chars = string.toLowerCase().toCharArray();
        boolean found = false;
        for (int i = 0; i < chars.length; i++) {
            if (!found && Character.isLetter(chars[i])) {
                chars[i] = Character.toUpperCase(chars[i]);
                found = true;
            } else if (Character.isWhitespace(chars[i]) || chars[i] == '.' || chars[i] == '\'') {
                found = false;
            }
        }
        return String.valueOf(chars);
    }

    private void generateBlockTranslations(Block block, TranslationBuilder translationBuilder) {
        String temp = capitalizeString(BuiltInRegistries.BLOCK.getKey(block).getPath().replace("_", " "));
        translationBuilder.add(block, temp);
    }

    private void generateItemTranslations(Item item, TranslationBuilder translationBuilder) {
        String temp = capitalizeString(BuiltInRegistries.ITEM.getKey(item).getPath().replace("_", " "));
        translationBuilder.add(item, temp);
    }

    private void generateShapesetTranslations(BlockSet bs, TranslationBuilder translationBuilder){
        for(BlockSet.Variant v : bs.getVariants()) {
            if (bs.hasBase(v)) generateBlockTranslations(bs.getBase(v).get(), translationBuilder);
            if (bs.hasStairs(v)) generateBlockTranslations(bs.getStairs(v).get(), translationBuilder);
            if (bs.hasSlab(v)) generateBlockTranslations(bs.getSlab(v).get(), translationBuilder);
            if (bs.hasWall(v)) generateBlockTranslations(bs.getWall(v).get(), translationBuilder);
        }
        if(bs.hasPillar()) generateBlockTranslations(bs.getPillar().get(), translationBuilder);
    }


    @Override
    public void generateTranslations(HolderLookup.Provider provider, TranslationBuilder translationBuilder) {
        generateBlockTranslations(HibexBlocks.LARGE_LANTERN.get(), translationBuilder);
        generateBlockTranslations(HibexBlocks.LARGE_SOUL_LANTERN.get(), translationBuilder);

        //for(NSHolder<Item, CandleSconceItem> h : CANDLE_SCONCE_ITEMS) generateItemTranslations(h.get(), translationBuilder);
        for(CandleSconceSet css : CANDLE_SCONCES) for(NSBlockHolder<? extends CandleSconceBlock> block : css.getAllBlocks())  generateBlockTranslations(block.get(), translationBuilder);

        for (BlockSet bs : ALL_BLOCK_SHAPESETS){
            generateShapesetTranslations(bs, translationBuilder);
        }

        for (ColouredBlockSet cbs : ALL_COLOURED_SHAPESETS) {
            for(NSColours.Color c : NSColours.COLORS){
                generateShapesetTranslations(cbs.getColour(c), translationBuilder);
            }
        }
    }
}
