package com.cavernsbrewin.registry;

import com.cavernsbrewin.CavernsBrewin;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import umpaz.brewinandchewin.common.fluid.AlcoholFluidType;

/**
 * All fluid types and fluids registered by Cavern's Brewin'.
 * <p>
 * Each brew and cheese fluid uses Brewin' And Chewin's {@link AlcoholFluidType}
 * for consistent tankard/keg rendering and tinting.
 */
public class CBFluids {
    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(ForgeRegistries.Keys.FLUID_TYPES, CavernsBrewin.MODID);

    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(ForgeRegistries.FLUIDS, CavernsBrewin.MODID);

    // ------------------------------------------------------------------
    // Brews (10 base + 2 v1.1 + 3 v1.2 = 15)
    // ------------------------------------------------------------------

    public static final RegistryObject<FluidType> GLOW_BERRY_CIDER_FLUID_TYPE =
            FLUID_TYPES.register("glow_berry_cider_type", () -> new AlcoholFluidType(0xFFE8A428));
    public static final RegistryObject<FlowingFluid> GLOW_BERRY_CIDER =
            FLUIDS.register("glow_berry_cider", () -> new ForgeFlowingFluid.Source(CBFluids.GLOW_BERRY_CIDER_PROPERTIES));
    public static final RegistryObject<FlowingFluid> FLOWING_GLOW_BERRY_CIDER =
            FLUIDS.register("flowing_glow_berry_cider", () -> new ForgeFlowingFluid.Flowing(CBFluids.GLOW_BERRY_CIDER_PROPERTIES));
    public static final ForgeFlowingFluid.Properties GLOW_BERRY_CIDER_PROPERTIES =
            new ForgeFlowingFluid.Properties(GLOW_BERRY_CIDER_FLUID_TYPE, GLOW_BERRY_CIDER, FLOWING_GLOW_BERRY_CIDER)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    public static final RegistryObject<FluidType> AMBER_CAP_ALE_FLUID_TYPE =
            FLUID_TYPES.register("amber_cap_ale_type", () -> new AlcoholFluidType(0xFFD47A1E));
    public static final RegistryObject<FlowingFluid> AMBER_CAP_ALE =
            FLUIDS.register("amber_cap_ale", () -> new ForgeFlowingFluid.Source(CBFluids.AMBER_CAP_ALE_PROPERTIES));
    public static final RegistryObject<FlowingFluid> FLOWING_AMBER_CAP_ALE =
            FLUIDS.register("flowing_amber_cap_ale", () -> new ForgeFlowingFluid.Flowing(CBFluids.AMBER_CAP_ALE_PROPERTIES));
    public static final ForgeFlowingFluid.Properties AMBER_CAP_ALE_PROPERTIES =
            new ForgeFlowingFluid.Properties(AMBER_CAP_ALE_FLUID_TYPE, AMBER_CAP_ALE, FLOWING_AMBER_CAP_ALE)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    public static final RegistryObject<FluidType> DEEPSLATE_STOUT_FLUID_TYPE =
            FLUID_TYPES.register("deepslate_stout_type", () -> new AlcoholFluidType(0xFF2B262D));
    public static final RegistryObject<FlowingFluid> DEEPSLATE_STOUT =
            FLUIDS.register("deepslate_stout", () -> new ForgeFlowingFluid.Source(CBFluids.DEEPSLATE_STOUT_PROPERTIES));
    public static final RegistryObject<FlowingFluid> FLOWING_DEEPSLATE_STOUT =
            FLUIDS.register("flowing_deepslate_stout", () -> new ForgeFlowingFluid.Flowing(CBFluids.DEEPSLATE_STOUT_PROPERTIES));
    public static final ForgeFlowingFluid.Properties DEEPSLATE_STOUT_PROPERTIES =
            new ForgeFlowingFluid.Properties(DEEPSLATE_STOUT_FLUID_TYPE, DEEPSLATE_STOUT, FLOWING_DEEPSLATE_STOUT)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    public static final RegistryObject<FluidType> AMETHYST_SPARKLING_WINE_FLUID_TYPE =
            FLUID_TYPES.register("amethyst_sparkling_wine_type", () -> new AlcoholFluidType(0xFFB86BFF));
    public static final RegistryObject<FlowingFluid> AMETHYST_SPARKLING_WINE =
            FLUIDS.register("amethyst_sparkling_wine", () -> new ForgeFlowingFluid.Source(CBFluids.AMETHYST_SPARKLING_WINE_PROPERTIES));
    public static final RegistryObject<FlowingFluid> FLOWING_AMETHYST_SPARKLING_WINE =
            FLUIDS.register("flowing_amethyst_sparkling_wine", () -> new ForgeFlowingFluid.Flowing(CBFluids.AMETHYST_SPARKLING_WINE_PROPERTIES));
    public static final ForgeFlowingFluid.Properties AMETHYST_SPARKLING_WINE_PROPERTIES =
            new ForgeFlowingFluid.Properties(AMETHYST_SPARKLING_WINE_FLUID_TYPE, AMETHYST_SPARKLING_WINE, FLOWING_AMETHYST_SPARKLING_WINE)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    public static final RegistryObject<FluidType> SPORE_BLOSSOM_MEAD_FLUID_TYPE =
            FLUID_TYPES.register("spore_blossom_mead_type", () -> new AlcoholFluidType(0xFFE88FB8));
    public static final RegistryObject<FlowingFluid> SPORE_BLOSSOM_MEAD =
            FLUIDS.register("spore_blossom_mead", () -> new ForgeFlowingFluid.Source(CBFluids.SPORE_BLOSSOM_MEAD_PROPERTIES));
    public static final RegistryObject<FlowingFluid> FLOWING_SPORE_BLOSSOM_MEAD =
            FLUIDS.register("flowing_spore_blossom_mead", () -> new ForgeFlowingFluid.Flowing(CBFluids.SPORE_BLOSSOM_MEAD_PROPERTIES));
    public static final ForgeFlowingFluid.Properties SPORE_BLOSSOM_MEAD_PROPERTIES =
            new ForgeFlowingFluid.Properties(SPORE_BLOSSOM_MEAD_FLUID_TYPE, SPORE_BLOSSOM_MEAD, FLOWING_SPORE_BLOSSOM_MEAD)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    public static final RegistryObject<FluidType> CINDER_PEPPER_FIREWATER_FLUID_TYPE =
            FLUID_TYPES.register("cinder_pepper_firewater_type", () -> new AlcoholFluidType(0xFFFF4A1C));
    public static final RegistryObject<FlowingFluid> CINDER_PEPPER_FIREWATER =
            FLUIDS.register("cinder_pepper_firewater", () -> new ForgeFlowingFluid.Source(CBFluids.CINDER_PEPPER_FIREWATER_PROPERTIES));
    public static final RegistryObject<FlowingFluid> FLOWING_CINDER_PEPPER_FIREWATER =
            FLUIDS.register("flowing_cinder_pepper_firewater", () -> new ForgeFlowingFluid.Flowing(CBFluids.CINDER_PEPPER_FIREWATER_PROPERTIES));
    public static final ForgeFlowingFluid.Properties CINDER_PEPPER_FIREWATER_PROPERTIES =
            new ForgeFlowingFluid.Properties(CINDER_PEPPER_FIREWATER_FLUID_TYPE, CINDER_PEPPER_FIREWATER, FLOWING_CINDER_PEPPER_FIREWATER)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    public static final RegistryObject<FluidType> SCULK_ABSINTHE_FLUID_TYPE =
            FLUID_TYPES.register("sculk_absinthe_type", () -> new AlcoholFluidType(0xFF0E6B6E));
    public static final RegistryObject<FlowingFluid> SCULK_ABSINTHE =
            FLUIDS.register("sculk_absinthe", () -> new ForgeFlowingFluid.Source(CBFluids.SCULK_ABSINTHE_PROPERTIES));
    public static final RegistryObject<FlowingFluid> FLOWING_SCULK_ABSINTHE =
            FLUIDS.register("flowing_sculk_absinthe", () -> new ForgeFlowingFluid.Flowing(CBFluids.SCULK_ABSINTHE_PROPERTIES));
    public static final ForgeFlowingFluid.Properties SCULK_ABSINTHE_PROPERTIES =
            new ForgeFlowingFluid.Properties(SCULK_ABSINTHE_FLUID_TYPE, SCULK_ABSINTHE, FLOWING_SCULK_ABSINTHE)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    public static final RegistryObject<FluidType> MINER_GROG_FLUID_TYPE =
            FLUID_TYPES.register("miner_grog_type", () -> new AlcoholFluidType(0xFF9E5322));
    public static final RegistryObject<FlowingFluid> MINER_GROG =
            FLUIDS.register("miner_grog", () -> new ForgeFlowingFluid.Source(CBFluids.MINER_GROG_PROPERTIES));
    public static final RegistryObject<FlowingFluid> FLOWING_MINER_GROG =
            FLUIDS.register("flowing_miner_grog", () -> new ForgeFlowingFluid.Flowing(CBFluids.MINER_GROG_PROPERTIES));
    public static final ForgeFlowingFluid.Properties MINER_GROG_PROPERTIES =
            new ForgeFlowingFluid.Properties(MINER_GROG_FLUID_TYPE, MINER_GROG, FLOWING_MINER_GROG)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    // --- v1.1 shared/signature brews ----------------------------------

