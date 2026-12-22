package com.cavernsbrewin.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.List;

/**
 * A hand-held pairing dish (biscuits, rolls, pie slice) that grants a Tipsy-dependent bonus.
 */
public class ServingDishItem extends Item {
    private final ServingLogic.Profile profile;

    public ServingDishItem(Properties properties, ServingLogic.Profile profile) {
        super(properties);
        this.profile = profile;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ServingLogic.Snapshot before = ServingLogic.capture(entity);
        ItemStack result = super.finishUsingItem(stack, level, entity);
        ServingLogic.apply(profile, before, entity, level);
        return result;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        tooltip.add(Component.translatable(getDescriptionId(stack).replaceFirst("^item\\.", "tooltip."))
                .withStyle(ChatFormatting.GRAY));
    }
}
