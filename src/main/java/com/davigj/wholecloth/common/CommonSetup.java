package com.davigj.wholecloth.common;

import com.davigj.wholecloth.core.mixin.IFireBlockInvoker;
import com.davigj.wholecloth.core.registry.WCBlocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FireBlock;

public class CommonSetup {
    public static void init() {
        registerFlammable(WCBlocks.CLOTH_SCRAP_BLOCK.get(), 30, 60);

        registerFlammable(WCBlocks.WHITE_CLOTH_SCRAP_BLOCK.get(), 30, 60);
        registerFlammable(WCBlocks.ORANGE_CLOTH_SCRAP_BLOCK.get(), 30, 60);
        registerFlammable(WCBlocks.MAGENTA_CLOTH_SCRAP_BLOCK.get(), 30, 60);
        registerFlammable(WCBlocks.LIGHT_BLUE_CLOTH_SCRAP_BLOCK.get(), 30, 60);
        registerFlammable(WCBlocks.YELLOW_CLOTH_SCRAP_BLOCK.get(), 30, 60);
        registerFlammable(WCBlocks.LIME_CLOTH_SCRAP_BLOCK.get(), 30, 60);
        registerFlammable(WCBlocks.PINK_CLOTH_SCRAP_BLOCK.get(), 30, 60);
        registerFlammable(WCBlocks.GRAY_CLOTH_SCRAP_BLOCK.get(), 30, 60);
        registerFlammable(WCBlocks.LIGHT_GRAY_CLOTH_SCRAP_BLOCK.get(), 30, 60);
        registerFlammable(WCBlocks.CYAN_CLOTH_SCRAP_BLOCK.get(), 30, 60);
        registerFlammable(WCBlocks.PURPLE_CLOTH_SCRAP_BLOCK.get(), 30, 60);
        registerFlammable(WCBlocks.BLUE_CLOTH_SCRAP_BLOCK.get(), 30, 60);
        registerFlammable(WCBlocks.BROWN_CLOTH_SCRAP_BLOCK.get(), 30, 60);
        registerFlammable(WCBlocks.GREEN_CLOTH_SCRAP_BLOCK.get(), 30, 60);
        registerFlammable(WCBlocks.RED_CLOTH_SCRAP_BLOCK.get(), 30, 60);
        registerFlammable(WCBlocks.BLACK_CLOTH_SCRAP_BLOCK.get(), 30, 60);

        registerFlammable(WCBlocks.CLOTH_SCRAP_CARPET.get(), 60, 20);

        registerFlammable(WCBlocks.WHITE_CLOTH_SCRAP_CARPET.get(), 60, 20);
        registerFlammable(WCBlocks.ORANGE_CLOTH_SCRAP_CARPET.get(), 60, 20);
        registerFlammable(WCBlocks.MAGENTA_CLOTH_SCRAP_CARPET.get(), 60, 20);
        registerFlammable(WCBlocks.LIGHT_BLUE_CLOTH_SCRAP_CARPET.get(), 60, 20);
        registerFlammable(WCBlocks.YELLOW_CLOTH_SCRAP_CARPET.get(), 60, 20);
        registerFlammable(WCBlocks.LIME_CLOTH_SCRAP_CARPET.get(), 60, 20);
        registerFlammable(WCBlocks.PINK_CLOTH_SCRAP_CARPET.get(), 60, 20);
        registerFlammable(WCBlocks.GRAY_CLOTH_SCRAP_CARPET.get(), 60, 20);
        registerFlammable(WCBlocks.LIGHT_GRAY_CLOTH_SCRAP_CARPET.get(), 60, 20);
        registerFlammable(WCBlocks.CYAN_CLOTH_SCRAP_CARPET.get(), 60, 20);
        registerFlammable(WCBlocks.PURPLE_CLOTH_SCRAP_CARPET.get(), 60, 20);
        registerFlammable(WCBlocks.BLUE_CLOTH_SCRAP_CARPET.get(), 60, 20);
        registerFlammable(WCBlocks.BROWN_CLOTH_SCRAP_CARPET.get(), 60, 20);
        registerFlammable(WCBlocks.GREEN_CLOTH_SCRAP_CARPET.get(), 60, 20);
        registerFlammable(WCBlocks.RED_CLOTH_SCRAP_CARPET.get(), 60, 20);
        registerFlammable(WCBlocks.BLACK_CLOTH_SCRAP_CARPET.get(), 60, 20);
    }

    public static void registerFlammable(Block block, int encouragement, int flammability) {
        FireBlock fire = (FireBlock) Blocks.FIRE;
        ((IFireBlockInvoker)fire).callSetFlammable(block, encouragement, flammability);
    }
}
