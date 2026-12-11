package net.hearthian.wetsand.blocks;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.FallingBlockEntity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

import static net.hearthian.wetsand.utils.initializer.SuspiciousSlimedTag;

public class SoakedBrushableBlock extends WettableBrushableBlock implements Wettable {
    protected static final VoxelShape COLLISION_SHAPE = Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 14.0, 16.0);
    private final HumidityLevel humidityLevel;

    public SoakedBrushableBlock(HumidityLevel humidityLevel, Block baseBlock, SoundEvent brushingSound, SoundEvent brushingCompleteSound, Settings settings) {
        super(humidityLevel, baseBlock, brushingSound, brushingCompleteSound, settings);
        this.humidityLevel = humidityLevel;
    }

    public boolean hasRandomTicks(BlockState state) {
        return getDecreasedHumidityBlock(state.getBlock()).isPresent();
    }

    @Override
    public void onDestroyedOnLanding(World world, BlockPos pos, FallingBlockEntity fallingBlockEntity) {
        if (!fallingBlockEntity.getBlockState().isIn(SuspiciousSlimedTag)) {
            super.onDestroyedOnLanding(world, pos, fallingBlockEntity);
        }
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return COLLISION_SHAPE;
    }

    @Override
    public VoxelShape getSidesShape(BlockState state, BlockView world, BlockPos pos) {
        return VoxelShapes.fullCube();
    }

    @Override
    public VoxelShape getCameraCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return VoxelShapes.fullCube();
    }

    @Override
    public float getAmbientOcclusionLightLevel(BlockState state, BlockView world, BlockPos pos) {
        return 0.2F;
    }

    public HumidityLevel getHumidityLevel() {
        return humidityLevel;
    }
}
