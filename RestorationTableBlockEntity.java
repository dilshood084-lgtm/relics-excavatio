package com.example.relics.block.entity;

import com.example.relics.init.ModBlockEntities;
import com.example.relics.screen.RestorationTableScreenHandler;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerContext;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;

public class RestorationTableBlockEntity extends BlockEntity implements NamedScreenHandlerFactory {
    /** 0-3: фрагменты, 4: катализатор. Результат не хранится в блоке, чтобы не было дюпа. */
    public final SimpleInventory inventory = new SimpleInventory(5);

    public RestorationTableBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.RESTORATION_TABLE, pos, state);
        inventory.addListener(changed -> markDirty());
    }

    @Override
    public Text getDisplayName() {
        return Text.translatable("block.relics_excavation.restoration_table");
    }

    @Override
    public ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
        return new RestorationTableScreenHandler(syncId, playerInventory, inventory,
                ScreenHandlerContext.create(world, pos));
    }

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup lookup) {
        super.writeNbt(nbt, lookup);
        Inventories.writeNbt(nbt, inventory.getHeldStacks(), lookup);
    }

    @Override
    protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup lookup) {
        super.readNbt(nbt, lookup);
        Inventories.readNbt(nbt, inventory.getHeldStacks(), lookup);
    }
}
