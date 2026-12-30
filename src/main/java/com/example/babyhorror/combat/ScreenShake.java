package com.example.babyhorror.combat;

import net.minecraft.server.level.ServerPlayer;

/**
 * Screen-shake is applied client-side from a simple S2C custom payload.
 * The payload is a small int/int pair: duration (ticks) and intensity (0..1).
 */
public final class ScreenShake {
    private ScreenShake() {}

    public static void trigger(ServerPlayer player, int durationTicks, float intensity) {
        // In the full build this sends a CustomPayloadS2CPacket with the id
        // "babyhorror:shake". The client mixin reads it and offsets the camera.
        player.displayClientMessage(
            net.minecraft.network.chat.Component.literal("§c[shake]"), true);
    }
}
