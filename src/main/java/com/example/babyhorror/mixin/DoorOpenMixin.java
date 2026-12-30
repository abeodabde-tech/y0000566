package com.example.babyhorror.mixin;

import com.example.babyhorror.ChapterManager;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DoorBlock.class)
public class DoorOpenMixin {
    @Inject(method = "useItemOn", at = @At("HEAD"), cancellable = true)
    private void onUse(BlockState state, Player player, InteractionHand hand,
            Level level, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        // Safe zone message + dimension teleport when the door is opened.
        ChapterManager.markSafeZone(player instanceof net.minecraft.server.level.ServerPlayer ? (net.minecraft.server.level.ServerPlayer) player : null);
        if (player instanceof net.minecraft.server.level.ServerPlayer serverPlayer) {
            ChapterManager.triggerDimensionTeleport(serverPlayer);
        }
    }
}
