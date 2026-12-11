package net.hearthian.wetsand.mixin.block;

import net.hearthian.wetsand.utils.BrushableBlockEntityAccessor;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.entity.BrushableBlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static net.hearthian.wetsand.utils.initializer.SuspiciousSlimedTag;

@Mixin(BrushableBlockEntity.class)
public class BrushableBlockEntityMixin extends BlockEntity implements BrushableBlockEntityAccessor {
    @Shadow
    private ItemStack item;

    public BrushableBlockEntityMixin(BlockPos pos, BlockState state) {
        super(BlockEntityType.BRUSHABLE_BLOCK, pos, state);
    }

    @Inject(method = "brush", at = @At(value = "HEAD"), cancellable = true)
    private void brushMixin(long worldTime, PlayerEntity player, Direction hitDirection, CallbackInfoReturnable<Boolean> cir) {
        Block block = this.getCachedState().getBlock();
        if (block.getDefaultState().isIn(SuspiciousSlimedTag)) {
            cir.setReturnValue(false);
        }
    }

    @Override
    public void wet_sand$setItem(ItemStack item) {
        this.item = item;
    }
}