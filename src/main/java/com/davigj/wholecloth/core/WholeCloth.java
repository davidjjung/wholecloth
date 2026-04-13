package com.davigj.wholecloth.core;

import com.davigj.wholecloth.common.CommonSetup;
import com.davigj.wholecloth.core.data.server.WCRecipeProvider;
import com.davigj.wholecloth.core.registry.WCBlocks;
import com.davigj.wholecloth.core.registry.WCCreativePlacements;
import com.davigj.wholecloth.core.registry.WCItems;
import com.davigj.wholecloth.core.registry.WCLootModifiers;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackSelectionConfig;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.event.AddPackFindersEvent;

import java.nio.file.Path;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@Mod(WholeCloth.MOD_ID)
public class WholeCloth {
    public static final String MOD_ID = "wholecloth";

    public WholeCloth(IEventBus bus, ModContainer container) {
        WCItems.ITEMS.register(bus);
        WCBlocks.BLOCKS.register(bus);
        WCLootModifiers.LOOT_MODIFIERS.register(bus);
        bus.addListener(WCCreativePlacements::set);

        bus.addListener(this::commonSetup);
        bus.addListener(this::clientSetup);
        bus.addListener(this::dataSetup);
        bus.addListener(this::addOverridePacks);

//        container.registerConfig(ModConfig.Type.COMMON, WCConfig.COMMON_SPEC);

        if (FMLEnvironment.dist.isClient()) {
            container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        }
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
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        generator.addProvider(event.includeServer(), new WCRecipeProvider(output, lookupProvider));

    }

    private void addOverridePacks(AddPackFindersEvent event) {
        if (event.getPackType() == PackType.SERVER_DATA) {
            setupCompatPack("data_overrides", "Whole Cloth Overrides", event);
        }
    }

    private static void setupCompatPack(String location, String name, AddPackFindersEvent event) {
        setupCompatPack(location, name, event, PackType.SERVER_DATA, PackSource.SERVER, true);
    }

    private static void setupCompatPack(String location, String name, AddPackFindersEvent event, PackType type, PackSource source, boolean force) {
        Path resourcePath = ModList.get().getModFileById(WholeCloth.MOD_ID).getFile().findResource(location);
        Pack pack = Pack.readMetaAndCreate(new PackLocationInfo("builtin/" + location, Component.literal(name), source, Optional.empty()),
                new PathPackResources.PathResourcesSupplier(resourcePath), type, new PackSelectionConfig(force, Pack.Position.TOP, false));
        event.addRepositorySource(consumer -> consumer.accept(pack));
    }

    public static ResourceLocation locate(String namespace, String s) {
        return ResourceLocation.fromNamespaceAndPath(namespace, s);
    }
}