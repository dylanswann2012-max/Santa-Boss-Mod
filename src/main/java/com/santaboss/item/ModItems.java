package com.santaboss.item;

import com.santaboss.SantaBossMod;
import com.santaboss.entity.ModEntities;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public class ModItems {
    public static final Item SANTA_BOSS_SPAWN_EGG = Registry.register(
            BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(SantaBossMod.MOD_ID, "santa_boss_spawn_egg"),
            new SpawnEggItem(ModEntities.SANTA_BOSS, 0xC41E3A, 0xFFFFFF, new Item.Properties())
    );

    public static void register() {
        SantaBossMod.LOGGER.info("Registering Santa Boss items (including spawn egg)");
    }
}
