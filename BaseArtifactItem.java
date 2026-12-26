package com.example.relics.item.base;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public abstract class BaseArtifactItem extends Item {
    private final int cooldownTicks;

    protected BaseArtifactItem(Settings settings, int cooldownSeconds) {
        super(settings.maxCount(1));
        this.cooldownTicks = cooldownSeconds * 20;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (user.getItemCooldownManager().isCoolingDown(this)) {
            return TypedActionResult.fail(stack);
        }
        if (!(world instanceof ServerWorld serverWorld)) {
            return TypedActionResult.pass(stack);
        }
        if (!activateAbility(serverWorld, user, stack)) {
            return TypedActionResult.fail(stack);
        }
        serverWorld.playSound(null, user.getX(), user.getY(), user.getZ(),
                getActivationSound(), SoundCategory.PLAYERS, 1.0f, 1.0f);
        serverWorld.spawnParticles(getParticle(), user.getX(), user.getY() + 1.0, user.getZ(),
                25, 0.5, 0.5, 0.5, 0.1);
        user.getItemCooldownManager().set(this, cooldownTicks);
        user.swingHand(hand, true);
        return TypedActionResult.success(stack, false);
    }

    protected abstract boolean activateAbility(ServerWorld world, PlayerEntity user, ItemStack stack);

    protected abstract SoundEvent getActivationSound();

    protected abstract ParticleEffect getParticle();
}
