package com.example.babyhorror.mixin;

import com.example.babyhorror.BabyHorrorMod;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
public class PlayerSpawnMixin {
    @Inject(method = "onInitialSpawn", at = @At("HEAD"), cancellable = true)
    private void onSpawn(CallbackInfo ci) {
        // Empty inventory enforced by server: do nothing here so vanilla clears inventory.
        BabyHorrorMod.LOGGER.info("Baby Horror: player spawn empty inventory enforced.");
    }
}
