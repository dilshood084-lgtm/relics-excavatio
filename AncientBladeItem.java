package com.example.relics.item.artifacts;

import com.example.relics.item.base.BaseArtifactItem;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Tameable;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.util.math.Vec3d;

public class AncientBladeItem extends BaseArtifactItem {
    public AncientBladeItem(Settings settings) {
        super(settings, 8);
    }

    @Override
    protected boolean activateAbility(ServerWorld world, PlayerEntity user, ItemStack stack) {
        Vec3d look = user.getRotationVec(1.0f);
        user.addVelocity(look.x * 1.6, 0.35, look.z * 1.6);
        user.velocityModified = true;

        for (LivingEntity target : world.getEntitiesByClass(LivingEntity.class,
                user.getBoundingBox().expand(3.5),
                e -> e != user && e.isAlive() && !user.isTeammate(e)
                        && !(e instanceof ArmorStandEntity)
                        && !(e instanceof IronGolemEntity golem && golem.isPlayerCreated())
                        && !(e instanceof Tameable pet && user.getUuid().equals(pet.getOwnerUuid())))) {
            if (target.damage(world.getDamageSources().playerAttack(user), 8.0f)) {
                target.takeKnockback(0.8, user.getX() - target.getX(), user.getZ() - target.getZ());
            }
        }
        return true;
    }

    @Override
    protected SoundEvent getActivationSound() {
        return SoundEvents.ENTITY_WARDEN_SONIC_BOOM;
    }

    @Override
    protected ParticleEffect getParticle() {
        return ParticleTypes.SCULK_SOUL;
    }
}
