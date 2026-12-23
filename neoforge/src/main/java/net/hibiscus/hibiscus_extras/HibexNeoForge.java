package net.hibiscus.hibiscus_extras;


import net.hibiscus.hibiscus_extras.platform.NeoForgeRegistryHelper;
import net.hibiscus.hibiscus_extras.util.HibexCreativeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

import java.util.function.BiConsumer;

@Mod(HibiscusExtras.MOD_ID)
public class HibexNeoForge {

    public static IEventBus EVENT_BUS;

    public HibexNeoForge(IEventBus eventBus) {
        EVENT_BUS = eventBus;

        HibiscusExtras.init();

        NeoForgeRegistryHelper.BLOCKS.register(eventBus);
        NeoForgeRegistryHelper.ITEMS.register(eventBus);
        CreativeTabNeoForge.register(eventBus);
        eventBus.addListener(HibexNeoForge::creativeInv);
    }

    private static void creativeInv(BuildCreativeModeTabContentsEvent event){
        var consumer = getVanillaCreativeModeTabAdder(event);
        if (event.getTabKey().equals(CreativeModeTabs.COLORED_BLOCKS)) HibexCreativeTabs.colouredBlocks(consumer);
        else if (event.getTabKey().equals(CreativeModeTabs.NATURAL_BLOCKS)) HibexCreativeTabs.naturalBlocks(consumer);
        else if (event.getTabKey().equals(CreativeModeTabs.BUILDING_BLOCKS)) HibexCreativeTabs.buildingBlocks(consumer);
    }

    private static BiConsumer<ItemLike, ItemLike> getVanillaCreativeModeTabAdder(BuildCreativeModeTabContentsEvent event) {
        return (a, b) -> event.insertAfter(
                a.asItem().getDefaultInstance(),
                b.asItem().getDefaultInstance(),
                CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
        );
    }


}