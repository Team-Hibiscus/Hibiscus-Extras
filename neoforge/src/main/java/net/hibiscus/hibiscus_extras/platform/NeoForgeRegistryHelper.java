package net.hibiscus.hibiscus_extras.platform;

import net.hibiscus.hibiscus_extras.platform.services.IRegistryHelper;
import net.hibiscus.hibiscus_extras.util.NSBlockHolder;
import net.hibiscus.hibiscus_extras.util.NSBlockItemHolder;
import net.hibiscus.hibiscus_extras.util.NSHolder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static net.hibiscus.hibiscus_extras.HibiscusExtras.MOD_ID;

public class NeoForgeRegistryHelper implements IRegistryHelper {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MOD_ID);
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MOD_ID);

    @Override
    public CreativeModeTab.Builder tabBuilder() {
        return CreativeModeTab.builder();
    }

    @Override
    public <T extends Block> NSBlockHolder<T> registerBlock(String name, Supplier<T> block) {
        return deferredToBlockHolder(BLOCKS.register(name, block));
    }

    @Override
    public <T extends Block> NSBlockItemHolder<T> registerBlockWithItem(String name, Supplier<T> block) {
        NSBlockHolder<T> block1 = registerBlock(name, block);
        registerItem(name, () -> new BlockItem(block1.get(), new Item.Properties()));
        return new NSBlockItemHolder<>(block1);
    }

    @Override
    public <T extends Item> NSHolder<Item, T> registerItem(String name, Supplier<T> item) {
        return deferredToHolder(ITEMS.register(name, item));
    }

    private  <T, U extends T> NSHolder<T, U> deferredToHolder(DeferredHolder<T, U> holder) {
        return new NSHolder<>(holder.getKey(), holder);
    }
    private  <U extends Block> NSBlockHolder<U> deferredToBlockHolder(DeferredBlock<U> holder) {
        return new NSBlockHolder<>(holder.getKey(), holder);
    }
}
