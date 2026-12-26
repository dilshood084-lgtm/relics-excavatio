package com.example.relics.init;

import com.example.relics.RelicsExcavation;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;

public final class ModItemGroups {
    public static void register() {
        Registry.register(Registries.ITEM_GROUP, RelicsExcavation.id("relics"), FabricItemGroup.builder()
                .displayName(Text.translatable("itemGroup.relics_excavation"))
                .icon(() -> new ItemStack(ModItems.ANCIENT_BLADE))
                .entries((context, entries) -> {
                    entries.add(ModItems.RESTORATION_TABLE);
                    entries.add(ModItems.BLADE_FRAGMENT);
                    entries.add(ModItems.GOLEM_SHARD);
                    entries.add(ModItems.PORTAL_SHARD);
                    entries.add(ModItems.ECHO_FRAGMENT);
                    entries.add(ModItems.ANCIENT_BLADE);
                    entries.add(ModItems.GOLEM_CORE);
                    entries.add(ModItems.POCKET_PORTAL);
                    entries.add(ModItems.ECHO_BELL);
                })
                .build());
    }
}
