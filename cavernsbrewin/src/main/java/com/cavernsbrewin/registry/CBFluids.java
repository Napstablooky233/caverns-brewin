package com.cavernsbrewin.registry;

import com.cavernsbrewin.CavernsBrewin;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;
import com.cavernsbrewin.fluid.CavernFluidType;

/**
 * All fluid types and fluids registered by Cavern's Brewin'.
 * <p>
 * Each brew and cheese fluid uses Brewin' And Chewin's {@link CavernFluidType}
 * for consistent tankard/keg rendering and tinting.
 */
public class CBFluids {
    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, CavernsBrewin.MODID);

    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(Registries.FLUID, CavernsBrewin.MODID);

    // ------------------------------------------------------------------
    // Brews (10 base + 2 v1.1 + 3 v1.2 = 15)
    // ------------------------------------------------------------------

    public static final DeferredHolder<FluidType, FluidType> GLOW_BERRY_CIDER_FLUID_TYPE =
            FLUID_TYPES.register("glow_berry_cider_type", () -> new CavernFluidType(0xFFE8A428));
    public static final DeferredHolder<Fluid, FlowingFluid> GLOW_BERRY_CIDER =
            FLUIDS.register("glow_berry_cider", () -> new BaseFlowingFluid.Source(CBFluids.GLOW_BERRY_CIDER_PROPERTIES));
    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_GLOW_BERRY_CIDER =
            FLUIDS.register("flowing_glow_berry_cider", () -> new BaseFlowingFluid.Flowing(CBFluids.GLOW_BERRY_CIDER_PROPERTIES));
    public static final BaseFlowingFluid.Properties GLOW_BERRY_CIDER_PROPERTIES =
            new BaseFlowingFluid.Properties(GLOW_BERRY_CIDER_FLUID_TYPE, GLOW_BERRY_CIDER, FLOWING_GLOW_BERRY_CIDER)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    public static final DeferredHolder<FluidType, FluidType> AMBER_CAP_ALE_FLUID_TYPE =
            FLUID_TYPES.register("amber_cap_ale_type", () -> new CavernFluidType(0xFFD47A1E));
    public static final DeferredHolder<Fluid, FlowingFluid> AMBER_CAP_ALE =
            FLUIDS.register("amber_cap_ale", () -> new BaseFlowingFluid.Source(CBFluids.AMBER_CAP_ALE_PROPERTIES));
    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_AMBER_CAP_ALE =
            FLUIDS.register("flowing_amber_cap_ale", () -> new BaseFlowingFluid.Flowing(CBFluids.AMBER_CAP_ALE_PROPERTIES));
    public static final BaseFlowingFluid.Properties AMBER_CAP_ALE_PROPERTIES =
            new BaseFlowingFluid.Properties(AMBER_CAP_ALE_FLUID_TYPE, AMBER_CAP_ALE, FLOWING_AMBER_CAP_ALE)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    public static final DeferredHolder<FluidType, FluidType> DEEPSLATE_STOUT_FLUID_TYPE =
            FLUID_TYPES.register("deepslate_stout_type", () -> new CavernFluidType(0xFF2B262D));
    public static final DeferredHolder<Fluid, FlowingFluid> DEEPSLATE_STOUT =
            FLUIDS.register("deepslate_stout", () -> new BaseFlowingFluid.Source(CBFluids.DEEPSLATE_STOUT_PROPERTIES));
    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_DEEPSLATE_STOUT =
            FLUIDS.register("flowing_deepslate_stout", () -> new BaseFlowingFluid.Flowing(CBFluids.DEEPSLATE_STOUT_PROPERTIES));
    public static final BaseFlowingFluid.Properties DEEPSLATE_STOUT_PROPERTIES =
            new BaseFlowingFluid.Properties(DEEPSLATE_STOUT_FLUID_TYPE, DEEPSLATE_STOUT, FLOWING_DEEPSLATE_STOUT)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    public static final DeferredHolder<FluidType, FluidType> AMETHYST_SPARKLING_WINE_FLUID_TYPE =
            FLUID_TYPES.register("amethyst_sparkling_wine_type", () -> new CavernFluidType(0xFFB86BFF));
    public static final DeferredHolder<Fluid, FlowingFluid> AMETHYST_SPARKLING_WINE =
            FLUIDS.register("amethyst_sparkling_wine", () -> new BaseFlowingFluid.Source(CBFluids.AMETHYST_SPARKLING_WINE_PROPERTIES));
    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_AMETHYST_SPARKLING_WINE =
            FLUIDS.register("flowing_amethyst_sparkling_wine", () -> new BaseFlowingFluid.Flowing(CBFluids.AMETHYST_SPARKLING_WINE_PROPERTIES));
    public static final BaseFlowingFluid.Properties AMETHYST_SPARKLING_WINE_PROPERTIES =
            new BaseFlowingFluid.Properties(AMETHYST_SPARKLING_WINE_FLUID_TYPE, AMETHYST_SPARKLING_WINE, FLOWING_AMETHYST_SPARKLING_WINE)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    public static final DeferredHolder<FluidType, FluidType> SPORE_BLOSSOM_MEAD_FLUID_TYPE =
            FLUID_TYPES.register("spore_blossom_mead_type", () -> new CavernFluidType(0xFFE88FB8));
    public static final DeferredHolder<Fluid, FlowingFluid> SPORE_BLOSSOM_MEAD =
            FLUIDS.register("spore_blossom_mead", () -> new BaseFlowingFluid.Source(CBFluids.SPORE_BLOSSOM_MEAD_PROPERTIES));
    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_SPORE_BLOSSOM_MEAD =
            FLUIDS.register("flowing_spore_blossom_mead", () -> new BaseFlowingFluid.Flowing(CBFluids.SPORE_BLOSSOM_MEAD_PROPERTIES));
    public static final BaseFlowingFluid.Properties SPORE_BLOSSOM_MEAD_PROPERTIES =
            new BaseFlowingFluid.Properties(SPORE_BLOSSOM_MEAD_FLUID_TYPE, SPORE_BLOSSOM_MEAD, FLOWING_SPORE_BLOSSOM_MEAD)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    public static final DeferredHolder<FluidType, FluidType> CINDER_PEPPER_FIREWATER_FLUID_TYPE =
            FLUID_TYPES.register("cinder_pepper_firewater_type", () -> new CavernFluidType(0xFFFF4A1C));
    public static final DeferredHolder<Fluid, FlowingFluid> CINDER_PEPPER_FIREWATER =
            FLUIDS.register("cinder_pepper_firewater", () -> new BaseFlowingFluid.Source(CBFluids.CINDER_PEPPER_FIREWATER_PROPERTIES));
    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_CINDER_PEPPER_FIREWATER =
            FLUIDS.register("flowing_cinder_pepper_firewater", () -> new BaseFlowingFluid.Flowing(CBFluids.CINDER_PEPPER_FIREWATER_PROPERTIES));
    public static final BaseFlowingFluid.Properties CINDER_PEPPER_FIREWATER_PROPERTIES =
            new BaseFlowingFluid.Properties(CINDER_PEPPER_FIREWATER_FLUID_TYPE, CINDER_PEPPER_FIREWATER, FLOWING_CINDER_PEPPER_FIREWATER)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    public static final DeferredHolder<FluidType, FluidType> SCULK_ABSINTHE_FLUID_TYPE =
            FLUID_TYPES.register("sculk_absinthe_type", () -> new CavernFluidType(0xFF0E6B6E));
    public static final DeferredHolder<Fluid, FlowingFluid> SCULK_ABSINTHE =
            FLUIDS.register("sculk_absinthe", () -> new BaseFlowingFluid.Source(CBFluids.SCULK_ABSINTHE_PROPERTIES));
    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_SCULK_ABSINTHE =
            FLUIDS.register("flowing_sculk_absinthe", () -> new BaseFlowingFluid.Flowing(CBFluids.SCULK_ABSINTHE_PROPERTIES));
    public static final BaseFlowingFluid.Properties SCULK_ABSINTHE_PROPERTIES =
            new BaseFlowingFluid.Properties(SCULK_ABSINTHE_FLUID_TYPE, SCULK_ABSINTHE, FLOWING_SCULK_ABSINTHE)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    public static final DeferredHolder<FluidType, FluidType> MINER_GROG_FLUID_TYPE =
            FLUID_TYPES.register("miner_grog_type", () -> new CavernFluidType(0xFF9E5322));
    public static final DeferredHolder<Fluid, FlowingFluid> MINER_GROG =
            FLUIDS.register("miner_grog", () -> new BaseFlowingFluid.Source(CBFluids.MINER_GROG_PROPERTIES));
    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_MINER_GROG =
            FLUIDS.register("flowing_miner_grog", () -> new BaseFlowingFluid.Flowing(CBFluids.MINER_GROG_PROPERTIES));
    public static final BaseFlowingFluid.Properties MINER_GROG_PROPERTIES =
            new BaseFlowingFluid.Properties(MINER_GROG_FLUID_TYPE, MINER_GROG, FLOWING_MINER_GROG)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    // --- v1.1 shared/signature brews ----------------------------------

    public static final DeferredHolder<FluidType, FluidType> STALACTITE_SPRING_WHITE_FLUID_TYPE =
            FLUID_TYPES.register("stalactite_spring_white_type", () -> new CavernFluidType(0xFFB8D5DE));
    public static final DeferredHolder<Fluid, FlowingFluid> STALACTITE_SPRING_WHITE =
            FLUIDS.register("stalactite_spring_white", () -> new BaseFlowingFluid.Source(CBFluids.STALACTITE_SPRING_WHITE_PROPERTIES));
    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_STALACTITE_SPRING_WHITE =
            FLUIDS.register("flowing_stalactite_spring_white", () -> new BaseFlowingFluid.Flowing(CBFluids.STALACTITE_SPRING_WHITE_PROPERTIES));
    public static final BaseFlowingFluid.Properties STALACTITE_SPRING_WHITE_PROPERTIES =
            new BaseFlowingFluid.Properties(STALACTITE_SPRING_WHITE_FLUID_TYPE, STALACTITE_SPRING_WHITE, FLOWING_STALACTITE_SPRING_WHITE)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    public static final DeferredHolder<FluidType, FluidType> MOSSY_COPPER_STOUT_FLUID_TYPE =
            FLUID_TYPES.register("mossy_copper_stout_type", () -> new CavernFluidType(0xFF6E6A3D));
    public static final DeferredHolder<Fluid, FlowingFluid> MOSSY_COPPER_STOUT =
            FLUIDS.register("mossy_copper_stout", () -> new BaseFlowingFluid.Source(CBFluids.MOSSY_COPPER_STOUT_PROPERTIES));
    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_MOSSY_COPPER_STOUT =
            FLUIDS.register("flowing_mossy_copper_stout", () -> new BaseFlowingFluid.Flowing(CBFluids.MOSSY_COPPER_STOUT_PROPERTIES));
    public static final BaseFlowingFluid.Properties MOSSY_COPPER_STOUT_PROPERTIES =
            new BaseFlowingFluid.Properties(MOSSY_COPPER_STOUT_FLUID_TYPE, MOSSY_COPPER_STOUT, FLOWING_MOSSY_COPPER_STOUT)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    // --- v1.2 Cavern Izakaya & Wasabi Cellar brews ---------------------

    /** 洞窟清酒 - pale, clear rice sake brewed with cave wasabi. */
    public static final DeferredHolder<FluidType, FluidType> CAVERN_SAKE_FLUID_TYPE =
            FLUID_TYPES.register("cavern_sake_type", () -> new CavernFluidType(0xFFD4E0CE));
    public static final DeferredHolder<Fluid, FlowingFluid> CAVERN_SAKE =
            FLUIDS.register("cavern_sake", () -> new BaseFlowingFluid.Source(CBFluids.CAVERN_SAKE_PROPERTIES));
    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_CAVERN_SAKE =
            FLUIDS.register("flowing_cavern_sake", () -> new BaseFlowingFluid.Flowing(CBFluids.CAVERN_SAKE_PROPERTIES));
    public static final BaseFlowingFluid.Properties CAVERN_SAKE_PROPERTIES =
            new BaseFlowingFluid.Properties(CAVERN_SAKE_FLUID_TYPE, CAVERN_SAKE, FLOWING_CAVERN_SAKE)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    /** 山葵姜汁艾尔 - green, prickly wasabi-ginger ale. */
    public static final DeferredHolder<FluidType, FluidType> WASABI_GINGER_ALE_FLUID_TYPE =
            FLUID_TYPES.register("wasabi_ginger_ale_type", () -> new CavernFluidType(0xFFA2BE86));
    public static final DeferredHolder<Fluid, FlowingFluid> WASABI_GINGER_ALE =
            FLUIDS.register("wasabi_ginger_ale", () -> new BaseFlowingFluid.Source(CBFluids.WASABI_GINGER_ALE_PROPERTIES));
    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_WASABI_GINGER_ALE =
            FLUIDS.register("flowing_wasabi_ginger_ale", () -> new BaseFlowingFluid.Flowing(CBFluids.WASABI_GINGER_ALE_PROPERTIES));
    public static final BaseFlowingFluid.Properties WASABI_GINGER_ALE_PROPERTIES =
            new BaseFlowingFluid.Properties(WASABI_GINGER_ALE_FLUID_TYPE, WASABI_GINGER_ALE, FLOWING_WASABI_GINGER_ALE)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    /** 琥珀孢光利口酒 - warm amber spore-blossom liqueur. */
    public static final DeferredHolder<FluidType, FluidType> AMBER_SPORE_LIQUEUR_FLUID_TYPE =
            FLUID_TYPES.register("amber_spore_liqueur_type", () -> new CavernFluidType(0xFFD4A27C));
    public static final DeferredHolder<Fluid, FlowingFluid> AMBER_SPORE_LIQUEUR =
            FLUIDS.register("amber_spore_liqueur", () -> new BaseFlowingFluid.Source(CBFluids.AMBER_SPORE_LIQUEUR_PROPERTIES));
    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_AMBER_SPORE_LIQUEUR =
            FLUIDS.register("flowing_amber_spore_liqueur", () -> new BaseFlowingFluid.Flowing(CBFluids.AMBER_SPORE_LIQUEUR_PROPERTIES));
    public static final BaseFlowingFluid.Properties AMBER_SPORE_LIQUEUR_PROPERTIES =
            new BaseFlowingFluid.Properties(AMBER_SPORE_LIQUEUR_FLUID_TYPE, AMBER_SPORE_LIQUEUR, FLOWING_AMBER_SPORE_LIQUEUR)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    // ------------------------------------------------------------------
    // Cheese Fluids (2)
    // ------------------------------------------------------------------

    public static final DeferredHolder<FluidType, FluidType> SCULK_CHEESE_FLUID_TYPE =
            FLUID_TYPES.register("sculk_cheese_fluid_type", () -> new CavernFluidType(0xFF287A7C));
    public static final DeferredHolder<Fluid, FlowingFluid> SCULK_CHEESE_FLUID =
            FLUIDS.register("sculk_cheese_fluid", () -> new BaseFlowingFluid.Source(CBFluids.SCULK_CHEESE_FLUID_PROPERTIES));
    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_SCULK_CHEESE_FLUID =
            FLUIDS.register("flowing_sculk_cheese_fluid", () -> new BaseFlowingFluid.Flowing(CBFluids.SCULK_CHEESE_FLUID_PROPERTIES));
    public static final BaseFlowingFluid.Properties SCULK_CHEESE_FLUID_PROPERTIES =
            new BaseFlowingFluid.Properties(SCULK_CHEESE_FLUID_TYPE, SCULK_CHEESE_FLUID, FLOWING_SCULK_CHEESE_FLUID)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    public static final DeferredHolder<FluidType, FluidType> AMBER_CHEESE_FLUID_TYPE =
            FLUID_TYPES.register("amber_cheese_fluid_type", () -> new CavernFluidType(0xFFE5A93B));
    public static final DeferredHolder<Fluid, FlowingFluid> AMBER_CHEESE_FLUID =
            FLUIDS.register("amber_cheese_fluid", () -> new BaseFlowingFluid.Source(CBFluids.AMBER_CHEESE_FLUID_PROPERTIES));
    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_AMBER_CHEESE_FLUID =
            FLUIDS.register("flowing_amber_cheese_fluid", () -> new BaseFlowingFluid.Flowing(CBFluids.AMBER_CHEESE_FLUID_PROPERTIES));
    public static final BaseFlowingFluid.Properties AMBER_CHEESE_FLUID_PROPERTIES =
            new BaseFlowingFluid.Properties(AMBER_CHEESE_FLUID_TYPE, AMBER_CHEESE_FLUID, FLOWING_AMBER_CHEESE_FLUID)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    private CBFluids() {
    }
}
