package com.cavernsbrewin.item;

import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import umpaz.brewinandchewin.common.registry.BnCEffects;
import vectorwing.farmersdelight.common.registry.ModEffects;

/**
 * Shared rules for the four pairing dishes.
 * <p>
 * A pairing bonus only fires when the eater is already Tipsy.  The snapshot is taken before
 * {@code super.finishUsingItem(...)} so "longest buff" checks do not count effects granted by
 * the dish itself.
 */
public final class ServingLogic {
    /** Pairing rule data for one dish. */
    public record Profile(int reduceTipsy, float heal, boolean extendLongest, int regenTicks,
                          boolean requireSweetNotes, boolean clearTipsy, int nourishmentTicks,
                          String feedbackKey) {
    }

    /** Tipsy and beneficial-buff state captured before the dish is consumed. */
    public record Snapshot(MobEffectInstance tipsy, MobEffectInstance longestBuff, boolean sweetNotes) {
    }

    /** 地苔盐酥小饼：微醺时，让当前最长的非微醺增益延长 40 秒。 */
    public static final Profile CRISPS = new Profile(0, 0.0F, true, 0, false, false, 0,
            "message.cavernsbrewin.pairing.crisp");

    /** 岩盐菌菇卷：微醺时，净降低 1 级微醺并回复 1 颗心（2 点生命）。 */
    public static final Profile ROLLS = new Profile(1, 2.0F, false, 0, false, false, 0,
            "message.cavernsbrewin.pairing.rolls");

    /** 琥珀凝乳菇派：微醺且带有任一“甜美”增益时，获得生命恢复 I 10 秒。 */
    public static final Profile PIE = new Profile(0, 0.0F, false, 200, true, false, 0,
            "message.cavernsbrewin.pairing.pie");

    /** 深板岩酸菜锅：微醺时，驱散微醺并获得饱腹 2 分钟。 */
    public static final Profile POT = new Profile(0, 0.0F, false, 0, false, true, 2400,
            "message.cavernsbrewin.pairing.pot");

    private ServingLogic() {
    }

    public static Snapshot capture(LivingEntity entity) {
        MobEffectInstance tipsy = entity.getEffect(BnCEffects.TIPSY);
        if (tipsy != null) {
            tipsy = new MobEffectInstance(tipsy);
        }

        MobEffectInstance longest = null;
        for (MobEffectInstance instance : entity.getActiveEffects()) {
            if (instance.getEffect() == BnCEffects.TIPSY) {
                continue;
            }
            if (instance.getEffect().value().getCategory() != MobEffectCategory.BENEFICIAL) {
                continue;
            }
            if (longest == null
                    || instance.getDuration() > longest.getDuration()
                    || (instance.getDuration() == longest.getDuration()
                    && instance.getAmplifier() > longest.getAmplifier())) {
                longest = new MobEffectInstance(instance);
            }
        }
        return new Snapshot(tipsy, longest, hasSweetNotes(entity));
    }

    private static boolean hasSweetNotes(LivingEntity entity) {
        return entity.hasEffect(MobEffects.MOVEMENT_SPEED)
                || entity.hasEffect(MobEffects.REGENERATION)
                || entity.hasEffect(MobEffects.LUCK)
                || entity.hasEffect(MobEffects.SLOW_FALLING)
                || entity.hasEffect(BnCEffects.SWEET_HEART);
    }

    /**
     * Applies the pairing bonus after the dish has been consumed.
     *
     * @return true if a pairing bonus was actually granted
     */
    public static boolean apply(Profile profile, Snapshot before, LivingEntity entity, Level level) {
        if (level.isClientSide || before.tipsy() == null) {
            return false;
        }
        if (profile.requireSweetNotes() && !before.sweetNotes()) {
            return false;
        }

        boolean applied = false;
        if (profile.extendLongest()) {
            if (before.longestBuff() != null) {
                Holder<MobEffect> current = before.longestBuff().getEffect();
                MobEffectInstance active = entity.getEffect(current);
                if (active != null) {
                    int amplifier = Math.max(active.getAmplifier(), before.longestBuff().getAmplifier());
                    int duration = (active.getDuration() < 0 || before.longestBuff().getDuration() < 0)
                            ? -1
                            : Math.max(active.getDuration(), before.longestBuff().getDuration() + 800);
                    entity.addEffect(new MobEffectInstance(current, duration, amplifier,
                            active.isAmbient(), active.isVisible(), active.showIcon()));
                    applied = true;
                }
            }
        } else {
            if (profile.reduceTipsy() > 0) {
                reduceTipsyBy(entity, profile.reduceTipsy());
                applied = true;
            }
            if (profile.heal() > 0.0F) {
                entity.heal(profile.heal());
                applied = true;
            }
            if (profile.regenTicks() > 0) {
                entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, profile.regenTicks(), 0));
                applied = true;
            }
            if (profile.clearTipsy()) {
                entity.removeEffect(BnCEffects.TIPSY);
                applied = true;
            }
            if (profile.nourishmentTicks() > 0) {
                entity.addEffect(new MobEffectInstance(ModEffects.NOURISHMENT, profile.nourishmentTicks(), 0));
                applied = true;
            }
        }

        if (applied) {
            if (entity instanceof ServerPlayer player) {
                player.displayClientMessage(Component.translatable(profile.feedbackKey()), true);
            }
            if (level instanceof ServerLevel serverLevel) {
                serverLevel.sendParticles(ParticleTypes.HAPPY_VILLAGER,
                        entity.getX(), entity.getY() + 0.9D, entity.getZ(),
                        6, 0.3D, 0.25D, 0.3D, 0.0D);
            }
        }
        return applied;
    }

    /** Reduces Tipsy by the given number of levels, removing it entirely below level I. */
    public static void reduceTipsyBy(LivingEntity entity, int levels) {
        MobEffectInstance active = entity.getEffect(BnCEffects.TIPSY);
        if (active == null) {
            return;
        }
        int nextAmplifier = active.getAmplifier() - levels;
        int duration = active.getDuration();
        boolean ambient = active.isAmbient();
        boolean visible = active.isVisible();
        boolean showIcon = active.showIcon();
        // Vanilla LivingEntity.addEffect() never downgrades an existing higher amplifier,
        // so we must remove the current Tipsy instance before re-applying the lower level.
        entity.removeEffect(BnCEffects.TIPSY);
        if (nextAmplifier >= 0) {
            entity.addEffect(new MobEffectInstance(BnCEffects.TIPSY, duration, nextAmplifier,
                    ambient, visible, showIcon));
        }
    }
}
