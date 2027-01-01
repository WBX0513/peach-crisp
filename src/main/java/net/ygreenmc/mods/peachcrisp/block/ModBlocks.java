package net.ygreenmc.mods.peachcrisp.block;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;

import net.ygreenmc.mods.peachcrisp.PeachCrisp;
import net.ygreenmc.mods.peachcrisp.block.custom.GiftBoxBlock;

public final class ModBlocks {

    public static final Block GIFT_BOX = register("gift_box");

    public static final Block GIFT_BOX_OPEN = register("gift_box_open");

    public static final Block GIFT_BOX_SEALED = register("gift_box_sealed");

    private ModBlocks() {
    }

    private static Block register(String name) {
        Block block = new GiftBoxBlock(properties(name));
        return Registry.register(BuiltInRegistries.BLOCK, PeachCrisp.blockKey(name), block);
    }

    private static BlockBehaviour.Properties properties(String name) {
        return BlockBehaviour.Properties.of()
                .setId(PeachCrisp.blockKey(name))
                .strength(0.5f)
                .sound(BlockSoundSets.WOOD)
                .noOcclusion();
    }

    public static void initialize() {
    }
}
