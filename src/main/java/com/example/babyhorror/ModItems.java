package com.example.babyhorror;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTabs;

public class ModItems {
    public static final ResourceKey<Item> MOP_KEY = ResourceKey.create(
        Registries.ITEM, ResourceLocation.fromNamespaceAndPath(BabyHorrorMod.MOD_ID, "mop"));

    public static Item MOP;

    public static void register() {
        MOP = Registry.register(BuiltInRegistries.ITEM, MOP_KEY,
            new Item(new Item.Properties()));
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries -> {
            entries.accept(MOP);
        });
    }
}
