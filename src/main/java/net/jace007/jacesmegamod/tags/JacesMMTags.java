package net.jace007.jacesmegamod.tags;

import net.jace007.jacesmegamod.JacesMegaMod;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class JacesMMTags {
    public static class Blocks {

    }
    public static class Items {
        public static final TagKey<Item> ATOWN_TRUMPHWOOD_LOGS = createTag("atown_trumphwood_logs");
        public static final TagKey<Item> AARON_MULBERRY_LOGS = createTag("aaron_mulberry_logs");
        public static final TagKey<Item> ABBY_CHERRY_LOGS = createTag("aaron_mulberry_logs");
        public static final TagKey<Item> ABYSSAL_MANGROVE_LOGS = createTag("abyssal_mangrove_logs");
        public static final TagKey<Item> AGRABAH_CEDAR_LOGS = createTag("agrabah_cedar_logs");

        private static TagKey<Item> createTag(String name) {
            return ItemTags.create(Identifier.fromNamespaceAndPath(JacesMegaMod.MOD_ID, name));
        }
    }
}
