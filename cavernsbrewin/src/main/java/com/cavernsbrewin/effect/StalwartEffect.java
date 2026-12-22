package com.cavernsbrewin.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

/**
 * Stalwart - moss-and-copper stubbornness that makes the drinker harder to knock back.
 */
public class StalwartEffect extends MobEffect {
    private static final String KNOCKBACK_MODIFIER_UUID = "6a7c9e01-3b2f-4d5e-8c10-2f4b6a8d9e11";

    public StalwartEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x6F8F71);
        addAttributeModifier(Attributes.KNOCKBACK_RESISTANCE, KNOCKBACK_MODIFIER_UUID, 0.5D,
                AttributeModifier.Operation.ADDITION);
    }
}
