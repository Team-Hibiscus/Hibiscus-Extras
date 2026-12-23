package net.hibiscus.hibiscus_extras.registration.sets;

import net.hibiscus.hibiscus_extras.accessors.HibexStairBlock;
import net.hibiscus.hibiscus_extras.registration.sets.coloured_set.ColouredSet;
import net.hibiscus.hibiscus_extras.registration.sets.coloured_set.ColouredSet;
import net.hibiscus.hibiscus_extras.util.NSColours;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.function.Supplier;

import static net.hibiscus.hibiscus_extras.platform.Services.registry;

public class ColouredBlockSet{
    private final String name;
    private float hardness;
    private final boolean nameHasS;
    private Block propertiesLike;
    protected boolean terracottaColors;
    private final HashMap<NSColours.Color, BlockSet.Builder> allSetBuilders;


    public BlockSet getColour(NSColours.Color c) {
        return allSetBuilders.get(c).getBlocks();
    }
    public int getTotalColours(){
        return allSetBuilders.size();
    }

    public ColouredBlockSet(String name, Block propertiesLike, boolean terracottaColors, float hardness){
        this.hardness = hardness;
        this.propertiesLike = propertiesLike;
        this.nameHasS = (name.charAt(name.length()-1) == 's');
        this.name = (nameHasS?name.substring(0, name.length()-1):name);
        this.allSetBuilders = new HashMap<>();
        this.terracottaColors = terracottaColors;


        for(NSColours.Color c : NSColours.COLORS){
            allSetBuilders.put(c, new BlockSet.Builder(c.name()+"_"+name, propertiesLike, terracottaColors ? c.terracottaColor() : c.mapColor(), hardness));
        }
    }

    public ColouredBlockSet(String name, boolean terracottaColors, HashMap<NSColours.Color, Block> colourBlockMap){
        this.nameHasS = (name.charAt(name.length()-1) == 's');
        this.name = (nameHasS?name.substring(0, name.length()-1):name);
        this.allSetBuilders = new HashMap<>();
        this.terracottaColors = terracottaColors;

        for(NSColours.Color c : NSColours.COLORS){
            allSetBuilders.put(c, new BlockSet.Builder(colourBlockMap.get(c), c.name()+"_"+name));
        }
    }

    public static class Builder{
        private final ColouredBlockSet colouredBlockSet;

        public Builder(String name, Block propertiesLike, boolean terracottaColors, float hardness) {
            this.colouredBlockSet = new ColouredBlockSet(name, propertiesLike, terracottaColors, hardness);
        }
        public Builder(String name, boolean terracottaColors, HashMap<NSColours.Color, Block> colourBlockMap){
            this.colouredBlockSet = new ColouredBlockSet(name, terracottaColors, colourBlockMap);
        }

        public ColouredBlockSet getColouredBlockSet() {
            return colouredBlockSet;
        }

        public Builder baseSSW(){
            //SSW = Stair Slab Wall
            return this.stairs().slab().wall();
        }
        public Builder stairs(){
            for(NSColours.Color c : NSColours.COLORS) {
                colouredBlockSet.allSetBuilders.get(c).stairs();
            }
            return this;
        }
        public Builder slab(){
            for(NSColours.Color c : NSColours.COLORS) {
                colouredBlockSet.allSetBuilders.get(c).slab();
            }
            return this;
        }
        public Builder wall(){
            for(NSColours.Color c : NSColours.COLORS) {
                colouredBlockSet.allSetBuilders.get(c).wall();
            }
            return this;
        }
    }

    public String getName() {
        return name;
    }
}
