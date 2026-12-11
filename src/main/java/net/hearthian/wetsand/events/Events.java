package net.hearthian.wetsand.events;

import com.google.common.base.Suppliers;
import com.google.common.collect.BiMap;
import com.google.common.collect.ImmutableBiMap;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.hearthian.wetsand.blocks.Wettable;
import net.hearthian.wetsand.utils.BrushableBlockEntityAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BrushableBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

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

    private static void handleDeslime(BlockState blockState, Level level, Player player, InteractionHand hand, BlockHitResult blockHit) {
        if (level instanceof ServerLevel serverLevel) {
            BlockPos pos = blockHit.getBlockPos();
            BlockEntity entity = level.getBlockEntity(pos);

            //TODO: make this line updates the concrete powder next to water to make it concrete when deslimed
            serverLevel.setBlockAndUpdate(pos, blockState);

            if (!player.isCreative()) {
                player.getItemInHand(hand).hurtAndBreak(1, player, hand.asEquipmentSlot());
            }

            serverLevel.playSound(null, pos, SoundEvents.SHOVEL_FLATTEN, SoundSource.BLOCKS, 1.0f, 1.0f);
            serverLevel.sendParticles(ParticleTypes.WAX_OFF, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() - 0.1, 5, 0.25, 0.25, 0, 0.25);
            serverLevel.sendParticles(ParticleTypes.WAX_OFF, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 1.1, 5, 0.25, 0.25, 0, 0.25);

            serverLevel.sendParticles(ParticleTypes.WAX_OFF, pos.getX() + 0.5, pos.getY() - 0.1, pos.getZ() + 0.5, 5, 0.25, 0, 0.25, 0.25);
            serverLevel.sendParticles(ParticleTypes.WAX_OFF, pos.getX() + 0.5, pos.getY() + 1.1, pos.getZ() + 0.5, 5, 0.25, 0, 0.25, 0.25);

            serverLevel.sendParticles(ParticleTypes.WAX_OFF, pos.getX() - 0.1, pos.getY() + 0.5, pos.getZ() + 0.5, 5, 0, 0.25, 0.25, 0.25);
            serverLevel.sendParticles(ParticleTypes.WAX_OFF, pos.getX() + 1.1, pos.getY() + 0.5, pos.getZ() + 0.5, 5, 0, 0.25, 0.25, 0.25);

            if (entity instanceof BrushableBlockEntity BrushableBlockEntity) {
                BlockEntity entity2 = serverLevel.getBlockEntity(pos);
                if (entity2 instanceof BrushableBlockEntity brushableBlockEntity2) {
                    ((BrushableBlockEntityAccessor) brushableBlockEntity2).wet_sand$setItem(BrushableBlockEntity.getItem());
                }
            }
        } else {
            player.swing(hand);
        }
    }

    private static void setBlockResult(BlockState blockState, ServerLevel level, Player player, BlockHitResult blockHit, boolean returnBottle) {
        if (!level.isClientSide()) {
            BlockPos pos = blockHit.getBlockPos();
            BlockEntity entity = level.getBlockEntity(pos);

            if (!player.isCreative()) {
                player.getMainHandItem().shrink(1);
            }

            if (returnBottle) {
                player.addItem(Items.POTION.getDefaultInstance());
                level.playSound(null, pos, SoundEvents.BOTTLE_FILL, SoundSource.BLOCKS, 1.0F, 1.0F);
            }
            else {
                level.playSound(null, pos, SoundEvents.SLIME_BLOCK_PLACE, SoundSource.BLOCKS, 1.0F, 1.0F);
                level.sendParticles(ParticleTypes.ITEM_SLIME, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 30, 0.1, 0.3, 0.1, 0);
            }
            level.setBlockAndUpdate(pos, blockState);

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

            if (!player.isSpectator() && world instanceof ServerLevel serverWorld && state.is(DriableTag)) {
                if (player.getItemInHand(hand).is(Items.GLASS_BOTTLE) && state.getBlock() instanceof Wettable wettableBlock) {
                    wettableBlock.getDecreasedHumidityState(state).ifPresent(blockState -> setBlockResult(blockState, serverWorld, player, blockHit, true));
                }
            }

            return InteractionResult.PASS;
        });
    }

    // Only wettable blocks can be slimed
    public static void registerSlime() {
        UseBlockCallback.EVENT.register((player, level, hand, blockHit) -> {
            BlockState state = level.getBlockState(blockHit.getBlockPos());

            if (!player.isSpectator() && level instanceof ServerLevel serverLevel && (state.is(WettableTag) || state.is(BlockTags.CONCRETE_POWDER))) {
                if (player.getItemInHand(hand).is(Items.SLIME_BALL)) {
                    if (state.is(BlockTags.CONCRETE_POWDER)) {
                        Optional.ofNullable((Block)(SLIMED_CONCRETE_POWDER_EQUIVALENCE.get()).get(state.getBlock()))
                                .map((block) -> block.withPropertiesOf(state))
                                .ifPresent(blockState -> setBlockResult(blockState, serverLevel, player, blockHit, false));
                    }
                    if (state.getBlock() instanceof Wettable wettableBlock) {
                        wettableBlock.getSlimedState(state).ifPresent(blockState -> setBlockResult(blockState, serverLevel, player, blockHit, false));
                    }
                }
            }

            return InteractionResult.PASS;
        });
    }

    // Trigger unslimed on suspicious sand
    public static void registerUnslime() {
        UseBlockCallback.EVENT.register((player, level, hand, blockHit) -> {
            BlockState state = level.getBlockState(blockHit.getBlockPos());

            if (!player.isSpectator() && state.is(SlimedTag)) {
                if (player.getItemInHand(hand).is(ItemTags.SHOVELS)) {
                    if (state.is(ConcretePowderSlimedTag)) {
                        Optional.ofNullable((Block)(SLIMED_CONCRETE_POWDER_EQUIVALENCE.get().inverse()).get(state.getBlock()))
                                .map((block) -> block.withPropertiesOf(state))
                                .ifPresent(blockState -> handleDeslime(blockState, level, player, hand, blockHit));
                    }
                    if (state.getBlock() instanceof Wettable wettableBlock) {
                        wettableBlock.getUnslimedState(state).ifPresent(blockState -> handleDeslime(blockState, level, player, hand, blockHit));
                    }
                }
            }

            return InteractionResult.PASS;
        });
    }
}
