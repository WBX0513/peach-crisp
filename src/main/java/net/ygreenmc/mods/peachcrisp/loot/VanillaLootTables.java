package net.ygreenmc.mods.peachcrisp.loot;

import net.fabricmc.fabric.api.loot.v3.FabricLootTableBuilder;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.fabric.api.loot.v3.LootTableSource;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import net.ygreenmc.mods.peachcrisp.item.ModItems;

/** 往原版箱子战利品里塞桃酥。 */
public final class VanillaLootTables {

    private VanillaLootTables() {
    }

    public static void init() {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, holder) -> {
            if (source != LootTableSource.VANILLA) {
                return;
            }

            switch (key.identifier().getPath()) {
                case "chests/simple_dungeon" -> addPeachCrisp(tableBuilder, 0, 10, 1, 2);
                case "chests/ancient_city" -> addPeachCrisp(tableBuilder, 0, 5, 2, 4);
                case "chests/abandoned_mineshaft" -> addPeachCrisp(tableBuilder, 1, 10, 1, 2);
                case "chests/desert_pyramid" -> addPeachCrisp(tableBuilder, 0, 15, 1, 3);
                case "chests/village/village_desert_house" -> addPeachCrisp(tableBuilder, 0, 8, 2, 3);
                case "chests/village/village_plains_house" -> addPeachCrisp(tableBuilder, 0, 8, 2, 3);
                case "chests/village/village_savanna_house" -> addPeachCrisp(tableBuilder, 0, 8, 2, 3);
                case "chests/village/village_snowy_house" -> addPeachCrisp(tableBuilder, 0, 8, 2, 3);
                case "chests/village/village_taiga_house" -> addPeachCrisp(tableBuilder, 0, 8, 2, 3);
                case "chests/village/village_temple" -> addPeachCrisp(tableBuilder, 0, 5, 2, 3);
                case "chests/ruined_portal" -> addGoldenPeachCrisp(tableBuilder, 0, 15);
                default -> {
                }
            }
        });
    }

    private static void addPeachCrisp(LootTable.Builder tableBuilder, int poolIndex, int weight, int minCount, int maxCount) {
        addItem(tableBuilder, poolIndex, weight, minCount, maxCount, ModItems.PEACH_CRISP);
    }

    private static void addGoldenPeachCrisp(LootTable.Builder tableBuilder, int poolIndex, int weight) {
        addItem(tableBuilder, poolIndex, weight, 1, 1, ModItems.GOLDEN_PEACH_CRISP);
    }

    private static void addItem(LootTable.Builder tableBuilder, int poolIndex, int weight, int minCount, int maxCount, Item item) {
        int[] index = {0};
        ((FabricLootTableBuilder) tableBuilder).modifyPools(poolBuilder -> {
            if (index[0] == poolIndex) {
                poolBuilder.add(
                        LootItem.lootTableItem(item)
                                .setWeight(weight)
                                .apply(SetItemCountFunction.setCount(ContextIntProviders.between(minCount, maxCount), false))
                );
            }
            index[0]++;
        });
    }
}
