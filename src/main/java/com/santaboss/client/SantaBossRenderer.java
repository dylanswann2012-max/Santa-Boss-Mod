package com.santaboss.client;

import com.santaboss.entity.SantaBossEntity;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class SantaBossRenderer extends MobRenderer<SantaBossEntity, PlayerModel<SantaBossEntity>> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("santaboss", "textures/entity/santa_boss.png");

    public SantaBossRenderer(EntityRendererProvider.Context context) {
        super(context, new PlayerModel<>(context.bakeLayer(ModelLayers.PLAYER), false), 0.8f);
    }

    @Override
    public ResourceLocation getTextureLocation(SantaBossEntity entity) {
        return TEXTURE;
    }
}
