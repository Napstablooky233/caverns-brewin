package com.cavernsbrewin.registry;

import com.cavernsbrewin.CavernsBrewin;
import com.cavernsbrewin.effect.StalwartEffect;
import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * Custom status effects belonging to Cavern's Brewin'.
 */
public class CBEffects {
    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, CavernsBrewin.MODID);

    /** Stalwart - +0.5 knockback resistance while active. */
    public static final RegistryObject<MobEffect> STALWART =
            EFFECTS.register("stalwart", StalwartEffect::new);

    private CBEffects() {
    }
}
