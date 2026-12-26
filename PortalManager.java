package com.example.relics.artifact;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.LivingEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

/** Временная пара порталов без блоков: только частицы и телепорт. */
public final class PortalManager {
    private static final class Portal {
        final ServerWorld world;
        final Vec3d a;
        final Vec3d b;
        int ticksLeft = 10 * 20;
        /** Уже перенесённые: не телепортируем снова, пока не выйдут из портала. */
        final Set<UUID> inside = new HashSet<>();

        Portal(ServerWorld world, Vec3d a, Vec3d b) {
            this.world = world;
            this.a = a;
            this.b = b;
        }
    }

    private static final List<Portal> PORTALS = new ArrayList<>();

    public static void open(ServerWorld world, Vec3d a, Vec3d b) {
        PORTALS.add(new Portal(world, a, b));
    }

    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(server -> PORTALS.removeIf(PortalManager::tick));
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> PORTALS.clear());
    }

    private static Box box(Vec3d p) {
        return new Box(p.x - 0.5, p.y, p.z - 0.5, p.x + 0.5, p.y + 2, p.z + 0.5);
    }

    private static boolean tick(Portal portal) {
        for (Vec3d p : List.of(portal.a, portal.b)) {
            portal.world.spawnParticles(ParticleTypes.PORTAL, p.x, p.y + 1, p.z, 8, 0.25, 0.6, 0.25, 0.05);
        }
        List<LivingEntity> atA = portal.world.getEntitiesByClass(LivingEntity.class, box(portal.a), e -> e.isAlive());
        List<LivingEntity> atB = portal.world.getEntitiesByClass(LivingEntity.class, box(portal.b), e -> e.isAlive());

        Set<UUID> present = new HashSet<>();
        atA.forEach(e -> present.add(e.getUuid()));
        atB.forEach(e -> present.add(e.getUuid()));
        portal.inside.retainAll(present);

        atA.forEach(e -> teleport(portal, e, portal.b));
        atB.forEach(e -> teleport(portal, e, portal.a));
        return --portal.ticksLeft <= 0;
    }

    private static void teleport(Portal portal, LivingEntity entity, Vec3d to) {
        if (!portal.inside.add(entity.getUuid())) return;
        entity.requestTeleport(to.x, to.y, to.z);
        entity.onLanding();
        portal.world.playSound(null, to.x, to.y, to.z,
                SoundEvents.ENTITY_ENDERMAN_TELEPORT, SoundCategory.PLAYERS, 1.0f, 1.0f);
    }
}
