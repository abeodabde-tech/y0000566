package com.example.babyhorror;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public final class SoundEvents {
    public static final SoundEvent BABY_CRY = register("baby_cry");
    public static final SoundEvent BONE_CRACK = register("bone_cracks");

    private static SoundEvent register(String path) {
        try {
            var id = net.minecraft.resources.Identifier.fromNamespaceAndPath("babyhorror", path);
            return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.builder().build());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
