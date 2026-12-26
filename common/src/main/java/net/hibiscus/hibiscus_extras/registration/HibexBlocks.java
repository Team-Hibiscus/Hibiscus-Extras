package net.hibiscus.hibiscus_extras.registration;

import net.hibiscus.hibiscus_extras.accessors.HibexStairBlock;
import net.hibiscus.hibiscus_extras.block.*;
import net.hibiscus.hibiscus_extras.item.CandleSconceItem;
import net.hibiscus.hibiscus_extras.registration.sets.BlockSet;
import net.hibiscus.hibiscus_extras.registration.sets.ColouredBlockSet;
import net.hibiscus.hibiscus_extras.registration.sets.coloured_set.ColouredSet;
import net.hibiscus.hibiscus_extras.registration.sets.coloured_set.ColouredStairsSet;
import net.hibiscus.hibiscus_extras.util.NSBlockHolder;
import net.hibiscus.hibiscus_extras.util.NSBlockItemHolder;
import net.hibiscus.hibiscus_extras.util.NSColours;
import net.hibiscus.hibiscus_extras.util.NSHolder;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.*;

import static net.hibiscus.hibiscus_extras.platform.Services.registry;

public class HibexBlocks {
    public static final Set<BlockSet> BLOCKSETS = new HashSet<>();
    public static final Set<BlockSet> STONESETS = new HashSet<>();
    public static final Set<NSBlockHolder<? extends CandleSconceBlock>> CANDLE_SCONCES = new HashSet<>();

