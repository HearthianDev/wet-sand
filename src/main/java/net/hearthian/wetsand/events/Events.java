package net.hearthian.wetsand.events;

import com.google.common.base.Suppliers;
import com.google.common.collect.BiMap;
import com.google.common.collect.ImmutableBiMap;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.hearthian.wetsand.blocks.Wettable;
import net.hearthian.wetsand.utils.BrushableBlockEntityAccessor;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BrushableBlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.Optional;
import java.util.function.Supplier;

import static net.hearthian.wetsand.utils.initializer.*;

public class Events {
    // TODO: mve this supplier to new Slimeable interface
    static Supplier<BiMap<Object, Object>> SLIMED_CONCRETE_POWDER_EQUIVALENCE = Suppliers.memoize(() -> ImmutableBiMap.builder()
            .put(Blocks.BLACK_CONCRETE_POWDER, SLIMED_BLACK_CONCRETE_POWDER)
            .put(Blocks.BLUE_CONCRETE_POWDER, SLIMED_BLUE_CONCRETE_POWDER)
            .put(Blocks.BROWN_CONCRETE_POWDER, SLIMED_BROWN_CONCRETE_POWDER)
            .put(Blocks.CYAN_CONCRETE_POWDER, SLIMED_CYAN_CONCRETE_POWDER)
            .put(Blocks.GRAY_CONCRETE_POWDER, SLIMED_GRAY_CONCRETE_POWDER)
            .put(Blocks.GREEN_CONCRETE_POWDER, SLIMED_GREEN_CONCRETE_POWDER)
            .put(Blocks.LIGHT_BLUE_CONCRETE_POWDER, SLIMED_LIGHT_BLUE_CONCRETE_POWDER)
            .put(Blocks.LIGHT_GRAY_CONCRETE_POWDER, SLIMED_LIGHT_GRAY_CONCRETE_POWDER)
            .put(Blocks.LIME_CONCRETE_POWDER, SLIMED_LIME_CONCRETE_POWDER)
            .put(Blocks.MAGENTA_CONCRETE_POWDER, SLIMED_MAGENTA_CONCRETE_POWDER)
            .put(Blocks.ORANGE_CONCRETE_POWDER, SLIMED_ORANGE_CONCRETE_POWDER)
            .put(Blocks.PINK_CONCRETE_POWDER, SLIMED_PINK_CONCRETE_POWDER)
            .put(Blocks.PURPLE_CONCRETE_POWDER, SLIMED_PURPLE_CONCRETE_POWDER)
            .put(Blocks.RED_CONCRETE_POWDER, SLIMED_RED_CONCRETE_POWDER)
            .put(Blocks.WHITE_CONCRETE_POWDER, SLIMED_WHITE_CONCRETE_POWDER)
            .put(Blocks.YELLOW_CONCRETE_POWDER, SLIMED_YELLOW_CONCRETE_POWDER)
            .build()
    );

    private static void handleDeslime(BlockState blockState, World level, PlayerEntity player, Hand hand, BlockHitResult blockHit) {
        if (level instanceof ServerWorld serverLevel) {
            BlockPos pos = blockHit.getBlockPos();
            BlockEntity entity = serverLevel.getBlockEntity(pos);

            //TODO: make this line updates the concrete powder next to water to make it concrete when deslimed
            serverLevel.setBlockState(pos, blockState);

            // TODO: fix
//            if (!player.isCreative()) {
//                player.getStackInHand(hand).hurtAndBreak(1, player, hand.asEquipmentSlot());
//            }

            serverLevel.playSound(null, pos, SoundEvents.ITEM_SHOVEL_FLATTEN, SoundCategory.BLOCKS, 1.0f, 1.0f);
            serverLevel.spawnParticles(ParticleTypes.WAX_OFF, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() - 0.1, 5, 0.25, 0.25, 0, 0.25);
            serverLevel.spawnParticles(ParticleTypes.WAX_OFF, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 1.1, 5, 0.25, 0.25, 0, 0.25);

            serverLevel.spawnParticles(ParticleTypes.WAX_OFF, pos.getX() + 0.5, pos.getY() - 0.1, pos.getZ() + 0.5, 5, 0.25, 0, 0.25, 0.25);
            serverLevel.spawnParticles(ParticleTypes.WAX_OFF, pos.getX() + 0.5, pos.getY() + 1.1, pos.getZ() + 0.5, 5, 0.25, 0, 0.25, 0.25);

            serverLevel.spawnParticles(ParticleTypes.WAX_OFF, pos.getX() - 0.1, pos.getY() + 0.5, pos.getZ() + 0.5, 5, 0, 0.25, 0.25, 0.25);
            serverLevel.spawnParticles(ParticleTypes.WAX_OFF, pos.getX() + 1.1, pos.getY() + 0.5, pos.getZ() + 0.5, 5, 0, 0.25, 0.25, 0.25);

            if (entity instanceof BrushableBlockEntity BrushableBlockEntity) {
                BlockEntity entity2 = serverLevel.getBlockEntity(pos);
                if (entity2 instanceof BrushableBlockEntity brushableBlockEntity2) {
                    ((BrushableBlockEntityAccessor) brushableBlockEntity2).wet_sand$setItem(BrushableBlockEntity.getItem());
                }
            }
        } else {
            player.swingHand(hand);
        }
    }

