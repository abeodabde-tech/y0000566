package com.example.babyhorror;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;

/**
 * Chapter 3 and Chapter 4 event orchestration.
 * Chapter 3 introduces a title screen, a puzzle ("the mirror") and escalating
 * creature encounters. Chapter 4 finalizes the lore and branches to endings.
 */
public final class ChapterEvents {
    private static final int CH3_DURATION_TICKS = 100 * 20 * 60; // 1 hour
    private static final int CH4_DURATION_TICKS = 60 * 20 * 60;  // 30 min

    private ChapterEvents() {}

    public static void onChapterStart(ServerPlayer player, ChapterManager.Chapter chapter) {
        switch (chapter) {
            case CHAPTER3 -> {
                ChapterManager.showChapter3Title(player);
                player.getLevel().playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.BLOCK_ANVIL_USE, net.minecraft.sounds.SoundSource.RESOURCE,
                    1.0f, 0.7f);
            }
            case CHAPTER4 -> {
                ChapterManager.showChapter4Title(player);
                player.getLevel().playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.BLOCK_ANVIL_USE, net.minecraft.sounds.SoundSource.RESOURCE,
                    1.0f, 0.6f);
            }
            default -> { }
        }
    }

    public static void onDiamondShedSkin(ServerPlayer player) {
        player.getLevel().playSound(null, player.getX(), player.getY(), player.getZ(),
            SoundEvents.PLAYER_BLOCK_HIT, net.minecraft.sounds.SoundSource.PLAYERS, 1.2f, 1.5f);
    }

    /**
     * Chapter 4 endings are resolved by the player's actions:
     *  - ESCAPE: player used elevator and survived.
     *  - CONFRONT: player reached the final room and did not flee.
     *  - SURRENDER: player entered a death/quit-while-scared state.
     * These are set by the game logic (e.g. KillEntity / elevator events).
     */
    public static void resolveEndings(ServerPlayer player) {
        if (ChapterManager.ending() != null) return;
        if (ChapterManager.hasUsedElevator()) {
            ChapterManager.setEnding(ChapterManager.Ending.ESCAPE);
        } else {
            // Default: final confrontation
            ChapterManager.setEnding(ChapterManager.Ending.CONFRONT);
        }
    }

    public static int chapterDurationTicked(ChapterManager.Chapter c) {
        return c == ChapterManager.Chapter.CHAPTER3 ? CH3_DURATION_TICKS : CH4_DURATION_TICKS;
    }
}
