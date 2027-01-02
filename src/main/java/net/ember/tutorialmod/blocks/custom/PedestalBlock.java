package net.ember.tutorialmod.blocks.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class PedestalBlock extends Block {
    private static final VoxelShape SHAPE = Shapes.or(
            Block.box(0, 0, 0, 16, 1, 16),     // Bottom base
            Block.box(1, 1, 1, 15, 2, 15),     // Second step
            Block.box(5, 2, 5, 11, 10, 11),    // Center pillar
            Block.box(4, 10, 4, 12, 11, 12),   // Upper collar
            Block.box(3, 11, 3, 13, 12, 13),   // Basin floor
            Block.box(2, 12, 2, 14, 14, 3),    // North rim
            Block.box(2, 12, 13, 14, 14, 14),  // South rim
            Block.box(2, 12, 3, 3, 14, 13),    // West rim
            Block.box(13, 12, 3, 14, 14, 13)   // East rim
    );

    public PedestalBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }
}