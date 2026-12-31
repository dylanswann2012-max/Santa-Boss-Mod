package com.santaboss.client;

import com.santaboss.entity.ModEntities;
import com.santaboss.entity.SantaBossEntity;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.model.EntityModelLayers;

public class SantaBossClient implements ClientModInitializer {
 @Override
 public void onInitializeClient() {
 EntityRendererRegistry.register(ModEntities.SANTA_BOSS, SantaBossRenderer::new);
 }
}
