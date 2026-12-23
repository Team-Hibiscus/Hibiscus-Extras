package net.hibiscus.hibiscus_extras.block;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.function.ToIntFunction;

public class CandleSconceBlock extends AbstractCandleBlock {
    public static final int MAX_CANDLES = 3;
    public static final IntegerProperty CANDLES;
    public static final BooleanProperty LIT;
    public static final BooleanProperty WATERLOGGED;
    public static final ToIntFunction<BlockState> LIGHT_EMISSION;
    private static final Int2ObjectMap<List<Vec3>> PARTICLE_OFFSETS;
    private static final VoxelShape ONE_AABB;
    private static final VoxelShape TWO_AABB;
    private static final VoxelShape THREE_AABB;

    //AnvilBlock

    private static final DirectionProperty FACING;


    @Override
    protected MapCodec<? extends AbstractCandleBlock> codec() {
        return null;
    }



    public CandleSconceBlock(BlockBehaviour.Properties properties) {
        super(properties);
        this.registerDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateDefinition.any()).setValue(CANDLES, 1)).setValue(LIT, false)).setValue(WATERLOGGED, false).setValue(FACING, Direction.NORTH));
        //this.registerDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateDefinition.any()).setValue(CANDLES, 1)).setValue(LIT, false)));
    }

    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (stack.isEmpty() && player.getAbilities().mayBuild && (Boolean)state.getValue(LIT)) {
            extinguish(player, state, level, pos);
            return ItemInteractionResult.sidedSuccess(level.isClientSide);
        } else {
            return super.useItemOn(stack, state, level, pos, player, hand, hitResult);
        }
    }

    protected BlockState rotate(BlockState state, Rotation rotation) {
        return (BlockState)state.setValue(FACING, rotation.rotate((Direction)state.getValue(FACING)));
    }

    protected boolean canBeReplaced(BlockState state, BlockPlaceContext useContext) {
        return !useContext.isSecondaryUseActive() && useContext.getItemInHand().getItem() == this.asItem() && (Integer)state.getValue(CANDLES) < MAX_CANDLES ? true : super.canBeReplaced(state, useContext);
    }

    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState blockstate = context.getLevel().getBlockState(context.getClickedPos());
        if (blockstate.is(this)) {
            return (BlockState)blockstate.cycle(CANDLES).setValue(FACING, context.getHorizontalDirection());
        } else {
            FluidState fluidstate = context.getLevel().getFluidState(context.getClickedPos());
            boolean flag = fluidstate.getType() == Fluids.WATER;
            return (BlockState)super.getStateForPlacement(context).setValue(WATERLOGGED, flag).setValue(FACING, context.getHorizontalDirection());
        }
    }

    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if ((Boolean)state.getValue(WATERLOGGED)) {
            level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }

        return super.updateShape(state, direction, neighborState, level, pos, neighborPos);
    }

    protected FluidState getFluidState(BlockState state) {
        return (Boolean)state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    protected @NotNull VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        Direction direction = (Direction)state.getValue(FACING);
        return switch ((Integer) state.getValue(CANDLES)) {
            default -> ONE_AABB;
            case 2 -> TWO_AABB;
            case 3 -> THREE_AABB;
        };
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{CANDLES, LIT, WATERLOGGED, FACING});

    }

    public boolean placeLiquid(LevelAccessor level, BlockPos pos, BlockState state, FluidState fluidState) {
        if (!(Boolean)state.getValue(WATERLOGGED) && fluidState.getType() == Fluids.WATER) {
            BlockState blockstate = (BlockState)state.setValue(WATERLOGGED, true);
            if ((Boolean)state.getValue(LIT)) {
                extinguish((Player)null, blockstate, level, pos);
            } else {
                level.setBlock(pos, blockstate, 3);
            }

            level.scheduleTick(pos, fluidState.getType(), fluidState.getType().getTickDelay(level));
            return true;
        } else {
            return false;
        }
    }

    public static boolean canLight(BlockState state) {
        return state.is(BlockTags.CANDLES, (p_152810_) -> p_152810_.hasProperty(LIT) && p_152810_.hasProperty(WATERLOGGED)) && !(Boolean)state.getValue(LIT) && !(Boolean)state.getValue(WATERLOGGED);
    }

    protected Iterable<Vec3> getParticleOffsets(BlockState state) {
        return (Iterable)PARTICLE_OFFSETS.get((Integer)state.getValue(CANDLES));
    }

    protected boolean canBeLit(BlockState state) {
        return !(Boolean)state.getValue(WATERLOGGED) && super.canBeLit(state);
    }

    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return Block.canSupportCenter(level, pos.below(), Direction.UP);
    }

    static {
        FACING = HorizontalDirectionalBlock.FACING;
        CANDLES = BlockStateProperties.CANDLES;
        LIT = AbstractCandleBlock.LIT;
        WATERLOGGED = BlockStateProperties.WATERLOGGED;
        LIGHT_EMISSION = (p_152848_) -> (Boolean)p_152848_.getValue(LIT) ? 3 * (Integer)p_152848_.getValue(CANDLES) : 0;
        PARTICLE_OFFSETS = (Int2ObjectMap) Util.make(() -> {
            Int2ObjectMap<List<Vec3>> int2objectmap = new Int2ObjectOpenHashMap();
            int2objectmap.defaultReturnValue(ImmutableList.of());
            int2objectmap.put(1, ImmutableList.of(new Vec3((double)0.5F, (double)0.5F, (double)0.5F)));
            int2objectmap.put(2, ImmutableList.of(new Vec3((double)0.375F, 0.44, (double)0.5F), new Vec3((double)0.625F, (double)0.5F, 0.44)));
            int2objectmap.put(3, ImmutableList.of(new Vec3((double)0.5F, 0.313, (double)0.625F), new Vec3((double)0.375F, 0.44, (double)0.5F), new Vec3(0.56, (double)0.5F, 0.44)));
            int2objectmap.put(4, ImmutableList.of(new Vec3(0.44, 0.313, 0.56), new Vec3((double)0.625F, 0.44, 0.56), new Vec3((double)0.375F, 0.44, (double)0.375F), new Vec3(0.56, (double)0.5F, (double)0.375F)));
            return Int2ObjectMaps.unmodifiable(int2objectmap);
        });
        ONE_AABB = Block.box((double)7.0F, (double)0.0F, (double)7.0F, (double)9.0F, (double)6.0F, (double)9.0F);
        TWO_AABB = Block.box((double)5.0F, (double)0.0F, (double)6.0F, (double)11.0F, (double)6.0F, (double)9.0F);
        THREE_AABB = Block.box((double)5.0F, (double)0.0F, (double)6.0F, (double)10.0F, (double)6.0F, (double)11.0F);
    }
}
