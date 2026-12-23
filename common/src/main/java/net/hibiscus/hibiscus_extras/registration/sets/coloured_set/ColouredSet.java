package net.hibiscus.hibiscus_extras.registration.sets.coloured_set;

import net.hibiscus.hibiscus_extras.registration.HibexTags;
import net.hibiscus.hibiscus_extras.util.NSBlockItemHolder;
import net.hibiscus.hibiscus_extras.util.NSColours;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.HashMap;
import java.util.function.Function;

import static net.hibiscus.hibiscus_extras.platform.Services.registry;

public class ColouredSet<T extends Block> {

    protected final HashMap<NSColours.Color, NSBlockItemHolder<T>> allBlocks;
    protected final String name;
    protected final BlockBehaviour.Properties properties;

    protected Function<BlockBehaviour.Properties, T> template;

    protected boolean terracottaColors;
    protected NSBlockItemHolder<T> baseBlock;

    private final TagKey<Block> blockTag;
    private final TagKey<Item> itemTag;

    protected  <U extends Function<BlockBehaviour.Properties, T>> ColouredSet(String name, U template, BlockBehaviour.Properties properties) {
        this.allBlocks = new HashMap<>();
        this.name = name;
        this.template = template;
        this.properties = properties;
        String tagName = name.endsWith("s") ? name : name + "s";
        this.blockTag = HibexTags.Blocks.createTag(tagName);
        this.itemTag = HibexTags.Items.createTag(tagName);
    }

    public HashMap<NSColours.Color, NSBlockItemHolder<T>> getAllBlocks() {
        return allBlocks;
    }

    public NSBlockItemHolder<T> getBaseBlock() {
        return baseBlock;
    }

    public TagKey<Block> getBlockTag() {
        return blockTag;
    }

    public TagKey<Item> getItemTag() {
        return itemTag;
    }

    public static abstract class ABuilder<T extends Block, U extends ColouredSet<T>> {

        private U coloredSet;
        protected final String name;
        protected Function<BlockBehaviour.Properties, T> template;
        protected final BlockBehaviour.Properties properties;

        public <V extends Function<BlockBehaviour.Properties, T>> ABuilder(String name, V template, BlockBehaviour.Properties properties) {
            this.name = name;
            this.template = template;
            this.properties = properties;
        }

        protected abstract U self();

        protected U getColouredSet() {
            if (coloredSet == null) {
                coloredSet = self();
            }
            return coloredSet;
        }

        public ABuilder<T, U> baseBlock(NSBlockItemHolder<T> baseBlock) {
            getColouredSet().baseBlock = baseBlock;
            return this;
        }

        public ABuilder<T, U> terracottaColors(boolean bl) {
            getColouredSet().terracottaColors = bl;
            return this;
        }

        public abstract U build();
    }

    public static class Builder<T extends Block> extends ABuilder<T, ColouredSet<T>> {

        public <V extends Function<BlockBehaviour.Properties, T>> Builder(String name, V template, BlockBehaviour.Properties properties) {
            super(name, template, properties);
        }

        @Override
        protected ColouredSet<T> self() {
            return new ColouredSet<>(name, template, properties);
        }

        @Override
        public ColouredSet<T> build() {
            ColouredSet<T> coloredSet = getColouredSet();
            for(NSColours.Color color: NSColours.COLORS) {
                coloredSet.template = coloredSet.template.compose((input) -> input.mapColor(coloredSet.terracottaColors ? color.terracottaColor() : color.mapColor()));
                NSBlockItemHolder<T> holder = registry().registerBlockWithItem(color.name() + "_" + coloredSet.name, () -> coloredSet.template.apply(coloredSet.properties));
                coloredSet.allBlocks.put(color, holder);
            }
            return coloredSet;
        }
    }

}
