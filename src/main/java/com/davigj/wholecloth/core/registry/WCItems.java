package com.davigj.wholecloth.core.registry;

import com.davigj.wholecloth.core.WholeCloth;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class WCItems {
    public static final DeferredRegister<Item> ITEMS;

    public static final RegistryObject<Item> CLOTH_SCRAP;

    public static final RegistryObject<Item> CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Item> WHITE_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Item> ORANGE_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Item> MAGENTA_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Item> LIGHT_BLUE_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Item> YELLOW_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Item> LIME_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Item> PINK_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Item> GRAY_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Item> LIGHT_GRAY_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Item> CYAN_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Item> PURPLE_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Item> BLUE_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Item> BROWN_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Item> GREEN_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Item> RED_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Item> BLACK_CLOTH_SCRAP_BLOCK;

    public static final RegistryObject<Item> CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Item> WHITE_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Item> ORANGE_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Item> MAGENTA_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Item> LIGHT_BLUE_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Item> YELLOW_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Item> LIME_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Item> PINK_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Item> GRAY_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Item> LIGHT_GRAY_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Item> CYAN_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Item> PURPLE_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Item> BLUE_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Item> BROWN_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Item> GREEN_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Item> RED_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Item> BLACK_CLOTH_SCRAP_CARPET;

    static {
        ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, WholeCloth.MOD_ID);
        CLOTH_SCRAP = register("cloth_scrap", () -> new Item(new Item.Properties()));

        CLOTH_SCRAP_BLOCK = register("cloth_scrap_block", () -> {
            return new BlockItem((Block) WCBlocks.CLOTH_SCRAP_BLOCK.get(), basicItem());
        });
        WHITE_CLOTH_SCRAP_BLOCK = register("white_cloth_scrap_block", () -> {
            return new BlockItem((Block) WCBlocks.WHITE_CLOTH_SCRAP_BLOCK.get(), basicItem());
        });
        ORANGE_CLOTH_SCRAP_BLOCK = register("orange_cloth_scrap_block", () -> {
            return new BlockItem((Block) WCBlocks.ORANGE_CLOTH_SCRAP_BLOCK.get(), basicItem());
        });
        MAGENTA_CLOTH_SCRAP_BLOCK = register("magenta_cloth_scrap_block", () -> {
            return new BlockItem((Block) WCBlocks.MAGENTA_CLOTH_SCRAP_BLOCK.get(), basicItem());
        });
        LIGHT_BLUE_CLOTH_SCRAP_BLOCK = register("light_blue_cloth_scrap_block", () -> {
            return new BlockItem((Block) WCBlocks.LIGHT_BLUE_CLOTH_SCRAP_BLOCK.get(), basicItem());
        });
        YELLOW_CLOTH_SCRAP_BLOCK = register("yellow_cloth_scrap_block", () -> {
            return new BlockItem((Block) WCBlocks.YELLOW_CLOTH_SCRAP_BLOCK.get(), basicItem());
        });
        LIME_CLOTH_SCRAP_BLOCK = register("lime_cloth_scrap_block", () -> {
            return new BlockItem((Block) WCBlocks.LIME_CLOTH_SCRAP_BLOCK.get(), basicItem());
        });
        PINK_CLOTH_SCRAP_BLOCK = register("pink_cloth_scrap_block", () -> {
            return new BlockItem((Block) WCBlocks.PINK_CLOTH_SCRAP_BLOCK.get(), basicItem());
        });
        GRAY_CLOTH_SCRAP_BLOCK = register("gray_cloth_scrap_block", () -> {
            return new BlockItem((Block) WCBlocks.GRAY_CLOTH_SCRAP_BLOCK.get(), basicItem());
        });
        LIGHT_GRAY_CLOTH_SCRAP_BLOCK = register("light_gray_cloth_scrap_block", () -> {
            return new BlockItem((Block) WCBlocks.LIGHT_GRAY_CLOTH_SCRAP_BLOCK.get(), basicItem());
        });
        CYAN_CLOTH_SCRAP_BLOCK = register("cyan_cloth_scrap_block", () -> {
            return new BlockItem((Block) WCBlocks.CYAN_CLOTH_SCRAP_BLOCK.get(), basicItem());
        });
        PURPLE_CLOTH_SCRAP_BLOCK = register("purple_cloth_scrap_block", () -> {
            return new BlockItem((Block) WCBlocks.PURPLE_CLOTH_SCRAP_BLOCK.get(), basicItem());
        });
        BLUE_CLOTH_SCRAP_BLOCK = register("blue_cloth_scrap_block", () -> {
            return new BlockItem((Block) WCBlocks.BLUE_CLOTH_SCRAP_BLOCK.get(), basicItem());
        });
        BROWN_CLOTH_SCRAP_BLOCK = register("brown_cloth_scrap_block", () -> {
            return new BlockItem((Block) WCBlocks.BROWN_CLOTH_SCRAP_BLOCK.get(), basicItem());
        });
        GREEN_CLOTH_SCRAP_BLOCK = register("green_cloth_scrap_block", () -> {
            return new BlockItem((Block) WCBlocks.GREEN_CLOTH_SCRAP_BLOCK.get(), basicItem());
        });
        RED_CLOTH_SCRAP_BLOCK = register("red_cloth_scrap_block", () -> {
            return new BlockItem((Block) WCBlocks.RED_CLOTH_SCRAP_BLOCK.get(), basicItem());
        });
        BLACK_CLOTH_SCRAP_BLOCK = register("black_cloth_scrap_block", () -> {
            return new BlockItem((Block) WCBlocks.BLACK_CLOTH_SCRAP_BLOCK.get(), basicItem());
        });

        CLOTH_SCRAP_CARPET = register("cloth_scrap_carpet", () -> {
            return new BlockItem((Block) WCBlocks.CLOTH_SCRAP_CARPET.get(), basicItem());
        });
        WHITE_CLOTH_SCRAP_CARPET = register("white_cloth_scrap_carpet", () -> {
            return new BlockItem((Block) WCBlocks.WHITE_CLOTH_SCRAP_CARPET.get(), basicItem());
        });
        ORANGE_CLOTH_SCRAP_CARPET = register("orange_cloth_scrap_carpet", () -> {
            return new BlockItem((Block) WCBlocks.ORANGE_CLOTH_SCRAP_CARPET.get(), basicItem());
        });
        MAGENTA_CLOTH_SCRAP_CARPET = register("magenta_cloth_scrap_carpet", () -> {
            return new BlockItem((Block) WCBlocks.MAGENTA_CLOTH_SCRAP_CARPET.get(), basicItem());
        });
        LIGHT_BLUE_CLOTH_SCRAP_CARPET = register("light_blue_cloth_scrap_carpet", () -> {
            return new BlockItem((Block) WCBlocks.LIGHT_BLUE_CLOTH_SCRAP_CARPET.get(), basicItem());
        });
        YELLOW_CLOTH_SCRAP_CARPET = register("yellow_cloth_scrap_carpet", () -> {
            return new BlockItem((Block) WCBlocks.YELLOW_CLOTH_SCRAP_CARPET.get(), basicItem());
        });
        LIME_CLOTH_SCRAP_CARPET = register("lime_cloth_scrap_carpet", () -> {
            return new BlockItem((Block) WCBlocks.LIME_CLOTH_SCRAP_CARPET.get(), basicItem());
        });
        PINK_CLOTH_SCRAP_CARPET = register("pink_cloth_scrap_carpet", () -> {
            return new BlockItem((Block) WCBlocks.PINK_CLOTH_SCRAP_CARPET.get(), basicItem());
        });
        GRAY_CLOTH_SCRAP_CARPET = register("gray_cloth_scrap_carpet", () -> {
            return new BlockItem((Block) WCBlocks.GRAY_CLOTH_SCRAP_CARPET.get(), basicItem());
        });
        LIGHT_GRAY_CLOTH_SCRAP_CARPET = register("light_gray_cloth_scrap_carpet", () -> {
            return new BlockItem((Block) WCBlocks.LIGHT_GRAY_CLOTH_SCRAP_CARPET.get(), basicItem());
        });
        CYAN_CLOTH_SCRAP_CARPET = register("cyan_cloth_scrap_carpet", () -> {
            return new BlockItem((Block) WCBlocks.CYAN_CLOTH_SCRAP_CARPET.get(), basicItem());
        });
        PURPLE_CLOTH_SCRAP_CARPET = register("purple_cloth_scrap_carpet", () -> {
            return new BlockItem((Block) WCBlocks.PURPLE_CLOTH_SCRAP_CARPET.get(), basicItem());
        });
        BLUE_CLOTH_SCRAP_CARPET = register("blue_cloth_scrap_carpet", () -> {
            return new BlockItem((Block) WCBlocks.BLUE_CLOTH_SCRAP_CARPET.get(), basicItem());
        });
        BROWN_CLOTH_SCRAP_CARPET = register("brown_cloth_scrap_carpet", () -> {
            return new BlockItem((Block) WCBlocks.BROWN_CLOTH_SCRAP_CARPET.get(), basicItem());
        });
        GREEN_CLOTH_SCRAP_CARPET = register("green_cloth_scrap_carpet", () -> {
            return new BlockItem((Block) WCBlocks.GREEN_CLOTH_SCRAP_CARPET.get(), basicItem());
        });
        RED_CLOTH_SCRAP_CARPET = register("red_cloth_scrap_carpet", () -> {
            return new BlockItem((Block) WCBlocks.RED_CLOTH_SCRAP_CARPET.get(), basicItem());
        });
        BLACK_CLOTH_SCRAP_CARPET = register("black_cloth_scrap_carpet", () -> {
            return new BlockItem((Block) WCBlocks.BLACK_CLOTH_SCRAP_CARPET.get(), basicItem());
        });
    }

    public static Item.Properties basicItem() {
        return new Item.Properties();
    }

    public WCItems() {
    }

    public static RegistryObject<Item> register(String name, Supplier<Item> supplier) {
        return ITEMS.register(name, supplier);
    }
}
