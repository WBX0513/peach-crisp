package net.ygreenmc.mods.peachcrisp.item;

import java.util.function.Function;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.level.block.Block;

import net.ygreenmc.mods.peachcrisp.PeachCrisp;
import net.ygreenmc.mods.peachcrisp.block.ModBlocks;

public final class ModItems {

    public static final Item PEACH_CRISP = register("peach_crisp", properties -> new Item(properties.food(
            new FoodProperties(4, 6.0f, false),
            Consumable.builder()
                    .consumeSeconds(1.6f)
                    .animation(ItemUseAnimation.EAT)
                    .sound(SoundEvents.GENERIC_EAT)
                    .hasConsumeParticles(true)
                    .onConsume(new ApplyStatusEffectsConsumeEffect(
                            new MobEffectInstance(MobEffects.REGENERATION, 60, 1), 1.0f))
                    .build()
    )));

    public static final Item GOLDEN_PEACH_CRISP = register("golden_peach_crisp", properties -> new Item(properties.food(
            new FoodProperties(8, 12.0f, true),
            Consumable.builder()
                    .consumeSeconds(1.6f)
                    .animation(ItemUseAnimation.EAT)
                    .sound(SoundEvents.GENERIC_EAT)
                    .hasConsumeParticles(true)
                    .onConsume(new ApplyStatusEffectsConsumeEffect(
                            new MobEffectInstance(MobEffects.HASTE, 3600, 1), 1.0f))
                    .onConsume(new ApplyStatusEffectsConsumeEffect(
                            new MobEffectInstance(MobEffects.RESISTANCE, 1200, 0), 1.0f))
                    .onConsume(new ApplyStatusEffectsConsumeEffect(
                            new MobEffectInstance(MobEffects.REGENERATION, 200, 1), 1.0f))
                    .build()
    )));

    public static final Item GIFT_BOX = registerBlockItem("gift_box", ModBlocks.GIFT_BOX);

    public static final Item GIFT_BOX_OPEN = registerBlockItem("gift_box_open", ModBlocks.GIFT_BOX_OPEN);

    public static final Item GIFT_BOX_SEALED = registerBlockItem("gift_box_sealed", ModBlocks.GIFT_BOX_SEALED);

    public static final Item GIFT_BOX_LID = register("gift_box_lid", Item::new);

    public static final ResourceKey<CreativeModeTab> PEACH_CRISP_TAB_KEY = ResourceKey.create(
            Registries.CREATIVE_MODE_TAB, PeachCrisp.id("peach_crisp"));

    private ModItems() {
    }

    private static Item register(String name, Function<Item.Properties, Item> factory) {
        ResourceKey<Item> key = PeachCrisp.itemKey(name);
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(new Item.Properties().setId(key)));
    }

    private static Item registerBlockItem(String name, Block block) {
        ResourceKey<Item> key = PeachCrisp.itemKey(name);
        Item item = new BlockItem(block, new Item.Properties().setId(key).useBlockDescriptionPrefix());
        Registry.register(BuiltInRegistries.ITEM, key, item);
        Item.BY_BLOCK.put(block, item);
        return item;
    }

    public static void initialize() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, PEACH_CRISP_TAB_KEY,
                FabricCreativeModeTab.builder()
                        .title(Component.translatable("itemGroup.peach-crisp.peach_crisp"))
                        .icon(() -> new ItemStack(PEACH_CRISP))
                        .displayItems((parameters, output) -> {
                            output.accept(PEACH_CRISP);
                            output.accept(GOLDEN_PEACH_CRISP);
                            output.accept(GIFT_BOX);
                            output.accept(GIFT_BOX_OPEN);
                            output.accept(GIFT_BOX_SEALED);
                            output.accept(GIFT_BOX_LID);
                        })
                        .build());

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(tab -> {
            tab.accept(PEACH_CRISP);
            tab.accept(GOLDEN_PEACH_CRISP);
        });
    }
}
