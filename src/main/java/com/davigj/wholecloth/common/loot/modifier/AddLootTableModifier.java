package com.davigj.wholecloth.common.loot.modifier;

import com.google.common.base.Suppliers;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.AddTableLootModifier;
import vectorwing.farmersdelight.common.Configuration;

import javax.annotation.Nonnull;
import java.util.Objects;
import java.util.function.Supplier;

public class AddLootTableModifier extends AddTableLootModifier {
    public static final Supplier<MapCodec<AddLootTableModifier>> CODEC = Suppliers.memoize(() -> {
        return RecordCodecBuilder.mapCodec((inst) -> {
            return codecStart(inst).and(ResourceKey.codec(Registries.LOOT_TABLE).fieldOf("lootTable").forGetter((m) -> {
                return m.lootTable;
            })).apply(inst, AddLootTableModifier::new);
        });
    });
    private final ResourceKey<LootTable> lootTable;

    protected AddLootTableModifier(LootItemCondition[] conditionsIn, ResourceKey<LootTable> lootTable) {
        super(conditionsIn, lootTable);
        this.lootTable = lootTable;
    }

    @Nonnull
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        if ((Boolean) Configuration.GENERATE_FD_CHEST_LOOT.get()) {
            context.getResolver().get(Registries.LOOT_TABLE, this.lootTable).ifPresent((extraTable) -> {
                LootTable var10000 = (LootTable)extraTable.value();
                ServerLevel var10002 = context.getLevel();
                Objects.requireNonNull(generatedLoot);
                var10000.getRandomItemsRaw(context, LootTable.createStackSplitter(var10002, generatedLoot::add));
            });
        }

        return generatedLoot;
    }
}