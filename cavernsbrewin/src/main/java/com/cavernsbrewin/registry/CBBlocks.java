package com.cavernsbrewin.registry;

import com.cavernsbrewin.CavernsBrewin;
import com.cavernsbrewin.block.TavernDecorBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MaterialColor;
import net.minecraft.world.level.material.Material;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import umpaz.brewinandchewin.common.block.CheeseWheelBlock;
import umpaz.brewinandchewin.common.block.UnripeCheeseWheelBlock;

/**
 * All blocks registered by Cavern's Brewin'.
 * <p>
 * Uses Brewin' And Chewin's native {@link CheeseWheelBlock} and
 * {@link UnripeCheeseWheelBlock} so aging, knife-slicing, and tooltips work seamlessly.
 */
public class CBBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, CavernsBrewin.MODID);

    /** A ripe wheel of sculk-veined cheese - slice with a knife for wedges. */
    public static final RegistryObject<Block> SCULK_CHEESE_WHEEL = BLOCKS.register("sculk_cheese_wheel",
            () -> new CheeseWheelBlock(CBItems.SCULK_CHEESE_WEDGE, BlockBehaviour.Properties.copy(Blocks.CAKE)));

    /** An unripe wheel of sculk cheese that ages into {@link #SCULK_CHEESE_WHEEL}. */
    public static final RegistryObject<Block> UNRIPE_SCULK_CHEESE_WHEEL = BLOCKS.register("unripe_sculk_cheese_wheel",
            () -> new UnripeCheeseWheelBlock(CBBlocks.SCULK_CHEESE_WHEEL, BlockBehaviour.Properties.copy(Blocks.CAKE)));

    /** A ripe wheel of amber-cap-infused cheese - slice with a knife for wedges. */
    public static final RegistryObject<Block> AMBER_CHEESE_WHEEL = BLOCKS.register("amber_cheese_wheel",
            () -> new CheeseWheelBlock(CBItems.AMBER_CHEESE_WEDGE, BlockBehaviour.Properties.copy(Blocks.CAKE)));

    /** An unripe wheel of amber cheese that ages into {@link #AMBER_CHEESE_WHEEL}. */
    public static final RegistryObject<Block> UNRIPE_AMBER_CHEESE_WHEEL = BLOCKS.register("unripe_amber_cheese_wheel",
            () -> new UnripeCheeseWheelBlock(CBBlocks.AMBER_CHEESE_WHEEL, BlockBehaviour.Properties.copy(Blocks.CAKE)));

    /** Cozy tavern decor: a wooden rack hung with empty tankards. */
    public static final RegistryObject<Block> TAVERN_TANKARD_RACK = BLOCKS.register("tavern_tankard_rack",
            () -> new TavernDecorBlock(TavernDecorBlock.box(1, 0, 3, 15, 12, 13),
                    BlockBehaviour.Properties.of(Material.WOOD, MaterialColor.WOOD)
                            .strength(1.5F)
                            .sound(SoundType.WOOD)
                            .noOcclusion()));

    /** Cozy tavern decor: iron-banded wine casks stacked on a wooden stand. */
    public static final RegistryObject<Block> STACKED_WINE_CASKS = BLOCKS.register("stacked_wine_casks",
            () -> new TavernDecorBlock(TavernDecorBlock.box(1, 0, 1, 15, 14, 15),
                    BlockBehaviour.Properties.of(Material.WOOD, MaterialColor.WOOD)
                            .strength(2.0F)
                            .sound(SoundType.WOOD)
                            .noOcclusion()));

    private CBBlocks() {
    }
}
