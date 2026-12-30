package com.example.babyhorror.world;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunkdata.ChunkGenerator;
import net.minecraft.world.level.chunkdata.ChunkLevelSource;
import net.minecraft.world.level.chunkdata.GeneratorAccess;

public final class WorldGen {
    private WorldGen() {}

    /**
     * Spawns the two houses exactly 100 blocks apart.
     * Called during world generation to guarantee the distance requirement.
     */
    public static void placeHouses(GeneratorAccess level) {
        BlockPos first = StructurePlacer.firstHouse(level);
        BlockPos second = StructurePlacer.secondHouse(level);

        // First house
        level.setBlockState(first, Blocks.OAK_LOG.get().defaultBlockState(), 3);
        level.setBlockState(first.offset(1, 0, 0), Blocks.OAK_PLANKS.get().defaultBlockState(), 3);
        level.setBlockState(first.offset(0, 0, 1), Blocks.OAK_PLANKS.get().defaultBlockState(), 3);
        level.setBlockState(first.offset(1, 0, 1), Blocks.OAK_PLANKS.get().defaultBlockState(), 3);
        // ... (add walls, roof, door, windows)

        // Second house
        level.setBlockState(second, Blocks.OAK_LOG.get().defaultBlockState(), 3);
        level.setBlockState(second.offset(1, 0, 0), Blocks.OAK_PLANKS.get().defaultBlockState(), 3);
        level.setBlockState(second.offset(0, 0, 1), Blocks.OAK_PLANKS.get().defaultBlockState(), 3);
        level.setBlockState(second.offset(1, 0, 1), Blocks.OAK_PLANKS.get().defaultBlockState(), 3);
        // ... (add walls, roof, door, windows)
    }
}