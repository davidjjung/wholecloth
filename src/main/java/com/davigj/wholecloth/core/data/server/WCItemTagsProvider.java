package com.davigj.wholecloth.core.data.server;

import com.davigj.wholecloth.core.WholeCloth;
import com.davigj.wholecloth.core.other.WCBlockTags;
import com.davigj.wholecloth.core.other.WCItemTags;
import com.davigj.wholecloth.core.registry.WCItems;
import com.davigj.wholecloth.core.registry.WCItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

public class WCItemTagsProvider extends ItemTagsProvider {

    public WCItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, CompletableFuture<TagsProvider.TagLookup<Block>> blockTagProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, provider, blockTagProvider, WholeCloth.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider p_256380_) {
        this.tag(ItemTags.DAMPENS_VIBRATIONS).add(
                WCItems.CLOTH_SCRAP_BLOCK.get(),
                WCItems.WHITE_CLOTH_SCRAP_BLOCK.get(),
                WCItems.ORANGE_CLOTH_SCRAP_BLOCK.get(),
                WCItems.MAGENTA_CLOTH_SCRAP_BLOCK.get(),
                WCItems.LIGHT_BLUE_CLOTH_SCRAP_BLOCK.get(),
                WCItems.YELLOW_CLOTH_SCRAP_BLOCK.get(),
                WCItems.LIME_CLOTH_SCRAP_BLOCK.get(),
                WCItems.PINK_CLOTH_SCRAP_BLOCK.get(),
                WCItems.GRAY_CLOTH_SCRAP_BLOCK.get(),
                WCItems.LIGHT_GRAY_CLOTH_SCRAP_BLOCK.get(),
                WCItems.CYAN_CLOTH_SCRAP_BLOCK.get(),
                WCItems.PURPLE_CLOTH_SCRAP_BLOCK.get(),
                WCItems.BLUE_CLOTH_SCRAP_BLOCK.get(),
                WCItems.BROWN_CLOTH_SCRAP_BLOCK.get(),
                WCItems.GREEN_CLOTH_SCRAP_BLOCK.get(),
                WCItems.RED_CLOTH_SCRAP_BLOCK.get(),
                WCItems.BLACK_CLOTH_SCRAP_BLOCK.get(),

                WCItems.CLOTH_SCRAP_CARPET.get(),
                WCItems.WHITE_CLOTH_SCRAP_CARPET.get(),
                WCItems.ORANGE_CLOTH_SCRAP_CARPET.get(),
                WCItems.MAGENTA_CLOTH_SCRAP_CARPET.get(),
                WCItems.LIGHT_BLUE_CLOTH_SCRAP_CARPET.get(),
                WCItems.YELLOW_CLOTH_SCRAP_CARPET.get(),
                WCItems.LIME_CLOTH_SCRAP_CARPET.get(),
                WCItems.PINK_CLOTH_SCRAP_CARPET.get(),
                WCItems.GRAY_CLOTH_SCRAP_CARPET.get(),
                WCItems.LIGHT_GRAY_CLOTH_SCRAP_CARPET.get(),
                WCItems.CYAN_CLOTH_SCRAP_CARPET.get(),
                WCItems.PURPLE_CLOTH_SCRAP_CARPET.get(),
                WCItems.BLUE_CLOTH_SCRAP_CARPET.get(),
                WCItems.BROWN_CLOTH_SCRAP_CARPET.get(),
                WCItems.GREEN_CLOTH_SCRAP_CARPET.get(),
                WCItems.RED_CLOTH_SCRAP_CARPET.get(),
                WCItems.BLACK_CLOTH_SCRAP_CARPET.get()
        );

        this.copy(WCBlockTags.CLOTH_BLOCKS, WCItemTags.CLOTH_BLOCKS);
        this.copy(WCBlockTags.CLOTH_CARPETS, WCItemTags.CLOTH_CARPETS);
    }
}
