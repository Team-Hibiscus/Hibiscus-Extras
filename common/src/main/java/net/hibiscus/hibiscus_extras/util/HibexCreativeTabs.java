package net.hibiscus.hibiscus_extras.util;

import net.hibiscus.hibiscus_extras.item.CandleSconceItem;
import net.hibiscus.hibiscus_extras.registration.sets.BlockSet;
import net.hibiscus.hibiscus_extras.registration.sets.ColouredBlockSet;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;

import java.util.function.BiConsumer;

import static net.hibiscus.hibiscus_extras.registration.HibexBlocks.*;
import static net.hibiscus.hibiscus_extras.registration.HibexItems.*;

public class HibexCreativeTabs {
    public static void hibexCreativeTabItems(CreativeModeTab.ItemDisplayParameters itemDisplayParameters, CreativeModeTab.Output output){
        output.accept(LARGE_LANTERN.get());
        output.accept(LARGE_SOUL_LANTERN.get());

        output.accept(CANDLE_SCONCE.getItem().get());
        for(NSColours.Color c : NSColours.COLORS) output.accept(COLOURED_CANDLE_SCONCES.get(c).getItem().get());

        ekokenakhrein(output, TERRACOTTA_SHINGLES, COLOURED_TERRACOTTA_SHINGLES);
        ekokenakhrein(output, TERRACOTTA, COLOURED_TERRACOTTA);

        for(BlockSet bs : BLOCKSETS){
            if(bs == TERRACOTTA || bs == TERRACOTTA_SHINGLES) continue;
            acceptSet(output, bs);
        }
    }

//    private static CreativeModeTab HIBEX_TAB = null;

//    public static void register(BiConsumer<CreativeModeTab, ResourceLocation> consumer){
//        HIBEX_TAB = Services.registry().tabBuilder()
//                .icon(() -> new ItemStack(COLOURED_TERRACOTTA.getColour(NSColours.MAGENTA).getBase().asItem()))
//                .title(Component.literal(MOD_NAME))
//                .displayItems(HibexCreativeTabs::hibexCreativeTabItems)
//                .build();
//        consumer.accept(HIBEX_TAB, id("hibex_tab"));
//    }


    private static void acceptSet(BiConsumer<ItemLike, ItemLike> consumer, BlockSet bs, ItemLike startAfter){
        for(NSBlockItemHolder<? extends Block> block : bs.getAllBlocks()) {
            ItemLike item = block.asItem();
            consumer.accept(startAfter, item);
            startAfter = item;
        }
    }

    private static void acceptSet(CreativeModeTab.Output consumer, BlockSet bs){
        for(NSBlockItemHolder<? extends Block> block : bs.getAllBlocks()) consumer.accept(block.asItem());
    }

    private static void ekokenakhrein(CreativeModeTab.Output consumer, BlockSet bs, ColouredBlockSet cbs){
        for(int j = 0; j<bs.getAllBlocks().size(); j++) {
            for (int i = 0; i <= cbs.getTotalColours(); i++) {
                ItemLike item;
                if (i == 0) item = bs.getAllBlocks().get(j).asItem();
                else item = cbs.getColour(NSColours.COLORS.get(i-1)).getAllBlocks().get(j).asItem();
                consumer.accept(item);
            }
        }
    }

    private static void ekokenakhrein(BiConsumer<ItemLike, ItemLike> consumer, BlockSet bs, ColouredBlockSet cbs, ItemLike startsAfter){
        for(int j = 0; j<bs.getAllBlocks().size(); j++) {
            for (int i = 0; i <= cbs.getTotalColours(); i++) {
                ItemLike item;
                if (i == 0) item = bs.getAllBlocks().get(j).asItem();
                else item = cbs.getColour(NSColours.COLORS.get(i-1)).getAllBlocks().get(j).asItem();
                consumer.accept(startsAfter, item);
                startsAfter = item;
            }
        }
    }

    public static void colouredBlocks(BiConsumer<ItemLike, ItemLike> consumer) {
        ekokenakhrein(consumer, TERRACOTTA, COLOURED_TERRACOTTA, Items.PINK_TERRACOTTA);
        ekokenakhrein(consumer, TERRACOTTA_SHINGLES, COLOURED_TERRACOTTA_SHINGLES, COLOURED_TERRACOTTA.getColour(NSColours.PINK).getWall().asItem());
    }

    public static void naturalBlocks(BiConsumer<ItemLike, ItemLike> consumer){
        acceptSet(consumer, CALCITE, Items.CALCITE);
        acceptSet(consumer, DRIPSTONE, Items.DRIPSTONE_BLOCK);
    }

    public static void buildingBlocks(BiConsumer<ItemLike, ItemLike> consumer){
        acceptSet(consumer, GRANITE, Items.POLISHED_GRANITE_SLAB);
        acceptSet(consumer, ANDESITE, Items.POLISHED_ANDESITE_SLAB);
        acceptSet(consumer, DIORITE, Items.POLISHED_DIORITE_SLAB);
        acceptSet(consumer, TUFF, Items.CHISELED_TUFF_BRICKS);
        acceptSet(consumer, BLACKSTONE, Items.POLISHED_BLACKSTONE_BUTTON);
        acceptSet(consumer, DEEPSLATE, Items.DEEPSLATE_TILE_WALL);
        acceptSet(consumer, STONE, Items.STONE_BRICK_WALL);
    }

}
