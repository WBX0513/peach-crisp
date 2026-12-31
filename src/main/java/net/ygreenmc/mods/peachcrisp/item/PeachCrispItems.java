package net.ygreenmc.mods.peachcrisp.item;

import net.fabricmc.api.ModInitializer;

/** 物品注册入口（含创造模式物品栏）。 */
public class PeachCrispItems implements ModInitializer {

    @Override
    public void onInitialize() {
        ModItems.initialize();
    }
}
