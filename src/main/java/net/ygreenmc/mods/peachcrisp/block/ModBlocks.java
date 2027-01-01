package net.ygreenmc.mods.peachcrisp.block;

import java.util.function.Function;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;

import net.ygreenmc.mods.peachcrisp.PeachCrisp;
import net.ygreenmc.mods.peachcrisp.block.custom.GiftBoxBlock;
import net.ygreenmc.mods.peachcrisp.block.custom.GiftBoxOpenBlock;

public final class ModBlocks {

    public static final Block GIFT_BOX = register("gift_box", GiftBoxBlock::new);

    public static final Block GIFT_BOX_OPEN = register("gift_box_open", GiftBoxOpenBlock::new);

    private ModBlocks() {
    }

    private static Block register(String name, Function<BlockBehaviour.Properties, Block> factory) {
        Block block = factory.apply(properties(name));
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
