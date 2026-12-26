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

// This class is part of the common project meaning it is shared between all supported loaders. Code written here can only
// import and access the vanilla codebase, libraries used by vanilla, and optionally third party libraries that provide
// common compatible binaries. This means common code can not directly use loader specific concepts such as Forge events
// however it will be compatible with all supported mod loaders.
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