package com.barnacle.farm_life_renewed.event;


import com.barnacle.farm_life_renewed.FarmLifeRenewed;
import com.barnacle.farm_life_renewed.entity.mob.DomesticTribull;
import com.barnacle.farm_life_renewed.registry.FLREntities;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

@EventBusSubscriber(modid = FarmLifeRenewed.MOD_ID)
public class FLRCommonEvents {

    @SubscribeEvent
    public static void registerEntityAttributes(EntityAttributeCreationEvent event) {
        event.put(FLREntities.DOMESTIC_TRIBULL.get(), DomesticTribull.registerAttributes().build());
    }
}