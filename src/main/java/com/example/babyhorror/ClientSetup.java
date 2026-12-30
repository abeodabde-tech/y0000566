package com.example.babyhorror;

import com.example.babyhorror.client.BabyHorrorClient;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ClientSetup implements ClientModInitializer {
    private static final Logger LOGGER = LoggerFactory.getLogger(BabyHorrorMod.MOD_ID);

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            Minecraft client = Minecraft.getInstance();
            if (client.player != null && client.player instanceof com.example.babyhorror.BabyEntity) {
                // Custom client-side rendering hook would go here in a full implementation
                // For now we just log that the client is active
                LOGGER.info("Client setup initialized");
            }
        });
    }
}