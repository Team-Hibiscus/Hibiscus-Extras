package net.hibiscus.hibiscus_extras;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.hibiscus.hibiscus_extras.util.HibexCreativeTabs;
import net.hibiscus.hibiscus_extras.util.NSColours;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

import static net.hibiscus.hibiscus_extras.HibiscusExtras.MOD_NAME;
import static net.hibiscus.hibiscus_extras.registration.HibexBlocks.COLOURED_TERRACOTTA_SHINGLES;

public class CreativeTabFabric {
    public static final CreativeModeTab HIBEX_TAB = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            HibiscusExtras.id("hibex_tab"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(COLOURED_TERRACOTTA_SHINGLES.getColour(NSColours.MAGENTA).getBase().asItem()))
                    .title(Component.literal(MOD_NAME))
                    .displayItems(HibexCreativeTabs::hibexCreativeTabItems)
                    .build());

    public static void registerCreativeTab(){

    }
}
