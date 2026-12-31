package com.santaboss.client;

import com.santaboss.entity.SantaBossEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.util.Identifier;

public class SantaBossRenderer extends MobEntityRenderer<SantaBossEntity, PlayerEntityModel<SantaBossEntity>> {
 private static final Identifier TEXTURE = Identifier.of("santaboss", "textures/entity/santa_boss.png");

 public SantaBossRenderer(EntityRendererFactory.Context context) {
 super(context, new PlayerEntityModel<>(context.getPart(EntityModelLayers.PLAYER), false), 0.7f);
 }

 @Override
 public Identifier getTexture(SantaBossEntity entity) {
 return TEXTURE;
 }
}
