package net.igobyjake.creakingrosegold.config;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** The in-game settings screen on Fabric, drawn by Cloth Config. Only loaded when Cloth Config is installed. */
public final class ClothConfigScreen {
    private ClothConfigScreen() {}

    private static Component name(String key) {
        return Component.translatable("creakingrosegold.configuration." + key);
    }

    private static Component tip(String key) {
        return Component.translatable("creakingrosegold.configuration." + key + ".tooltip");
    }

    public static Screen create(Screen parent) {
        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Component.translatable("creakingrosegold.configuration.title"))
                .setSavingRunnable(ConfigFile::save);
        ConfigEntryBuilder e = builder.entryBuilder();
        ConfigCategory general = builder.getOrCreateCategory(Component.translatable("creakingrosegold.configuration.title"));

        general.addEntry(e.startDoubleField(name("deflect_chance"), CrgConfig.deflectChance).setDefaultValue(0.25)
                .setMin(0.0).setMax(1.0).setTooltip(tip("deflect_chance")).setSaveConsumer(v -> CrgConfig.deflectChance = v).build());
        general.addEntry(e.startDoubleField(name("sneak_deflect_multiplier"), CrgConfig.sneakDeflectMultiplier).setDefaultValue(2.0)
                .setMin(0.0).setMax(10.0).setTooltip(tip("sneak_deflect_multiplier")).setSaveConsumer(v -> CrgConfig.sneakDeflectMultiplier = v).build());
        general.addEntry(e.startBooleanToggle(name("set_bonus_effect"), CrgConfig.setBonusEffect).setDefaultValue(true)
                .setTooltip(tip("set_bonus_effect")).setSaveConsumer(v -> CrgConfig.setBonusEffect = v).build());

        return builder.build();
    }
}
