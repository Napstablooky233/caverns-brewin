package com.cavernsbrewin.registry;

import com.cavernsbrewin.CavernsBrewin;
import com.cavernsbrewin.item.CBFoodValues;
import com.cavernsbrewin.item.CavernBrewersJournalItem;
import com.cavernsbrewin.item.ServingBowlItem;
import com.cavernsbrewin.item.ServingDishItem;
import com.cavernsbrewin.item.ServingLogic;
import com.cavernsbrewin.item.SharedBrewItem;
import com.cavernsbrewin.item.SoberingBrewItem;
import java.util.List;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import umpaz.brewinandchewin.common.registry.BnCItems;
import vectorwing.farmersdelight.common.item.ConsumableItem;

/**
 * All items registered by Cavern's Brewin'.
 */
public class CBItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(Registries.ITEM, CavernsBrewin.MODID);

    // ------------------------------------------------------------------
    // Guidebook
    // ------------------------------------------------------------------

    /** Cavern Brewer's Journal - right-click to open the in-game brewing & cheese guide. */
    public static final DeferredHolder<Item, Item> CAVERN_BREWERS_JOURNAL = ITEMS.register("cavern_brewers_journal",
            () -> new CavernBrewersJournalItem(new Item.Properties().stacksTo(1)));

    // ------------------------------------------------------------------
    // Brews (10 base + 2 v1.1 + 3 v1.2 = 15) - Tankard drinks backed by Brewin' And Chewin' BoozeItem
    // ------------------------------------------------------------------

    public static final DeferredHolder<Item, Item> GLOW_BERRY_CIDER = ITEMS.register("glow_berry_cider",
            () -> new umpaz.brewinandchewin.common.item.BoozeItem(CBFluids.GLOW_BERRY_CIDER::get, new Item.Properties()
                    .stacksTo(16)
                    .craftRemainder(BnCItems.TANKARD)
                    .food(CBFoodValues.GLOW_BERRY_CIDER)));

    public static final DeferredHolder<Item, Item> AMBER_CAP_ALE = ITEMS.register("amber_cap_ale",
            () -> new umpaz.brewinandchewin.common.item.BoozeItem(CBFluids.AMBER_CAP_ALE::get, new Item.Properties()
                    .stacksTo(16)
                    .craftRemainder(BnCItems.TANKARD)
                    .food(CBFoodValues.AMBER_CAP_ALE)));

    public static final DeferredHolder<Item, Item> DEEPSLATE_STOUT = ITEMS.register("deepslate_stout",
            () -> new umpaz.brewinandchewin.common.item.BoozeItem(CBFluids.DEEPSLATE_STOUT::get, new Item.Properties()
                    .stacksTo(16)
                    .craftRemainder(BnCItems.TANKARD)
                    .food(CBFoodValues.DEEPSLATE_STOUT)));

    public static final DeferredHolder<Item, Item> AMETHYST_SPARKLING_WINE = ITEMS.register("amethyst_sparkling_wine",
            () -> new umpaz.brewinandchewin.common.item.BoozeItem(CBFluids.AMETHYST_SPARKLING_WINE::get, new Item.Properties()
                    .stacksTo(16)
                    .craftRemainder(BnCItems.TANKARD)
                    .food(CBFoodValues.AMETHYST_SPARKLING_WINE)));

    public static final DeferredHolder<Item, Item> SPORE_BLOSSOM_MEAD = ITEMS.register("spore_blossom_mead",
            () -> new umpaz.brewinandchewin.common.item.BoozeItem(CBFluids.SPORE_BLOSSOM_MEAD::get, new Item.Properties()
                    .stacksTo(16)
                    .craftRemainder(BnCItems.TANKARD)
                    .food(CBFoodValues.SPORE_BLOSSOM_MEAD)));

    public static final DeferredHolder<Item, Item> CINDER_PEPPER_FIREWATER = ITEMS.register("cinder_pepper_firewater",
            () -> new umpaz.brewinandchewin.common.item.BoozeItem(CBFluids.CINDER_PEPPER_FIREWATER::get, new Item.Properties()
                    .stacksTo(16)
                    .fireResistant()
                    .craftRemainder(BnCItems.TANKARD)
                    .food(CBFoodValues.CINDER_PEPPER_FIREWATER)));

    public static final DeferredHolder<Item, Item> SCULK_ABSINTHE = ITEMS.register("sculk_absinthe",
            () -> new umpaz.brewinandchewin.common.item.BoozeItem(CBFluids.SCULK_ABSINTHE::get, new Item.Properties()
                    .stacksTo(16)
                    .craftRemainder(BnCItems.TANKARD)
                    .food(CBFoodValues.SCULK_ABSINTHE)));

    public static final DeferredHolder<Item, Item> MINER_GROG = ITEMS.register("miner_grog",
            () -> new umpaz.brewinandchewin.common.item.BoozeItem(CBFluids.MINER_GROG::get, new Item.Properties()
                    .stacksTo(16)
                    .craftRemainder(BnCItems.TANKARD)
                    .food(CBFoodValues.MINER_GROG)));

    // --- v1.1 signature/shared brews -----------------------------------

    /** 钟乳冰泉白酿 - shareable sobering white brew. */
    public static final DeferredHolder<Item, Item> STALACTITE_SPRING_WHITE = ITEMS.register("stalactite_spring_white",
            () -> new SoberingBrewItem(CBFluids.STALACTITE_SPRING_WHITE::get, new Item.Properties()
                    .stacksTo(16)
                    .craftRemainder(BnCItems.TANKARD)
                    .food(CBFoodValues.STALACTITE_SPRING_WHITE),
                    List.of(
                            new SharedBrewItem.SharedEffect(MobEffects.SLOW_FALLING, 3600, 0),
                            new SharedBrewItem.SharedEffect(MobEffects.FIRE_RESISTANCE, 1200, 0)),
                    false, null));

    /** 地苔铜壶黑啤 - shareable stout; sharing in dim light grants Night Vision to both. */
    public static final DeferredHolder<Item, Item> MOSSY_COPPER_STOUT = ITEMS.register("mossy_copper_stout",
            () -> new SharedBrewItem(CBFluids.MOSSY_COPPER_STOUT::get, new Item.Properties()
                    .stacksTo(16)
                    .craftRemainder(BnCItems.TANKARD)
                    .food(CBFoodValues.MOSSY_COPPER_STOUT),
                    List.of(
                            new SharedBrewItem.SharedEffect(MobEffects.DIG_SPEED, 1800, 0),
                            new SharedBrewItem.SharedEffect(CBEffects.STALWART, 1800, 0)),
                    true, "tooltip.cavernsbrewin.mossy_copper_stout"));

    // --- v1.2 Cavern Izakaya & Wasabi Cellar brews ---------------------

    /** 洞窟清酒 - the house sake of the Cavern Izakaya. */
    public static final DeferredHolder<Item, Item> CAVERN_SAKE = ITEMS.register("cavern_sake",
            () -> new umpaz.brewinandchewin.common.item.BoozeItem(CBFluids.CAVERN_SAKE::get, new Item.Properties()
                    .stacksTo(16)
                    .craftRemainder(BnCItems.TANKARD)
                    .food(CBFoodValues.CAVERN_SAKE)));

    /** 山葵姜汁艾尔 - shareable wasabi-ginger ale; sharing hands over Haste + Speed. */
    public static final DeferredHolder<Item, Item> WASABI_GINGER_ALE = ITEMS.register("wasabi_ginger_ale",
            () -> new SharedBrewItem(CBFluids.WASABI_GINGER_ALE::get, new Item.Properties()
                    .stacksTo(16)
                    .craftRemainder(BnCItems.TANKARD)
                    .food(CBFoodValues.WASABI_GINGER_ALE),
                    List.of(
                            new SharedBrewItem.SharedEffect(MobEffects.DIG_SPEED, 1800, 0),
                            new SharedBrewItem.SharedEffect(MobEffects.MOVEMENT_SPEED, 1800, 0)),
                    false, null));

    /** 琥珀孢光利口酒 - warm amber spore-blossom liqueur. */
    public static final DeferredHolder<Item, Item> AMBER_SPORE_LIQUEUR = ITEMS.register("amber_spore_liqueur",
            () -> new umpaz.brewinandchewin.common.item.BoozeItem(CBFluids.AMBER_SPORE_LIQUEUR::get, new Item.Properties()
                    .stacksTo(16)
                    .craftRemainder(BnCItems.TANKARD)
                    .food(CBFoodValues.AMBER_SPORE_LIQUEUR)));

    // ------------------------------------------------------------------
    // Cheese Wheels (4 BlockItems) & Wedges (2)
    // ------------------------------------------------------------------

    public static final DeferredHolder<Item, Item> UNRIPE_SCULK_CHEESE_WHEEL = ITEMS.register("unripe_sculk_cheese_wheel",
            () -> new BlockItem(CBBlocks.UNRIPE_SCULK_CHEESE_WHEEL.get(), new Item.Properties().stacksTo(16)));

    public static final DeferredHolder<Item, Item> SCULK_CHEESE_WHEEL = ITEMS.register("sculk_cheese_wheel",
            () -> new BlockItem(CBBlocks.SCULK_CHEESE_WHEEL.get(), new Item.Properties().stacksTo(16)));

    public static final DeferredHolder<Item, Item> UNRIPE_AMBER_CHEESE_WHEEL = ITEMS.register("unripe_amber_cheese_wheel",
            () -> new BlockItem(CBBlocks.UNRIPE_AMBER_CHEESE_WHEEL.get(), new Item.Properties().stacksTo(16)));

    public static final DeferredHolder<Item, Item> AMBER_CHEESE_WHEEL = ITEMS.register("amber_cheese_wheel",
            () -> new BlockItem(CBBlocks.AMBER_CHEESE_WHEEL.get(), new Item.Properties().stacksTo(16)));

    public static final DeferredHolder<Item, Item> SCULK_CHEESE_WEDGE = ITEMS.register("sculk_cheese_wedge",
            () -> new Item(new Item.Properties().food(CBFoodValues.SCULK_CHEESE_WEDGE)));

    public static final DeferredHolder<Item, Item> AMBER_CHEESE_WEDGE = ITEMS.register("amber_cheese_wedge",
            () -> new Item(new Item.Properties().food(CBFoodValues.AMBER_CHEESE_WEDGE)));

    // ------------------------------------------------------------------
    // Fermented Snacks & Tavern Dishes (6)
    // ------------------------------------------------------------------

    public static final DeferredHolder<Item, Item> FERMENTED_CAVE_GARLIC = ITEMS.register("fermented_cave_garlic",
            () -> new Item(new Item.Properties().food(CBFoodValues.FERMENTED_CAVE_GARLIC)));

    public static final DeferredHolder<Item, Item> PICKLED_AMBER_CAPS = ITEMS.register("pickled_amber_caps",
            () -> new Item(new Item.Properties().food(CBFoodValues.PICKLED_AMBER_CAPS)));

    public static final DeferredHolder<Item, Item> CINDER_KIMCHI = ITEMS.register("cinder_kimchi",
            () -> new Item(new Item.Properties().fireResistant().food(CBFoodValues.CINDER_KIMCHI)));

    public static final DeferredHolder<Item, Item> GLOW_BERRY_KOMBUCHA_JERKY = ITEMS.register("glow_berry_kombucha_jerky",
            () -> new Item(new Item.Properties().food(CBFoodValues.GLOW_BERRY_KOMBUCHA_JERKY)));

    public static final DeferredHolder<Item, Item> TAVERN_CAVERN_PLATTER = ITEMS.register("tavern_cavern_platter",
            () -> new ConsumableItem(new Item.Properties()
                    .food(CBFoodValues.TAVERN_CAVERN_PLATTER)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    public static final DeferredHolder<Item, Item> CINDER_CHEESE_FONDUE = ITEMS.register("cinder_cheese_fondue",
            () -> new ConsumableItem(new Item.Properties()
                    .fireResistant()
                    .food(CBFoodValues.CINDER_CHEESE_FONDUE)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    // --- v1.1 pairing dishes (4) ---------------------------------------

    public static final DeferredHolder<Item, Item> MOSS_SALT_BISCUITS = ITEMS.register("moss_salt_biscuits",
            () -> new ServingDishItem(new Item.Properties().food(CBFoodValues.MOSS_SALT_BISCUITS),
                    ServingLogic.CRISPS));

    public static final DeferredHolder<Item, Item> ROCKSALT_MUSHROOM_ROLLS = ITEMS.register("rocksalt_mushroom_rolls",
            () -> new ServingDishItem(new Item.Properties().food(CBFoodValues.ROCKSALT_MUSHROOM_ROLLS),
                    ServingLogic.ROLLS));

    public static final DeferredHolder<Item, Item> AMBER_CURD_MUSHROOM_PIE = ITEMS.register("amber_curd_mushroom_pie",
            () -> new ServingDishItem(new Item.Properties().food(CBFoodValues.AMBER_CURD_MUSHROOM_PIE),
                    ServingLogic.PIE));

    public static final DeferredHolder<Item, Item> DEEPSLATE_SAUERKRAUT_POT = ITEMS.register("deepslate_sauerkraut_pot",
            () -> new ServingBowlItem(new Item.Properties()
                    .food(CBFoodValues.DEEPSLATE_SAUERKRAUT_POT)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), ServingLogic.POT));

    // --- v1.2 izakaya fermented snacks (2) -----------------------------

    /** 渍山葵茎 - pickled wasabi stems, a sharp izakaya bar snack. */
    public static final DeferredHolder<Item, Item> PICKLED_WASABI_STEMS = ITEMS.register("pickled_wasabi_stems",
            () -> new Item(new Item.Properties().food(CBFoodValues.PICKLED_WASABI_STEMS)));

    /** 余烬椒味噌肉干 - fire-resistant miso jerky cured with cinder peppers. */
    public static final DeferredHolder<Item, Item> CINDER_PEPPER_MISO_JERKY = ITEMS.register("cinder_pepper_miso_jerky",
            () -> new Item(new Item.Properties().fireResistant().food(CBFoodValues.CINDER_PEPPER_MISO_JERKY)));

    // --- v1.2 izakaya pairing dishes (2) -------------------------------

    /** 洞窟居酒屋拼盘 - the signature sharing board of the Cavern Izakaya. */
    public static final DeferredHolder<Item, Item> CAVERN_IZAKAYA_PLATTER = ITEMS.register("cavern_izakaya_platter",
            () -> new ConsumableItem(new Item.Properties()
                    .food(CBFoodValues.CAVERN_IZAKAYA_PLATTER)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    /** 清酒蒸鳕鱼锅 - sake-steamed cod pot, served bubbling in a bowl. */
    public static final DeferredHolder<Item, Item> SAKE_STEAMED_COD_POT = ITEMS.register("sake_steamed_cod_pot",
            () -> new ConsumableItem(new Item.Properties()
                    .food(CBFoodValues.SAKE_STEAMED_COD_POT)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    // ------------------------------------------------------------------
    // v1.3 Tavern Decor (2 BlockItems)
    // ------------------------------------------------------------------

    /** 酒馆木杯挂架 - a wooden rack hung with empty tankards, purely decorative. */
    public static final DeferredHolder<Item, Item> TAVERN_TANKARD_RACK = ITEMS.register("tavern_tankard_rack",
            () -> new BlockItem(CBBlocks.TAVERN_TANKARD_RACK.get(), new Item.Properties()));

    /** 叠放陈酿酒桶架 - iron-banded wine casks stacked on a wooden stand, purely decorative. */
    public static final DeferredHolder<Item, Item> STACKED_WINE_CASKS = ITEMS.register("stacked_wine_casks",
            () -> new BlockItem(CBBlocks.STACKED_WINE_CASKS.get(), new Item.Properties()));

    private CBItems() {
    }
}
