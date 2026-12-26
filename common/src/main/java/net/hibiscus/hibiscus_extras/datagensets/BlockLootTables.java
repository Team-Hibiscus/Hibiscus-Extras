package net.hibiscus.hibiscus_extras.datagensets;

import net.hibiscus.hibiscus_extras.block.CandleSconceBlock;
import net.hibiscus.hibiscus_extras.registration.HibexBlocks;
import net.hibiscus.hibiscus_extras.registration.sets.BlockSet;
import net.hibiscus.hibiscus_extras.util.NSBlockHolder;
import net.hibiscus.hibiscus_extras.util.NSColours;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;

import java.util.HashSet;
import java.util.Set;

import static net.hibiscus.hibiscus_extras.registration.HibexBlocks.*;

public class BlockLootTables {
    public static final Set<NSBlockHolder<? extends Block>> SELF_LOOT_TABLE = new HashSet<>();
    public static final Set<NSBlockHolder<? extends SlabBlock>> SELF_SLAB_LOOT_TABLE = new HashSet<>();

    private static void addSelfDropBlockSet(BlockSet bs) {
        for(BlockSet.Variant v : bs.getVariants()) {
            if (bs.hasBase(v)) SELF_LOOT_TABLE.add(bs.getBase(v));
            if (bs.hasStairs(v)) SELF_LOOT_TABLE.add(bs.getStairs(v));
            if (bs.hasWall(v)) SELF_LOOT_TABLE.add(bs.getWall(v));
            if (bs.hasSlab(v)) SELF_SLAB_LOOT_TABLE.add(bs.getSlab(v));
        }
        if (bs.hasPillar()) SELF_LOOT_TABLE.add(bs.getPillar());
    }

    public static void init(){
        SELF_LOOT_TABLE.add(LARGE_LANTERN);
        SELF_LOOT_TABLE.add(LARGE_SOUL_LANTERN);

        for(BlockSet bs : BLOCKSETS) {
            addSelfDropBlockSet(bs);
        }

        for(NSColours.Color c : NSColours.COLORS){
            addSelfDropBlockSet(COLOURED_TERRACOTTA_SHINGLES.getColour(c));
            addSelfDropBlockSet(COLOURED_TERRACOTTA.getColour(c));
        }
    }
}
