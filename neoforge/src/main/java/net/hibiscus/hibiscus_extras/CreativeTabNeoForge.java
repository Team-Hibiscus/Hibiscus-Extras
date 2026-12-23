package net.hibiscus.hibiscus_extras;

import net.hibiscus.hibiscus_extras.util.HibexCreativeTabs;
import net.hibiscus.hibiscus_extras.util.NSColours;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static net.hibiscus.hibiscus_extras.HibiscusExtras.MOD_ID;
import static net.hibiscus.hibiscus_extras.HibiscusExtras.MOD_NAME;
import static net.hibiscus.hibiscus_extras.registration.HibexBlocks.COLOURED_TERRACOTTA_SHINGLES;

public class CreativeTabNeoForge {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB = DeferredRegister.create(BuiltInRegistries.CREATIVE_MODE_TAB, MOD_ID);

    public static final Supplier<CreativeModeTab> HIBEX_TAB = CREATIVE_MODE_TAB.register("hibex_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(COLOURED_TERRACOTTA_SHINGLES.getColour(NSColours.MAGENTA).getBase().asItem()))
                    .title(Component.literal(MOD_NAME))
                    .displayItems(HibexCreativeTabs::hibexCreativeTabItems)
                    .build());

    public static void register(IEventBus eventBus){ CREATIVE_MODE_TAB.register(eventBus);}
}

