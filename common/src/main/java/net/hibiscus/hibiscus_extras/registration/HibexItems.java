package net.hibiscus.hibiscus_extras.registration;

import net.hibiscus.hibiscus_extras.item.CandleSconceItem;
import net.hibiscus.hibiscus_extras.util.NSHolder;
import net.minecraft.world.item.Item;

import java.util.HashSet;
import java.util.Set;

import static net.hibiscus.hibiscus_extras.platform.Services.registry;
import static net.hibiscus.hibiscus_extras.registration.HibexBlocks.*;

public class HibexItems {
    public static final Set<NSHolder<Item, CandleSconceItem>> CANDLE_SCONCE_ITEMS = new HashSet<>();

    public static final NSHolder<Item, CandleSconceItem> CANDLE_SCONCE_ITEM = registry().registerItem("candle_sconce", () -> new CandleSconceItem(CANDLE_SCONCE.get(),WALL_CANDLE_SCONCE.get(),CEILING_CANDLE_SCONCE.get(),new Item.Properties()));

    public static void init(){
        CANDLE_SCONCE_ITEMS.add(CANDLE_SCONCE_ITEM);
    }
}
