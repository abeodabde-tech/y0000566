package com.example.babyhorror;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.MapColor;

public class ModBlocks {
    public static final ResourceKey<Block> BONE_BRICK_KEY = ResourceKey.create(
        Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(BabyHorrorMod.MOD_ID, "bone_brick"));

    public static final ResourceKey<Block> BLOOD_BRICK_KEY = ResourceKey.create(
        Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(BabyHorrorMod.MOD_ID, "blood_brick"));

    public static Block BONE_BRICK;
    public static Block BLOOD_BRICK;

    public static void register() {
        BONE_BRICK = Registry.register(BuiltInRegistries.BLOCK, BONE_BRICK_KEY,
            new Block(Block.Properties.of().mapColor(MapColor.COLOR_WHITE).strength(1.5f, 6.0f)));
        BLOOD_BRICK = Registry.register(BuiltInRegistries.BLOCK, BLOOD_BRICK_KEY,
            new Block(Block.Properties.of().mapColor(MapColor.RED).strength(1.5f, 6.0f)));
    }
}
