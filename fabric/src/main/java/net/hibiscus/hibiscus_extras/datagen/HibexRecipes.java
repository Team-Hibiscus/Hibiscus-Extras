package net.hibiscus.hibiscus_extras.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.hibiscus.hibiscus_extras.HibiscusExtras;
import net.hibiscus.hibiscus_extras.registration.sets.BlockSet;
import net.hibiscus.hibiscus_extras.registration.sets.ColouredBlockSet;
import net.hibiscus.hibiscus_extras.util.NSColours;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SingleItemRecipeBuilder;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.concurrent.CompletableFuture;

import static net.hibiscus.hibiscus_extras.datagensets.LangSets.ALL_COLOURED_SHAPESETS;
import static net.hibiscus.hibiscus_extras.registration.HibexBlocks.*;

public class HibexRecipes extends FabricRecipeProvider {
    public HibexRecipes(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    public static void stonecutterResultFromBase(RecipeOutput exporter, RecipeCategory category, ItemLike output, ItemLike input) {
        stonecutterResultFromBase(exporter, category, output, input, 1);
    }
    public static void stonecutterResultFromBase(RecipeOutput exporter, RecipeCategory category, ItemLike output, ItemLike input, int count) {
        SingleItemRecipeBuilder.stonecutting(Ingredient.of(input), category, output, count).unlockedBy(RecipeProvider.getHasName(input), RecipeProvider.has(input)).save(exporter,  HibiscusExtras.id(getConversionRecipeName(output, input) + "_stonecutting"));
    }
    private static void generateStonecutterFromBlockSet(BlockSet bs, RecipeOutput exporter){
        for(BlockSet.Variant v : bs.getVariants()) {
            if (bs.hasBase(v) && v != BlockSet.Variant.BASE) stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, bs.getBase(v).get(),bs.getBase().get());
            if (bs.hasWall(v)) {
                stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, bs.getWall(v).get(),bs.getBase().get());
                if(v != BlockSet.Variant.BASE) stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, bs.getWall(v).get(),bs.getBase(v).get());
            }
            if (bs.hasSlab(v)) {
                stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, bs.getSlab(v).get(),bs.getBase().get(),2);
                if(v != BlockSet.Variant.BASE) stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, bs.getSlab(v).get(),bs.getBase(v).get(),2);
            }
            if (bs.hasStairs(v)) {
                stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, bs.getStairs(v).get(),bs.getBase().get());
                if(v != BlockSet.Variant.BASE) stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, bs.getStairs(v).get(),bs.getBase(v).get());
            }
            if(bs.hasPillar()) stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, bs.getPillar().get(),bs.getBase(v).get());
        }
    }


    private static void generateBlockSetRecipes(BlockSet bs, RecipeOutput exporter){
        for(BlockSet.Variant v: bs.getVariants()){
            if(bs.hasStairs(v)) {
                ItemLike material = bs.getBase(v).asItem();
                stairBuilder(bs.getStairs(v).asItem(), Ingredient.of(new ItemLike[]{material})).unlockedBy(getHasName(material), has(material)).save(exporter);
            }
            if(bs.hasSlab(v)) slab(exporter, RecipeCategory.BUILDING_BLOCKS, bs.getSlab(v).asItem(), bs.getBase(v).asItem());
            if(bs.hasWall(v)) wall(exporter, RecipeCategory.BUILDING_BLOCKS, bs.getWall(v).asItem(), bs.getBase(v).asItem());
        }

        if (bs.getBase(BlockSet.Variant.POLISHED) != null){
            polished(exporter, RecipeCategory.BUILDING_BLOCKS, bs.getBase(BlockSet.Variant.POLISHED).asItem(), bs.getBase().asItem());
        }
        LOGGER.info("{} POLISHED DONE", bs.getName());
        if (bs.getBase(BlockSet.Variant.BRICKS) != null){
            polished(exporter, RecipeCategory.BUILDING_BLOCKS, bs.getBase(BlockSet.Variant.BRICKS).asItem(), bs.getBase(BlockSet.Variant.POLISHED).asItem());
        }
//        if (bs.hasBase(BlockSet.Variant.BRICKS)){
//            polished(exporter, RecipeCategory.BUILDING_BLOCKS, bs.getBase(BlockSet.Variant.BRICKS).asItem(), bs.getBase(BlockSet.Variant.POLISHED).asItem());
//        }
        LOGGER.info("{} BRICKS DONE", bs.getName());
    }




    @Override
    public void buildRecipes(RecipeOutput recipeOutput) {
        for(BlockSet bs : BLOCKSETS){
            generateStonecutterFromBlockSet(bs, recipeOutput);
            generateBlockSetRecipes(bs, recipeOutput);
        }
        for (ColouredBlockSet cbs : ALL_COLOURED_SHAPESETS) {
            for(NSColours.Color c : NSColours.COLORS){
                generateStonecutterFromBlockSet(cbs.getColour(c), recipeOutput);
                generateBlockSetRecipes(cbs.getColour(c), recipeOutput);
            }
        }


    }
}
