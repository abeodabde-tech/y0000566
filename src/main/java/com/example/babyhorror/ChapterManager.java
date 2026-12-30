package com.example.babyhorror;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;

/**
 * Story chapter progression and the Chapter 2 dimension twist.
 *
 * Chapters:
 *  INTRO      - Chapter 1: introduction, resource gathering, crafting the mop,
 *                early baby care stages.
 *  DIMENSIONS - Chapter 2: safe zone message, door open -> teleport to the
 *                bone dimension, baby transformation, chasing, elevator escape.
 *  CHAPTER3   - atmospheric title screen + events/puzzles.
 *  CHAPTER4   - final events, leading to one of several endings.
 */
public final class ChapterManager {
    public enum Chapter {
        INTRO, DIMENSIONS, CHAPTER3, CHAPTER4
    }

    public enum Ending {
        CONFRONT,      // player confronts the monster
        SURRENDER,     // player gives up / flees forever
        ESCAPE         // player escapes the dimension and walks away
    }

    private static Chapter current = Chapter.INTRO;
    private static Ending ending = null;
    private static boolean dimensionTriggered = false;
    private static boolean safeZone = false;
    private static boolean elevatorUsed = false;

    private ChapterManager() {}

    public static Chapter current() { return current; }

    public static void setChapter(Chapter c) { current = c; }

    public static void advanceTo(Chapter c) { current = c; }

    // --- Chapter 1 helpers -------------------------------------------------
    public static boolean isIntro() { return current == Chapter.INTRO; }

    // --- Safe Zone (Chapter 2, hide inside a house) -----------------------
    public static void markSafeZone(ServerPlayer player) {
        safeZone = true;
        player.displayClientMessage(Component.literal("Safe Zone"), true);
    }

    public static boolean isInSafeZone() { return safeZone; }

    // --- Dimension Twist (Chapter 2) ---------------------------------------
    public static void triggerDimensionTeleport(ServerPlayer player) {
        if (dimensionTriggered || current != Chapter.DIMENSIONS) return;
        dimensionTriggered = true;
        safeZone = false;
        setChapter(Chapter.CHAPTER3); // after escape, next chapter begins
        // Teleport happens via BoneDimension hook; messages here.
        player.displayClientMessage(Component.literal("You should not have left."), false);
    }

    public static boolean isDimensionTriggered() { return dimensionTriggered; }

    // --- Chapter 3 / 4 title screens ---------------------------------------
    public static void showChapter3Title(ServerPlayer player) {
        setChapter(Chapter.CHAPTER3);
        player.displayClientMessage(Component.literal("Chapter 3: The Crawling Dark"), false);
    }

    public static void showChapter4Title(ServerPlayer player) {
        setChapter(Chapter.CHAPTER4);
        player.displayClientMessage(Component.literal("Chapter 4: The Shedding"), false);
    }

    // --- Escape (elevator) -------------------------------------------------
    public static void useElevator(ServerPlayer player) {
        elevatorUsed = true;
        player.displayClientMessage(Component.literal("The elevator hums. The floor drops."), false);
    }

    public static boolean hasUsedElevator() { return elevatorUsed; }

    // --- Endings ------------------------------------------------------------
    public static void setEnding(Ending e) { ending = e; }

    public static Ending ending() { return ending; }
}
