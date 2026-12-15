package net.igobyjake.creakingrosegold;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.igobyjake.creakingrosegold.config.ConfigFile;
import net.igobyjake.creakingrosegold.effect.Deflect;
import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.igobyjake.creakingrosegold.effect.ModEffects;
import net.igobyjake.creakingrosegold.effect.SetBonus;
import net.igobyjake.creakingrosegold.item.ModItemGroups;
import net.igobyjake.creakingrosegold.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Creaking Rose Gold Equipment: a sister mod of Rose Gold Equipment (which must be installed too).
public class creakingrosegold implements ModInitializer {
    public static final String MOD_ID = "creakingrosegold";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    private static final ResourceKey<LootTable> CHESTS_WOODLAND_MANSION =
            ResourceKey.create(Registries.LOOT_TABLE, Identifier.withDefaultNamespace("chests/woodland_mansion"));

    @Override
    public void onInitialize() {
        ConfigFile.load();   // settings (config/creakingrosegold.json)
        ModItems.registerModItems();
        ModEffects.registerModEffects();
        ModItemGroups.registerItemGroups();

        // Deflect: returning false cancels the hit before any damage (shared code in effect/Deflect).
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity, source, amount) -> !Deflect.tryDeflect(entity, source));

        // Potion of Creaking (splash and lingering versions come from the usual gunpowder / dragon's breath).
        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
            builder.addMix(Potions.AWKWARD, Items.RESIN_BRICK, ModEffects.CREAKING_POTION);
            builder.addMix(ModEffects.CREAKING_POTION, Items.REDSTONE, ModEffects.LONG_CREAKING_POTION);
        });

        // "Creaky" effect while the full set is worn (checked twice a second).
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (server.getTickCount() % SetBonus.CHECK_TICKS == 0) {
                server.getPlayerList().getPlayers().forEach(SetBonus::update);
            }
        });

        // Where the smithing template is found. Adds a pool to those loot tables as they load instead of
        // replacing the files, so other mods' changes to them still work.
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            if (key.equals(CHESTS_WOODLAND_MANSION)) tableBuilder.withPool(LootPool.lootPool().add(LootItem.lootTableItem(ModItems.CREAKING_ROSE_SMITHING_TEMPLATE).setWeight(25)).add(EmptyLootItem.emptyItem().setWeight(75)));   // 25%
        });
    }
}
