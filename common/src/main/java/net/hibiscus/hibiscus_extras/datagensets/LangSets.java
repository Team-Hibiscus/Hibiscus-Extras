package net.hibiscus.hibiscus_extras.datagensets;

import net.hibiscus.hibiscus_extras.registration.sets.BlockSet;
import net.hibiscus.hibiscus_extras.registration.sets.ColouredBlockSet;
import net.hibiscus.hibiscus_extras.registration.sets.coloured_set.ColouredSet;
import net.hibiscus.hibiscus_extras.util.NSBlockHolder;
import net.hibiscus.hibiscus_extras.util.NSColours;
import net.minecraft.world.level.block.Block;

import java.util.HashSet;
import java.util.Set;

import static net.hibiscus.hibiscus_extras.registration.HibexBlocks.*;

public class LangSets {
    public static final Set<BlockSet> ALL_BLOCK_SHAPESETS = new HashSet<>();
    public static final Set<ColouredBlockSet> ALL_COLOURED_SHAPESETS = new HashSet<>();

    public static void init(){
        ALL_BLOCK_SHAPESETS.addAll(BLOCKSETS);

        ALL_COLOURED_SHAPESETS.add(COLOURED_TERRACOTTA_SHINGLES);
        ALL_COLOURED_SHAPESETS.add(COLOURED_TERRACOTTA);
    }
}
