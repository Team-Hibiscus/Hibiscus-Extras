package net.hibiscus.hibiscus_extras.registration.sets.coloured_set;

import net.hibiscus.hibiscus_extras.accessors.HibexStairBlock;
import net.hibiscus.hibiscus_extras.util.NSBlockItemHolder;
import net.hibiscus.hibiscus_extras.util.NSColours;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Supplier;

import static net.hibiscus.hibiscus_extras.platform.Services.registry;

public class ColouredStairsSet extends ColouredSet<HibexStairBlock> {

    protected final BlockBehaviour.Properties properties;
    protected final Supplier<ColouredSet<?>> fullBlocksSet;

    protected ColouredStairsSet(String name, BlockBehaviour.Properties properties, Supplier<ColouredSet<?>> fullBlocksSet) {
        super(name, null, properties);
        this.properties = properties;
        this.fullBlocksSet = fullBlocksSet;
    }

    public static class StairsBuilder extends ColouredSet.ABuilder<HibexStairBlock, ColouredStairsSet> {

        private final Supplier<ColouredSet<? extends Block>> fullBlocksSet;

        public StairsBuilder(String name, BlockBehaviour.Properties properties, Supplier<ColouredSet<?>> set) {
            super(name, null, properties);
            this.fullBlocksSet = set;
        }

        @Override
        protected ColouredStairsSet self() {
            return new ColouredStairsSet(name, properties, fullBlocksSet);
        }

        @Override
        public ColouredStairsSet build() {
            ColouredStairsSet coloredSet1 = getColouredSet();
            for(NSColours.Color color: NSColours.COLORS) {
                coloredSet1.template = (p) -> new HibexStairBlock(coloredSet1.fullBlocksSet.get().getAllBlocks().get(color).get().defaultBlockState(), p.mapColor(coloredSet1.terracottaColors ? color.terracottaColor() : color.mapColor()));
                NSBlockItemHolder<HibexStairBlock> holder = registry().registerBlockWithItem(color.name() + "_" + name, () -> coloredSet1.template.apply(properties));
                coloredSet1.allBlocks.put(color, holder);
            }
            return coloredSet1;
        }
    }
}
