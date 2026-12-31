package net.ygreenmc.mods.peachcrisp.sound;

import net.fabricmc.api.ModInitializer;

/** 音效注册入口。 */
public class PeachCrispSounds implements ModInitializer {

    @Override
    public void onInitialize() {
        ModSounds.initialize();
    }
}