    //Blocks
    //Rocky Dirt
    public static final NSBlockHolder<CandleSconceBlock> CANDLE_SCONCE = registry().registerBlock("candle_sconce", () -> new CandleSconceBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).noOcclusion().strength(0.1F).sound(SoundType.CANDLE).lightLevel(CandleBlock.LIGHT_EMISSION).pushReaction(PushReaction.DESTROY)));
    public static final NSBlockHolder<WallCandleSconceBlock> WALL_CANDLE_SCONCE = registry().registerBlock("wall_candle_sconce", () -> new WallCandleSconceBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).noOcclusion().strength(0.1F).sound(SoundType.CANDLE).lightLevel(CandleBlock.LIGHT_EMISSION).pushReaction(PushReaction.DESTROY)));
    public static final NSBlockHolder<CeilingCandleSconceBlock> CEILING_CANDLE_SCONCE = registry().registerBlock("ceiling_candle_sconce", () -> new CeilingCandleSconceBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).noOcclusion().strength(0.1F).sound(SoundType.CANDLE).lightLevel(CandleBlock.LIGHT_EMISSION).pushReaction(PushReaction.DESTROY)));


    public static final NSBlockItemHolder<LargeLanternBlock> LARGE_LANTERN = registry().registerBlockWithItem("large_lantern", () -> new LargeLanternBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN).pushReaction(PushReaction.NORMAL)));
    public static final NSBlockItemHolder<LargeLanternBlock> LARGE_SOUL_LANTERN = registry().registerBlockWithItem("large_soul_lantern", () -> new LargeLanternBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SOUL_LANTERN).pushReaction(PushReaction.NORMAL)));

    public static final BlockSet TERRACOTTA_SHINGLES = new BlockSet.Builder("terracotta_shingles", Blocks.TERRACOTTA, MapColor.COLOR_ORANGE, 1.25F, true).baseSSW().getBlocks();
    public static final BlockSet TERRACOTTA = new BlockSet.Builder(Blocks.TERRACOTTA, "terracotta").baseSSW().getBlocks();
    public static final BlockSet CALCITE = new BlockSet.StoneBuilder(Blocks.CALCITE,"calcite").baseSSW().polishedSSW().brickSSW().tileSSW().pillar().getBlocks();
    public static final BlockSet DRIPSTONE = new BlockSet.StoneBuilder(Blocks.DRIPSTONE_BLOCK,"dripstone_block").nameHasBlock().baseSSW().polishedSSW().brickSSW().tileSSW().pillar().getBlocks();
    public static final BlockSet GRANITE = new BlockSet.StoneBuilder(Blocks.GRANITE,"granite").polishedWall(Blocks.POLISHED_GRANITE).brickSSW().tileSSW().pillar().getBlocks();
    public static final BlockSet ANDESITE = new BlockSet.StoneBuilder(Blocks.ANDESITE,"andesite").polishedWall(Blocks.POLISHED_ANDESITE).brickSSW().tileSSW().pillar().getBlocks();
    public static final BlockSet DIORITE = new BlockSet.StoneBuilder(Blocks.DIORITE,"diorite").polishedWall(Blocks.POLISHED_DIORITE).brickSSW().tileSSW().pillar().getBlocks();
    public static final BlockSet BLACKSTONE = new BlockSet.StoneBuilder(Blocks.BLACKSTONE,"blackstone").tileSSW().pillar().getBlocks();
    public static final BlockSet TUFF = new BlockSet.StoneBuilder(Blocks.TUFF,"tuff").putPolished(Blocks.POLISHED_TUFF).putBricks(Blocks.TUFF_BRICKS).tileSSW().pillar().getBlocks();
    public static final BlockSet DEEPSLATE = new BlockSet.StoneBuilder(Blocks.COBBLED_DEEPSLATE,"deepslate").putPolished(Blocks.POLISHED_DEEPSLATE).putBricks(Blocks.DEEPSLATE_BRICKS).pillar().getBlocks();
    public static final BlockSet STONE = new BlockSet.StoneBuilder(Blocks.STONE,"stone").putBricks(Blocks.STONE_BRICKS).polishedSSW().tileSSW().pillar().getBlocks();
    public static final BlockSet SANDSTONE = new BlockSet.StoneBuilder(Blocks.SANDSTONE,"sandstone").putPolished(Blocks.CUT_SANDSTONE).brickSSW().tileSSW().pillar().getBlocks();
    public static final BlockSet RED_SANDSTONE = new BlockSet.StoneBuilder(Blocks.RED_SANDSTONE,"red_sandstone").putPolished(Blocks.CUT_RED_SANDSTONE).brickSSW().tileSSW().pillar().getBlocks();
    public static final BlockSet MUD = new BlockSet.StoneBuilder(Blocks.PACKED_MUD,"mud").putBricks(Blocks.MUD_BRICKS).polishedSSW().tileSSW().pillar().getBlocks();
    public static final BlockSet PRISMARINE = new BlockSet.StoneBuilder(Blocks.PRISMARINE,"prismarine").putBricks(Blocks.PRISMARINE_BRICKS).polishedSSW().brickWall(Blocks.PRISMARINE_BRICKS).tileSSW().pillar().getBlocks();
    public static final BlockSet DARK_PRISMARINE = new BlockSet.StoneBuilder(Blocks.DARK_PRISMARINE,"dark_prismarine").baseWall().polishedSSW().brickSSW().pillar().getBlocks();
    public static final BlockSet QUARTZ = new BlockSet.StoneBuilder(Blocks.QUARTZ_BLOCK,"quartz").baseWall().polishedWall(Blocks.SMOOTH_QUARTZ, "smooth_quartz").brickSSWwithBase(Blocks.QUARTZ_BRICKS).tileSSW().getBlocks();
    public static final BlockSet END_STONE = new BlockSet.StoneBuilder(Blocks.END_STONE,"end_stone").putBricks(Blocks.END_STONE_BRICKS).polishedSSW().tileSSW().pillar().getBlocks();


    public static final ColouredBlockSet COLOURED_TERRACOTTA_SHINGLES = new ColouredBlockSet.Builder("terracotta_shingles", Blocks.TERRACOTTA, true, 1.25F, true).baseSSW().getColouredBlockSet();
    public static final ColouredBlockSet COLOURED_TERRACOTTA = new ColouredBlockSet.Builder("terracotta",true, new HashMap<>(Map.ofEntries(
            Map.entry(NSColours.WHITE, Blocks.WHITE_TERRACOTTA),
            Map.entry(NSColours.GRAY, Blocks.GRAY_TERRACOTTA),
            Map.entry(NSColours.LIGHT_BLUE, Blocks.LIGHT_BLUE_TERRACOTTA),
            Map.entry(NSColours.LIGHT_GRAY, Blocks.LIGHT_GRAY_TERRACOTTA),
            Map.entry(NSColours.LIME, Blocks.LIME_TERRACOTTA),
            Map.entry(NSColours.BLACK, Blocks.BLACK_TERRACOTTA),
            Map.entry(NSColours.BROWN, Blocks.BROWN_TERRACOTTA),
            Map.entry(NSColours.MAGENTA, Blocks.MAGENTA_TERRACOTTA),
            Map.entry(NSColours.PINK, Blocks.PINK_TERRACOTTA),
            Map.entry(NSColours.PURPLE, Blocks.PURPLE_TERRACOTTA),
            Map.entry(NSColours.RED, Blocks.RED_TERRACOTTA),
            Map.entry(NSColours.BLUE, Blocks.BLUE_TERRACOTTA),
            Map.entry(NSColours.GREEN, Blocks.GREEN_TERRACOTTA),
            Map.entry(NSColours.ORANGE, Blocks.ORANGE_TERRACOTTA),
            Map.entry(NSColours.YELLOW, Blocks.YELLOW_TERRACOTTA),
            Map.entry(NSColours.CYAN, Blocks.CYAN_TERRACOTTA)

    ))).baseSSW().getColouredBlockSet();


    public static void init(){
        BLOCKSETS.add(TERRACOTTA);
        BLOCKSETS.add(TERRACOTTA_SHINGLES);
        BLOCKSETS.add(STONE);
        BLOCKSETS.add(ANDESITE);
        BLOCKSETS.add(GRANITE);
        BLOCKSETS.add(DIORITE);
        BLOCKSETS.add(TUFF);
        BLOCKSETS.add(CALCITE);
        BLOCKSETS.add(DRIPSTONE);
        BLOCKSETS.add(DEEPSLATE);
        BLOCKSETS.add(SANDSTONE);
        BLOCKSETS.add(RED_SANDSTONE);
        BLOCKSETS.add(BLACKSTONE);
        BLOCKSETS.add(MUD);
        BLOCKSETS.add(PRISMARINE);
        BLOCKSETS.add(DARK_PRISMARINE);
        BLOCKSETS.add(QUARTZ);
        BLOCKSETS.add(END_STONE);
        STONESETS.add(STONE);

        STONESETS.add(ANDESITE);
        STONESETS.add(GRANITE);
        STONESETS.add(DIORITE);
        STONESETS.add(TUFF);
        STONESETS.add(CALCITE);
        STONESETS.add(DRIPSTONE);
        STONESETS.add(DEEPSLATE);
        STONESETS.add(SANDSTONE);
        STONESETS.add(RED_SANDSTONE);
        STONESETS.add(BLACKSTONE);
        STONESETS.add(MUD);
        STONESETS.add(PRISMARINE);
        STONESETS.add(DARK_PRISMARINE);
        STONESETS.add(QUARTZ);
        STONESETS.add(END_STONE);

        CANDLE_SCONCES.add(CANDLE_SCONCE);
        CANDLE_SCONCES.add(WALL_CANDLE_SCONCE);
        CANDLE_SCONCES.add(CEILING_CANDLE_SCONCE);
    }
}
