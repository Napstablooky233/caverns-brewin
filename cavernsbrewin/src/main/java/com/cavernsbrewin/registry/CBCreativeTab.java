package com.cavernsbrewin.registry;

import com.cavernsbrewin.CavernsBrewin;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

/**
 * Creative mode tab for Cavern's Brewin'.
 * <p>
 * Organizes all 36 items into logical cellar sections (tavern decor, brews, aged cheeses,
 * fermented snacks, pairing dishes and tavern dishes) with a safety pass so no registered item
 * can ever be accidentally omitted.
 */
public class CBCreativeTab {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CavernsBrewin.MODID);

    /** Ordered display groups; each inner list appears in sequence. */
    private static final List<List<DeferredHolder<Item, Item>>> CATEGORIES = List.of(
            // (1) Guidebook
            List.of(
                    CBItems.CAVERN_BREWERS_JOURNAL),
            // (2) Tavern Decor (2)
            List.of(
                    CBItems.TAVERN_TANKARD_RACK,
                    CBItems.STACKED_WINE_CASKS),
            // (3) Cavern Brews (13)
            List.of(
                    CBItems.GLOW_BERRY_CIDER,
                    CBItems.AMBER_CAP_ALE,
                    CBItems.DEEPSLATE_STOUT,
                    CBItems.AMETHYST_SPARKLING_WINE,
                    CBItems.SPORE_BLOSSOM_MEAD,
                    CBItems.CINDER_PEPPER_FIREWATER,
                    CBItems.SCULK_ABSINTHE,
                    CBItems.MINER_GROG,
                    CBItems.STALACTITE_SPRING_WHITE,
                    CBItems.MOSSY_COPPER_STOUT,
                    CBItems.CAVERN_SAKE,
                    CBItems.WASABI_GINGER_ALE,
                    CBItems.AMBER_SPORE_LIQUEUR),
            // (4) Aged Cavern Cheeses: 4 Wheels & 2 Wedges
            List.of(
                    CBItems.UNRIPE_SCULK_CHEESE_WHEEL,
                    CBItems.SCULK_CHEESE_WHEEL,
                    CBItems.UNRIPE_AMBER_CHEESE_WHEEL,
                    CBItems.AMBER_CHEESE_WHEEL,
                    CBItems.SCULK_CHEESE_WEDGE,
                    CBItems.AMBER_CHEESE_WEDGE),
            // (5) Fermented Snacks (6)
            List.of(
                    CBItems.FERMENTED_CAVE_GARLIC,
                    CBItems.PICKLED_AMBER_CAPS,
                    CBItems.CINDER_KIMCHI,
                    CBItems.GLOW_BERRY_KOMBUCHA_JERKY,
                    CBItems.PICKLED_WASABI_STEMS,
                    CBItems.CINDER_PEPPER_MISO_JERKY),
            // (6) Sharing / Pairing Dishes (4)
            List.of(
                    CBItems.MOSS_SALT_BISCUITS,
                    CBItems.ROCKSALT_MUSHROOM_ROLLS,
                    CBItems.AMBER_CURD_MUSHROOM_PIE,
                    CBItems.DEEPSLATE_SAUERKRAUT_POT),
            // (7) Tavern Hot Dishes (4)
            List.of(
                    CBItems.TAVERN_CAVERN_PLATTER,
                    CBItems.CINDER_CHEESE_FONDUE,
                    CBItems.CAVERN_IZAKAYA_PLATTER,
                    CBItems.SAKE_STEAMED_COD_POT)
    );

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CAVERNS_BREWIN_TAB =
            CREATIVE_TABS.register("cavernsbrewin", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.cavernsbrewin"))
                    .withTabsBefore(CreativeModeTabs.FOOD_AND_DRINKS)
                    .icon(() -> CBItems.AMBER_CAP_ALE.get().getDefaultInstance())
                    .displayItems(CBCreativeTab::displayItems)
                    .build());

    /**
     * Populates the creative tab in curated group order, followed by a safety
     * pass over every registered item.
     */
    private static void displayItems(CreativeModeTab.ItemDisplayParameters parameters,
            CreativeModeTab.Output output) {
        Set<Item> added = new HashSet<>();

        for (List<DeferredHolder<Item, Item>> category : CATEGORIES) {
            for (DeferredHolder<Item, Item> entry : category) {
                Item item = entry.get();
                if (added.add(item)) {
                    output.accept(item);
                }
            }
        }

        // Safety net - never let a registered item be missing from the tab.
        CBItems.ITEMS.getEntries().forEach(entry -> {
            Item item = entry.get();
            if (added.add(item)) {
                output.accept(item);
            }
        });
    }

    private CBCreativeTab() {
    }
}
