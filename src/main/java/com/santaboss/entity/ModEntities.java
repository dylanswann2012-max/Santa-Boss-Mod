package com.santaboss.entity;

import com.santaboss.SantaBossMod;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {
    public static final EntityType<SantaBossEntity> SANTA_BOSS = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(SantaBossMod.MOD_ID, "santa_boss"),
            FabricEntityTypeBuilder.create(MobCategory.MONSTER, SantaBossEntity::new)
                    .dimensions(EntityDimensions.scalable(1.4f, 2.9f))
                    .trackRangeBlocks(80)
                    .trackedUpdateRate(2)
                    .build()
    );

    public static void register() {
        SantaBossMod.LOGGER.info("Registering Santa Boss entity");
    }
}
