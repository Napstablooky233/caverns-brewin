package com.cavernsbrewin.item;

import com.cavernsbrewin.client.ClientScreenHelper;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;

/**
 * Cavern Brewer's Journal - an interactive, multi-chapter underground brewing & cheese guidebook.
 * <p>
 * Right-clicking opens {@code CavernBrewersGuideScreen} on the client. The screen class is only
 * ever touched through {@link DistExecutor} so this item stays safe to load on a dedicated server.
 */
public class CavernBrewersJournalItem extends Item {
    public CavernBrewersJournalItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (level.isClientSide) {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> ClientScreenHelper::openGuideScreen);
        }
        return InteractionResultHolder.sidedSuccess(player.getItemInHand(hand), level.isClientSide());
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.cavernsbrewin.cavern_brewers_journal")
                .withStyle(ChatFormatting.GRAY));
    }
}
