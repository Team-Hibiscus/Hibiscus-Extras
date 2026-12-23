package net.hibiscus.hibiscus_extras.platform;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.hibiscus.hibiscus_extras.HibiscusExtras;
import net.hibiscus.hibiscus_extras.platform.services.IRegistryHelper;
import net.hibiscus.hibiscus_extras.util.NSBlockHolder;
import net.hibiscus.hibiscus_extras.util.NSBlockItemHolder;
import net.hibiscus.hibiscus_extras.util.NSHolder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class FabricRegistryHelper implements IRegistryHelper {
    public static final List<NSHolder<Item, ? extends Item>> ITEMS = new ArrayList<>();

    @Override
    public <T extends Block> NSBlockItemHolder<T> registerBlockWithItem(String name, Supplier<T> block) {
        NSBlockHolder<T> block1 = registerBlock(name, block);
        registerItem(name, () -> new BlockItem(block1.get(), new Item.Properties()));
        return new NSBlockItemHolder<>(block1);
    }

    @Override
    public CreativeModeTab.Builder tabBuilder() {
        return FabricItemGroup.builder();
    }

    @Override
    public <T extends Block> NSBlockHolder<T> registerBlock(String name, Supplier<T> block) {
        ResourceKey<Block> resourceKey = HibiscusExtras.key(Registries.BLOCK, name);
        T registered = Registry.register(BuiltInRegistries.BLOCK, resourceKey, block.get());
        return new NSBlockHolder<>(resourceKey, () -> registered);
    }

    @Override
    public <T extends Item> NSHolder<Item, T> registerItem(String name, Supplier<T> item) {
        ResourceKey<Item> resourceKey = HibiscusExtras.key(Registries.ITEM, name);
        T registered = Registry.register(BuiltInRegistries.ITEM, resourceKey, item.get());

        NSHolder<Item, T> item1 = new NSHolder<>(resourceKey, () -> registered);
        ITEMS.add(item1);
        return item1;
    }
}
