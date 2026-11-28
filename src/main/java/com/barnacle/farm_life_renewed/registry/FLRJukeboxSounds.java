package com.barnacle.farm_life_renewed.registry;

import com.barnacle.farm_life_renewed.FarmLifeRenewed;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.JukeboxSong;

public class FLRJukeboxSounds {

    public static final ResourceKey<JukeboxSong> LIFE_ON_THE_FARM = create("life_on_the_farm");

    public static void bootstrap(BootstrapContext<JukeboxSong> context) {
        register(context, LIFE_ON_THE_FARM, FLRSoundEvents.LIFE_ON_THE_FARM_DISC,  2223, 15);
    }

    private static ResourceKey<JukeboxSong> create(String name) {
        return ResourceKey.create(Registries.JUKEBOX_SONG, FarmLifeRenewed.location(name));
    }

    private static void register(BootstrapContext<JukeboxSong> context, ResourceKey<JukeboxSong> key, Holder<SoundEvent> soundEvent, int lengthInSeconds, int comparatorOutput) {
        context.register(key, new JukeboxSong(soundEvent, Component.translatable(Util.makeDescriptionId("jukebox_song", key.location())), lengthInSeconds, comparatorOutput));
    }
}
