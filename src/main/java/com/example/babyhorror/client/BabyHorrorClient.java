package com.example.babyhorror.client;

import com.example.babyhorror.BabyHorrorMod;
import com.example.babyhorror.ChapterManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BabyHorrorClient implements ClientModInitializer {
    private static final Logger LOGGER = LoggerFactory.getLogger(BabyHorrorMod.MOD_ID);
    private static int lastChapter = -1;

    @Override
    public void onInitialize() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft.player == null) return;
            Chapter chapter = ChapterManager.current();
            int ordinal = chapter == null ? -1 : chapter.ordinal();
            if (ordinal != lastChapter) {
                lastChapter = ordinal;
                if (chapter == ChapterManager.Chapter.CH3) {
                    minecraft.player.displayClientMessage(Component.translatable("babyhorror.ch3.title"), false);
                    minecraft.getSoundManager().play(
                        net.minecraft.sounds.SimpleSoundInstance.forAmbientSound(SoundEvents.AMBIENT_CAVE));
                }
            }
        });
    }
}