    public static final RegistryObject<FluidType> STALACTITE_SPRING_WHITE_FLUID_TYPE =
            FLUID_TYPES.register("stalactite_spring_white_type", () -> new AlcoholFluidType(0xFFB8D5DE));
    public static final RegistryObject<FlowingFluid> STALACTITE_SPRING_WHITE =
            FLUIDS.register("stalactite_spring_white", () -> new ForgeFlowingFluid.Source(CBFluids.STALACTITE_SPRING_WHITE_PROPERTIES));
    public static final RegistryObject<FlowingFluid> FLOWING_STALACTITE_SPRING_WHITE =
            FLUIDS.register("flowing_stalactite_spring_white", () -> new ForgeFlowingFluid.Flowing(CBFluids.STALACTITE_SPRING_WHITE_PROPERTIES));
    public static final ForgeFlowingFluid.Properties STALACTITE_SPRING_WHITE_PROPERTIES =
            new ForgeFlowingFluid.Properties(STALACTITE_SPRING_WHITE_FLUID_TYPE, STALACTITE_SPRING_WHITE, FLOWING_STALACTITE_SPRING_WHITE)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    public static final RegistryObject<FluidType> MOSSY_COPPER_STOUT_FLUID_TYPE =
            FLUID_TYPES.register("mossy_copper_stout_type", () -> new AlcoholFluidType(0xFF6E6A3D));
    public static final RegistryObject<FlowingFluid> MOSSY_COPPER_STOUT =
            FLUIDS.register("mossy_copper_stout", () -> new ForgeFlowingFluid.Source(CBFluids.MOSSY_COPPER_STOUT_PROPERTIES));
    public static final RegistryObject<FlowingFluid> FLOWING_MOSSY_COPPER_STOUT =
            FLUIDS.register("flowing_mossy_copper_stout", () -> new ForgeFlowingFluid.Flowing(CBFluids.MOSSY_COPPER_STOUT_PROPERTIES));
    public static final ForgeFlowingFluid.Properties MOSSY_COPPER_STOUT_PROPERTIES =
            new ForgeFlowingFluid.Properties(MOSSY_COPPER_STOUT_FLUID_TYPE, MOSSY_COPPER_STOUT, FLOWING_MOSSY_COPPER_STOUT)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    // --- v1.2 Cavern Izakaya & Wasabi Cellar brews ---------------------

