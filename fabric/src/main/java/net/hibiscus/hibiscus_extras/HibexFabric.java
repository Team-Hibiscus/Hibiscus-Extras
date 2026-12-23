package net.hibiscus.hibiscus_extras;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.hibiscus.hibiscus_extras.util.HibexCreativeTabs;
import net.minecraft.world.item.CreativeModeTabs;

public class HibexFabric implements ModInitializer {
    
    @Override
    public void onInitialize() {
        HibiscusExtras.init();

        CreativeTabFabric.registerCreativeTab();
        creativeInv();
    }

    private void creativeInv(){
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COLORED_BLOCKS).register(entries->{
            HibexCreativeTabs.colouredBlocks(entries::addAfter);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.NATURAL_BLOCKS).register(entries->{
            HibexCreativeTabs.naturalBlocks(entries::addAfter);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS).register(entries->{
            HibexCreativeTabs.buildingBlocks(entries::addAfter);
        });
    }
}
