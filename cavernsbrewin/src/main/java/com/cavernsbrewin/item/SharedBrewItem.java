package com.cavernsbrewin.item;

import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import umpaz.brewinandchewin.common.item.BoozeItem;
import umpaz.brewinandchewin.common.registry.BnCItems;

import javax.annotation.Nullable;
import java.util.List;
import java.util.function.Supplier;

/**
 * A brew that can be shared with another player by sneaking and using it on them.
 * <p>
 * The companion receives only the listed benefits (never Tipsy).  The giver consumes the
 * brew normally, including its own Tipsy and food effects.
 */
public class SharedBrewItem extends BoozeItem {
    /** One benefit handed to the companion. */
    public record SharedEffect(Holder<MobEffect> effect, int duration, int amplifier) {
    }

    private final List<SharedEffect> shareEffects;
    private final boolean nightVisionInDark;
    @Nullable
    private final String extraTooltipKey;

    public SharedBrewItem(Supplier<Fluid> fluid, Properties properties, List<SharedEffect> shareEffects,
                          boolean nightVisionInDark, @Nullable String extraTooltipKey) {
        super(fluid, properties);
        this.shareEffects = List.copyOf(shareEffects);
        this.nightVisionInDark = nightVisionInDark;
        this.extraTooltipKey = extraTooltipKey;
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target,
                                                  InteractionHand hand) {
        if (!player.isShiftKeyDown() || !(target instanceof Player companion) || companion == player) {
            return InteractionResult.PASS;
        }
        if (player.level().isClientSide) {
            return InteractionResult.SUCCESS;
        }

        Level level = player.level();
        boolean dark = nightVisionInDark
                && level.getMaxLocalRawBrightness(companion.blockPosition()) < 8;

        // Give the companion the shared benefits only; Tipsy is deliberately absent.
        for (SharedEffect spec : shareEffects) {
            Holder<MobEffect> effect = spec.effect();
            if (effect != null) {
                companion.addEffect(new MobEffectInstance(effect, spec.duration(), spec.amplifier()),
                        player);
            }
        }

        // The giver still drinks their own tankard normally (Tipsy, food effects, sobering if white).
        ItemStack sip = stack.copy();
        sip.setCount(1);
        sip.finishUsingItem(level, player);
        if (!player.getAbilities().instabuild) {
            stack.shrink(1);
            giveTankard(player);
        }

        if (dark) {
            player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 1200, 0));
            companion.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 1200, 0));
        }

        String suffix = dark ? ".dark" : "";
        if (player instanceof ServerPlayer serverPlayer) {
            serverPlayer.displayClientMessage(Component.translatable(
                    "message.cavernsbrewin.shared.giver" + suffix, companion.getDisplayName()), true);
        }
        if (companion instanceof ServerPlayer companionPlayer) {
            companionPlayer.displayClientMessage(Component.translatable(
                    "message.cavernsbrewin.shared.receiver" + suffix, player.getDisplayName()), true);
        }

        level.playSound(null, companion.getX(), companion.getY(), companion.getZ(),
                SoundEvents.GENERIC_DRINK, SoundSource.PLAYERS, 1.0F, 1.15F);
        if (level instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ParticleTypes.HAPPY_VILLAGER,
                    companion.getX(), companion.getY() + 1.0D, companion.getZ(),
                    10, 0.35D, 0.35D, 0.35D, 0.0D);
        }
        return InteractionResult.CONSUME;
    }

    private static void giveTankard(Player player) {
        ItemStack tankard = new ItemStack(BnCItems.TANKARD);
        if (!player.getInventory().add(tankard)) {
            player.drop(tankard, false);
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        tooltip.add(Component.translatable("tooltip.cavernsbrewin.share").withStyle(ChatFormatting.GRAY));
        if (extraTooltipKey != null) {
            tooltip.add(Component.translatable(extraTooltipKey).withStyle(ChatFormatting.GRAY));
        }
    }
}
