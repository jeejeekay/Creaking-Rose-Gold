package net.igobyjake.creakingrosegold.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

/** Creaking (from the potion): deflect without the armor. Does nothing by itself; effect/Deflect checks for it. */
public class CreakingEffect extends MobEffect {
    public CreakingEffect() {
        super(MobEffectCategory.BENEFICIAL, 0xE8885E);
    }
}
