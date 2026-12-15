package net.igobyjake.creakingrosegold;

import com.mojang.logging.LogUtils;
import net.igobyjake.creakingrosegold.config.ModConfigs;
import net.igobyjake.creakingrosegold.effect.ModEffects;
import net.igobyjake.creakingrosegold.effect.SetBonus;
import net.igobyjake.creakingrosegold.effect.Deflect;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent;
import net.igobyjake.creakingrosegold.item.ModCreativeModeTabs;
import net.igobyjake.creakingrosegold.item.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import org.slf4j.Logger;

// Creaking Rose Gold Equipment: a sister mod of Rose Gold Equipment (which must be installed too).
// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(creakingrosegold.MOD_ID)
public class creakingrosegold {
    public static final String MOD_ID = "creakingrosegold";
    public static final Logger LOGGER = LogUtils.getLogger();

    public creakingrosegold(IEventBus modEventBus, ModContainer modContainer) {
        ModConfigs.register(modEventBus, modContainer);   // settings (config/creakingrosegold-common.toml)
        ModItems.register(modEventBus);
        ModEffects.register(modEventBus);
        ModCreativeModeTabs.register(modEventBus);

        NeoForge.EVENT_BUS.addListener(creakingrosegold::onIncomingDamage);
        NeoForge.EVENT_BUS.addListener(creakingrosegold::brewing);
        NeoForge.EVENT_BUS.addListener(creakingrosegold::playerTick);
    }

    // "Creaky" effect while the full set is worn (checked twice a second).
    private static void playerTick(PlayerTickEvent.Post event) {
        if (!event.getEntity().level().isClientSide() && event.getEntity().tickCount % SetBonus.CHECK_TICKS == 0) {
            SetBonus.update(event.getEntity());
        }
    }

    // Potion of Creaking (splash and lingering versions come from the usual gunpowder / dragon's breath).
    private static void brewing(RegisterBrewingRecipesEvent event) {
        event.getBuilder().addMix(Potions.AWKWARD, Items.RESIN_BRICK, ModEffects.CREAKING_POTION);
        event.getBuilder().addMix(ModEffects.CREAKING_POTION, Items.REDSTONE, ModEffects.LONG_CREAKING_POTION);
    }

    // Deflect: decided before any damage is applied; a deflected hit is cancelled completely.
    private static void onIncomingDamage(LivingIncomingDamageEvent event) {
        if (Deflect.tryDeflect(event.getEntity(), event.getSource())) event.setCanceled(true);
    }
}
