package net.ygreenmc.mods.peachcrisp.sound;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

import net.ygreenmc.mods.peachcrisp.PeachCrisp;

public final class ModSounds {

    public static final SoundEvent GIFT_BOX_CLOSE = register("block.gift_box.close");

    public static final SoundEvent GIFT_BOX_OPEN = register("block.gift_box.open");

    public static final SoundEvent GIFT_BOX_SEAL = register("block.gift_box.seal");

    public static final SoundEvent GIFT_BOX_UNSEAL = register("block.gift_box.unseal");

    private ModSounds() {
    }

    private static SoundEvent register(String path) {
        Identifier id = PeachCrisp.id(path);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }

    public static void initialize() {
    }
}
