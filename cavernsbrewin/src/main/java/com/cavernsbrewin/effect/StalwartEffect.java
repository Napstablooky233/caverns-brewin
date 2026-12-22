package com.cavernsbrewin.effect;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

/**
 * Stalwart - moss-and-copper stubbornness that makes the drinker harder to knock back.
 */
public class StalwartEffect extends MobEffect {
    private static final ResourceLocation KNOCKBACK_MODIFIER = ResourceLocation.fromNamespaceAndPath("cavernsbrewin", "stalwart");

    public StalwartEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x6F8F71);
        addAttributeModifier(Attributes.KNOCKBACK_RESISTANCE, KNOCKBACK_MODIFIER, 0.5D,
                AttributeModifier.Operation.ADD_VALUE);
    }
}
