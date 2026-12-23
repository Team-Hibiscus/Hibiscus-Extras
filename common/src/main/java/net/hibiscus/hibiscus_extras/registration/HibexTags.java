package net.hibiscus.hibiscus_extras.registration;

import net.hibiscus.hibiscus_extras.HibiscusExtras;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.List;

public class HibexTags {
    public static class Items{
        private static final List<TagKey<Item>> ALL_TAGS = new ArrayList<>();

        public static TagKey<Item> createTag(String name) {
            TagKey<Item> key = TagKey.create(Registries.ITEM, HibiscusExtras.id( name));
            ALL_TAGS.add(key);
            return key;
        }

        public static List<TagKey<Item>> getAllTags() {
            return ALL_TAGS;
        }
    }

    public static class Blocks {

        private static final List<TagKey<Block>> ALL_TAGS = new ArrayList<>();

        public static TagKey<Block> createTag(String name) {
            TagKey<Block> key = TagKey.create(Registries.BLOCK, HibiscusExtras.id( name));
            ALL_TAGS.add(key);
            return key;
        }

        public static List<TagKey<Block>> getAllTags() {
            return ALL_TAGS;
        }
    }
}
