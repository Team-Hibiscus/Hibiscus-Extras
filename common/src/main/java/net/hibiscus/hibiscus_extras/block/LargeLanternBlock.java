package net.hibiscus.hibiscus_extras.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;


public class LargeLanternBlock extends Block implements SimpleWaterloggedBlock {
    public static final MapCodec<net.minecraft.world.level.block.LanternBlock> CODEC = simpleCodec(net.minecraft.world.level.block.LanternBlock::new);
    public static final BooleanProperty WATERLOGGED;
    protected static final VoxelShape AABB;


    public MapCodec<net.minecraft.world.level.block.LanternBlock> codec() {
        return CODEC;
    }

    public LargeLanternBlock(BlockBehaviour.Properties properties) {
        super(properties);
        //this.registerDefaultState((BlockState)((BlockState)((BlockState)this.stateDefinition.any()).setValue(HANGING, false)).setValue(WATERLOGGED, false));
        this.registerDefaultState((BlockState)((BlockState)((BlockState)this.stateDefinition.any())).setValue(WATERLOGGED, false));
    }

    public BlockState getStateForPlacement(BlockPlaceContext context) {
        FluidState fluidstate = context.getLevel().getFluidState(context.getClickedPos());

        for(Direction direction : context.getNearestLookingDirections()) {
            BlockState blockstate = (BlockState)this.defaultBlockState();
            if (blockstate.canSurvive(context.getLevel(), context.getClickedPos())) {
                return (BlockState)blockstate.setValue(WATERLOGGED, fluidstate.getType() == Fluids.WATER);
            }

        }

        return null;
    }

    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return AABB;
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{WATERLOGGED});
    }

    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if ((Boolean)state.getValue(WATERLOGGED)) {
            level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }

        return super.updateShape(state, direction, neighborState, level, pos, neighborPos);
        //return getConnectedDirection(state).getOpposite() == direction && !state.canSurvive(level, pos) ? Blocks.AIR.defaultBlockState() : super.updateShape(state, direction, neighborState, level, pos, neighborPos);
    }

    protected FluidState getFluidState(BlockState state) {
        return (Boolean)state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    protected boolean isPathfindable(BlockState state, PathComputationType pathComputationType) {
        return false;
    }

    static {
        WATERLOGGED = BlockStateProperties.WATERLOGGED;
        AABB = Shapes.or(
                Block.box((double)2.0F, (double)0.0F, (double)2.0F, (double)14.0F, (double)2.0F, (double)14.0F),
                Block.box((double)3.0F, (double)2.0F, (double)3.0F, (double)13.0F, (double)10.0F, (double)13.0F),
                Block.box((double)2.0F, (double)10.0F, (double)2.0F, (double)14.0F, (double)12.0F, (double)14.0F),
                Block.box((double)4.0F, (double)12.0F, (double)4.0F, (double)12.0F, (double)14.0F, (double)12.0F));
    }
}
