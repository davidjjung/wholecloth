package com.davigj.wholecloth.core.registry;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;

public class WCCreativePlacements {
    public static void set(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey().equals(CreativeModeTabs.INGREDIENTS)) {
            event.accept(WCItems.CLOTH_SCRAP);
        }
        if (event.getTabKey().equals(CreativeModeTabs.BUILDING_BLOCKS)) {
            event.accept(WCItems.CLOTH_SCRAP_BLOCK);
            event.accept(WCItems.WHITE_CLOTH_SCRAP_BLOCK);
            event.accept(WCItems.LIGHT_GRAY_CLOTH_SCRAP_BLOCK);
            event.accept(WCItems.GRAY_CLOTH_SCRAP_BLOCK);
            event.accept(WCItems.BLACK_CLOTH_SCRAP_BLOCK);
            event.accept(WCItems.BROWN_CLOTH_SCRAP_BLOCK);
            event.accept(WCItems.RED_CLOTH_SCRAP_BLOCK);
            event.accept(WCItems.ORANGE_CLOTH_SCRAP_BLOCK);
            event.accept(WCItems.YELLOW_CLOTH_SCRAP_BLOCK);
            event.accept(WCItems.LIME_CLOTH_SCRAP_BLOCK);
            event.accept(WCItems.GREEN_CLOTH_SCRAP_BLOCK);
            event.accept(WCItems.CYAN_CLOTH_SCRAP_BLOCK);
            event.accept(WCItems.LIGHT_BLUE_CLOTH_SCRAP_BLOCK);
            event.accept(WCItems.BLUE_CLOTH_SCRAP_BLOCK);
            event.accept(WCItems.PURPLE_CLOTH_SCRAP_BLOCK);
            event.accept(WCItems.MAGENTA_CLOTH_SCRAP_BLOCK);
            event.accept(WCItems.PINK_CLOTH_SCRAP_BLOCK);

            event.accept(WCItems.CLOTH_SCRAP_CARPET);
            event.accept(WCItems.WHITE_CLOTH_SCRAP_CARPET);
            event.accept(WCItems.LIGHT_GRAY_CLOTH_SCRAP_CARPET);
            event.accept(WCItems.GRAY_CLOTH_SCRAP_CARPET);
            event.accept(WCItems.BLACK_CLOTH_SCRAP_CARPET);
            event.accept(WCItems.BROWN_CLOTH_SCRAP_CARPET);
            event.accept(WCItems.RED_CLOTH_SCRAP_CARPET);
            event.accept(WCItems.ORANGE_CLOTH_SCRAP_CARPET);
            event.accept(WCItems.YELLOW_CLOTH_SCRAP_CARPET);
            event.accept(WCItems.LIME_CLOTH_SCRAP_CARPET);
            event.accept(WCItems.GREEN_CLOTH_SCRAP_CARPET);
            event.accept(WCItems.CYAN_CLOTH_SCRAP_CARPET);
            event.accept(WCItems.LIGHT_BLUE_CLOTH_SCRAP_CARPET);
            event.accept(WCItems.BLUE_CLOTH_SCRAP_CARPET);
            event.accept(WCItems.PURPLE_CLOTH_SCRAP_CARPET);
            event.accept(WCItems.MAGENTA_CLOTH_SCRAP_CARPET);
            event.accept(WCItems.PINK_CLOTH_SCRAP_CARPET);
        }
    }
}
