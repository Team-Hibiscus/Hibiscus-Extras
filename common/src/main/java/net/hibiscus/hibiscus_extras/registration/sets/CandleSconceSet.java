package net.hibiscus.hibiscus_extras.registration.sets;

import net.hibiscus.hibiscus_extras.block.CandleSconceBlock;
import net.hibiscus.hibiscus_extras.block.CeilingCandleSconceBlock;
import net.hibiscus.hibiscus_extras.block.WallCandleSconceBlock;
import net.hibiscus.hibiscus_extras.item.CandleSconceItem;
import net.hibiscus.hibiscus_extras.util.NSBlockHolder;
import net.hibiscus.hibiscus_extras.util.NSHolder;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.CandleBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static net.hibiscus.hibiscus_extras.platform.Services.registry;
import static net.hibiscus.hibiscus_extras.registration.HibexBlocks.CANDLE_SCONCE;

public class CandleSconceSet {
    private final String name;
    private final MapColor mapColor;

    private final NSBlockHolder<CandleSconceBlock> floor;
    private final NSBlockHolder<WallCandleSconceBlock> wall;
    private final NSBlockHolder<CeilingCandleSconceBlock> ceiling;
    private final NSHolder<Item, CandleSconceItem> item;

    private final Set<NSBlockHolder<? extends CandleSconceBlock>> allBlocks;

    public CandleSconceSet(String name, MapColor color){
        this.name = name;
        this.mapColor = color;

        floor = registry().registerBlock(name, () -> new CandleSconceBlock(BlockBehaviour.Properties.of().mapColor(color).noOcclusion().strength(0.1F).sound(SoundType.CANDLE).lightLevel(CandleSconceBlock.LIGHT_EMISSION).pushReaction(PushReaction.DESTROY)));
        wall = registry().registerBlock("wall_" + name, () -> new WallCandleSconceBlock(BlockBehaviour.Properties.of().mapColor(color).noOcclusion().strength(0.1F).sound(SoundType.CANDLE).lightLevel(CandleSconceBlock.LIGHT_EMISSION).pushReaction(PushReaction.DESTROY)));
        ceiling = registry().registerBlock("ceiling_" + name, () -> new CeilingCandleSconceBlock(BlockBehaviour.Properties.of().mapColor(color).noOcclusion().strength(0.1F).sound(SoundType.CANDLE).lightLevel(CandleSconceBlock.LIGHT_EMISSION).pushReaction(PushReaction.DESTROY)));
        item = registry().registerItem(name, () -> new CandleSconceItem(floor.get(),wall.get(),ceiling.get(),new Item.Properties()));

        allBlocks = new HashSet<>();
        allBlocks.add(floor);
        allBlocks.add(wall);
        allBlocks.add(ceiling);
    }

    public NSBlockHolder<CandleSconceBlock> getFloor() {
        return floor;
    }
    public NSBlockHolder<WallCandleSconceBlock> getWall() {
        return wall;
    }
    public NSBlockHolder<CeilingCandleSconceBlock> getCeiling() {
        return ceiling;
    }
    public NSHolder<Item, CandleSconceItem> getItem() {
        return item;
    }
    public Set<NSBlockHolder<? extends CandleSconceBlock>> getAllBlocks() {
        return allBlocks;
    }
}
