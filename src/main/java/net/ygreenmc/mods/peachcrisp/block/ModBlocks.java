package net.ygreenmc.mods.peachcrisp.block;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;

import net.ygreenmc.mods.peachcrisp.PeachCrisp;
import net.ygreenmc.mods.peachcrisp.block.custom.GiftBoxBlock;

/** 方块注册。 */
public final class ModBlocks {

    /** 礼盒（封装状态）。 */
    public static final Block GIFT_BOX = register("gift_box");
    /** 打开的礼盒（只有盒身）。 */
    public static final Block GIFT_BOX_OPEN = register("gift_box_open");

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

    /** 触发本类的静态初始化。 */
    public static void initialize() {
    }
}
