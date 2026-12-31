package net.hibiscus.hibiscus_extras;

import net.hibiscus.hibiscus_extras.datagensets.BlockLootTables;
import net.hibiscus.hibiscus_extras.platform.Services;
import net.hibiscus.hibiscus_extras.registration.HibexBlocks;
import net.hibiscus.hibiscus_extras.registration.HibexItems;
import net.hibiscus.hibiscus_extras.util.HibexCreativeTabs;
import net.hibiscus.hibiscus_extras.util.NSColours;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HibiscusExtras {


    public static final String MOD_ID = "hibiscus_extras";
    public static final String MOD_NAME = "Hibiscus Extras";
    public static final Logger LOG = LoggerFactory.getLogger(MOD_NAME);

    public static void init() {

        LOG.info("Hello from Common init on {}! we are currently in a {} environment!", Services.PLATFORM.getPlatformName(), Services.PLATFORM.getEnvironmentName());
        NSColours.init();
        HibexBlocks.init();
        HibexItems.init();

        if (Services.PLATFORM.isModLoaded("hibiscus_extras")) {
            LOG.info("Hello to hibiscus_extras");
        }
    }

    public static ResourceLocation id(String id) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, id);
    }
    public static <T> ResourceKey<T> key(ResourceKey<Registry<T>> registry, String name) {
        return ResourceKey.create(registry, id(name));
    }
}