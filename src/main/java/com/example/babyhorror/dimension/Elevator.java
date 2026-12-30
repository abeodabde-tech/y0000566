package com.example.babyhorror.dimension;

import com.example.babyhorror.ChapterManager;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

/**
 * The elevator escape: when a player interacts with the elevator block in the
 * bone dimension, it triggers the chapter transition (Chapter 3) and an ending
 * is recorded.
 */
public final class Elevator {
    private Elevator() {}

    public static void onUse(ServerPlayer player, ServerLevel level, BlockPos pos) {
        if (ChapterManager.current() == ChapterManager.Chapter.DIMENSIONS) {
            ChapterManager.useElevator(player);
            ChapterManager.setChapter(ChapterManager.Chapter.CHAPTER3);
            player.displayClientMessage(Component.translatable("babyhorror.esc.elevator"), false);
            player.getLevel().playSound(null, pos.getX(), pos.getY(), pos.getZ(),
                net.minecraft.sounds.SoundEvents.ELEVATOR_USE, net.minecraft.sounds.SoundSource.RESOURCE, 1.0f, 0.8f);
        }
    }
}
