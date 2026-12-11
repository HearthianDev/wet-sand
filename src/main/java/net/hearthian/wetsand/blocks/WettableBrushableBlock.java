package net.hearthian.wetsand.blocks;

import net.hearthian.wetsand.utils.BrushableBlockEntityAccessor;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BrushableBlockEntity;
import net.minecraft.entity.FallingBlockEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtOps;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;

import static net.hearthian.wetsand.utils.initializer.SuspiciousSlimedTag;

public class WettableBrushableBlock extends BrushableBlock implements Wettable {
    private final HumidityLevel humidityLevel;

    public WettableBrushableBlock(HumidityLevel humidityLevel, Block baseBlock, SoundEvent brushingSound, SoundEvent brushingCompleteSound, Settings settings) {
        super(baseBlock, settings, brushingSound, brushingCompleteSound);
        this.humidityLevel = humidityLevel;
    }

    public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        this.tickHumidity(state, world, pos);
    }

    public boolean hasRandomTicks(BlockState state) {
        return getIncreasedHumidityBlock(state.getBlock()).isPresent();
    }

    // TODO: fix
//    @Override
//    public void onLanding(final World level, final BlockPos pos, final BlockState state, final BlockState replacedBlock, final FallingBlockEntity entity) {
//        super.onLanding(level, pos, state, replacedBlock, entity);
//        if (state.isIn(SuspiciousSlimedTag)) {
//            BlockEntity be = level.getBlockEntity(pos);
//            entity.
//            CustomData data = entity.get(DataComponents.CUSTOM_DATA);
//
//            if (data != null && be instanceof BrushableBlockEntity brushableBlockEntity) {
//                data.copyTag().asCompound().ifPresent(compoundTag ->
//                        ((BrushableBlockEntityAccessor) brushableBlockEntity).wet_sand$setItem(ItemStack.CODEC.decode(NbtOps.INSTANCE, compoundTag).getOrThrow().getFirst())
//                );
//
//                level.setBlockState(pos, state);
//            }
//        }
//    }

    @Override
    public void onDestroyedOnLanding(World world, BlockPos pos, FallingBlockEntity entity) {
        if (!entity.getBlockState().isIn(SuspiciousSlimedTag)) {
            super.onDestroyedOnLanding(world, pos, entity);
        }

        // TODO: make the block drops with the inside item instead of breaking
        if (entity.getBlockState().isIn(SuspiciousSlimedTag)) {
            Vec3d centerOfEntity = entity.getBoundingBox().getCenter();
//            world.syncWorldEvent(2001, BlockPos.containing(centerOfEntity), Block.getRawIdFromState(entity.getBlockState()));
            world.emitGameEvent(entity, GameEvent.BLOCK_DESTROY, centerOfEntity);

            world.playSound(null, pos, SoundEvents.BLOCK_SUSPICIOUS_SAND_BREAK, SoundCategory.BLOCKS, 1.0F, 1.0F);
        }
    }

    @Override
    public void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        if (world.getBlockEntity(pos) instanceof BrushableBlockEntity brushableBlockEntity) {
            brushableBlockEntity.scheduledTick();
        }

        if (humidityLevel.ordinal() <= 1 && FallingBlock.canFallThrough(world.getBlockState(pos.down())) && pos.getY() >= world.getBottomY()) {
            FallingBlockEntity fallingBlockEntity = FallingBlockEntity.spawnFromBlock(world, pos, state);
            fallingBlockEntity.setDestroyedOnLanding();
        }
    }

    // TODO: fix
//    @Override
//    public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
//        BlockEntity be = world.getBlockEntity(pos);
//        if (be instanceof BrushableBlockEntity brushableBlockEntity) {
//            CustomData data = brushableBlockEntity.components().get(DataComponents.CUSTOM_DATA);
//
//            if (data != null && !data.isEmpty()) {
//                Optional<CompoundTag> tag = Objects.requireNonNull(data.copyTag().get("item")).asCompound();
//                tag.ifPresent(compoundTag -> ((BrushableBlockEntityAccessor) brushableBlockEntity).wet_sand$setItem(ItemStack.CODEC.decode(NbtOps.INSTANCE, compoundTag).getOrThrow().getFirst()));
//            }
//            brushableBlockEntity.checkReset(world);
//        }
//
//        if (humidityLevel.ordinal() <= 1 && FallingBlock.isFree(world.getBlockState(pos.down())) && pos.getY() >= world.getDimension().minY()) {
//            FallingBlockEntity fallingBlockEntity = FallingBlockEntity.fall(world, pos, state);
//            if (be instanceof BrushableBlockEntity brushableBlockEntity) {
//                ItemStack it = brushableBlockEntity.getItem();
//                if (!it.isEmpty()) {
//                    ItemStack.CODEC.encodeStart(NbtOps.INSTANCE, it).getOrThrow().asCompound().ifPresent(compound ->
//                            fallingBlockEntity.setComponent(DataComponents.CUSTOM_DATA, CustomData.of(compound))
//                    );
//                }
//            }
//            if (!fallingBlockEntity.getBlockState().isIn(SuspiciousSlimedTag)) {
//                fallingBlockEntity.discard();
//            }
//        }
//    }

    @Override
    public HumidityLevel getHumidityLevel() {
        return humidityLevel;
    }
}