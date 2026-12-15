package net.igobyjake.creakingrosegold.config;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * NeoForge side of the settings: config/creakingrosegold-common.toml, also editable in game from
 * Mods -> Creaking Rose Gold Equipment -> Config (NeoForge draws that screen for us). Whenever the file is
 * loaded or changed, the values are copied into CrgConfig.
 */
public final class ModConfigs {
    public static final ModConfigSpec SPEC;
    private static final ModConfigSpec.DoubleValue DEFLECT_CHANCE;
    private static final ModConfigSpec.DoubleValue SNEAK_DEFLECT_MULTIPLIER;
    private static final ModConfigSpec.BooleanValue SET_BONUS_EFFECT;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        DEFLECT_CHANCE = builder.comment("Chance (0-1) that a hit from a mob or player does no damage at all.").translation("creakingrosegold.configuration.deflect_chance")
                .defineInRange("deflect_chance", 0.25, 0.0, 1.0);
        SNEAK_DEFLECT_MULTIPLIER = builder.comment("The deflect chance is multiplied by this while sneaking (2 = 25% becomes 50%).").translation("creakingrosegold.configuration.sneak_deflect_multiplier")
                .defineInRange("sneak_deflect_multiplier", 2.0, 0.0, 10.0);
        SET_BONUS_EFFECT = builder.comment("Show the 'Creaking Rosey' effect while the full set is worn. The bonus works either way.").translation("creakingrosegold.configuration.set_bonus_effect")
                .define("set_bonus_effect", true);
        SPEC = builder.build();
    }

    private ModConfigs() {}

    public static void register(IEventBus modEventBus, ModContainer container) {
        container.registerConfig(ModConfig.Type.COMMON, SPEC);
        // These only fire for this mod's own config file.
        modEventBus.addListener(ModConfigEvent.Loading.class, event -> apply());
        modEventBus.addListener(ModConfigEvent.Reloading.class, event -> apply());
    }

    private static void apply() {
        CrgConfig.deflectChance = DEFLECT_CHANCE.get();
        CrgConfig.sneakDeflectMultiplier = SNEAK_DEFLECT_MULTIPLIER.get();
        CrgConfig.setBonusEffect = SET_BONUS_EFFECT.get();
    }
}
