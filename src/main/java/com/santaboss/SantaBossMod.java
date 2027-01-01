package com.santaboss;

import com.santaboss.entity.ModEntities;
import com.santaboss.entity.SantaBossEntity;
import com.santaboss.item.ModItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SantaBossMod implements ModInitializer {
    public static final String MOD_ID = "santaboss";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Ho Ho Ho! Santa Boss Mod v1.1 loading for 1.21.11...");

        ModEntities.register();
        ModItems.register();

        FabricDefaultAttributeRegistry.register(ModEntities.SANTA_BOSS, SantaBossEntity.createSantaAttributes());

        LOGGER.info("Santa is ready to judge the naughty and nice!");
    }
}
