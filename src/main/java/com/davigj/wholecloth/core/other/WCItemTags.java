package com.davigj.wholecloth.core.other;

import com.davigj.wholecloth.core.WholeCloth;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class WCItemTags {
    public static final TagKey<Item> CLOTH_BLOCKS = itemTag("cloth_blocks");
    public static final TagKey<Item> CLOTH_CARPETS = itemTag("cloth_carpets");

    private static TagKey<Item> itemTag(String path) {
        return ItemTags.create(new ResourceLocation(WholeCloth.MOD_ID, path));
    }
}
