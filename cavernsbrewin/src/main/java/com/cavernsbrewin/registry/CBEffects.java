package com.cavernsbrewin.registry;

import com.cavernsbrewin.CavernsBrewin;
import com.cavernsbrewin.effect.StalwartEffect;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

/**
 * Custom status effects belonging to Cavern's Brewin'.
 */
public class CBEffects {
    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(Registries.MOB_EFFECT, CavernsBrewin.MODID);

    /** Stalwart - +0.5 knockback resistance while active. */
    public static final DeferredHolder<MobEffect, MobEffect> STALWART =
            EFFECTS.register("stalwart", StalwartEffect::new);

    private CBEffects() {
    }
}
