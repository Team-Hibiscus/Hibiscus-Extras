package net.hibiscus.hibiscus_extras.platform;

import net.hibiscus.hibiscus_extras.HibiscusExtras;
import net.hibiscus.hibiscus_extras.platform.services.IPlatformHelper;
import net.hibiscus.hibiscus_extras.platform.services.IRegistryHelper;

import java.util.ServiceLoader;

public class Services {

    public static final IPlatformHelper PLATFORM = load(IPlatformHelper.class);

    private static IRegistryHelper registry = null;

    public static IRegistryHelper registry() {
        if (registry == null) {
            registry = load(IRegistryHelper.class);
            return registry;
        }
        return registry;
    }

    public static <T> T load(Class<T> clazz) {

        final T loadedService = ServiceLoader.load(clazz)
                .findFirst()
                .orElseThrow(() -> new NullPointerException("Failed to load service for " + clazz.getName()));
        HibiscusExtras.LOG.debug("Loaded {} for service {}", loadedService, clazz);
        return loadedService;
    }
}