package net.igobyjake.creakingrosegold.config;

/**
 * Creaking Rose Gold Equipment's settings, as plain values the rest of the mod reads every time it uses them,
 * so changes apply straight away (no restart).
 *
 * The loader keeps these up to date: NeoForge from its config file in config/ (and its built-in
 * config screen), Fabric from config/creakingrosegold.json (and the Mod Menu + Cloth Config screen).
 *
 * Vanilla-only (same file on Fabric and NeoForge).
 */
public final class CrgConfig {
    /** Chance (0-1) that a hit from a mob or player does no damage at all. */
    public static double deflectChance = 0.25;
    /** The deflect chance is multiplied by this while sneaking (2 = 25% becomes 50%). */
    public static double sneakDeflectMultiplier = 2.0;
    /** Show the 'Creaking Rosey' effect while the full set is worn. The bonus works either way. */
    public static boolean setBonusEffect = true;

    private CrgConfig() {}
}
