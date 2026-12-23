package net.hibiscus.hibiscus_extras.platform.services;

import net.hibiscus.hibiscus_extras.util.NSBlockHolder;
import net.hibiscus.hibiscus_extras.util.NSBlockItemHolder;
import net.hibiscus.hibiscus_extras.util.NSHolder;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public interface IRegistryHelper {
    List<NSBlockHolder<? extends Block>> CUTOUTS = new ArrayList<>();

    CreativeModeTab.Builder tabBuilder();

    <T extends Block> NSBlockHolder<T> registerBlock(String name, Supplier<T> block);
    <T extends Block> NSBlockItemHolder<T> registerBlockWithItem(String name, Supplier<T> block);
    <T extends Item> NSHolder<Item, T> registerItem(String name, Supplier<T> item);
}
