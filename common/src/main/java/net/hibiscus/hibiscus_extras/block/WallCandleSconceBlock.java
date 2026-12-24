package net.hibiscus.hibiscus_extras.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;

public class WallCandleSconceBlock extends CandleSconceBlock {
    public WallCandleSconceBlock(Properties properties) {
        super(properties);
    }

    protected boolean canBeReplaced(BlockState state, BlockPlaceContext useContext) {
        return !useContext.isSecondaryUseActive() && useContext.getItemInHand().getItem() == this.asItem() && (Integer)state.getValue(CANDLES) < MAX_CANDLES ? true : super.canBeReplaced(state, useContext);
    }

    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState blockstate = context.getLevel().getBlockState(context.getClickedPos());
        if (blockstate.is(this)) {
            return (BlockState)blockstate.cycle(CANDLES);
        } else {
            Direction[] directions = context.getNearestLookingDirections();

            for(Direction direction : directions) {
                if (direction.getAxis().isHorizontal() && blockstate.canSurvive(context.getLevel(), context.getClickedPos())) {
                    FluidState fluidstate = context.getLevel().getFluidState(context.getClickedPos());
                    boolean flag = fluidstate.getType() == Fluids.WATER;
                    return (BlockState)super.getStateForPlacement(context).setValue(WATERLOGGED, flag).setValue(FACING, direction.getOpposite());
                }
            }
        }

        return null;
    }

    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return switch (state.getValue(FACING)) {
            case SOUTH -> Block.canSupportCenter(level, pos.north(), state.getValue(FACING));
            case EAST -> Block.canSupportCenter(level, pos.west(), state.getValue(FACING));
            case WEST -> Block.canSupportCenter(level, pos.east(), state.getValue(FACING));
            case NORTH -> Block.canSupportCenter(level, pos.south(), state.getValue(FACING));
            default -> false;
        };
    }

    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if ((Boolean)state.getValue(WATERLOGGED)) {
            level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }

        return direction == state.getValue(FACING).getOpposite() && !this.canSurvive(state, level, pos) ? Blocks.AIR.defaultBlockState() : super.updateShape(state, direction, neighborState, level, pos, neighborPos);
    }

}
