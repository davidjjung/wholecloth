package com.davigj.wholecloth.core.registry;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

public class WCCreativePlacements {
    public static void set(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey().equals(CreativeModeTabs.INGREDIENTS)) {
            event.accept(WCItems.CLOTH_SCRAP.get());
        }
        if (event.getTabKey().equals(CreativeModeTabs.BUILDING_BLOCKS)) {
            event.accept(WCItems.CLOTH_SCRAP_BLOCK.get());
            event.accept(WCItems.WHITE_CLOTH_SCRAP_BLOCK.get());
            event.accept(WCItems.LIGHT_GRAY_CLOTH_SCRAP_BLOCK.get());
            event.accept(WCItems.GRAY_CLOTH_SCRAP_BLOCK.get());
            event.accept(WCItems.BLACK_CLOTH_SCRAP_BLOCK.get());
            event.accept(WCItems.BROWN_CLOTH_SCRAP_BLOCK.get());
            event.accept(WCItems.RED_CLOTH_SCRAP_BLOCK.get());
            event.accept(WCItems.ORANGE_CLOTH_SCRAP_BLOCK.get());
            event.accept(WCItems.YELLOW_CLOTH_SCRAP_BLOCK.get());
            event.accept(WCItems.LIME_CLOTH_SCRAP_BLOCK.get());
            event.accept(WCItems.GREEN_CLOTH_SCRAP_BLOCK.get());
            event.accept(WCItems.CYAN_CLOTH_SCRAP_BLOCK.get());
            event.accept(WCItems.LIGHT_BLUE_CLOTH_SCRAP_BLOCK.get());
            event.accept(WCItems.BLUE_CLOTH_SCRAP_BLOCK.get());
            event.accept(WCItems.PURPLE_CLOTH_SCRAP_BLOCK.get());
            event.accept(WCItems.MAGENTA_CLOTH_SCRAP_BLOCK.get());
            event.accept(WCItems.PINK_CLOTH_SCRAP_BLOCK.get());

            event.accept(WCItems.CLOTH_SCRAP_CARPET.get());
            event.accept(WCItems.WHITE_CLOTH_SCRAP_CARPET.get());
            event.accept(WCItems.LIGHT_GRAY_CLOTH_SCRAP_CARPET.get());
            event.accept(WCItems.GRAY_CLOTH_SCRAP_CARPET.get());
            event.accept(WCItems.BLACK_CLOTH_SCRAP_CARPET.get());
            event.accept(WCItems.BROWN_CLOTH_SCRAP_CARPET.get());
            event.accept(WCItems.RED_CLOTH_SCRAP_CARPET.get());
            event.accept(WCItems.ORANGE_CLOTH_SCRAP_CARPET.get());
            event.accept(WCItems.YELLOW_CLOTH_SCRAP_CARPET.get());
            event.accept(WCItems.LIME_CLOTH_SCRAP_CARPET.get());
            event.accept(WCItems.GREEN_CLOTH_SCRAP_CARPET.get());
            event.accept(WCItems.CYAN_CLOTH_SCRAP_CARPET.get());
            event.accept(WCItems.LIGHT_BLUE_CLOTH_SCRAP_CARPET.get());
            event.accept(WCItems.BLUE_CLOTH_SCRAP_CARPET.get());
            event.accept(WCItems.PURPLE_CLOTH_SCRAP_CARPET.get());
            event.accept(WCItems.MAGENTA_CLOTH_SCRAP_CARPET.get());
            event.accept(WCItems.PINK_CLOTH_SCRAP_CARPET.get());
        }
    }
}
