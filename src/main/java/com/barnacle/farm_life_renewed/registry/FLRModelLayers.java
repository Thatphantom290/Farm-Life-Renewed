package com.barnacle.farm_life_renewed.registry;

import com.barnacle.farm_life_renewed.FarmLifeRenewed;
import net.minecraft.client.model.geom.ModelLayerLocation;

public class FLRModelLayers {

    public static final ModelLayerLocation DOMESTIC_TRIBULL = register("domestic_tribull");

    private static ModelLayerLocation register(String id) {
        return new ModelLayerLocation(FarmLifeRenewed.location(id), "main");
    }
}