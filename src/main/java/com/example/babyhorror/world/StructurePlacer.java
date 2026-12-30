package com.example.babyhorror.world;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.levelgen.Heightmap;

/**
 * Places the two story houses so the second house is exactly 100 blocks from
 * the first. The "first area" is the starting house; the "second house" is the
 * one the player follows the baby to in Chapter 2.
 */
public final class StructurePlacer {
    public static final int HOUSE_SPACING = 100;

    private StructurePlacer() {}

    public static BlockPos firstHouse(ServerLevel level) {
        int x = 16, z = 16;
        return new BlockPos(x, level.getHeight(Heightmap.Types.WORLD_SURFACE, x, z) + 1, z);
    }

    public static BlockPos secondHouse(ServerLevel level) {
        return firstHouse(level).offset(HOUSE_SPACING, 0, HOUSE_SPACING);
    }
}
