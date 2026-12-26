package com.example.relics.recipe;

import com.example.relics.init.ModItems;
import java.util.List;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public final class ArtifactRecipeManager {
    private record Recipe(Item fragment, int count, Item catalyst, Item result) {}

    private static final List<Recipe> RECIPES = List.of(
            new Recipe(ModItems.BLADE_FRAGMENT, 3, Items.NETHERITE_SCRAP, ModItems.ANCIENT_BLADE),
            new Recipe(ModItems.GOLEM_SHARD, 4, Items.AMETHYST_SHARD, ModItems.GOLEM_CORE),
            new Recipe(ModItems.PORTAL_SHARD, 3, Items.AMETHYST_SHARD, ModItems.POCKET_PORTAL),
            new Recipe(ModItems.ECHO_FRAGMENT, 3, Items.ECHO_SHARD, ModItems.ECHO_BELL));

    public static boolean isCatalyst(ItemStack stack) {
        return RECIPES.stream().anyMatch(r -> stack.isOf(r.catalyst()));
    }

    /** Порядок фрагментов в слотах 0-3 не важен, лишних предметов быть не должно. */
    public static ItemStack find(Inventory input) {
        for (Recipe r : RECIPES) {
            int matching = 0;
            int other = 0;
            for (int i = 0; i < 4; i++) {
                ItemStack stack = input.getStack(i);
                if (stack.isOf(r.fragment())) matching++;
                else if (!stack.isEmpty()) other++;
            }
            if (matching == r.count() && other == 0 && input.getStack(4).isOf(r.catalyst())) {
                return new ItemStack(r.result());
            }
        }
        return ItemStack.EMPTY;
    }
}
