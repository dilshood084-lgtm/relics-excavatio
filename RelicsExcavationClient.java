package com.example.relics;

import com.example.relics.init.ModScreenHandlers;
import com.example.relics.screen.RestorationTableScreen;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screen.ingame.HandledScreens;

public class RelicsExcavationClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HandledScreens.register(ModScreenHandlers.RESTORATION_TABLE, RestorationTableScreen::new);
    }
}
