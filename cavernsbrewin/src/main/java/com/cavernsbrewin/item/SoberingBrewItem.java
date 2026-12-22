package com.cavernsbrewin.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import umpaz.brewinandchewin.common.registry.BCEffects;

import javax.annotation.Nullable;
import java.util.List;

/**
 * 钟乳冰泉白酿：a shareable brew that leaves the drinker one Tipsy level lower than before.
 * <p>
 * The reduction is computed from the effect present before consuming the drink.
 */
public class SoberingBrewItem extends SharedBrewItem {
    public SoberingBrewItem(int potency, int alcoholDuration, Properties properties, List<SharedEffect> shareEffects,
                            boolean nightVisionInDark, @Nullable String extraTooltipKey) {
        super(potency, alcoholDuration, properties, shareEffects, nightVisionInDark, extraTooltipKey);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        MobEffectInstance active = entity.getEffect(BCEffects.TIPSY.get());
        int previousAmplifier = active == null ? -1 : active.getAmplifier();
        int previousDuration = active == null ? 0 : active.getDuration();
        ItemStack result = super.finishUsingItem(stack, level, entity);
        if (level.isClientSide) {
            return result;
        }

        entity.removeEffect(BCEffects.TIPSY.get());
        int finalLevel = 0; // 0 means fully sober
        if (active != null) {
            int nextAmplifier = previousAmplifier - 1;
            int duration = previousDuration;
            boolean ambient = active.isAmbient();
            boolean visible = active.isVisible();
            boolean showIcon = active.showIcon();
            if (nextAmplifier >= 0) {
                entity.addEffect(new MobEffectInstance(BCEffects.TIPSY.get(), duration,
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
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        tooltip.add(Component.translatable("tooltip.cavernsbrewin.sobering").withStyle(ChatFormatting.GRAY));
    }
}
