package net.hibiscus.hibiscus_extras.registration.sets;

import net.hibiscus.hibiscus_extras.accessors.HibexStairBlock;
import net.hibiscus.hibiscus_extras.block.HibexRotatableBlock;
import net.hibiscus.hibiscus_extras.block.HibexRotatableSlabBlock;
import net.hibiscus.hibiscus_extras.util.NSBlockHolder;
import net.hibiscus.hibiscus_extras.util.NSBlockItemHolder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

import java.util.*;
import java.util.function.Supplier;
import java.util.regex.Pattern;

import static net.hibiscus.hibiscus_extras.platform.Services.registry;

public class BlockSet {
    private final String name;
    private MapColor mapColor;
    private float hardness;
    private final boolean nameHasS;
    private boolean nameHasBlock = false;
    private final Block propertiesLike;
    private final boolean hasBase;
    private boolean hasPolished;
    private boolean hasTiles;
    private boolean hasBricks;
    private boolean rotatableBase = false;
    private final List<NSBlockItemHolder<? extends Block>> allBlocks;
    private Set<Variant> variants;

    private NSBlockItemHolder<? extends Block> base;
    private NSBlockItemHolder<? extends HibexStairBlock> stairs;
    private NSBlockItemHolder<? extends SlabBlock> slab;
    private NSBlockItemHolder<? extends WallBlock> wall;

    private NSBlockItemHolder<RotatedPillarBlock> pillar;

    private NSBlockItemHolder<Block> polished;
    private NSBlockItemHolder<HibexStairBlock> polishedStairs;
    private NSBlockItemHolder<SlabBlock> polishedSlab;
    private NSBlockItemHolder<WallBlock> polishedWall;

    private NSBlockItemHolder<Block> bricks;
    private NSBlockItemHolder<HibexStairBlock> brickStairs;
    private NSBlockItemHolder<SlabBlock> brickSlab;
    private NSBlockItemHolder<WallBlock> brickWall;

    private NSBlockItemHolder<Block> tiles;
    private NSBlockItemHolder<HibexStairBlock> tileStairs;
    private NSBlockItemHolder<SlabBlock> tileSlab;
    private NSBlockItemHolder<WallBlock> tileWall;

    public BlockSet(String name, Block propertiesLike, MapColor mapColor, float hardness){
        this.mapColor = mapColor;
        this.hardness = hardness;
        this.propertiesLike = propertiesLike;
        this.nameHasS = (name.charAt(name.length()-1) == 's');
        this.name = (nameHasS?name.substring(0, name.length()-1):name);
        this.hasBase = true;
        this.allBlocks = new ArrayList<>();
        this.variants = new HashSet<>();

        variants.add(Variant.BASE);
    }


    //Default base block constructor
    public BlockSet(Block propertiesLike, String name){
        this.propertiesLike = propertiesLike;
        this.nameHasS = (name.charAt(name.length()-1) == 's');
        this.name = (nameHasS?name.substring(0, name.length()-1):name);
        this.allBlocks = new ArrayList<>();
        this.variants = new HashSet<>();
        this.hasBase = false;

        variants.add(Variant.BASE);
        this.base = new NSBlockItemHolder<>(new NSBlockHolder<>(BuiltInRegistries.BLOCK.getResourceKey(propertiesLike).get(), () -> propertiesLike));
    }


    public NSBlockItemHolder<? extends Block> getBase() {
        return base;
    }
    public NSBlockItemHolder<? extends SlabBlock> getSlab() {
        return slab;
    }
    public NSBlockItemHolder<? extends HibexStairBlock> getStairs() {
        return stairs;
    }
    public NSBlockItemHolder<? extends WallBlock> getWall() {
        return wall;
    }
    public NSBlockItemHolder<RotatedPillarBlock> getPillar(){
        return pillar;
    }


