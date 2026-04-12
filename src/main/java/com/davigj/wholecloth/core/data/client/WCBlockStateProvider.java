package com.davigj.wholecloth.core.data.client;

import com.davigj.wholecloth.core.WholeCloth;
import com.davigj.wholecloth.core.registry.WCBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Objects;

public class WCBlockStateProvider extends BlockStateProvider {
    public WCBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, WholeCloth.MOD_ID, exFileHelper);
    }
    @Override
    protected void registerStatesAndModels() {
        this.block(WCBlocks.CLOTH_SCRAP_BLOCK.get());
        this.block(WCBlocks.WHITE_CLOTH_SCRAP_BLOCK.get());
        this.block(WCBlocks.ORANGE_CLOTH_SCRAP_BLOCK.get());
        this.block(WCBlocks.MAGENTA_CLOTH_SCRAP_BLOCK.get());
        this.block(WCBlocks.LIGHT_BLUE_CLOTH_SCRAP_BLOCK.get());
        this.block(WCBlocks.YELLOW_CLOTH_SCRAP_BLOCK.get());
        this.block(WCBlocks.LIME_CLOTH_SCRAP_BLOCK.get());
        this.block(WCBlocks.PINK_CLOTH_SCRAP_BLOCK.get());
        this.block(WCBlocks.GRAY_CLOTH_SCRAP_BLOCK.get());
        this.block(WCBlocks.LIGHT_GRAY_CLOTH_SCRAP_BLOCK.get());
        this.block(WCBlocks.CYAN_CLOTH_SCRAP_BLOCK.get());
        this.block(WCBlocks.PURPLE_CLOTH_SCRAP_BLOCK.get());
        this.block(WCBlocks.BLUE_CLOTH_SCRAP_BLOCK.get());
        this.block(WCBlocks.BROWN_CLOTH_SCRAP_BLOCK.get());
        this.block(WCBlocks.GREEN_CLOTH_SCRAP_BLOCK.get());
        this.block(WCBlocks.RED_CLOTH_SCRAP_BLOCK.get());
        this.block(WCBlocks.BLACK_CLOTH_SCRAP_BLOCK.get());


    }

    public void block(Block block) {
        this.simpleBlock(block, this.cubeAll(block));
        this.blockItem(block);
    }

    public void blockItem(Block block) {
        this.simpleBlockItem(block, new ModelFile.ExistingModelFile(this.blockTexture(block), this.models().existingFileHelper));
    }
    private String name(Block block) {
        return Objects.requireNonNull(ForgeRegistries.BLOCKS.getKey(block)).getPath();
    }
}
