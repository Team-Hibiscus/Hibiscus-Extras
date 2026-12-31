package net.hibiscus.hibiscus_extras.registration;

import net.hibiscus.hibiscus_extras.item.CandleSconceItem;
import net.hibiscus.hibiscus_extras.registration.sets.CandleSconceSet;
import net.hibiscus.hibiscus_extras.util.NSHolder;
import net.minecraft.world.item.Item;

import java.util.HashSet;
import java.util.Set;

import static net.hibiscus.hibiscus_extras.platform.Services.registry;
import static net.hibiscus.hibiscus_extras.registration.HibexBlocks.*;

public class HibexItems {
    public static final Set<NSHolder<Item, CandleSconceItem>> CANDLE_SCONCE_ITEMS = new HashSet<>();


    public static void init(){
        for(CandleSconceSet css : CANDLE_SCONCES) CANDLE_SCONCE_ITEMS.add(css.getItem());
    }
}
