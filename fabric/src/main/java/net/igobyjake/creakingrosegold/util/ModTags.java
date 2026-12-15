package net.igobyjake.creakingrosegold.util;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

// Vanilla-only (same file on Fabric and NeoForge).
public class ModTags {
    private static final String MOD_ID = "creakingrosegold";

    public static class Items {
        /** What repairs creaking rose gold equipment gear in an anvil. */
        public static final TagKey<Item> REPAIRABLE = TagKey.create(Registries.ITEM, id("creaking_rose_gold_repairable"));
        /** The four armor pieces; wearing all of them turns on the set bonus. */
        public static final TagKey<Item> ARMOR = TagKey.create(Registries.ITEM, id("creaking_rose_gold_armor"));
    }

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
