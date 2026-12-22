package com.cavernsbrewin.client;

import com.cavernsbrewin.CavernsBrewin;
import com.cavernsbrewin.fluid.CavernFluidType;
import com.cavernsbrewin.registry.CBFluids;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import umpaz.brewinandchewin.common.fluid.BnCFluidConstants.Textures;

@EventBusSubscriber(modid = CavernsBrewin.MODID, value = Dist.CLIENT)
public final class FluidRendering {
    private FluidRendering() {
    }

    @SubscribeEvent
    public static void register(RegisterClientExtensionsEvent event) {
        for (var entry : CBFluids.FLUID_TYPES.getEntries()) {
            CavernFluidType fluid = (CavernFluidType) entry.get();
            event.registerFluidType(new IClientFluidTypeExtensions() {
                @Override
                public int getTintColor() {
                    return fluid.tint();
                }

                @Override
                public ResourceLocation getStillTexture() {
                    return Textures.FLUID_STILL_TEXTURE;
                }

                @Override
                public ResourceLocation getFlowingTexture() {
                    return Textures.FLUID_FLOWING_TEXTURE;
                }
            }, fluid);
        }
    }
}
