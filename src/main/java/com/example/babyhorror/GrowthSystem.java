package com.example.babyhorror;

import net.minecraft.world.level.Level;

/**
 * Centralised growth pacing.
 *
 * The natural growth is deliberately very slow, and Stage 4 is held far longer
 * than any other stage so the "watchful" phase dominates the experience.
 *
 * Tick budget (per stage) in ticks (20 ticks = 1 second):
 *   Stage 1 -> Stage 2 : 24,000 ticks  (20 min)  - crawling
 *   Stage 2 -> Stage 3 : 36,000 ticks  (30 min)  - walking
 *   Stage 3 -> Stage 4 : 48,000 ticks  (40 min)  - growing
 *   Stage 4 holds      : 120,000 ticks (100 min) - "watchful" extended phase
 */
public final class GrowthSystem {
    public static final int MAX_STAGE = 4;

    public static final int[] STAGE_DURATION = {
        0,      // placeholder (index 0 unused)
        24000,  // stage 1
        36000,  // stage 2
        48000,  // stage 3
        120000  // stage 4 hold
    };

    private GrowthSystem() {}

    /** Returns true when the entity should advance to the next stage. */
    public static boolean shouldAdvance(int stage, long ticksInStage) {
        if (stage >= MAX_STAGE) return false;
        return ticksInStage >= STAGE_DURATION[stage];
    }

    /** A diamond lets the player skip ahead one stage early (shedding the skin). */
    public static boolean canSkipWithDiamond(int stage) {
        return stage >= 1 && stage < MAX_STAGE;
    }
}
