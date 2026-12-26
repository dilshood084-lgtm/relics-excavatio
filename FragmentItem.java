package com.example.relics.item;

import java.util.List;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class FragmentItem extends Item {
    private final String structure;

    public FragmentItem(Settings settings, String structure) {
        super(settings);
        this.structure = structure;
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        String rarity = stack.getRarity().name().toLowerCase(java.util.Locale.ROOT);
        tooltip.add(Text.translatable("rarity.relics_excavation." + rarity).formatted(stack.getRarity().getFormatting()));
        tooltip.add(Text.translatable("structure.relics_excavation." + structure).formatted(Formatting.GRAY));
    }
}
