package net.ygreenmc.mods.peachcrisp.client.compat.jade;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.state.BlockState;

import net.ygreenmc.mods.peachcrisp.PeachCrisp;
import net.ygreenmc.mods.peachcrisp.block.custom.GiftBoxBlock;

import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public enum GiftBoxSealProvider implements IBlockComponentProvider {
    INSTANCE;

    private static final Identifier UID = PeachCrisp.id("gift_box_sealed");

    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        BlockState state = accessor.getBlockState();
        if (state.hasProperty(GiftBoxBlock.SEALED) && state.getValue(GiftBoxBlock.SEALED)) {
            tooltip.add(Component.translatable("jade.peach-crisp.gift_box_sealed"));
        }
    }

    @Override
    public Identifier getUid() {
        return UID;
    }
}
