package net.hibiscus.hibiscus_extras.item;

import net.hibiscus.hibiscus_extras.HibiscusExtras;
import net.hibiscus.hibiscus_extras.block.CandleSconceBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CandleBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

public class CandleSconceItem extends BlockItem {
    protected final Block wallBlock;
    protected final Block ceilingBlock;
    private final Direction attachmentDirection = Direction.DOWN;
    private final Direction attachmentDirectionCeiling = Direction.UP;

    public CandleSconceItem(Block block, Block wallBlock, Block ceilingBlock, Item.Properties properties) {
        super(block, properties);
        this.wallBlock = wallBlock;
        this.ceilingBlock = ceilingBlock;
    }

    protected boolean canPlace(LevelReader level, BlockState state, BlockPos pos) {
        return state.canSurvive(level, pos);
    }



    @Nullable
    protected BlockState getPlacementState(BlockPlaceContext context) {
        BlockState wallState = this.wallBlock.getStateForPlacement(context);
        BlockState ceilingState = this.ceilingBlock.getStateForPlacement(context);
        BlockState blockState2 = null;
        LevelReader levelReader = context.getLevel();
        BlockPos blockPos = context.getClickedPos();

        BlockState blockstate = context.getLevel().getBlockState(context.getClickedPos());

        if(blockstate.is(this.wallBlock)){
            return wallState;
        };
        if(blockstate.is(this.getBlock())){
            return this.getBlock().getStateForPlacement(context);
        };
        if(blockstate.is(this.ceilingBlock)){
            return ceilingState;
        };

        for(Direction direction : context.getNearestLookingDirections()) {
            BlockState blockState3;
            if(direction == this.attachmentDirection ) {
                blockState3 = this.getBlock().getStateForPlacement(context);
            }
            else if(direction == this.attachmentDirectionCeiling) {
                blockState3 = ceilingState;
            }
            else blockState3 = wallState;
            if (blockState3 != null && this.canPlace(levelReader, blockState3, blockPos)) {
                blockState2 = blockState3;
                break;
            }

        }

        return blockState2 != null && levelReader.isUnobstructed(blockState2, blockPos, CollisionContext.empty()) ? blockState2 : null;
    }

    public void registerBlocks(Map<Block, Item> blockToItemMap, Item item) {
        super.registerBlocks(blockToItemMap, item);
        blockToItemMap.put(this.wallBlock, item);
        blockToItemMap.put(this.ceilingBlock, item);
    }
}
