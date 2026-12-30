package com.example.babyhorror.dimension;

import net.minecraft.server.level.ServerPlayer;

public final class TeleportHooks {
    private TeleportHooks() {}

    public static void boneDimTeleport(ServerPlayer player) {
        // In a full build, this would teleport the player to BoneDimension's entry
        // coordinates (bone block biome) via ServerPlayer.teleportTo. The scaffold
        // leaves the hook explicit so the dimension setup is pluggable.
        player.displayClientMessage(net.minecraft.network.chat.Component.literal("[bone dimension]"), false);
    }
}
