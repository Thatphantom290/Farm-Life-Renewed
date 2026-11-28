package com.barnacle.farm_life_renewed;

import com.barnacle.farm_life_renewed.registry.*;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

import java.util.Locale;

@Mod(FarmLifeRenewed.MOD_ID)
public class FarmLifeRenewed {
    public static final String MOD_ID = "farm_life_renewed";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static ResourceLocation location(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path.toLowerCase(Locale.ROOT));
    }

    public FarmLifeRenewed(IEventBus modEventBus, ModContainer modContainer) {

        FLRBlocks.BLOCKS.register(modEventBus);
        FLRItems.ITEMS.register(modEventBus);
        FLREntities.ENTITY_TYPES.register(modEventBus);
        FLRSoundEvents.SOUND_EVENT.register(modEventBus);
        FLRParticleTypes.PARTICLE_TYPES.register(modEventBus);
        FLRCreativeModeTabs.CREATIVE_MODE_TAB.register(modEventBus);
    }
}
