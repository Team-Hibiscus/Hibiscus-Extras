package net.hibiscus.hibiscus_extras.datagensets;

import net.hibiscus.hibiscus_extras.block.HibexRotatableBlock;
import net.hibiscus.hibiscus_extras.registration.sets.BlockSet;
import net.hibiscus.hibiscus_extras.util.NSBlockItemHolder;
import net.hibiscus.hibiscus_extras.util.NSColours;

import java.util.HashSet;
import java.util.Set;

import static net.hibiscus.hibiscus_extras.registration.HibexBlocks.*;

public class BlockstateModels {
    public static final Set<NSBlockItemHolder<?>> SIMPLE_CUBES = new HashSet<>();
    public static final Set<NSBlockItemHolder<?>> SIMPLE_COLUMNS = new HashSet<>();
    public static final Set<NSBlockItemHolder<?>> ROTATABLE_CUBES = new HashSet<>();

    public static final Set<BlockSet> DERIVED = new HashSet<>();

    public static void genBlockSet(BlockSet bs){
        DERIVED.add(bs);
        for(BlockSet.Variant v : bs.getVariants()) {
            if(bs.hasBase(v)) {
                if (bs.isRotatableBase()) ROTATABLE_CUBES.add(bs.getBase(v));
                else SIMPLE_CUBES.add(bs.getBase(v));
            }
        }
        if(bs.hasPillar()) SIMPLE_COLUMNS.add(bs.getPillar());
    }

    public static void init(){
        for(BlockSet bs : BLOCKSETS) {
            genBlockSet(bs);
        }

        for(NSColours.Color c : NSColours.COLORS){
            genBlockSet(COLOURED_TERRACOTTA_SHINGLES.getColour(c));
            genBlockSet(COLOURED_TERRACOTTA.getColour(c));
        }
    }
}
