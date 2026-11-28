package com.barnacle.farm_life_renewed.event;

import com.barnacle.farm_life_renewed.FarmLifeRenewed;
import com.barnacle.farm_life_renewed.client.model.entity.DomesticTribullModel;
import com.barnacle.farm_life_renewed.client.particles.StinkyParticle;
import com.barnacle.farm_life_renewed.client.render.entity.DomesticTribullRenderer;
import com.barnacle.farm_life_renewed.registry.FLREntities;
import com.barnacle.farm_life_renewed.registry.FLRModelLayers;
import com.barnacle.farm_life_renewed.registry.FLRParticleTypes;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;

@EventBusSubscriber(modid = FarmLifeRenewed.MOD_ID, value = Dist.CLIENT)
public class FLRClientEvents {

    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(FLREntities.DOMESTIC_TRIBULL.get(), DomesticTribullRenderer::new);
    }

    @SubscribeEvent
    public static void registerEntityLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(FLRModelLayers.DOMESTIC_TRIBULL, DomesticTribullModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerParticleTypes(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(FLRParticleTypes.STINKY.get(), StinkyParticle.Provider::new);
    }
}