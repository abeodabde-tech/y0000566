package com.example.babyhorror.dimension;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

/**
 * Handles the bone dimension transition and the baby-crying sequence.
 * The actual dimension (bone blocks + horror elements) is registered via a
 * custom dimension type; this class orchestrates the client-visible events.
 */
public final class BoneDimension {
    private BoneDimension() {}

    public static void enter(ServerPlayer player, ServerLevel level) {
        // Teleport the player to the bone dimension's entrance.
        player.teleportTo(level, new net.minecraft.core.BlockPos(0, 40, 0));
        player.displayClientMessage(net.minecraft.network.chat.Component.literal("Bone Dimension"), false);
    }

    /** Echoing baby cry: "Why did you leave me?" plus bone-cracking sounds. */
    public static void playCrySequence(ServerPlayer player) {
        player.getLevel().playSound(null, player.getX(), player.getY(), player.getZ(),
            com.example.babyhorror.SoundEvents.BABY_CRY, net.minecraft.sounds.SoundSource.HOSTILE, 1.5f, 0.7f);
        player.getLevel().playSound(null, player.getX(), player.getY(), player.getZ(),
            com.example.babyhorror.SoundEvents.BONE_CRACK, net.minecraft.sounds.SoundSource.CODEC, 1.0f, 0.5f);
    }
}
