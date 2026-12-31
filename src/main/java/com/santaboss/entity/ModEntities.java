package com.santaboss.entity;

import com.santaboss.SantaBossMod;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModEntities {
 public static final EntityType<SantaBossEntity> SANTA_BOSS = Registry.register(
 Registries.ENTITY_TYPE,
 Identifier.of(SantaBossMod.MOD_ID, "santa_boss"),
 FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, SantaBossEntity::new)
 .dimensions(EntityDimensions.fixed(1.2f, 2.8f))
 .trackRangeBlocks(64)
 .trackedUpdateRate(3)
 .build()
 );

 public static void register() {
 SantaBossMod.LOGGER.info("Registering Santa Boss entity");
 }
}
