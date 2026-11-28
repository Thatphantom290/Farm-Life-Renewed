package com.barnacle.farm_life_renewed.registry;

import com.barnacle.farm_life_renewed.FarmLifeRenewed;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class FLRSoundEvents {
    public static final DeferredRegister<SoundEvent> SOUND_EVENT = DeferredRegister.create(Registries.SOUND_EVENT, FarmLifeRenewed.MOD_ID);

    public static final DeferredHolder<SoundEvent, SoundEvent> DOMESTIC_TRIBULL_AMBIENT = registerSoundEvent("domestic_tribull_ambient");
    public static final DeferredHolder<SoundEvent, SoundEvent> DOMESTIC_TRIBULL_HURT = registerSoundEvent("domestic_tribull_hurt");
    public static final DeferredHolder<SoundEvent, SoundEvent> DOMESTIC_TRIBULL_DEATH = registerSoundEvent("domestic_tribull_death");

    public static final DeferredHolder<SoundEvent, SoundEvent> LIFE_ON_THE_FARM_DISC = registerSoundEvent("music_disc_life_in_the_farm");

    private static DeferredHolder<SoundEvent, SoundEvent> registerSoundEvent(final String soundName) {
        return SOUND_EVENT.register(soundName, () -> SoundEvent.createVariableRangeEvent(FarmLifeRenewed.location(soundName)));
    }
}
