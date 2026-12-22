package com.cavernsbrewin.item;

import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;
import umpaz.brewinandchewin.common.registry.BnCEffects;

import javax.annotation.Nullable;
import java.util.List;
import java.util.function.Supplier;

/**
 * 钟乳冰泉白酿：a shareable brew that leaves the drinker one Tipsy level lower than before.
 * <p>
 * Brewin' And Chewin's {@link umpaz.brewinandchewin.common.item.BoozeItem} raises an existing
 * Tipsy by one amplifier before vanilla applies the FoodProperties.  After that finishes we
 * subtract two amplifiers (or remove Tipsy below level I), for a net reduction of one level.
 */
public class SoberingBrewItem extends SharedBrewItem {
    public SoberingBrewItem(Supplier<Fluid> fluid, Properties properties, List<SharedEffect> shareEffects,
                            boolean nightVisionInDark, @Nullable String extraTooltipKey) {
        super(fluid, properties, shareEffects, nightVisionInDark, extraTooltipKey);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ItemStack result = super.finishUsingItem(stack, level, entity);
        if (level.isClientSide) {
            return result;
        }

        MobEffectInstance active = entity.getEffect(BnCEffects.TIPSY);
        int finalLevel = 0; // 0 means fully sober
        if (active != null) {
            int nextAmplifier = active.getAmplifier() - 2;
            int duration = active.getDuration();
            boolean ambient = active.isAmbient();
            boolean visible = active.isVisible();
            boolean showIcon = active.showIcon();
            // Remove first so vanilla addEffect() actually applies the downgraded amplifier.
            entity.removeEffect(BnCEffects.TIPSY);
            if (nextAmplifier >= 0) {
                entity.addEffect(new MobEffectInstance(BnCEffects.TIPSY, duration,
                        nextAmplifier, ambient, visible, showIcon));
                finalLevel = nextAmplifier + 1;
            }
        }
        if (entity instanceof ServerPlayer player) {
            if (finalLevel > 0) {
                player.displayClientMessage(Component.translatable("message.cavernsbrewin.sobered", finalLevel), true);
            } else {
                player.displayClientMessage(Component.translatable("message.cavernsbrewin.sobered.clear"), true);
            }
        }
        return result;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        tooltip.add(Component.translatable("tooltip.cavernsbrewin.sobering").withStyle(ChatFormatting.GRAY));
    }
}
