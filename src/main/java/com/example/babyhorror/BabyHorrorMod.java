package com.example.babyhorror;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BabyHorrorMod implements ModInitializer {
    public static final String MOD_ID = "babyhorror";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModItems.register();
        ModEntities.register();
        ModBlocks.register();
        ChapterManager.init();
        LOGGER.info("Baby Horror mod initialized.");
    }
}