    /** 洞窟清酒 - pale, clear rice sake brewed with cave wasabi. */
    public static final RegistryObject<FluidType> CAVERN_SAKE_FLUID_TYPE =
            FLUID_TYPES.register("cavern_sake_type", () -> new AlcoholFluidType(0xFFD4E0CE));
    public static final RegistryObject<FlowingFluid> CAVERN_SAKE =
            FLUIDS.register("cavern_sake", () -> new ForgeFlowingFluid.Source(CBFluids.CAVERN_SAKE_PROPERTIES));
    public static final RegistryObject<FlowingFluid> FLOWING_CAVERN_SAKE =
            FLUIDS.register("flowing_cavern_sake", () -> new ForgeFlowingFluid.Flowing(CBFluids.CAVERN_SAKE_PROPERTIES));
    public static final ForgeFlowingFluid.Properties CAVERN_SAKE_PROPERTIES =
            new ForgeFlowingFluid.Properties(CAVERN_SAKE_FLUID_TYPE, CAVERN_SAKE, FLOWING_CAVERN_SAKE)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    /** 山葵姜汁艾尔 - green, prickly wasabi-ginger ale. */
    public static final RegistryObject<FluidType> WASABI_GINGER_ALE_FLUID_TYPE =
            FLUID_TYPES.register("wasabi_ginger_ale_type", () -> new AlcoholFluidType(0xFFA2BE86));
    public static final RegistryObject<FlowingFluid> WASABI_GINGER_ALE =
            FLUIDS.register("wasabi_ginger_ale", () -> new ForgeFlowingFluid.Source(CBFluids.WASABI_GINGER_ALE_PROPERTIES));
    public static final RegistryObject<FlowingFluid> FLOWING_WASABI_GINGER_ALE =
            FLUIDS.register("flowing_wasabi_ginger_ale", () -> new ForgeFlowingFluid.Flowing(CBFluids.WASABI_GINGER_ALE_PROPERTIES));
    public static final ForgeFlowingFluid.Properties WASABI_GINGER_ALE_PROPERTIES =
            new ForgeFlowingFluid.Properties(WASABI_GINGER_ALE_FLUID_TYPE, WASABI_GINGER_ALE, FLOWING_WASABI_GINGER_ALE)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    /** 琥珀孢光利口酒 - warm amber spore-blossom liqueur. */
    public static final RegistryObject<FluidType> AMBER_SPORE_LIQUEUR_FLUID_TYPE =
            FLUID_TYPES.register("amber_spore_liqueur_type", () -> new AlcoholFluidType(0xFFD4A27C));
    public static final RegistryObject<FlowingFluid> AMBER_SPORE_LIQUEUR =
            FLUIDS.register("amber_spore_liqueur", () -> new ForgeFlowingFluid.Source(CBFluids.AMBER_SPORE_LIQUEUR_PROPERTIES));
    public static final RegistryObject<FlowingFluid> FLOWING_AMBER_SPORE_LIQUEUR =
            FLUIDS.register("flowing_amber_spore_liqueur", () -> new ForgeFlowingFluid.Flowing(CBFluids.AMBER_SPORE_LIQUEUR_PROPERTIES));
    public static final ForgeFlowingFluid.Properties AMBER_SPORE_LIQUEUR_PROPERTIES =
            new ForgeFlowingFluid.Properties(AMBER_SPORE_LIQUEUR_FLUID_TYPE, AMBER_SPORE_LIQUEUR, FLOWING_AMBER_SPORE_LIQUEUR)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    // ------------------------------------------------------------------
    // Cheese Fluids (2)
    // ------------------------------------------------------------------

