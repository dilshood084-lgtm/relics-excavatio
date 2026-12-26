package com.example.relics.init;

import com.example.relics.RelicsExcavation;
import com.example.relics.screen.RestorationTableScreenHandler;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.screen.ScreenHandlerType;

public final class ModScreenHandlers {
    public static final ScreenHandlerType<RestorationTableScreenHandler> RESTORATION_TABLE = Registry.register(
            Registries.SCREEN_HANDLER, RelicsExcavation.id("restoration_table"),
            new ScreenHandlerType<>(RestorationTableScreenHandler::new, FeatureFlags.VANILLA_FEATURES));

    public static void register() {}
}
