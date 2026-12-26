package com.example.relics.item.artifacts;

import com.example.relics.item.base.BaseArtifactItem;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import com.example.relics.artifact.PortalManager;
import net.minecraft.text.Text;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class PocketPortalItem extends BaseArtifactItem {
    public PocketPortalItem(Settings settings) {
        super(settings, 30);
    }

    @Override
    protected boolean activateAbility(ServerWorld world, PlayerEntity user, ItemStack stack) {
        HitResult hit = user.raycast(32, 1.0f, false);
        Direction facing = user.getHorizontalFacing();
        BlockPos entry = user.getBlockPos().offset(facing, 2);
        if (hit instanceof BlockHitResult blockHit && hit.getType() == HitResult.Type.BLOCK) {
            BlockPos exit = blockHit.getBlockPos().offset(blockHit.getSide());
            if (isFree(world, entry) && isFree(world, exit)) {
                PortalManager.open(world, Vec3d.ofBottomCenter(entry), Vec3d.ofBottomCenter(exit));
                return true;
            }
        }
        user.sendMessage(Text.translatable("message.relics_excavation.no_space"), true);
        return false;
    }

    @Override
    protected SoundEvent getActivationSound() {
        return SoundEvents.BLOCK_PORTAL_TRIGGER;
    }

    @Override
    protected ParticleEffect getParticle() {
        return ParticleTypes.PORTAL;
    }

    private static boolean isFree(ServerWorld world, BlockPos pos) {
        return world.getBlockState(pos).getCollisionShape(world, pos).isEmpty()
                && world.getBlockState(pos.up()).getCollisionShape(world, pos.up()).isEmpty();
    }
}
