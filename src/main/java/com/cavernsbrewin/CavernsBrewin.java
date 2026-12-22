package com.cavernsbrewin;

import com.cavernsbrewin.registry.CBBlocks;
import com.cavernsbrewin.registry.CBCreativeTab;
import com.cavernsbrewin.registry.CBEffects;
import com.cavernsbrewin.registry.CBFluids;
import com.cavernsbrewin.registry.CBItems;
import com.cavernsbrewin.registry.CBStructures;
import com.mojang.logging.LogUtils;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

/**
 * Main entry point of Cavern's Brewin'.
 * <p>
 * A subterranean brewing and cheese-aging expansion bridging Brewin' And Chewin',
 * Cavern's Delight, and Farmer's Delight.
 */
@Mod(CavernsBrewin.MODID)
public class CavernsBrewin {
    /** The mod id, must match the entry in META-INF/mods.toml. */
    public static final String MODID = "cavernsbrewin";

    /** Shared logger. */
    public static final Logger LOGGER = LogUtils.getLogger();

    public CavernsBrewin() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        // Register fluids and blocks BEFORE items so BoozeItem and BlockItem suppliers
        // resolve their backing Fluid / Block instances during item registration.
        CBFluids.FLUID_TYPES.register(modEventBus);
        CBFluids.FLUIDS.register(modEventBus);
        CBEffects.EFFECTS.register(modEventBus);
        CBBlocks.BLOCKS.register(modEventBus);
        CBItems.ITEMS.register(modEventBus);
        CBCreativeTab.CREATIVE_TABS.register(modEventBus);
        CBStructures.STRUCTURE_TYPES.register(modEventBus);
        CBStructures.STRUCTURE_PIECES.register(modEventBus);

        LOGGER.info("Cavern's Brewin' is tapping the kegs!");
    }
}
