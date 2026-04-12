package com.davigj.wholecloth.core.data.server;

import com.davigj.wholecloth.core.WholeCloth;
import com.davigj.wholecloth.core.other.WCBlockTags;
import com.davigj.wholecloth.core.registry.WCBlocks;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

public class WCBlockTagsProvider extends BlockTagsProvider {
    public WCBlockTagsProvider(PackOutput output, CompletableFuture<Provider> provider, ExistingFileHelper helper) {
        super(output, provider, WholeCloth.MOD_ID, helper);
    }

    @Override
    public void addTags(Provider provider) {
        this.tag(BlockTags.DAMPENS_VIBRATIONS).add(
                WCBlocks.CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.WHITE_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.ORANGE_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.MAGENTA_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.LIGHT_BLUE_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.YELLOW_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.LIME_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.PINK_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.GRAY_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.LIGHT_GRAY_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.CYAN_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.PURPLE_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.BLUE_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.BROWN_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.GREEN_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.RED_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.BLACK_CLOTH_SCRAP_BLOCK.get(),

                WCBlocks.CLOTH_SCRAP_CARPET.get(),
                WCBlocks.WHITE_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.ORANGE_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.MAGENTA_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.LIGHT_BLUE_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.YELLOW_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.LIME_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.PINK_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.GRAY_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.LIGHT_GRAY_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.CYAN_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.PURPLE_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.BLUE_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.BROWN_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.GREEN_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.RED_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.BLACK_CLOTH_SCRAP_CARPET.get()
        );
        this.tag(BlockTags.OCCLUDES_VIBRATION_SIGNALS).add(
                WCBlocks.CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.WHITE_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.ORANGE_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.MAGENTA_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.LIGHT_BLUE_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.YELLOW_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.LIME_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.PINK_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.GRAY_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.LIGHT_GRAY_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.CYAN_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.PURPLE_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.BLUE_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.BROWN_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.GREEN_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.RED_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.BLACK_CLOTH_SCRAP_BLOCK.get(),

                WCBlocks.CLOTH_SCRAP_CARPET.get(),
                WCBlocks.WHITE_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.ORANGE_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.MAGENTA_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.LIGHT_BLUE_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.YELLOW_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.LIME_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.PINK_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.GRAY_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.LIGHT_GRAY_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.CYAN_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.PURPLE_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.BLUE_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.BROWN_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.GREEN_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.RED_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.BLACK_CLOTH_SCRAP_CARPET.get()
        );
        this.tag(WCBlockTags.CLOTH_BLOCKS).add(
                WCBlocks.CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.WHITE_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.ORANGE_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.MAGENTA_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.LIGHT_BLUE_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.YELLOW_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.LIME_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.PINK_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.GRAY_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.LIGHT_GRAY_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.CYAN_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.PURPLE_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.BLUE_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.BROWN_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.GREEN_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.RED_CLOTH_SCRAP_BLOCK.get(),
                WCBlocks.BLACK_CLOTH_SCRAP_BLOCK.get()
        );

        this.tag(WCBlockTags.CLOTH_CARPETS).add(
                WCBlocks.CLOTH_SCRAP_CARPET.get(),
                WCBlocks.WHITE_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.ORANGE_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.MAGENTA_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.LIGHT_BLUE_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.YELLOW_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.LIME_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.PINK_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.GRAY_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.LIGHT_GRAY_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.CYAN_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.PURPLE_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.BLUE_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.BROWN_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.GREEN_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.RED_CLOTH_SCRAP_CARPET.get(),
                WCBlocks.BLACK_CLOTH_SCRAP_CARPET.get()
        );
    }

}
