package com.davigj.wholecloth.core.data.server;

import com.davigj.wholecloth.core.WholeCloth;
import com.davigj.wholecloth.core.other.WCItemTags;
import com.davigj.wholecloth.core.registry.WCBlocks;
import com.davigj.wholecloth.core.registry.WCItems;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class WCRecipeProvider extends RecipeProvider {
    public WCRecipeProvider(PackOutput output) {
        super(output);
    }

    protected void buildRecipes(Consumer<FinishedRecipe> consumer) {
        register(consumer);
    }

    public static void register(Consumer<FinishedRecipe> consumer) {
        recipesBlocks(consumer);
    }

    private static void recipesBlocks(Consumer<FinishedRecipe> consumer) {
        twoByTwoPacker(consumer, RecipeCategory.BUILDING_BLOCKS, WCBlocks.CLOTH_SCRAP_BLOCK.get(), WCItems.CLOTH_SCRAP.get());

        List<Item> clothBlocks = List.of(
                WCItems.BLACK_CLOTH_SCRAP_BLOCK.get(),
                WCItems.BLUE_CLOTH_SCRAP_BLOCK.get(),
                WCItems.BROWN_CLOTH_SCRAP_BLOCK.get(),
                WCItems.CYAN_CLOTH_SCRAP_BLOCK.get(),
                WCItems.GRAY_CLOTH_SCRAP_BLOCK.get(),
                WCItems.GREEN_CLOTH_SCRAP_BLOCK.get(),
                WCItems.LIGHT_BLUE_CLOTH_SCRAP_BLOCK.get(),
                WCItems.LIGHT_GRAY_CLOTH_SCRAP_BLOCK.get(),
                WCItems.LIME_CLOTH_SCRAP_BLOCK.get(),
                WCItems.MAGENTA_CLOTH_SCRAP_BLOCK.get(),
                WCItems.ORANGE_CLOTH_SCRAP_BLOCK.get(),
                WCItems.PINK_CLOTH_SCRAP_BLOCK.get(),
                WCItems.PURPLE_CLOTH_SCRAP_BLOCK.get(),
                WCItems.RED_CLOTH_SCRAP_BLOCK.get(),
                WCItems.YELLOW_CLOTH_SCRAP_BLOCK.get(),
                WCItems.WHITE_CLOTH_SCRAP_BLOCK.get()
        );

        List<Item> clothCarpets = List.of(
                WCItems.BLACK_CLOTH_SCRAP_CARPET.get(),
                WCItems.BLUE_CLOTH_SCRAP_CARPET.get(),
                WCItems.BROWN_CLOTH_SCRAP_CARPET.get(),
                WCItems.CYAN_CLOTH_SCRAP_CARPET.get(),
                WCItems.GRAY_CLOTH_SCRAP_CARPET.get(),
                WCItems.GREEN_CLOTH_SCRAP_CARPET.get(),
                WCItems.LIGHT_BLUE_CLOTH_SCRAP_CARPET.get(),
                WCItems.LIGHT_GRAY_CLOTH_SCRAP_CARPET.get(),
                WCItems.LIME_CLOTH_SCRAP_CARPET.get(),
                WCItems.MAGENTA_CLOTH_SCRAP_CARPET.get(),
                WCItems.ORANGE_CLOTH_SCRAP_CARPET.get(),
                WCItems.PINK_CLOTH_SCRAP_CARPET.get(),
                WCItems.PURPLE_CLOTH_SCRAP_CARPET.get(),
                WCItems.RED_CLOTH_SCRAP_CARPET.get(),
                WCItems.YELLOW_CLOTH_SCRAP_CARPET.get(),
                WCItems.WHITE_CLOTH_SCRAP_CARPET.get()
        );

        for (int i = 0; i < clothCarpets.size(); i++) {
            carpet(consumer, clothCarpets.get(i), clothBlocks.get(i));
        }

        carpet(consumer, WCItems.CLOTH_SCRAP_CARPET.get(), WCItems.CLOTH_SCRAP_BLOCK.get());

        List<Item> list = List.of(Items.BLACK_DYE, Items.BLUE_DYE, Items.BROWN_DYE, Items.CYAN_DYE, Items.GRAY_DYE, Items.GREEN_DYE, Items.LIGHT_BLUE_DYE, Items.LIGHT_GRAY_DYE, Items.LIME_DYE, Items.MAGENTA_DYE, Items.ORANGE_DYE, Items.PINK_DYE, Items.PURPLE_DYE, Items.RED_DYE, Items.YELLOW_DYE, Items.WHITE_DYE);

        colorBlockWithDye(consumer, list, clothBlocks, WCItems.CLOTH_SCRAP_BLOCK.get(), "cloth_block");
        colorBlockWithDye(consumer, list, clothCarpets, WCItems.CLOTH_SCRAP_CARPET.get(), "cloth_carpet");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, WCItems.CLOTH_SCRAP.get(), 4).requires(WCItems.CLOTH_SCRAP_BLOCK.get()).group("cloth_scrap").unlockedBy("has_cloth_scrap_block", has(WCItems.CLOTH_SCRAP_BLOCK.get())).save(consumer);

    }

    public static void clothBlockDyeing(Consumer<FinishedRecipe> consumer, ItemLike clothBlock, ItemLike clothCarpet, TagKey<Item> dyeTag, String color) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, clothBlock, 1).requires(WCItemTags.CLOTH_BLOCKS).requires(dyeTag).unlockedBy("has_cloth_block", InventoryChangeTrigger.TriggerInstance.hasItems(new ItemLike[]{(ItemLike) WCItems.CLOTH_SCRAP_BLOCK.get()})).group("cloth_block").save(consumer, color + "_cloth_scrap_block_from_" + color + "_dye");
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, clothCarpet, 1).requires(WCItemTags.CLOTH_CARPETS).requires(dyeTag).unlockedBy("has_cloth_carpet", InventoryChangeTrigger.TriggerInstance.hasItems(new ItemLike[]{(ItemLike) WCItems.CLOTH_SCRAP_CARPET.get()})).group("cloth_carpet").save(consumer, color + "_cloth_scrap_carpet_from_" + color + "_dye");
    }


    protected static void colorBlockWithDye(Consumer<FinishedRecipe> p_289666_, List<Item> p_289675_, List<Item> p_289672_, Item base, String p_289641_) {
        List<Item> list = new ArrayList<>(p_289672_);
        list.add(base);
        for (int i = 0; i < p_289675_.size(); ++i) {
            Item item = p_289675_.get(i);
            Item item1 = p_289672_.get(i);
            ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, item1).requires(item).requires(Ingredient.of(list.stream().filter((p_288265_) -> {
                return !p_288265_.equals(item1);
            }).map(ItemStack::new))).group(p_289641_).unlockedBy("has_needed_dye", has(item)).save(p_289666_, new ResourceLocation(WholeCloth.MOD_ID, "dye_" + getItemName(item1)));
        }

    }
}
