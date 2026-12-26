package com.example.relics.init;

import com.example.relics.RelicsExcavation;
import com.example.relics.block.entity.RestorationTableBlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public final class ModBlockEntities {
    public static final BlockEntityType<RestorationTableBlockEntity> RESTORATION_TABLE = Registry.register(
            Registries.BLOCK_ENTITY_TYPE, RelicsExcavation.id("restoration_table"),
            BlockEntityType.Builder.create(RestorationTableBlockEntity::new, ModBlocks.RESTORATION_TABLE).build(null));

    public static void register() {}
}
