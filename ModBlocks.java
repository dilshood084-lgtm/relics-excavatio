package com.example.relics.init;

import com.example.relics.RelicsExcavation;
import com.example.relics.block.RestorationTableBlock;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;

public final class ModBlocks {
    public static final Block RESTORATION_TABLE = Registry.register(Registries.BLOCK,
            RelicsExcavation.id("restoration_table"),
            new RestorationTableBlock(AbstractBlock.Settings.create()
                    .strength(2.5f).sounds(BlockSoundGroup.WOOD)));

    public static void register() {}
}
