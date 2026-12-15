package net.igobyjake.creakingrosegold.effect;

import net.igobyjake.creakingrosegold.creakingrosegold;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;

public class ModEffects {
    // Shown while wearing the full set (icon: textures/mob_effect/<id>.png).
    public static final Holder<MobEffect> SET_BONUS =
            Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, SetBonus.EFFECT_ID, new SetBonusEffect());

    // Creaking: the set bonus without the armor.
    public static final Holder<MobEffect> CREAKING =
            Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, Identifier.fromNamespaceAndPath(creakingrosegold.MOD_ID, "creaking"), new CreakingEffect());

    // Potion of Creaking: awkward potion + resin brick; redstone makes it last longer (times like night vision).
    public static final Holder<Potion> CREAKING_POTION = Registry.registerForHolder(BuiltInRegistries.POTION,
            Identifier.fromNamespaceAndPath(creakingrosegold.MOD_ID, "creaking"), new Potion("creaking", new MobEffectInstance(CREAKING, 3600)));
    public static final Holder<Potion> LONG_CREAKING_POTION = Registry.registerForHolder(BuiltInRegistries.POTION,
            Identifier.fromNamespaceAndPath(creakingrosegold.MOD_ID, "long_creaking"), new Potion("creaking", new MobEffectInstance(CREAKING, 9600)));

    public static void registerModEffects() {
        creakingrosegold.LOGGER.info("Registering effects for " + creakingrosegold.MOD_ID);
    }
}
