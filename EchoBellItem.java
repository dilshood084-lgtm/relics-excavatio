package com.example.relics.item.artifacts;

import com.example.relics.item.base.BaseArtifactItem;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.HostileEntity;

public class EchoBellItem extends BaseArtifactItem {
    public EchoBellItem(Settings settings) {
        super(settings, 25);
    }

    @Override
    protected boolean activateAbility(ServerWorld world, PlayerEntity user, ItemStack stack) {
        for (HostileEntity mob : world.getEntitiesByClass(HostileEntity.class,
                user.getBoundingBox().expand(16), e -> e.isAlive())) {
            mob.addStatusEffect(new StatusEffectInstance(StatusEffects.GLOWING, 200));
            mob.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 100, 2));
        }
        return true;
    }

    @Override
    protected SoundEvent getActivationSound() {
        return SoundEvents.BLOCK_BELL_RESONATE;
    }

    @Override
    protected ParticleEffect getParticle() {
        return ParticleTypes.REVERSE_PORTAL;
    }
}
