package net.igobyjake.creakingrosegold.item;

import net.igobyjake.creakingrosegold.creakingrosegold;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.equipment.ArmorType;

import java.util.List;
import java.util.function.Function;

public class ModItems {
    // ---- Materials ----
    public static final Item CREAKING_ROSE_GOLD_INGOT = registerItem("creaking_rose_gold_ingot",
            properties -> new Item(properties));
    public static final Item CREAKING_ROSE_SMITHING_TEMPLATE = registerItem("creaking_rose_smithing_template",
            properties -> new Item(properties.rarity(Rarity.RARE)));

    // ---- Tools ---- (diamond mining level, durability and damage; rose gold speed and enchantability)
    public static final Item CREAKING_ROSE_GOLDEN_SWORD = registerItem("creaking_rose_golden_sword",
            properties -> new Item(properties.sword(ModToolTiers.CREAKING_ROSE_GOLD, 3.0F, -2.4F)));
    // Spear: the rose golden spear's timings for now (placeholder until the final numbers are picked).
    public static final Item CREAKING_ROSE_GOLDEN_SPEAR = registerItem("creaking_rose_golden_spear",
            properties -> new Item(properties.spear(ModToolTiers.CREAKING_ROSE_GOLD, 1.0F, 1.0F, 0.55F, 2.75F, 10.5F, 6.75F, 5.1F, 11.0F, 4.6F)));
    public static final Item CREAKING_ROSE_GOLDEN_PICKAXE = registerItem("creaking_rose_golden_pickaxe",
            properties -> new Item(properties.pickaxe(ModToolTiers.CREAKING_ROSE_GOLD, 1.0F, -2.8F)));
    public static final ShovelItem CREAKING_ROSE_GOLDEN_SHOVEL = registerItem("creaking_rose_golden_shovel",
            properties -> new ShovelItem(ModToolTiers.CREAKING_ROSE_GOLD, 1.5F, -3.0F, properties));
    public static final AxeItem CREAKING_ROSE_GOLDEN_AXE = registerItem("creaking_rose_golden_axe",
            properties -> new AxeItem(ModToolTiers.CREAKING_ROSE_GOLD, 5.0F, -3.0F, properties));
    public static final HoeItem CREAKING_ROSE_GOLDEN_HOE = registerItem("creaking_rose_golden_hoe",
            properties -> new HoeItem(ModToolTiers.CREAKING_ROSE_GOLD, -3.0F, 0.0F, properties));

    // Armor tooltip naming the full-set bonus.
    private static final ItemLore SET_BONUS = new ItemLore(List.of(
            Component.translatable("item.creakingrosegold.armor.set_bonus").withStyle(style -> style.withColor(ChatFormatting.LIGHT_PURPLE).withItalic(false))));

    // ---- Armor ---- (diamond armor + toughness, rose gold enchantability; full set = the set bonus)
    public static final Item CREAKING_ROSE_GOLDEN_HELMET = registerItem("creaking_rose_golden_helmet",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.CREAKING_ROSE_GOLD_ARMOR_MATERIAL, ArmorType.HELMET)
                    .component(DataComponents.LORE, SET_BONUS)));
    public static final Item CREAKING_ROSE_GOLDEN_CHESTPLATE = registerItem("creaking_rose_golden_chestplate",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.CREAKING_ROSE_GOLD_ARMOR_MATERIAL, ArmorType.CHESTPLATE)
                    .component(DataComponents.LORE, SET_BONUS)));
    public static final Item CREAKING_ROSE_GOLDEN_LEGGINGS = registerItem("creaking_rose_golden_leggings",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.CREAKING_ROSE_GOLD_ARMOR_MATERIAL, ArmorType.LEGGINGS)
                    .component(DataComponents.LORE, SET_BONUS)));
    public static final Item CREAKING_ROSE_GOLDEN_BOOTS = registerItem("creaking_rose_golden_boots",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.CREAKING_ROSE_GOLD_ARMOR_MATERIAL, ArmorType.BOOTS)
                    .component(DataComponents.LORE, SET_BONUS)));

    // ---- Horse and nautilus armor ---- (diamond-level; worn by a mount it gives the mount and its rider the set bonus)
    public static final Item CREAKING_ROSE_GOLDEN_HORSE_ARMOR = registerItem("creaking_rose_golden_horse_armor",
            properties -> new Item(properties.horseArmor(ModArmorMaterials.CREAKING_ROSE_GOLD_ARMOR_MATERIAL)
                    .component(DataComponents.LORE, SET_BONUS)));
    public static final Item CREAKING_ROSE_GOLDEN_NAUTILUS_ARMOR = registerItem("creaking_rose_golden_nautilus_armor",
            properties -> new Item(properties.nautilusArmor(ModArmorMaterials.CREAKING_ROSE_GOLD_ARMOR_MATERIAL)
                    .component(DataComponents.LORE, SET_BONUS)));

    private static <T extends Item> T registerItem(String name, Function<Item.Properties, T> function) {
        Identifier id = Identifier.fromNamespaceAndPath(creakingrosegold.MOD_ID, name);
        return Registry.register(BuiltInRegistries.ITEM, id,
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));
    }

    public static void registerModItems() {
        creakingrosegold.LOGGER.info("Registering items for " + creakingrosegold.MOD_ID);
    }
}
