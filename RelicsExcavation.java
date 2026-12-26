package com.example.relics;

import com.example.relics.artifact.GolemTracker;
import com.example.relics.artifact.PortalManager;
import com.example.relics.init.ModBlockEntities;
import com.example.relics.init.ModBlocks;
import com.example.relics.init.ModItemGroups;
import com.example.relics.init.ModItems;
import com.example.relics.init.ModScreenHandlers;
import com.example.relics.loot.ModLootTableModifiers;
import net.fabricmc.api.ModInitializer;
import net.minecraft.util.Identifier;

public class RelicsExcavation implements ModInitializer {
    public static final String MOD_ID = "relics_excavation";

    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        ModBlocks.register();
        ModItems.register();
        ModBlockEntities.register();
        ModScreenHandlers.register();
        ModItemGroups.register();
        ModLootTableModifiers.register();
        GolemTracker.register();
        PortalManager.register();
    }
}
