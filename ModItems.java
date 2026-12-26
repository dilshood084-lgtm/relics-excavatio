package com.example.relics.init;

import com.example.relics.RelicsExcavation;
import com.example.relics.item.FragmentItem;
import com.example.relics.item.artifacts.AncientBladeItem;
import com.example.relics.item.artifacts.EchoBellItem;
import com.example.relics.item.artifacts.GolemCoreItem;
import com.example.relics.item.artifacts.PocketPortalItem;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Rarity;

public final class ModItems {
    public static final Item BLADE_FRAGMENT = add("ancient_blade_fragment",
            new FragmentItem(new Item.Settings().rarity(Rarity.RARE), "bastion"));
    public static final Item GOLEM_SHARD = add("golem_core_shard",
            new FragmentItem(new Item.Settings().rarity(Rarity.UNCOMMON), "temple"));
    public static final Item PORTAL_SHARD = add("portal_shard",
            new FragmentItem(new Item.Settings().rarity(Rarity.RARE), "stronghold"));
    public static final Item ECHO_FRAGMENT = add("echo_bell_fragment",
            new FragmentItem(new Item.Settings().rarity(Rarity.EPIC), "ancient_city"));

    public static final Item ANCIENT_BLADE = add("ancient_blade",
            new AncientBladeItem(new Item.Settings().rarity(Rarity.EPIC).fireproof()));
    public static final Item GOLEM_CORE = add("golem_core",
            new GolemCoreItem(new Item.Settings().rarity(Rarity.EPIC)));
    public static final Item POCKET_PORTAL = add("pocket_portal",
            new PocketPortalItem(new Item.Settings().rarity(Rarity.EPIC)));
    public static final Item ECHO_BELL = add("echo_bell",
            new EchoBellItem(new Item.Settings().rarity(Rarity.EPIC)));

    public static final Item RESTORATION_TABLE = add("restoration_table",
            new BlockItem(ModBlocks.RESTORATION_TABLE, new Item.Settings()));

    private static Item add(String name, Item item) {
        return Registry.register(Registries.ITEM, RelicsExcavation.id(name), item);
    }

    public static void register() {}
}
