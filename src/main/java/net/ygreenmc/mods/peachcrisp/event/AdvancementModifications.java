package net.ygreenmc.mods.peachcrisp.event;

import net.fabricmc.fabric.api.advancement.v1.AdvancementEvents;
import net.fabricmc.fabric.api.advancement.v1.AdvancementSource;

import net.minecraft.advancements.triggers.ConsumeItemTrigger;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

import net.ygreenmc.mods.peachcrisp.item.ModItems;

/**
 * 给原版「均衡饮食」进度追加两种桃酥。
 * <p>
 * 26.4.1 起进度改为动态注册表数据，无法再用 Mixin 改 {@code ServerAdvancementManager}，
 * 改用 Fabric 的 {@link AdvancementEvents#MODIFY} 在加载时修改原版进度构建器。
 */
public final class AdvancementModifications {

    private static final Identifier BALANCED_DIET = Identifier.fromNamespaceAndPath("minecraft", "husbandry/balanced_diet");

    private AdvancementModifications() {
    }

    public static void init() {
        AdvancementEvents.MODIFY.register((id, builder, source, registries) -> {
            if (source != AdvancementSource.VANILLA || !BALANCED_DIET.equals(id)) {
                return;
            }

            HolderGetter<Item> items = registries.lookupOrThrow(Registries.ITEM);

            builder.addCriterion("peach_crisp",
                    ConsumeItemTrigger.TriggerInstance.usedItem(items, ModItems.PEACH_CRISP));
            builder.requireCriterion("peach_crisp");
            builder.addCriterion("golden_peach_crisp",
                    ConsumeItemTrigger.TriggerInstance.usedItem(items, ModItems.GOLDEN_PEACH_CRISP));
            builder.requireCriterion("golden_peach_crisp");
        });
    }
}
