package com.example.relics.screen;

import com.example.relics.init.ModBlocks;
import com.example.relics.init.ModScreenHandlers;
import com.example.relics.item.FragmentItem;
import com.example.relics.recipe.ArtifactRecipeManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerContext;
import net.minecraft.screen.slot.Slot;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;

public class RestorationTableScreenHandler extends ScreenHandler {
    private static final int OUTPUT = 5;
    private final Inventory input;
    private final SimpleInventory output = new SimpleInventory(1);
    private final ScreenHandlerContext context;

    // Клиент
    public RestorationTableScreenHandler(int syncId, PlayerInventory playerInventory) {
        this(syncId, playerInventory, new SimpleInventory(5), ScreenHandlerContext.EMPTY);
    }

    // Сервер
    public RestorationTableScreenHandler(int syncId, PlayerInventory playerInventory,
                                         Inventory input, ScreenHandlerContext context) {
        super(ModScreenHandlers.RESTORATION_TABLE, syncId);
        checkSize(input, 5);
        this.input = input;
        this.context = context;

        int[][] grid = {{26, 26}, {44, 26}, {26, 44}, {44, 44}};
        for (int i = 0; i < 4; i++) {
            addSlot(new Slot(input, i, grid[i][0], grid[i][1]) {
                @Override
                public boolean canInsert(ItemStack stack) {
                    return stack.getItem() instanceof FragmentItem;
                }
            });
        }
        addSlot(new Slot(input, 4, 80, 35) {
            @Override
            public boolean canInsert(ItemStack stack) {
                return ArtifactRecipeManager.isCatalyst(stack);
            }
        });
        addSlot(new Slot(output, 0, 134, 35) {
            @Override
            public boolean canInsert(ItemStack stack) {
                return false;
            }

            @Override
            public boolean canTakeItems(PlayerEntity player) {
                // Защита от дюпа, когда стол открыт двумя игроками
                return ItemStack.areItemsEqual(ArtifactRecipeManager.find(input), getStack());
            }

            @Override
            public void onTakeItem(PlayerEntity player, ItemStack stack) {
                for (int i = 0; i < 5; i++) {
                    input.removeStack(i, 1);
                }
                input.markDirty();
                context.run((world, pos) -> world.playSound(null, pos,
                        SoundEvents.BLOCK_ANVIL_USE, SoundCategory.BLOCKS, 1.0f, 1.2f));
                updateResult();
                super.onTakeItem(player, stack);
            }
        });

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                addSlot(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            addSlot(new Slot(playerInventory, col, 8 + col * 18, 142));
        }
        updateResult();
    }

    private void updateResult() {
        output.setStack(0, ArtifactRecipeManager.find(input));
    }

    @Override
    public void sendContentUpdates() {
        updateResult();
        super.sendContentUpdates();
    }

    @Override
    public ItemStack quickMove(PlayerEntity player, int index) {
        Slot slot = slots.get(index);
        if (!slot.hasStack()) return ItemStack.EMPTY;
        if (index == OUTPUT && !slot.canTakeItems(player)) return ItemStack.EMPTY;

        ItemStack stack = slot.getStack();
        ItemStack copy = stack.copy();
        if (index <= OUTPUT) {
            if (!insertItem(stack, OUTPUT + 1, slots.size(), index == OUTPUT)) return ItemStack.EMPTY;
        } else if (!insertItem(stack, 0, OUTPUT, false)) {
            return ItemStack.EMPTY;
        }

        if (stack.isEmpty()) slot.setStack(ItemStack.EMPTY);
        else slot.markDirty();
        if (stack.getCount() == copy.getCount()) return ItemStack.EMPTY;
        slot.onTakeItem(player, stack);
        return copy;
    }

    @Override
    public boolean canUse(PlayerEntity player) {
        return canUse(context, player, ModBlocks.RESTORATION_TABLE);
    }
}
