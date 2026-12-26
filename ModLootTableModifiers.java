package com.example.relics.loot;

import com.example.relics.RelicsExcavation;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.entry.LootTableEntry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public final class ModLootTableModifiers {
    private static final Map<Identifier, RegistryKey<LootTable>> INJECTS = new HashMap<>();

    private static void inject(String group, String... chests) {
        RegistryKey<LootTable> table = RegistryKey.of(RegistryKeys.LOOT_TABLE,
                RelicsExcavation.id("inject/" + group + "_relics"));
        for (String chest : chests) {
            INJECTS.put(Identifier.ofVanilla(chest), table);
        }
    }

    public static void register() {
        inject("temple", "chests/desert_pyramid", "chests/jungle_temple");
        inject("stronghold", "chests/stronghold_corridor", "chests/stronghold_crossing", "chests/stronghold_library");
        inject("ancient_city", "chests/ancient_city");
        inject("bastion", "chests/bastion_treasure", "chests/bastion_other", "chests/bastion_bridge", "chests/bastion_hoglin_stable");

        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            RegistryKey<LootTable> table = INJECTS.get(key.getValue());
            if (table != null && source.isBuiltin()) {
                tableBuilder.pool(LootPool.builder().with(LootTableEntry.builder(table)));
            }
        });
    }
}