    public NSBlockItemHolder<? extends Block> getBase(Variant type) {
        return switch (type){
            case BASE -> getBase();
            case POLISHED -> polished;
            case BRICKS -> bricks;
            case TILES -> tiles;
        };
    }
    public NSBlockItemHolder<? extends SlabBlock> getSlab(Variant type) {
        return switch (type){
            case BASE -> slab;
            case POLISHED -> polishedSlab;
            case BRICKS -> brickSlab;
            case TILES -> tileSlab;
        };
    }
    public NSBlockItemHolder<? extends HibexStairBlock> getStairs(Variant type) {
        return switch (type){
            case BASE -> stairs;
            case POLISHED -> polishedStairs;
            case BRICKS -> brickStairs;
            case TILES -> tileStairs;
        };
    }
    public NSBlockItemHolder<? extends WallBlock> getWall(Variant type) {
        return switch (type){
            case BASE -> wall;
            case POLISHED -> polishedWall;
            case BRICKS -> brickWall;
            case TILES -> tileWall;
        };
    }

    public boolean isRotatableBase() {
        return rotatableBase;
    }

    public Set<Variant> getVariants() {
        return variants;
    }

    public boolean hasVariant(Variant v){
        return variants.contains(v);
    }

    public static class Builder{
        private final BlockSet blocks;

        public Builder(String name, Block propertiesLike, MapColor mapColor, float hardness, boolean hasRotatable) {
            this.blocks = new BlockSet(name, propertiesLike, mapColor, hardness);
            blocks.rotatableBase = hasRotatable;
            if(hasRotatable) blocks.base = blocks.createRotatableBasic(blocks.getName(), ()->propertiesLike);
            else blocks.base = blocks.createBasic(blocks.getName(), ()->propertiesLike);

        }

        public Builder(Block propertiesLike, String name){
            this.blocks = new BlockSet(propertiesLike, name);
        }

        public BlockSet getBlocks() {
            return blocks;
        }



        public Builder baseSSW(){
            //SSW = Stair Slab Wall
            blocks.stairs = blocks.createStairs(blocks.getName(), blocks.getBase());
            this.slab();
            blocks.wall = blocks.createWall(blocks.getName(), blocks.getBase());
            return this;
        }
        public Builder stairs(){
            blocks.stairs = blocks.createStairs(blocks.getName(), blocks.getBase());
            return this;
        }
        public Builder slab(){
            blocks.slab = blocks.rotatableBase ? blocks.createRotatableSlab(blocks.getName(), blocks.getBase()) : blocks.createSlab(blocks.getName(), blocks.getBase());
            return this;
        }
        public Builder wall(){
            blocks.wall = blocks.createWall(blocks.getName(), blocks.getBase());
            return this;
        }
    }

    public static class StoneBuilder{
        private final BlockSet blocks;

        public StoneBuilder(Block propertiesLike, String name){
            this.blocks = new BlockSet(propertiesLike, name);
        }

        public StoneBuilder nameHasBlock(){
            blocks.nameHasBlock = true;
            return this;
        }

        public BlockSet getBlocks() {
            return blocks;
        }


        public StoneBuilder pillar(){
            blocks.pillar = blocks.createPillar(blocks.getNameNoBlock(), () -> blocks.propertiesLike);
            return this;
        }

        public StoneBuilder putPolished(Block block){
            blocks.variants.add(Variant.POLISHED);
            blocks.polished = new NSBlockItemHolder<>(new NSBlockHolder<>(BuiltInRegistries.BLOCK.getResourceKey(block).get(), () -> block));
            return this;
        }

        public StoneBuilder putBricks(Block block){
            blocks.variants.add(Variant.BRICKS);
            blocks.bricks = new NSBlockItemHolder<>(new NSBlockHolder<>(BuiltInRegistries.BLOCK.getResourceKey(block).get(), () -> block));
            return this;
        }

