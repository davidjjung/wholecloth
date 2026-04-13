package com.davigj.wholecloth.core.registry;

import com.davigj.wholecloth.common.loot.modifier.AddItemModifier;
import com.davigj.wholecloth.common.loot.modifier.AddLootTableModifier;
import com.davigj.wholecloth.core.WholeCloth;
import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class WCLootModifiers {
    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> LOOT_MODIFIERS;

    public static final Supplier<MapCodec<? extends IGlobalLootModifier>> ADD_ITEM;
    public static final Supplier<MapCodec<? extends IGlobalLootModifier>> ADD_LOOT_TABLE;

    static {
        LOOT_MODIFIERS = DeferredRegister.create(NeoForgeRegistries.GLOBAL_LOOT_MODIFIER_SERIALIZERS, WholeCloth.MOD_ID);

        ADD_ITEM = LOOT_MODIFIERS.register("add_item", AddItemModifier.CODEC);
        ADD_LOOT_TABLE = LOOT_MODIFIERS.register("add_loot_table", AddLootTableModifier.CODEC);
    }
}
