package com.davigj.wholecloth.core.registry;

import com.davigj.wholecloth.core.WholeCloth;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CarpetBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class WCBlocks {
    public static final DeferredRegister<Block> BLOCKS;
    public static final RegistryObject<Block> CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Block> WHITE_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Block> ORANGE_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Block> MAGENTA_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Block> LIGHT_BLUE_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Block> YELLOW_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Block> LIME_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Block> PINK_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Block> GRAY_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Block> LIGHT_GRAY_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Block> CYAN_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Block> PURPLE_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Block> BLUE_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Block> BROWN_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Block> GREEN_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Block> RED_CLOTH_SCRAP_BLOCK;
    public static final RegistryObject<Block> BLACK_CLOTH_SCRAP_BLOCK;

    public static final RegistryObject<Block> CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Block> WHITE_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Block> ORANGE_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Block> MAGENTA_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Block> LIGHT_BLUE_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Block> YELLOW_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Block> LIME_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Block> PINK_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Block> GRAY_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Block> LIGHT_GRAY_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Block> CYAN_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Block> PURPLE_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Block> BLUE_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Block> BROWN_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Block> GREEN_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Block> RED_CLOTH_SCRAP_CARPET;
    public static final RegistryObject<Block> BLACK_CLOTH_SCRAP_CARPET;

    static {
        BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, WholeCloth.MOD_ID);
        CLOTH_SCRAP_BLOCK = register("cloth_scrap_block", () -> clothScrapBlock(MapColor.TERRACOTTA_LIGHT_GRAY));
        WHITE_CLOTH_SCRAP_BLOCK = register("white_cloth_scrap_block", () -> clothScrapBlock(MapColor.SNOW));
        ORANGE_CLOTH_SCRAP_BLOCK = register("orange_cloth_scrap_block", () -> clothScrapBlock(MapColor.COLOR_ORANGE));
        MAGENTA_CLOTH_SCRAP_BLOCK = register("magenta_cloth_scrap_block", () -> clothScrapBlock(MapColor.COLOR_MAGENTA));
        LIGHT_BLUE_CLOTH_SCRAP_BLOCK = register("light_blue_cloth_scrap_block", () -> clothScrapBlock(MapColor.COLOR_LIGHT_BLUE));
        YELLOW_CLOTH_SCRAP_BLOCK = register("yellow_cloth_scrap_block", () -> clothScrapBlock(MapColor.COLOR_YELLOW));
        LIME_CLOTH_SCRAP_BLOCK = register("lime_cloth_scrap_block", () -> clothScrapBlock(MapColor.COLOR_LIGHT_GREEN));
        PINK_CLOTH_SCRAP_BLOCK = register("pink_cloth_scrap_block", () -> clothScrapBlock(MapColor.COLOR_PINK));
        GRAY_CLOTH_SCRAP_BLOCK = register("gray_cloth_scrap_block", () -> clothScrapBlock(MapColor.COLOR_GRAY));
        LIGHT_GRAY_CLOTH_SCRAP_BLOCK = register("light_gray_cloth_scrap_block", () -> clothScrapBlock(MapColor.COLOR_LIGHT_GRAY));
        CYAN_CLOTH_SCRAP_BLOCK = register("cyan_cloth_scrap_block", () -> clothScrapBlock(MapColor.COLOR_CYAN));
        PURPLE_CLOTH_SCRAP_BLOCK = register("purple_cloth_scrap_block", () -> clothScrapBlock(MapColor.COLOR_PURPLE));
        BLUE_CLOTH_SCRAP_BLOCK = register("blue_cloth_scrap_block", () -> clothScrapBlock(MapColor.COLOR_BLUE));
        BROWN_CLOTH_SCRAP_BLOCK = register("brown_cloth_scrap_block", () -> clothScrapBlock(MapColor.COLOR_BROWN));
        GREEN_CLOTH_SCRAP_BLOCK = register("green_cloth_scrap_block", () -> clothScrapBlock(MapColor.COLOR_GREEN));
        RED_CLOTH_SCRAP_BLOCK = register("red_cloth_scrap_block", () -> clothScrapBlock(MapColor.COLOR_RED));
        BLACK_CLOTH_SCRAP_BLOCK = register("black_cloth_scrap_block", () -> clothScrapBlock(MapColor.COLOR_BLACK));

        CLOTH_SCRAP_CARPET = register("cloth_scrap_carpet", () -> clothScrapCarpet(MapColor.TERRACOTTA_LIGHT_GRAY));
        WHITE_CLOTH_SCRAP_CARPET = register("white_cloth_scrap_carpet", () -> clothScrapCarpet(MapColor.SNOW));
        ORANGE_CLOTH_SCRAP_CARPET = register("orange_cloth_scrap_carpet", () -> clothScrapCarpet(MapColor.COLOR_ORANGE));
        MAGENTA_CLOTH_SCRAP_CARPET = register("magenta_cloth_scrap_carpet", () -> clothScrapCarpet(MapColor.COLOR_MAGENTA));
        LIGHT_BLUE_CLOTH_SCRAP_CARPET = register("light_blue_cloth_scrap_carpet", () -> clothScrapCarpet(MapColor.COLOR_LIGHT_BLUE));
        YELLOW_CLOTH_SCRAP_CARPET = register("yellow_cloth_scrap_carpet", () -> clothScrapCarpet(MapColor.COLOR_YELLOW));
        LIME_CLOTH_SCRAP_CARPET = register("lime_cloth_scrap_carpet", () -> clothScrapCarpet(MapColor.COLOR_LIGHT_GREEN));
        PINK_CLOTH_SCRAP_CARPET = register("pink_cloth_scrap_carpet", () -> clothScrapCarpet(MapColor.COLOR_PINK));
        GRAY_CLOTH_SCRAP_CARPET = register("gray_cloth_scrap_carpet", () -> clothScrapCarpet(MapColor.COLOR_GRAY));
        LIGHT_GRAY_CLOTH_SCRAP_CARPET = register("light_gray_cloth_scrap_carpet", () -> clothScrapCarpet(MapColor.COLOR_LIGHT_GRAY));
        CYAN_CLOTH_SCRAP_CARPET = register("cyan_cloth_scrap_carpet", () -> clothScrapCarpet(MapColor.COLOR_CYAN));
        PURPLE_CLOTH_SCRAP_CARPET = register("purple_cloth_scrap_carpet", () -> clothScrapCarpet(MapColor.COLOR_PURPLE));
        BLUE_CLOTH_SCRAP_CARPET = register("blue_cloth_scrap_carpet", () -> clothScrapCarpet(MapColor.COLOR_BLUE));
        BROWN_CLOTH_SCRAP_CARPET = register("brown_cloth_scrap_carpet", () -> clothScrapCarpet(MapColor.COLOR_BROWN));
        GREEN_CLOTH_SCRAP_CARPET = register("green_cloth_scrap_carpet", () -> clothScrapCarpet(MapColor.COLOR_GREEN));
        RED_CLOTH_SCRAP_CARPET = register("red_cloth_scrap_carpet", () -> clothScrapCarpet(MapColor.COLOR_RED));
        BLACK_CLOTH_SCRAP_CARPET = register("black_cloth_scrap_carpet", () -> clothScrapCarpet(MapColor.COLOR_BLACK));
    }

    public WCBlocks() {
    }

    public static RegistryObject<Block> register(String name, Supplier<Block> supplier) {
        return BLOCKS.register(name, supplier);
    }

    public static Block clothScrapBlock(MapColor color) {
        return new Block(BlockBehaviour.Properties.of().mapColor(color).sound(SoundType.WOOL).strength(0.8F).ignitedByLava());
    }

    public static Block clothScrapCarpet(MapColor color) {
        return new CarpetBlock(BlockBehaviour.Properties.of().mapColor(color).sound(SoundType.WOOL).strength(0.1F).ignitedByLava());
    }
}