        public StoneBuilder polishedWall(Block propertiesLike, String modifiedName){
            putPolished(propertiesLike);
            blocks.polishedWall = blocks.createWall(modifiedName,blocks.polished);
            return this;
        }

        public StoneBuilder polishedWall(Block propertiesLike){
            putPolished(propertiesLike);
            blocks.polishedWall = blocks.createWall("polished_" + blocks.getName(),blocks.polished);
            return this;
        }

        public StoneBuilder brickWall(Block propertiesLike){
            putBricks(propertiesLike);
            blocks.brickWall = blocks.createWall(blocks.getName() + "_brick",blocks.bricks);
            return this;
        }

        public StoneBuilder baseWall(){
            blocks.wall = blocks.createWall(blocks.getNameNoBlock(),blocks.base);
            return this;
        }

        public StoneBuilder polishedSSW(){
            blocks.hasPolished = true;
            blocks.variants.add(Variant.POLISHED);
            blocks.polished = blocks.createBasic("polished_"+blocks.getNameNoBlock(), () -> blocks.propertiesLike);
            blocks.polishedStairs = blocks.createStairs("polished_"+blocks.getNameNoBlock(), blocks.polished);
            blocks.polishedSlab = blocks.createSlab("polished_"+blocks.getNameNoBlock(), blocks.polished);
            blocks.polishedWall = blocks.createWall("polished_"+blocks.getNameNoBlock(), blocks.polished);
            return this;
        }

        public StoneBuilder brickSSWwithBase(Block propertiesLike){
            putBricks(propertiesLike);
            blocks.brickStairs = blocks.createStairs(blocks.getNameNoBlock() + "_brick", blocks.bricks);
            blocks.brickSlab = blocks.createSlab(blocks.getNameNoBlock() + "_brick", blocks.bricks);
            blocks.brickWall = blocks.createWall(blocks.getNameNoBlock() + "_brick", blocks.bricks);
            return this;
        }

        public StoneBuilder brickSSW(){
            blocks.hasBricks = true;
            blocks.variants.add(Variant.BRICKS);
            blocks.bricks = blocks.createBasic(blocks.getNameNoBlock() + "_bricks", () -> blocks.propertiesLike);
            blocks.brickStairs = blocks.createStairs(blocks.getNameNoBlock() + "_brick", blocks.bricks);
            blocks.brickSlab = blocks.createSlab(blocks.getNameNoBlock() + "_brick", blocks.bricks);
            blocks.brickWall = blocks.createWall(blocks.getNameNoBlock() + "_brick", blocks.bricks);
            return this;
        }

        public StoneBuilder tileSSW(){
            blocks.hasTiles = true;
            blocks.variants.add(Variant.TILES);
            blocks.tiles = blocks.createBasic(blocks.getNameNoBlock() + "_tiles", () -> blocks.propertiesLike);
            blocks.tileStairs = blocks.createStairs(blocks.getNameNoBlock() + "_tile", blocks.tiles);
            blocks.tileSlab = blocks.createSlab(blocks.getNameNoBlock() + "_tile", blocks.tiles);
            blocks.tileWall = blocks.createWall(blocks.getNameNoBlock() + "_tile", blocks.tiles);
            return this;
        }

        public StoneBuilder baseSSW(){
            blocks.stairs = blocks.createStairs(blocks.getNameNoBlock(), blocks.base);
            blocks.slab = blocks.createSlab(blocks.getNameNoBlock(), blocks.base);
            blocks.wall = blocks.createWall(blocks.getNameNoBlock(), blocks.base);
            return this;
        }
    }

    public boolean hasBase(){
        return hasBase;
    }
    public boolean hasStairs(Variant type){
        return getStairs(type) != null;
    }
    public boolean hasWall(Variant type){
        return getWall(type) != null;
    }
    public boolean hasSlab(Variant type){
        return getSlab(type) != null;
    }
    public boolean hasPillar(){
        return getPillar() != null;
    }
    public boolean hasBase(Variant type){
        return switch (type){
            case BASE -> hasBase();
            case POLISHED -> hasPolished;
            case BRICKS -> hasBricks;
            case TILES -> hasTiles;
        };
    }



