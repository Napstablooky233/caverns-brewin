package com.cavernsbrewin.item;

import com.cavernsbrewin.registry.CBEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import umpaz.brewinandchewin.common.registry.BnCEffects;
import vectorwing.farmersdelight.common.registry.ModEffects;

/**
 * Food and beverage properties (nutrition, saturation, and status effects)
 * for all Cavern's Brewin' drinks, cheese wedges, and fermented/tavern foods.
 */
public class CBFoodValues {
    // ------------------------------------------------------------------
    // Brews (10) - always drinkable, apply Tipsy + cavern effects
    // ------------------------------------------------------------------

    /** Crisp glowing cider - Tipsy I (2400t) + Night Vision (3600t) + Glowing (600t). */
    public static final FoodProperties GLOW_BERRY_CIDER = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 2400, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, 3600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.GLOWING, 600, 0), 1.0F)
            .alwaysEdible()
            .build();

    /** Warm copper-amber ale - Tipsy II (3000t) + Haste I (3600t) + Comfort (3600t). */
    public static final FoodProperties AMBER_CAP_ALE = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 3000, 1), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 3600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, 3600, 0), 1.0F)
            .alwaysEdible()
            .build();

    /** Pitch-dark miner's stout - Tipsy II (3600t) + Haste II (3000t) + Resistance I (2400t). */
    public static final FoodProperties DEEPSLATE_STOUT = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 3600, 1), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 3000, 1), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 2400, 0), 1.0F)
            .alwaysEdible()
            .build();

    /** Effervescent geode wine - Tipsy I (2400t) + Speed I (3600t) + Luck I (3600t). */
    public static final FoodProperties AMETHYST_SPARKLING_WINE = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 2400, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 3600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.LUCK, 3600, 0), 1.0F)
            .alwaysEdible()
            .build();

    /** Floral honey mead - Tipsy I (3000t) + Regeneration I (1200t) + Sweet Heart I (3600t). */
    public static final FoodProperties SPORE_BLOSSOM_MEAD = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 3000, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 1200, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.SWEET_HEART, 3600, 0), 1.0F)
            .alwaysEdible()
            .build();

    /** Blistering Nether-spiced spirit - Tipsy III (3600t) + Fire Resistance (6000t) + Raging I (2400t). */
    public static final FoodProperties CINDER_PEPPER_FIREWATER = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 3600, 2), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 6000, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.RAGING, 2400, 0), 1.0F)
            .alwaysEdible()
            .build();

    /** Eerie deep-dark absinthe - Tipsy III (4800t) + Night Vision (6000t) + Strength I (3600t). */
    public static final FoodProperties SCULK_ABSINTHE = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 4800, 2), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, 6000, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 3600, 0), 1.0F)
            .alwaysEdible()
            .build();

    /** Spiced tunnel grog - Tipsy II (3600t) + Absorption II (3600t) + Comfort (4800t). */
    public static final FoodProperties MINER_GROG = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 3600, 1), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.ABSORPTION, 3600, 1), 1.0F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, 4800, 0), 1.0F)
            .alwaysEdible()
            .build();

    // --- v1.1 brews ----------------------------------------------------

    /**
     * 钟乳冰泉白酿 - Tipsy I (2400t) + Slow Falling (3600t) + Fire Resistance (1200t).
     * SoberingBrewItem removes one net Tipsy level after drinking.
     */
    public static final FoodProperties STALACTITE_SPRING_WHITE = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 2400, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.SLOW_FALLING, 3600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1200, 0), 1.0F)
            .alwaysEdible()
            .build();

    /**
     * 地苔铜壶黑啤 - Tipsy I (2400t) + Haste I (3000t) + Stalwart (3000t).
     * Shared in dim light (local brightness below 8): both players also gain Night Vision (1200t).
     */
    public static final FoodProperties MOSSY_COPPER_STOUT = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 2400, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 3000, 0), 1.0F)
            .effect(() -> new MobEffectInstance(CBEffects.STALWART, 3000, 0), 1.0F)
            .alwaysEdible()
            .build();

    // --- v1.2 Cavern Izakaya brews -------------------------------------

    /**
     * 洞窟清酒 - Tipsy I (2400t) + Night Vision (2400t) + Comfort (2400t).
     * The house sake of the Cavern Izakaya; pairs with cod pot & platters.
     */
    public static final FoodProperties CAVERN_SAKE = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 2400, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, 2400, 0), 1.0F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, 2400, 0), 1.0F)
            .alwaysEdible()
            .build();

    /**
     * 山葵姜汁艾尔 - Tipsy I (1800t) + Haste I (1800t) + Speed I (1800t).
     * Shareable: companions receive the Haste + Speed kick (never Tipsy).
     */
    public static final FoodProperties WASABI_GINGER_ALE = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 1800, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 1800, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1800, 0), 1.0F)
            .alwaysEdible()
            .build();

    /**
     * 琥珀孢光利口酒 - Tipsy II (2400t) + Regeneration I (300t) + Night Vision (3600t).
     */
    public static final FoodProperties AMBER_SPORE_LIQUEUR = new FoodProperties.Builder()
            .effect(() -> new MobEffectInstance(BnCEffects.TIPSY, 2400, 1), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 300, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, 3600, 0), 1.0F)
            .alwaysEdible()
            .build();

    // ------------------------------------------------------------------
    // Cheese Wedges (2)
    // ------------------------------------------------------------------

    /** Aged sculk cheese wedge - Night Vision (1200t) + Comfort (1200t). */
    public static final FoodProperties SCULK_CHEESE_WEDGE = new FoodProperties.Builder()
            .nutrition(4)
            .saturationModifier(0.8F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, 1200, 0), 1.0F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, 1200, 0), 1.0F)
            .build();

    /** Aged amber cheese wedge - Haste I (1200t) + Comfort (1200t). */
    public static final FoodProperties AMBER_CHEESE_WEDGE = new FoodProperties.Builder()
            .nutrition(4)
            .saturationModifier(0.8F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 1200, 0), 1.0F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, 1200, 0), 1.0F)
            .build();

    // ------------------------------------------------------------------
    // Fermented Snacks & Tavern Dishes (6)
    // ------------------------------------------------------------------

    /** Glossy caramelized black cave garlic - fast, Resistance I (1200t). */
    public static final FoodProperties FERMENTED_CAVE_GARLIC = new FoodProperties.Builder()
            .nutrition(4)
            .saturationModifier(0.6F)
            .fast()
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1200, 0), 1.0F)
            .build();

    /** Tangy brined amber cap mushrooms - fast, Night Vision (1800t). */
    public static final FoodProperties PICKLED_AMBER_CAPS = new FoodProperties.Builder()
            .nutrition(5)
            .saturationModifier(0.7F)
            .fast()
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, 1800, 0), 1.0F)
            .build();

    /** Fiery fermented cinder kimchi - Fire Resistance (2400t) + Raging I (900t). */
    public static final FoodProperties CINDER_KIMCHI = new FoodProperties.Builder()
            .nutrition(6)
            .saturationModifier(0.7F)
            .effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 2400, 0), 1.0F)
            .effect(() -> new MobEffectInstance(BnCEffects.RAGING, 900, 0), 1.0F)
            .build();

    /** Savory kombucha-glazed cavern jerky - Haste I (1800t) + Nourishment (1800t). */
    public static final FoodProperties GLOW_BERRY_KOMBUCHA_JERKY = new FoodProperties.Builder()
            .nutrition(7)
            .saturationModifier(0.8F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 1800, 0), 1.0F)
            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 1800, 0), 1.0F)
            .build();

    /** Hearty subterranean tavern platter - Nourishment (4800t) + Comfort (4800t) + Haste I (2400t). */
    public static final FoodProperties TAVERN_CAVERN_PLATTER = new FoodProperties.Builder()
            .nutrition(14)
            .saturationModifier(0.9F)
            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 4800, 0), 1.0F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, 4800, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 2400, 0), 1.0F)
            .build();

    /** Molten cinder-spiced cheese fondue - Fire Resistance (4800t) + Nourishment (6000t) + Absorption I (2400t). */
    public static final FoodProperties CINDER_CHEESE_FONDUE = new FoodProperties.Builder()
            .nutrition(14)
            .saturationModifier(0.95F)
            .effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 4800, 0), 1.0F)
            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 6000, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.ABSORPTION, 2400, 0), 1.0F)
            .build();

    // --- v1.1 pairing dishes (4) --------------------------------------

    /** 地苔盐酥小饼 - fast snack; no innate effect. Tipsy pairing extends the longest buff. */
    public static final FoodProperties MOSS_SALT_BISCUITS = new FoodProperties.Builder()
            .nutrition(4)
            .saturationModifier(0.6F)
            .fast()
            .build();

    /** 岩盐菌菇卷 - savory mushroom roll; no innate effect. Tipsy pairing sobers 1 level and heals 1 heart. */
    public static final FoodProperties ROCKSALT_MUSHROOM_ROLLS = new FoodProperties.Builder()
            .nutrition(7)
            .saturationModifier(0.8F)
            .build();

    /** 琥珀凝乳菇派 - rich pie slice; no innate effect. Tipsy + sweet-note buffs grant Regeneration I (200t). */
    public static final FoodProperties AMBER_CURD_MUSHROOM_PIE = new FoodProperties.Builder()
            .nutrition(8)
            .saturationModifier(0.9F)
            .build();

    /** 深板岩酸菜锅 - Comfort (1200t). Tipsy pairing clears Tipsy and grants Nourishment (2400t). */
    public static final FoodProperties DEEPSLATE_SAUERKRAUT_POT = new FoodProperties.Builder()
            .nutrition(10)
            .saturationModifier(0.9F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, 1200, 0), 1.0F)
            .build();

    // --- v1.2 Cavern Izakaya fermented snacks & pairings (4) -----------

    /** 渍山葵茎 - crisp pickled wasabi stems; fast, Night Vision (900t) + Haste I (600t). */
    public static final FoodProperties PICKLED_WASABI_STEMS = new FoodProperties.Builder()
            .nutrition(5)
            .saturationModifier(0.6F)
            .fast()
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, 900, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 600, 0), 1.0F)
            .build();

    /** 余烬椒味噌肉干 - fiery miso-cured jerky; Fire Resistance (2400t) + Strength I (900t). */
    public static final FoodProperties CINDER_PEPPER_MISO_JERKY = new FoodProperties.Builder()
            .nutrition(8)
            .saturationModifier(0.8F)
            .effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 2400, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 900, 0), 1.0F)
            .build();

    /**
     * 洞窟居酒屋拼盘 - Nourishment (4800t) + Comfort (3600t) + Stalwart (2400t) + Night Vision (2400t).
     * The signature izakaya sharing board: nigiri, gunkan, pickles, cheese and wasabi.
     */
    public static final FoodProperties CAVERN_IZAKAYA_PLATTER = new FoodProperties.Builder()
            .nutrition(14)
            .saturationModifier(0.9F)
            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 4800, 0), 1.0F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, 3600, 0), 1.0F)
            .effect(() -> new MobEffectInstance(CBEffects.STALWART, 2400, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, 2400, 0), 1.0F)
            .build();

    /** 清酒蒸鳕鱼锅 - Comfort (4800t) + Night Vision (2400t) + Regeneration I (240t). */
    public static final FoodProperties SAKE_STEAMED_COD_POT = new FoodProperties.Builder()
            .nutrition(13)
            .saturationModifier(0.9F)
            .effect(() -> new MobEffectInstance(ModEffects.COMFORT, 4800, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, 2400, 0), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 240, 0), 1.0F)
            .build();

    private CBFoodValues() {
    }
}
