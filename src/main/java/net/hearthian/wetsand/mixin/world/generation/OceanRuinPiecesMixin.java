package net.hearthian.wetsand.mixin.world.generation;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.structures.OceanRuinPieces;
import net.minecraft.world.level.levelgen.structure.templatesystem.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import static net.hearthian.wetsand.utils.initializer.SOAKED_SAND;
import static net.hearthian.wetsand.utils.initializer.SOAKED_SUSPICIOUS_SAND;

@Mixin(OceanRuinPieces.class)
public class OceanRuinPiecesMixin {
    @ModifyArg(method="archyRuleProcessor", at=@At(value="INVOKE", target="Lnet/minecraft/world/level/levelgen/structure/templatesystem/BlockMatchTest;<init>(Lnet/minecraft/world/level/block/Block;)V"), index=0)
    private static Block archyRuleProcessorMixin(Block block) {
        if (block.equals(Blocks.SAND)) {
            return SOAKED_SAND;
        }

        return block;
    }

    @ModifyArg(method="archyRuleProcessor", at=@At(value="INVOKE", target="Lnet/minecraft/world/level/levelgen/structure/templatesystem/ProcessorRule;<init>(Lnet/minecraft/world/level/levelgen/structure/templatesystem/RuleTest;Lnet/minecraft/world/level/levelgen/structure/templatesystem/RuleTest;Lnet/minecraft/world/level/levelgen/structure/templatesystem/PosRuleTest;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/levelgen/structure/templatesystem/rule/blockentity/RuleBlockEntityModifier;)V"), index=3)
    private static BlockState archyRuleProcessorMixin2(BlockState outputState) {
        if (outputState.getBlock().equals(Blocks.SUSPICIOUS_SAND)) {
            return SOAKED_SUSPICIOUS_SAND.defaultBlockState();
        }

        return outputState;
    }
}

