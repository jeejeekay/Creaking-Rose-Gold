package net.igobyjake.creakingrosegold.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

/**
 * "Creaking Rosey": only a label. It shows the full-set bonus in the inventory; the actual
 * bonus lives in SetBonus and depends on the armor, not on this effect.
 */
public class SetBonusEffect extends MobEffect {
    public SetBonusEffect() {
        super(MobEffectCategory.BENEFICIAL, 0xF0A487);
    }
}
