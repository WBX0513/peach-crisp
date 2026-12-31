package net.ygreenmc.mods.peachcrisp.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import net.ygreenmc.mods.peachcrisp.block.ModBlocks;

/**
 * 桃酥礼盒方块。礼盒本体只有外形差异：封装时到 14/16 高，打开时只剩 10/16 高的盒身。
 * <p>
 * 形状完全由方块状态决定（封装/打开是两个方块 id），因此 codec 与碰撞箱天然一致。
 */
public class GiftBoxBlock extends Block {

    /** 封装状态：盒身 10 + 盒盖 4。 */
    public static final VoxelShape SEALED_SHAPE = Shapes.box(0.0, 0.0, 0.0, 1.0, 0.875, 1.0);
    /** 打开状态：只有盒身，且四周内缩 1px。 */
    public static final VoxelShape OPEN_SHAPE = Shapes.box(0.0625, 0.0, 0.0625, 0.9375, 0.625, 0.9375);

    public GiftBoxBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return state.is(ModBlocks.GIFT_BOX_OPEN) ? OPEN_SHAPE : SEALED_SHAPE;
    }
}
