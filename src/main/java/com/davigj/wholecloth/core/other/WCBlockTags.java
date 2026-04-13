package com.davigj.wholecloth.core.other;

import com.davigj.wholecloth.core.WholeCloth;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class WCBlockTags {
    public static final TagKey<Block> CLOTH_BLOCKS = blockTag("cloth_blocks");
    public static final TagKey<Block> CLOTH_CARPETS = blockTag("cloth_carpets");

    private static TagKey<Block> blockTag(String path) {
        return BlockTags.create(ResourceLocation.fromNamespaceAndPath(WholeCloth.MOD_ID, path));
    }
}
