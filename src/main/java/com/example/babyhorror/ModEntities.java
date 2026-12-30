package com.example.babyhorror;

import net.fabricmc.fabric.api.entity.event.v1.ServerEntityEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.monster.Monster;

public class ModEntities {
    public static final ResourceKey<EntityType<BabyEntity>> BABY_KEY = ResourceKey.create(
        Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(BabyHorrorMod.MOD_ID, "baby"));

    public static EntityType<BabyEntity> BABY;

    public static void register() {
        BABY = Registry.register(BuiltInRegistries.ENTITY_TYPE, BABY_KEY,
            EntityType.Builder.<BabyEntity>of(BabyEntity::new, MobCategory.MONSTER)
                .size(0.7F, 1.8F)
                .clientTrackingRange(8)
                .build(BabyHorrorMod.MOD_ID + ":baby"));
    }
}
