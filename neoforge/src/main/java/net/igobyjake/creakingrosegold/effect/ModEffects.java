package net.igobyjake.creakingrosegold.effect;

import net.igobyjake.creakingrosegold.creakingrosegold;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(Registries.MOB_EFFECT, creakingrosegold.MOD_ID);

    // Shown while wearing the full set (icon: textures/mob_effect/<id>.png).
    public static final DeferredHolder<MobEffect, MobEffect> SET_BONUS = MOB_EFFECTS.register(SetBonus.EFFECT_ID.getPath(), SetBonusEffect::new);

    // Creaking: the set bonus without the armor.
    public static final DeferredHolder<MobEffect, MobEffect> CREAKING = MOB_EFFECTS.register("creaking", CreakingEffect::new);

    // Potion of Creaking: awkward potion + resin brick; redstone makes it last longer (times like night vision).
    public static final DeferredRegister<Potion> POTIONS = DeferredRegister.create(Registries.POTION, creakingrosegold.MOD_ID);
    public static final DeferredHolder<Potion, Potion> CREAKING_POTION = POTIONS.register("creaking",
            () -> new Potion("creaking", new MobEffectInstance(CREAKING, 3600)));
    public static final DeferredHolder<Potion, Potion> LONG_CREAKING_POTION = POTIONS.register("long_creaking",
            () -> new Potion("creaking", new MobEffectInstance(CREAKING, 9600)));

    public static void register(IEventBus eventBus) {
        MOB_EFFECTS.register(eventBus);
        POTIONS.register(eventBus);
    }
}
