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

public class GiftBoxBlock extends Block {

    public static final VoxelShape SEALED_SHAPE = Shapes.box(0.0, 0.0, 0.0, 1.0, 0.875, 1.0);

    public static final VoxelShape OPEN_SHAPE = Shapes.box(0.0625, 0.0, 0.0625, 0.9375, 0.625, 0.9375);

    public GiftBoxBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return state.is(ModBlocks.GIFT_BOX_OPEN) ? OPEN_SHAPE : SEALED_SHAPE;
    }
}