    public String getName() {
        return name;
    }

    public String getNameWithS(){
        return name + (nameHasS?"s":"");
    }

    public String getNameNoBlock(){
        return nameHasBlock ? name.replaceAll(Pattern.quote("_block"),"") : name;
    }

    public MapColor getMapColor() {
        return mapColor;
    }



    private NSBlockItemHolder<Block> createBasic(String name, Supplier<Block> template) {
        NSBlockItemHolder<Block> holder = null;
        if(hasBase) holder = registry().registerBlockWithItem(name+(nameHasS?"s":""), () -> new Block(BlockBehaviour.Properties.ofFullCopy(template.get()).destroyTime(hardness).mapColor(getMapColor())));
        else holder = registry().registerBlockWithItem(name+(nameHasS?"s":""), () -> new Block(BlockBehaviour.Properties.ofFullCopy(template.get())));
        allBlocks.add(holder);
        return holder;
    }

    private NSBlockItemHolder<HibexRotatableBlock> createRotatableBasic(String name, Supplier<Block> template){
        NSBlockItemHolder<HibexRotatableBlock> holder = null;
        if(hasBase) holder = registry().registerBlockWithItem(name+(nameHasS?"s":""), () -> new HibexRotatableBlock(BlockBehaviour.Properties.ofFullCopy(template.get()).destroyTime(hardness).mapColor(getMapColor())));
        else holder = registry().registerBlockWithItem(name+(nameHasS?"s":""), () -> new HibexRotatableBlock(BlockBehaviour.Properties.ofFullCopy(template.get())));
        allBlocks.add(holder);
        return holder;
    }

    private NSBlockItemHolder<HibexStairBlock> createStairs(String name, Supplier<? extends Block> template) {
        NSBlockItemHolder<HibexStairBlock> holder = registry().registerBlockWithItem(name + "_stairs", () -> new HibexStairBlock(template.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(template.get())));
        allBlocks.add(holder);
        return holder;
    }

    private NSBlockItemHolder<RotatedPillarBlock> createPillar(String name, Supplier<? extends Block> template){
        NSBlockItemHolder<RotatedPillarBlock> holder = registry().registerBlockWithItem(name + "_pillar",() -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(template.get())));
        allBlocks.add(holder);
        return holder;
    }

    private NSBlockItemHolder<SlabBlock> createSlab(String name, Supplier<? extends Block> template) {
        NSBlockItemHolder<SlabBlock> holder = registry().registerBlockWithItem(name + "_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(template.get())));
        allBlocks.add(holder);
        return holder;
    }

    private NSBlockItemHolder<HibexRotatableSlabBlock> createRotatableSlab(String name, Supplier<? extends Block> template) {
        NSBlockItemHolder<HibexRotatableSlabBlock> holder = registry().registerBlockWithItem(name + "_slab", () -> new HibexRotatableSlabBlock(BlockBehaviour.Properties.ofFullCopy(template.get())));
        allBlocks.add(holder);
        return holder;
    }

    private NSBlockItemHolder<WallBlock> createWall(String name, Supplier<? extends Block> template) {
        NSBlockItemHolder<WallBlock> holder = registry().registerBlockWithItem(name + "_wall", () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(template.get()).forceSolidOn()));
        allBlocks.add(holder);
        return holder;
    }


    public List<NSBlockItemHolder<? extends Block>> getAllBlocks() {
        return allBlocks;
    }


    public enum Variant{
        BASE("base"),
        POLISHED("polished"),
        BRICKS("brick"),
        TILES("tile")
        ;

        private final String variantName;
        private Variant(String variantName) {
            this.variantName = variantName;
        }
        public String getVariant() {
            return this.variantName;
        }
    }
}