    private static void setBlockResult(BlockState blockState, ServerWorld level, PlayerEntity player, BlockHitResult blockHit, boolean returnBottle) {
        if (!level.isClient()) {
            BlockPos pos = blockHit.getBlockPos();
            BlockEntity entity = level.getBlockEntity(pos);

            if (!player.isCreative()) {
                player.getMainHandStack().decrement(1);
            }

            if (returnBottle) {
                player.giveItemStack(Items.POTION.getDefaultStack());
                level.playSound(null, pos, SoundEvents.ITEM_BOTTLE_FILL, SoundCategory.BLOCKS, 1.0F, 1.0F);
            }
            else {
                level.playSound(null, pos, SoundEvents.BLOCK_SLIME_BLOCK_PLACE, SoundCategory.BLOCKS, 1.0F, 1.0F);
                level.spawnParticles(ParticleTypes.ITEM_SLIME, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 30, 0.1, 0.3, 0.1, 0);
            }
            level.setBlockState(pos, blockState);

            if (entity instanceof BrushableBlockEntity BrushableBlockEntity) {
                BlockEntity entity2 = level.getBlockEntity(pos);
                if (entity2 instanceof BrushableBlockEntity brushableBlockEntity2) {
                    ((BrushableBlockEntityAccessor) brushableBlockEntity2).wet_sand$setItem(BrushableBlockEntity.getItem());
                }
            }
        }
    }

    // Only driable blocks can be dried
    public static void registerDry() {
        UseBlockCallback.EVENT.register((player, world, hand, blockHit) -> {
            BlockState state = world.getBlockState(blockHit.getBlockPos());

            if (!player.isSpectator() && world instanceof ServerWorld serverWorld && state.isIn(DriableTag)) {
                if (player.getStackInHand(hand).isOf(Items.GLASS_BOTTLE) && state.getBlock() instanceof Wettable wettableBlock) {
                    wettableBlock.getDecreasedHumidityState(state).ifPresent(blockState -> setBlockResult(blockState, serverWorld, player, blockHit, true));
                }
            }

            return ActionResult.PASS;
        });
    }

    // Only wettable blocks can be slimed
    public static void registerSlime() {
        UseBlockCallback.EVENT.register((player, level, hand, blockHit) -> {
            BlockState state = level.getBlockState(blockHit.getBlockPos());

            if (!player.isSpectator() && level instanceof ServerWorld serverLevel && (state.isIn(WettableTag) || state.isIn(ConcretePowderTag))) {
                if (player.getStackInHand(hand).isOf(Items.SLIME_BALL)) {
                    if (state.isIn(ConcretePowderTag)) {
                        Optional.ofNullable((Block)(SLIMED_CONCRETE_POWDER_EQUIVALENCE.get()).get(state.getBlock()))
                                .map((block) -> block.getStateWithProperties(state))
                                .ifPresent(blockState -> setBlockResult(blockState, serverLevel, player, blockHit, false));
                    }
                    if (state.getBlock() instanceof Wettable wettableBlock) {
                        wettableBlock.getSlimedState(state).ifPresent(blockState -> setBlockResult(blockState, serverLevel, player, blockHit, false));
                    }
                }
            }

            return ActionResult.PASS;
        });
    }

    // Trigger unslimed on suspicious sand
    public static void registerUnslime() {
        UseBlockCallback.EVENT.register((player, level, hand, blockHit) -> {
            BlockState state = level.getBlockState(blockHit.getBlockPos());

            if (!player.isSpectator() && state.isIn(SlimedTag)) {
                if (player.getStackInHand(hand).isIn(ItemTags.SHOVELS)) {
                    if (state.isIn(ConcretePowderSlimedTag)) {
                        Optional.ofNullable((Block)(SLIMED_CONCRETE_POWDER_EQUIVALENCE.get().inverse()).get(state.getBlock()))
                                .map((block) -> block.getStateWithProperties(state))
                                .ifPresent(blockState -> handleDeslime(blockState, level, player, hand, blockHit));
                    }
                    if (state.getBlock() instanceof Wettable wettableBlock) {
                        wettableBlock.getUnslimedState(state).ifPresent(blockState -> handleDeslime(blockState, level, player, hand, blockHit));
                    }
                }
            }

            return ActionResult.PASS;
        });
    }
}
