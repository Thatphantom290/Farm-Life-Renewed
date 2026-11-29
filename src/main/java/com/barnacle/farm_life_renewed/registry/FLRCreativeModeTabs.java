package com.barnacle.farm_life_renewed.registry;

import com.barnacle.farm_life_renewed.FarmLifeRenewed;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class FLRCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, FarmLifeRenewed.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> FARM_LIFE_RENEWED_TAB = CREATIVE_MODE_TAB.register("farm_life_renewed_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(FLRBlocks.TRIBULL_CHEESE_WHEEL.get().asItem()))
                    .title(Component.translatable("creative_tab.farm_life_renewed_tab"))
                    .displayItems((parameters, output) -> {
                        output.accept(FLRBlocks.TRIBULL_CHEESE_WHEEL.get().asItem());
                        output.accept(FLRItems.TRIBULL_CHEESE_WEDGE.get());
                        output.accept(FLRItems.TRIBULL_MILK.get());
                        output.accept(FLRItems.COOKED_TRIBULL_SHANK.get());
                        output.accept(FLRItems.TRIBULL_SHANK.get());
                        output.accept(FLRItems.DOMESTIC_TRIBULL_SPAWN_EGG.get());

                        output.accept(FLRItems.DISC_FRAGMENT_LIFE_ON_THE_FARM.get());
                        output.accept(FLRItems.MUSIC_DISC_LIFE_ON_THE_FARM.get());
                    })
                    .build());
}
