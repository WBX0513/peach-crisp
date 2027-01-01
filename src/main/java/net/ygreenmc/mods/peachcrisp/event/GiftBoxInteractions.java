package net.ygreenmc.mods.peachcrisp.event;

import net.fabricmc.fabric.api.event.player.UseBlockCallback;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Prediction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import net.ygreenmc.mods.peachcrisp.block.ModBlocks;
import net.ygreenmc.mods.peachcrisp.block.custom.GiftBoxBlock;
import net.ygreenmc.mods.peachcrisp.item.ModItems;
import net.ygreenmc.mods.peachcrisp.sound.ModSounds;

public final class GiftBoxInteractions {

    private GiftBoxInteractions() {
    }

    public static void init() {
        UseBlockCallback.EVENT.register(GiftBoxInteractions::useBlock);
    }

    private static InteractionResult useBlock(Player player, Level level, InteractionHand hand, BlockHitResult hitResult) {
        if (hand != InteractionHand.MAIN_HAND) {
            return InteractionResult.PASS;
        }

        BlockPos pos = hitResult.getBlockPos();
        BlockState state = level.getBlockState(pos);
        ItemStack held = player.getItemInHand(hand);

        if (state.is(ModBlocks.GIFT_BOX_OPEN) && held.is(ModItems.GIFT_BOX_LID)) {
            if (!level.isClientSide()) {
                level.setBlockAndUpdate(pos, ModBlocks.GIFT_BOX.defaultBlockState());
                if (!player.isCreative()) {
                    held.consume(1, player);
                }
                playSound(level, pos, ModSounds.GIFT_BOX_CLOSE, 1.0f);
            }
            return InteractionResult.SUCCESS;
        }

        if (state.is(ModBlocks.GIFT_BOX) && !state.getValue(GiftBoxBlock.SEALED)) {
            if (held.is(Items.STRING) && !player.isSecondaryUseActive()) {
                if (!level.isClientSide()) {
                    level.setBlockAndUpdate(pos, state.setValue(GiftBoxBlock.SEALED, true));
                    if (!player.isCreative()) {
                        held.consume(1, player);
                    }
                    playSound(level, pos, ModSounds.GIFT_BOX_SEAL, 1.0f);
                }
                return InteractionResult.SUCCESS;
            }
            if (!player.isSecondaryUseActive()) {
                if (!level.isClientSide()) {
                    level.setBlockAndUpdate(pos, ModBlocks.GIFT_BOX_OPEN.defaultBlockState());
                    player.getInventory().placeItemBackInInventory(new ItemStack(ModItems.GIFT_BOX_LID), Prediction.SERVER_ONLY);
                    playSound(level, pos, ModSounds.GIFT_BOX_OPEN, 1.2f);
                }
                return InteractionResult.SUCCESS;
            }
            return InteractionResult.PASS;
        }

        if (state.is(ModBlocks.GIFT_BOX) && state.getValue(GiftBoxBlock.SEALED)) {
            if (held.is(Items.SHEARS) && !player.isSecondaryUseActive()) {
                if (!level.isClientSide()) {
                    level.setBlockAndUpdate(pos, state.setValue(GiftBoxBlock.SEALED, false));
                    if (!player.isCreative()) {
                        held.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
                        player.getInventory().placeItemBackInInventory(new ItemStack(Items.STRING), Prediction.SERVER_ONLY);
                    }
                    playSound(level, pos, ModSounds.GIFT_BOX_UNSEAL, 1.0f);
                }
                return InteractionResult.SUCCESS;
            }
            if (!player.isSecondaryUseActive()) {
                if (!level.isClientSide()) {
                    player.sendOverlayMessage(Component.translatable("message.peach-crisp.gift_box_sealed"));
                }
                return InteractionResult.SUCCESS;
            }
            return InteractionResult.PASS;
        }

        return InteractionResult.PASS;
    }

    private static void playSound(Level level, BlockPos pos, SoundEvent sound, float pitch) {
        level.playSound(null, pos, sound, SoundSource.BLOCKS, 0.8f, pitch);
    }

    public static boolean isGiftBox(Block block) {
        return block == ModBlocks.GIFT_BOX || block == ModBlocks.GIFT_BOX_OPEN;
    }
}
