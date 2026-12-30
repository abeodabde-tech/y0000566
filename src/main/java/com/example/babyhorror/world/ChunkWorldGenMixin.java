package com.example.babyhorror.world;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Mixin;

/**
 * Placeholder worldgen mixin. In the full build this injects after chunk generation
 * and calls WorldGen.placeHouses(level) so the two story houses are guaranteed to
 * be exactly 100 blocks apart at world creation.
 */
@Mixin(LevelChunk.class)
public abstract class ChunkWorldGenMixin {
    // The actual injection is intentionally left as a documented hook because the
    // target method signature differs across snapshots.
}
