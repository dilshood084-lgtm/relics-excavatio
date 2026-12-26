package com.example.relics.item.artifacts;

import com.example.relics.item.base.BaseArtifactItem;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import com.example.relics.artifact.GolemTracker;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class GolemCoreItem extends BaseArtifactItem {
    public GolemCoreItem(Settings settings) {
        super(settings, 90);
    }

    @Override
    protected boolean activateAbility(ServerWorld world, PlayerEntity user, ItemStack stack) {
        IronGolemEntity golem = EntityType.IRON_GOLEM.create(world);
        if (golem == null) return false;
        Direction facing = user.getHorizontalFacing();
        Vec3d pos = user.getPos().add(facing.getOffsetX() * 2, 0, facing.getOffsetZ() * 2);
        golem.refreshPositionAndAngles(pos.x, pos.y, pos.z, user.getYaw(), 0);
        if (!world.isSpaceEmpty(golem)) {
            user.sendMessage(Text.translatable("message.relics_excavation.no_space"), true);
            return false;
        }
        golem.setPlayerCreated(true);
        GolemTracker.mark(golem, world.getTime() + 60 * 20);
        return world.spawnEntity(golem);
    }

    @Override
    protected SoundEvent getActivationSound() {
        return SoundEvents.ENTITY_IRON_GOLEM_REPAIR;
    }

    @Override
    protected ParticleEffect getParticle() {
        return ParticleTypes.HAPPY_VILLAGER;
    }
}
