package com.barnacle.farm_life_renewed.client.render.entity;

import com.barnacle.farm_life_renewed.FarmLifeRenewed;
import com.barnacle.farm_life_renewed.client.model.entity.DomesticTribullModel;
import com.barnacle.farm_life_renewed.entity.mob.DomesticTribull;
import com.barnacle.farm_life_renewed.registry.FLRModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

import net.minecraft.client.renderer.entity.MobRenderer;

public class DomesticTribullRenderer extends MobRenderer<DomesticTribull, DomesticTribullModel> {
    private static final ResourceLocation TEXTURE_LOCATION = FarmLifeRenewed.location("textures/entity/domestic_tribull/adult_domestic_tribull.png");
    private static final ResourceLocation BABY_TEXTURE_LOCATION = FarmLifeRenewed.location("textures/entity/domestic_tribull/baby_domestic_tribull.png");

    public DomesticTribullRenderer(EntityRendererProvider.Context context) {
        super(context, new DomesticTribullModel(context.bakeLayer(FLRModelLayers.DOMESTIC_TRIBULL)), 0.7F);
    }

    @Override
    public ResourceLocation getTextureLocation(DomesticTribull entity) {
        return entity.isBaby() ? BABY_TEXTURE_LOCATION : TEXTURE_LOCATION;
    }
}