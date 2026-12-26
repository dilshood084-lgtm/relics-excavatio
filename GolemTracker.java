package com.example.relics.artifact;

import java.util.HashSet;
import java.util.Set;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.IronGolemEntity;

/** Удаляет призванных големов по таймеру. Срок хранится в теге сущности и переживает перезапуск. */
public final class GolemTracker {
    private static final String TAG = "relics_expire_";
    private static final Set<Entity> GOLEMS = new HashSet<>();

    public static void mark(IronGolemEntity golem, long expiresAt) {
        golem.addCommandTag(TAG + expiresAt);
    }

    public static void register() {
        ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
            if (entity.getCommandTags().stream().anyMatch(t -> t.startsWith(TAG))) GOLEMS.add(entity);
        });
        ServerEntityEvents.ENTITY_UNLOAD.register((entity, world) -> GOLEMS.remove(entity));
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> GOLEMS.clear());
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (Entity golem : Set.copyOf(GOLEMS)) {
                long now = golem.getWorld().getTime();
                boolean expired = golem.getCommandTags().stream()
                        .anyMatch(t -> t.startsWith(TAG) && now >= Long.parseLong(t.substring(TAG.length())));
                if (expired) {
                    golem.discard();
                    GOLEMS.remove(golem);
                }
            }
        });
    }
}
