package com.cavernsbrewin.block;

import com.cavernsdelight.block.BlockShapeCodec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * A purely decorative, horizontally facing tavern prop (tankard racks, stacked casks, ...).
 * <p>
 * The block is authored against {@code facing=north}: the shape handed to the constructor is used
 * verbatim for {@code north} and quarter-turn rotated (clockwise, seen from above) for the other
 * three facings. Because {@link HorizontalDirectionalBlock} already ships the {@code FACING}
 * property plus the {@code rotate}/{@code mirror} behaviour, the only things added here are
 * player-relative placement and the per-facing {@link VoxelShape}.
 */
public class TavernDecorBlock extends HorizontalDirectionalBlock {
    public static final MapCodec<TavernDecorBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            BlockShapeCodec.CODEC.fieldOf("shape").forGetter(block -> block.shapeNorth),
            propertiesCodec()
    ).apply(instance, TavernDecorBlock::new));

    @Override
    protected MapCodec<TavernDecorBlock> codec() {
        return CODEC;
    }

    /** Shape used when {@code facing=north} (the reference orientation). */
    private final VoxelShape shapeNorth;
    /** {@link #shapeNorth} rotated 90&deg; clockwise. */
    private final VoxelShape shapeEast;
    /** {@link #shapeNorth} rotated 180&deg;. */
    private final VoxelShape shapeSouth;
    /** {@link #shapeNorth} rotated 270&deg; clockwise. */
    private final VoxelShape shapeWest;

    /**
     * @param northFacingShape the block outline as authored for {@code facing=north}
     * @param properties       block properties (the caller is expected to pass
     *                         {@code noOcclusion()} and a wooden sound type)
     */
    public TavernDecorBlock(VoxelShape northFacingShape, Properties properties) {
        super(properties);
        this.shapeNorth = northFacingShape;
        this.shapeEast = rotateQuarterTurns(northFacingShape, 1);
        this.shapeSouth = rotateQuarterTurns(northFacingShape, 2);
        this.shapeWest = rotateQuarterTurns(northFacingShape, 3);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    /**
     * Pixel-space shape helper, mirroring {@link Block#box} which is only {@code protected}.
     * Lets registry code in {@code com.cavernsbrewin.registry} declare shapes as
     * {@code TavernDecorBlock.box(1, 0, 3, 15, 12, 13)}.
     */
    public static VoxelShape box(double minX, double minY, double minZ,
            double maxX, double maxY, double maxZ) {
        return Block.box(minX, minY, minZ, maxX, maxY, maxZ);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        // Facing the player (i.e. the front of the prop looks at whoever placed it).
        return this.defaultBlockState()
                .setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos,
            CollisionContext context) {
        switch (state.getValue(FACING)) {
            case EAST:
                return this.shapeEast;
            case SOUTH:
                return this.shapeSouth;
            case WEST:
                return this.shapeWest;
            case NORTH:
            default:
                return this.shapeNorth;
        }
    }

    // ------------------------------------------------------------------------------------------
    // Shape rotation helpers
    // ------------------------------------------------------------------------------------------

    /**
     * Rotates a block-local (0..1 unit cube) shape clockwise around the Y axis.
     *
     * @param shape           the reference shape
     * @param quarterTurns    clockwise quarter turns (0..3)
     */
    private static VoxelShape rotateQuarterTurns(VoxelShape shape, int quarterTurns) {
        int turns = Math.floorMod(quarterTurns, 4);
        if (turns == 0) {
            return shape;
        }
        VoxelShape rotated = Shapes.empty();
        for (AABB box : shape.toAabbs()) {
            rotated = Shapes.or(rotated, Shapes.create(rotateBox(box, turns)));
        }
        return rotated;
    }

    /**
     * Rotates a single axis-aligned box clockwise around the Y axis.
     * One clockwise quarter turn maps {@code (x, z)} to {@code (1 - z, x)}.
     */
    private static AABB rotateBox(AABB box, int quarterTurns) {
        AABB result = box;
        for (int i = 0; i < quarterTurns; i++) {
            double minX = 1.0D - result.maxZ;
            double maxX = 1.0D - result.minZ;
            result = new AABB(minX, result.minY, result.minX, maxX, result.maxY, result.maxX);
        }
        return result;
    }
}
