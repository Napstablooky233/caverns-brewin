package com.cavernsbrewin.client;

import net.minecraft.client.Minecraft;

/**
 * Client-only screen helpers for Cavern's Brewin'.
 * <p>
 * Never reference this class from common code paths that run on a dedicated server; always guard
 * calls with {@code DistExecutor.unsafeRunWhenOn(Dist.CLIENT, ...)}.
 */
public final class ClientScreenHelper {
    private ClientScreenHelper() {
    }

    /**
     * Opens the Cavern Brewer's Journal guidebook screen.
     * <p>
     * Client only.
     */
    public static void openGuideScreen() {
        Minecraft.getInstance().setScreen(new CavernBrewersGuideScreen());
    }
}
