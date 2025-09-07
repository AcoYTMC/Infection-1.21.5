package net.acoyt.infection.init;

import net.acoyt.infection.Infection;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvent;

public interface ModSounds {
    RegistryEntry.Reference<SoundEvent> GLORIOUS_BLOCK = createRef("item.glorious.block");
    RegistryEntry.Reference<SoundEvent> GLORIOUS_BREAK = createRef("item.glorious.break");

    static RegistryEntry.Reference<SoundEvent> createRef(String name) {
        return Registry.registerReference(Registries.SOUND_EVENT, Infection.id(name), SoundEvent.of(Infection.id(name)));
    }

    static void init() {
        //
    }
}
