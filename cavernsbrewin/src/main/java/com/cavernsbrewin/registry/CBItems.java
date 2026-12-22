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
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import umpaz.brewinandchewin.common.registry.BCItems;
import vectorwing.farmersdelight.common.item.ConsumableItem;

/**
 * All items registered by Cavern's Brewin'.
 */
public class CBItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, CavernsBrewin.MODID);

    // ------------------------------------------------------------------
    // Guidebook
    // ------------------------------------------------------------------

    /** Cavern Brewer's Journal - right-click to open the in-game brewing & cheese guide. */
    public static final RegistryObject<Item> CAVERN_BREWERS_JOURNAL = ITEMS.register("cavern_brewers_journal",
            () -> new CavernBrewersJournalItem(new Item.Properties().tab(CBCreativeTab.TAB).stacksTo(1)));

    // ------------------------------------------------------------------
    // Tankard drinks. Brewin' And Chewin' 2.0 stores Tipsy duration in whole minutes.
    // ------------------------------------------------------------------

    public static final RegistryObject<Item> GLOW_BERRY_CIDER = ITEMS.register("glow_berry_cider",
            () -> new umpaz.brewinandchewin.common.item.BoozeItem(1, 2, new Item.Properties().tab(CBCreativeTab.TAB)
                    .stacksTo(16)
                    .craftRemainder(BCItems.TANKARD.get())
                    .food(CBFoodValues.GLOW_BERRY_CIDER)));

    public static final RegistryObject<Item> AMBER_CAP_ALE = ITEMS.register("amber_cap_ale",
            () -> new umpaz.brewinandchewin.common.item.BoozeItem(2, 3, new Item.Properties().tab(CBCreativeTab.TAB)
                    .stacksTo(16)
                    .craftRemainder(BCItems.TANKARD.get())
                    .food(CBFoodValues.AMBER_CAP_ALE)));

    public static final RegistryObject<Item> DEEPSLATE_STOUT = ITEMS.register("deepslate_stout",
            () -> new umpaz.brewinandchewin.common.item.BoozeItem(2, 3, new Item.Properties().tab(CBCreativeTab.TAB)
                    .stacksTo(16)
                    .craftRemainder(BCItems.TANKARD.get())
                    .food(CBFoodValues.DEEPSLATE_STOUT)));

    public static final RegistryObject<Item> AMETHYST_SPARKLING_WINE = ITEMS.register("amethyst_sparkling_wine",
            () -> new umpaz.brewinandchewin.common.item.BoozeItem(1, 2, new Item.Properties().tab(CBCreativeTab.TAB)
                    .stacksTo(16)
                    .craftRemainder(BCItems.TANKARD.get())
                    .food(CBFoodValues.AMETHYST_SPARKLING_WINE)));

    public static final RegistryObject<Item> SPORE_BLOSSOM_MEAD = ITEMS.register("spore_blossom_mead",
            () -> new umpaz.brewinandchewin.common.item.BoozeItem(1, 3, new Item.Properties().tab(CBCreativeTab.TAB)
                    .stacksTo(16)
                    .craftRemainder(BCItems.TANKARD.get())
                    .food(CBFoodValues.SPORE_BLOSSOM_MEAD)));

    public static final RegistryObject<Item> CINDER_PEPPER_FIREWATER = ITEMS.register("cinder_pepper_firewater",
            () -> new umpaz.brewinandchewin.common.item.BoozeItem(3, 3, new Item.Properties().tab(CBCreativeTab.TAB)
                    .stacksTo(16)
                    .fireResistant()
                    .craftRemainder(BCItems.TANKARD.get())
                    .food(CBFoodValues.CINDER_PEPPER_FIREWATER)));

    public static final RegistryObject<Item> SCULK_ABSINTHE = ITEMS.register("sculk_absinthe",
            () -> new umpaz.brewinandchewin.common.item.BoozeItem(3, 4, new Item.Properties().tab(CBCreativeTab.TAB)
                    .stacksTo(16)
                    .craftRemainder(BCItems.TANKARD.get())
                    .food(CBFoodValues.SCULK_ABSINTHE)));

    public static final RegistryObject<Item> MINER_GROG = ITEMS.register("miner_grog",
            () -> new umpaz.brewinandchewin.common.item.BoozeItem(2, 3, new Item.Properties().tab(CBCreativeTab.TAB)
                    .stacksTo(16)
                    .craftRemainder(BCItems.TANKARD.get())
                    .food(CBFoodValues.MINER_GROG)));

    // --- v1.1 signature/shared brews -----------------------------------

    /** 钟乳冰泉白酿 - shareable sobering white brew. */
    public static final RegistryObject<Item> STALACTITE_SPRING_WHITE = ITEMS.register("stalactite_spring_white",
            () -> new SoberingBrewItem(1, 2, new Item.Properties().tab(CBCreativeTab.TAB)
                    .stacksTo(16)
                    .craftRemainder(BCItems.TANKARD.get())
                    .food(CBFoodValues.STALACTITE_SPRING_WHITE),
                    List.of(
                            new SharedBrewItem.SharedEffect(() -> MobEffects.SLOW_FALLING, 3600, 0),
                            new SharedBrewItem.SharedEffect(() -> MobEffects.FIRE_RESISTANCE, 1200, 0)),
                    false, null));

    /** 地苔铜壶黑啤 - shareable stout; sharing in dim light grants Night Vision to both. */
    public static final RegistryObject<Item> MOSSY_COPPER_STOUT = ITEMS.register("mossy_copper_stout",
            () -> new SharedBrewItem(1, 2, new Item.Properties().tab(CBCreativeTab.TAB)
                    .stacksTo(16)
                    .craftRemainder(BCItems.TANKARD.get())
                    .food(CBFoodValues.MOSSY_COPPER_STOUT),
                    List.of(
                            new SharedBrewItem.SharedEffect(() -> MobEffects.DIG_SPEED, 1800, 0),
                            new SharedBrewItem.SharedEffect(CBEffects.STALWART::get, 1800, 0)),
                    true, "tooltip.cavernsbrewin.mossy_copper_stout"));

    // --- v1.2 Cavern Izakaya & Wasabi Cellar brews ---------------------

    /** 洞窟清酒 - the house sake of the Cavern Izakaya. */
    public static final RegistryObject<Item> CAVERN_SAKE = ITEMS.register("cavern_sake",
            () -> new umpaz.brewinandchewin.common.item.BoozeItem(1, 2, new Item.Properties().tab(CBCreativeTab.TAB)
                    .stacksTo(16)
                    .craftRemainder(BCItems.TANKARD.get())
                    .food(CBFoodValues.CAVERN_SAKE)));

    /** 山葵姜汁艾尔 - shareable wasabi-ginger ale; sharing hands over Haste + Speed. */
    public static final RegistryObject<Item> WASABI_GINGER_ALE = ITEMS.register("wasabi_ginger_ale",
            () -> new SharedBrewItem(1, 2, new Item.Properties().tab(CBCreativeTab.TAB)
                    .stacksTo(16)
                    .craftRemainder(BCItems.TANKARD.get())
                    .food(CBFoodValues.WASABI_GINGER_ALE),
                    List.of(
                            new SharedBrewItem.SharedEffect(() -> MobEffects.DIG_SPEED, 1800, 0),
                            new SharedBrewItem.SharedEffect(() -> MobEffects.MOVEMENT_SPEED, 1800, 0)),
                    false, null));

    /** 琥珀孢光利口酒 - warm amber spore-blossom liqueur. */
    public static final RegistryObject<Item> AMBER_SPORE_LIQUEUR = ITEMS.register("amber_spore_liqueur",
            () -> new umpaz.brewinandchewin.common.item.BoozeItem(2, 2, new Item.Properties().tab(CBCreativeTab.TAB)
                    .stacksTo(16)
                    .craftRemainder(BCItems.TANKARD.get())
                    .food(CBFoodValues.AMBER_SPORE_LIQUEUR)));

    // ------------------------------------------------------------------
    // Cheese Wheels (4 BlockItems) & Wedges (2)
    // ------------------------------------------------------------------

    public static final RegistryObject<Item> UNRIPE_SCULK_CHEESE_WHEEL = ITEMS.register("unripe_sculk_cheese_wheel",
            () -> new BlockItem(CBBlocks.UNRIPE_SCULK_CHEESE_WHEEL.get(), new Item.Properties().tab(CBCreativeTab.TAB).stacksTo(16)));

    public static final RegistryObject<Item> SCULK_CHEESE_WHEEL = ITEMS.register("sculk_cheese_wheel",
            () -> new BlockItem(CBBlocks.SCULK_CHEESE_WHEEL.get(), new Item.Properties().tab(CBCreativeTab.TAB).stacksTo(16)));

    public static final RegistryObject<Item> UNRIPE_AMBER_CHEESE_WHEEL = ITEMS.register("unripe_amber_cheese_wheel",
            () -> new BlockItem(CBBlocks.UNRIPE_AMBER_CHEESE_WHEEL.get(), new Item.Properties().tab(CBCreativeTab.TAB).stacksTo(16)));

    public static final RegistryObject<Item> AMBER_CHEESE_WHEEL = ITEMS.register("amber_cheese_wheel",
            () -> new BlockItem(CBBlocks.AMBER_CHEESE_WHEEL.get(), new Item.Properties().tab(CBCreativeTab.TAB).stacksTo(16)));

    public static final RegistryObject<Item> SCULK_CHEESE_WEDGE = ITEMS.register("sculk_cheese_wedge",
            () -> new Item(new Item.Properties().tab(CBCreativeTab.TAB).food(CBFoodValues.SCULK_CHEESE_WEDGE)));

    public static final RegistryObject<Item> AMBER_CHEESE_WEDGE = ITEMS.register("amber_cheese_wedge",
            () -> new Item(new Item.Properties().tab(CBCreativeTab.TAB).food(CBFoodValues.AMBER_CHEESE_WEDGE)));

    // ------------------------------------------------------------------
    // Fermented Snacks & Tavern Dishes (6)
    // ------------------------------------------------------------------

    public static final RegistryObject<Item> FERMENTED_CAVE_GARLIC = ITEMS.register("fermented_cave_garlic",
            () -> new Item(new Item.Properties().tab(CBCreativeTab.TAB).food(CBFoodValues.FERMENTED_CAVE_GARLIC)));

    public static final RegistryObject<Item> PICKLED_AMBER_CAPS = ITEMS.register("pickled_amber_caps",
            () -> new Item(new Item.Properties().tab(CBCreativeTab.TAB).food(CBFoodValues.PICKLED_AMBER_CAPS)));

    public static final RegistryObject<Item> CINDER_KIMCHI = ITEMS.register("cinder_kimchi",
            () -> new Item(new Item.Properties().tab(CBCreativeTab.TAB).fireResistant().food(CBFoodValues.CINDER_KIMCHI)));

    public static final RegistryObject<Item> GLOW_BERRY_KOMBUCHA_JERKY = ITEMS.register("glow_berry_kombucha_jerky",
            () -> new Item(new Item.Properties().tab(CBCreativeTab.TAB).food(CBFoodValues.GLOW_BERRY_KOMBUCHA_JERKY)));

    public static final RegistryObject<Item> TAVERN_CAVERN_PLATTER = ITEMS.register("tavern_cavern_platter",
            () -> new ConsumableItem(new Item.Properties().tab(CBCreativeTab.TAB)
                    .food(CBFoodValues.TAVERN_CAVERN_PLATTER)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    public static final RegistryObject<Item> CINDER_CHEESE_FONDUE = ITEMS.register("cinder_cheese_fondue",
            () -> new ConsumableItem(new Item.Properties().tab(CBCreativeTab.TAB)
                    .fireResistant()
                    .food(CBFoodValues.CINDER_CHEESE_FONDUE)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    // --- v1.1 pairing dishes (4) ---------------------------------------

    public static final RegistryObject<Item> MOSS_SALT_BISCUITS = ITEMS.register("moss_salt_biscuits",
            () -> new ServingDishItem(new Item.Properties().tab(CBCreativeTab.TAB).food(CBFoodValues.MOSS_SALT_BISCUITS),
                    ServingLogic.CRISPS));

    public static final RegistryObject<Item> ROCKSALT_MUSHROOM_ROLLS = ITEMS.register("rocksalt_mushroom_rolls",
            () -> new ServingDishItem(new Item.Properties().tab(CBCreativeTab.TAB).food(CBFoodValues.ROCKSALT_MUSHROOM_ROLLS),
                    ServingLogic.ROLLS));

    public static final RegistryObject<Item> AMBER_CURD_MUSHROOM_PIE = ITEMS.register("amber_curd_mushroom_pie",
            () -> new ServingDishItem(new Item.Properties().tab(CBCreativeTab.TAB).food(CBFoodValues.AMBER_CURD_MUSHROOM_PIE),
                    ServingLogic.PIE));

    public static final RegistryObject<Item> DEEPSLATE_SAUERKRAUT_POT = ITEMS.register("deepslate_sauerkraut_pot",
            () -> new ServingBowlItem(new Item.Properties().tab(CBCreativeTab.TAB)
                    .food(CBFoodValues.DEEPSLATE_SAUERKRAUT_POT)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), ServingLogic.POT));

    // --- v1.2 izakaya fermented snacks (2) -----------------------------

    /** 渍山葵茎 - pickled wasabi stems, a sharp izakaya bar snack. */
    public static final RegistryObject<Item> PICKLED_WASABI_STEMS = ITEMS.register("pickled_wasabi_stems",
            () -> new Item(new Item.Properties().tab(CBCreativeTab.TAB).food(CBFoodValues.PICKLED_WASABI_STEMS)));

    /** 余烬椒味噌肉干 - fire-resistant miso jerky cured with cinder peppers. */
    public static final RegistryObject<Item> CINDER_PEPPER_MISO_JERKY = ITEMS.register("cinder_pepper_miso_jerky",
            () -> new Item(new Item.Properties().tab(CBCreativeTab.TAB).fireResistant().food(CBFoodValues.CINDER_PEPPER_MISO_JERKY)));

    // --- v1.2 izakaya pairing dishes (2) -------------------------------

    /** 洞窟居酒屋拼盘 - the signature sharing board of the Cavern Izakaya. */
    public static final RegistryObject<Item> CAVERN_IZAKAYA_PLATTER = ITEMS.register("cavern_izakaya_platter",
            () -> new ConsumableItem(new Item.Properties().tab(CBCreativeTab.TAB)
                    .food(CBFoodValues.CAVERN_IZAKAYA_PLATTER)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    /** 清酒蒸鳕鱼锅 - sake-steamed cod pot, served bubbling in a bowl. */
    public static final RegistryObject<Item> SAKE_STEAMED_COD_POT = ITEMS.register("sake_steamed_cod_pot",
            () -> new ConsumableItem(new Item.Properties().tab(CBCreativeTab.TAB)
                    .food(CBFoodValues.SAKE_STEAMED_COD_POT)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16), true));

    // ------------------------------------------------------------------
    // v1.3 Tavern Decor (2 BlockItems)
    // ------------------------------------------------------------------

    /** 酒馆木杯挂架 - a wooden rack hung with empty tankards, purely decorative. */
    public static final RegistryObject<Item> TAVERN_TANKARD_RACK = ITEMS.register("tavern_tankard_rack",
            () -> new BlockItem(CBBlocks.TAVERN_TANKARD_RACK.get(), new Item.Properties().tab(CBCreativeTab.TAB)));

    /** 叠放陈酿酒桶架 - iron-banded wine casks stacked on a wooden stand, purely decorative. */
    public static final RegistryObject<Item> STACKED_WINE_CASKS = ITEMS.register("stacked_wine_casks",
            () -> new BlockItem(CBBlocks.STACKED_WINE_CASKS.get(), new Item.Properties().tab(CBCreativeTab.TAB)));

    private CBItems() {
    }
}
