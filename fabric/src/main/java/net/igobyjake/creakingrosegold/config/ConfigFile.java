package net.igobyjake.creakingrosegold.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import net.igobyjake.creakingrosegold.creakingrosegold;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Fabric side of the settings: config/creakingrosegold.json. Loaded at startup; edited in game through
 * Mod Menu + Cloth Config if they're installed (see ClothConfigScreen). Changes apply straight away.
 */
public final class ConfigFile {
    private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("creakingrosegold.json");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private ConfigFile() {}

    public static void load() {
        try {
            if (Files.exists(PATH)) {
                JsonObject json = JsonParser.parseString(Files.readString(PATH)).getAsJsonObject();
                CrgConfig.deflectChance = clamp(json, "deflect_chance", CrgConfig.deflectChance, 0.0, 1.0);
                CrgConfig.sneakDeflectMultiplier = clamp(json, "sneak_deflect_multiplier", CrgConfig.sneakDeflectMultiplier, 0.0, 10.0);
                CrgConfig.setBonusEffect = bool(json, "set_bonus_effect", CrgConfig.setBonusEffect);
            }
        } catch (Exception e) {
            creakingrosegold.LOGGER.warn("Couldn't read " + PATH + ", using defaults", e);
        }
        save();   // writes the file the first time, and adds any settings that are missing
    }

    public static void save() {
        JsonObject json = new JsonObject();
        json.addProperty("_comment", "Creaking Rose Gold Equipment settings. Chances are 0-1, cooldowns/intervals are in ticks (20 = 1 second), ranges in blocks.");
        json.addProperty("deflect_chance", CrgConfig.deflectChance);
        json.addProperty("sneak_deflect_multiplier", CrgConfig.sneakDeflectMultiplier);
        json.addProperty("set_bonus_effect", CrgConfig.setBonusEffect);
        try {
            Files.createDirectories(PATH.getParent());
            Files.writeString(PATH, GSON.toJson(json));
        } catch (Exception e) {
            creakingrosegold.LOGGER.warn("Couldn't write " + PATH, e);
        }
    }

    private static double clamp(JsonObject json, String key, double fallback, double min, double max) {
        return json.has(key) ? Math.max(min, Math.min(max, json.get(key).getAsDouble())) : fallback;
    }

    private static boolean bool(JsonObject json, String key, boolean fallback) {
        return json.has(key) ? json.get(key).getAsBoolean() : fallback;
    }
}
