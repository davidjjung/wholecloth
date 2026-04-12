package com.davigj.wholecloth.core.data.server;

import com.davigj.wholecloth.core.registry.WCBlocks;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;

import java.util.HashSet;
import java.util.Set;

public class WCBlockLoot extends BlockLootSubProvider {
    private final Set<Block> generatedLootTables = new HashSet();

    public WCBlockLoot() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }
    @Override
    protected void generate() {
        this.dropSelf((Block) WCBlocks.CLOTH_SCRAP_BLOCK.get());
        this.dropSelf((Block) WCBlocks.WHITE_CLOTH_SCRAP_BLOCK.get());
        this.dropSelf((Block) WCBlocks.ORANGE_CLOTH_SCRAP_BLOCK.get());
        this.dropSelf((Block) WCBlocks.MAGENTA_CLOTH_SCRAP_BLOCK.get());
        this.dropSelf((Block) WCBlocks.LIGHT_BLUE_CLOTH_SCRAP_BLOCK.get());
        this.dropSelf((Block) WCBlocks.YELLOW_CLOTH_SCRAP_BLOCK.get());
        this.dropSelf((Block) WCBlocks.LIME_CLOTH_SCRAP_BLOCK.get());
        this.dropSelf((Block) WCBlocks.PINK_CLOTH_SCRAP_BLOCK.get());
        this.dropSelf((Block) WCBlocks.GRAY_CLOTH_SCRAP_BLOCK.get());
        this.dropSelf((Block) WCBlocks.LIGHT_GRAY_CLOTH_SCRAP_BLOCK.get());
        this.dropSelf((Block) WCBlocks.CYAN_CLOTH_SCRAP_BLOCK.get());
        this.dropSelf((Block) WCBlocks.PURPLE_CLOTH_SCRAP_BLOCK.get());
        this.dropSelf((Block) WCBlocks.BLUE_CLOTH_SCRAP_BLOCK.get());
        this.dropSelf((Block) WCBlocks.BROWN_CLOTH_SCRAP_BLOCK.get());
        this.dropSelf((Block) WCBlocks.GREEN_CLOTH_SCRAP_BLOCK.get());
        this.dropSelf((Block) WCBlocks.RED_CLOTH_SCRAP_BLOCK.get());
        this.dropSelf((Block) WCBlocks.BLACK_CLOTH_SCRAP_BLOCK.get());

        this.dropSelf((Block) WCBlocks.CLOTH_SCRAP_CARPET.get());
        this.dropSelf((Block) WCBlocks.WHITE_CLOTH_SCRAP_CARPET.get());
        this.dropSelf((Block) WCBlocks.ORANGE_CLOTH_SCRAP_CARPET.get());
        this.dropSelf((Block) WCBlocks.MAGENTA_CLOTH_SCRAP_CARPET.get());
        this.dropSelf((Block) WCBlocks.LIGHT_BLUE_CLOTH_SCRAP_CARPET.get());
        this.dropSelf((Block) WCBlocks.YELLOW_CLOTH_SCRAP_CARPET.get());
        this.dropSelf((Block) WCBlocks.LIME_CLOTH_SCRAP_CARPET.get());
        this.dropSelf((Block) WCBlocks.PINK_CLOTH_SCRAP_CARPET.get());
        this.dropSelf((Block) WCBlocks.GRAY_CLOTH_SCRAP_CARPET.get());
        this.dropSelf((Block) WCBlocks.LIGHT_GRAY_CLOTH_SCRAP_CARPET.get());
        this.dropSelf((Block) WCBlocks.CYAN_CLOTH_SCRAP_CARPET.get());
        this.dropSelf((Block) WCBlocks.PURPLE_CLOTH_SCRAP_CARPET.get());
        this.dropSelf((Block) WCBlocks.BLUE_CLOTH_SCRAP_CARPET.get());
        this.dropSelf((Block) WCBlocks.BROWN_CLOTH_SCRAP_CARPET.get());
        this.dropSelf((Block) WCBlocks.GREEN_CLOTH_SCRAP_CARPET.get());
        this.dropSelf((Block) WCBlocks.RED_CLOTH_SCRAP_CARPET.get());
        this.dropSelf((Block) WCBlocks.BLACK_CLOTH_SCRAP_CARPET.get());
    }

    protected void add(Block block, LootTable.Builder builder) {
        this.generatedLootTables.add(block);
        this.map.put(block.getLootTable(), builder);
    }

    protected Iterable<Block> getKnownBlocks() {
        return this.generatedLootTables;
    }
}
