package com.davigj.wholecloth.core;

import com.davigj.wholecloth.common.CommonSetup;
import com.davigj.wholecloth.core.data.client.WCBlockStateProvider;
import com.davigj.wholecloth.core.data.server.WCBlockLoot;
import com.davigj.wholecloth.core.data.server.WCBlockTagsProvider;
import com.davigj.wholecloth.core.data.server.WCItemTagsProvider;
import com.davigj.wholecloth.core.data.server.WCRecipeProvider;
import com.davigj.wholecloth.core.registry.WCBlocks;
import com.davigj.wholecloth.core.registry.WCCreativePlacements;
import com.davigj.wholecloth.core.registry.WCItems;
import com.davigj.wholecloth.core.registry.WCLootModifiers;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.event.AddPackFindersEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Mod(WholeCloth.MOD_ID)
public class WholeCloth {
    public static final String MOD_ID = "wholecloth";

    public WholeCloth() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModLoadingContext context = ModLoadingContext.get();
        MinecraftForge.EVENT_BUS.register(this);

        WCItems.ITEMS.register(bus);
        WCBlocks.BLOCKS.register(bus);
        WCLootModifiers.LOOT_MODIFIERS.register(bus);
        bus.addListener(WCCreativePlacements::set);

        bus.addListener(this::commonSetup);
        bus.addListener(this::clientSetup);
        bus.addListener(this::dataSetup);
        bus.addListener(this::addOverridePacks);
        context.registerConfig(ModConfig.Type.COMMON, WCConfig.COMMON_SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            CommonSetup.init();
        });
    }

    private void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {

        });
    }

    private void dataSetup(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> provider = event.getLookupProvider();
        ExistingFileHelper helper = event.getExistingFileHelper();

        boolean includeServer = event.includeServer();
        WCBlockTagsProvider blockTags = new WCBlockTagsProvider(output, provider, helper);
        generator.addProvider(includeServer, blockTags);
        generator.addProvider(event.includeServer(), new WCItemTagsProvider(output, provider, blockTags.contentsGetter(), helper));
        generator.addProvider(event.includeServer(), new LootTableProvider(output, Collections.emptySet(), List.of(new LootTableProvider.SubProviderEntry(WCBlockLoot::new, LootContextParamSets.BLOCK))));
        generator.addProvider(event.includeServer(), new WCRecipeProvider(output));

        boolean includeClient = event.includeClient();
        generator.addProvider(includeClient, new WCBlockStateProvider(output, helper));
    }

    private void addOverridePacks(AddPackFindersEvent event) {
        if (event.getPackType() == PackType.SERVER_DATA) {
            var resourcePath = ModList.get().getModFileById(MOD_ID).getFile().findResource("data_overrides");

            var packId = "wholecloth_data_overrides";
            var packTitle = Component.literal("Whole Cloth Data Overrides");


            var packInfo = Pack.readMetaAndCreate(
                    packId,
                    packTitle,
                    true,
                    (id) -> new PathPackResources(id, resourcePath, true),
                    PackType.SERVER_DATA,
                    Pack.Position.TOP,
                    PackSource.BUILT_IN
            );

            if (packInfo != null) {
                event.addRepositorySource((consumer) -> consumer.accept(packInfo));
            }
        }
    }
}