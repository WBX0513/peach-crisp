package net.ygreenmc.mods.peachcrisp;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import net.ygreenmc.mods.peachcrisp.event.AdvancementModifications;
import net.ygreenmc.mods.peachcrisp.event.GiftBoxInteractions;
import net.ygreenmc.mods.peachcrisp.loot.VanillaLootTables;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PeachCrisp implements ModInitializer {

    public static final String MOD_ID = "peach-crisp";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    public static ResourceKey<Item> itemKey(String name) {
        return ResourceKey.create(Registries.ITEM, id(name));
    }

    public static ResourceKey<Block> blockKey(String name) {
        return ResourceKey.create(Registries.BLOCK, id(name));
    }

    @Override
    public void onInitialize() {
        VanillaLootTables.init();
        GiftBoxInteractions.init();
        AdvancementModifications.init();

        registerBuiltinTradesPack();

        LOGGER.info("Peach Crisp mod initialized!");
    }

    private static void registerBuiltinTradesPack() {
        ResourceLoader.registerBuiltinPack(
                id("peach_crisp_trades"),
                FabricLoader.getInstance().getModContainer(MOD_ID).orElseThrow(),
                PackActivationType.ALWAYS_ENABLED
        );
    }
}