    public static final RegistryObject<FluidType> SCULK_CHEESE_FLUID_TYPE =
            FLUID_TYPES.register("sculk_cheese_fluid_type", () -> new AlcoholFluidType(0xFF287A7C));
    public static final RegistryObject<FlowingFluid> SCULK_CHEESE_FLUID =
            FLUIDS.register("sculk_cheese_fluid", () -> new ForgeFlowingFluid.Source(CBFluids.SCULK_CHEESE_FLUID_PROPERTIES));
    public static final RegistryObject<FlowingFluid> FLOWING_SCULK_CHEESE_FLUID =
            FLUIDS.register("flowing_sculk_cheese_fluid", () -> new ForgeFlowingFluid.Flowing(CBFluids.SCULK_CHEESE_FLUID_PROPERTIES));
    public static final ForgeFlowingFluid.Properties SCULK_CHEESE_FLUID_PROPERTIES =
            new ForgeFlowingFluid.Properties(SCULK_CHEESE_FLUID_TYPE, SCULK_CHEESE_FLUID, FLOWING_SCULK_CHEESE_FLUID)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    public static final RegistryObject<FluidType> AMBER_CHEESE_FLUID_TYPE =
            FLUID_TYPES.register("amber_cheese_fluid_type", () -> new AlcoholFluidType(0xFFE5A93B));
    public static final RegistryObject<FlowingFluid> AMBER_CHEESE_FLUID =
            FLUIDS.register("amber_cheese_fluid", () -> new ForgeFlowingFluid.Source(CBFluids.AMBER_CHEESE_FLUID_PROPERTIES));
    public static final RegistryObject<FlowingFluid> FLOWING_AMBER_CHEESE_FLUID =
            FLUIDS.register("flowing_amber_cheese_fluid", () -> new ForgeFlowingFluid.Flowing(CBFluids.AMBER_CHEESE_FLUID_PROPERTIES));
    public static final ForgeFlowingFluid.Properties AMBER_CHEESE_FLUID_PROPERTIES =
            new ForgeFlowingFluid.Properties(AMBER_CHEESE_FLUID_TYPE, AMBER_CHEESE_FLUID, FLOWING_AMBER_CHEESE_FLUID)
                    .levelDecreasePerBlock(2)
                    .slopeFindDistance(2);

    private CBFluids() {
    }
}
