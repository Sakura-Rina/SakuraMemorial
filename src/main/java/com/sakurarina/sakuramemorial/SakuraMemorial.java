package com.sakurarina.sakuramemorial;

import appeng.api.client.AEKeyRendering;
import appeng.api.features.GridLinkables;
import appeng.api.storage.StorageCells;
import appeng.items.storage.BasicStorageCell;
import appeng.items.tools.powered.PortableCellItem;
import com.sakurarina.sakuramemorial.item.cell.CreativeSakuraMemorialCellItem;
import com.sakurarina.sakuramemorial.item.cell.SakuraInfiniteCellItem;
import com.sakurarina.sakuramemorial.ae2.key.ModAEKeyTypes;
import com.sakurarina.sakuramemorial.ae2.key.SakuraMemorialKey;
import com.sakurarina.sakuramemorial.ae2.key.SakuraMemorialKeyType;
import com.sakurarina.sakuramemorial.block.ModBlocks;
import com.sakurarina.sakuramemorial.block.entity.ModBlockEntities;
import com.sakurarina.sakuramemorial.client.ae2.SakuraMemorialKeyRenderHandler;
import com.sakurarina.sakuramemorial.client.model.IcyModel;
import com.sakurarina.sakuramemorial.client.render.AstralPedestalRenderer;
import com.sakurarina.sakuramemorial.client.render.ClientModuleIconResolver;
import com.sakurarina.sakuramemorial.client.render.CryoSaberItemDecorator;
import com.sakurarina.sakuramemorial.client.render.SakuraModuleBakedModel;
import com.sakurarina.sakuramemorial.client.render.SakuraModuleItemRenderer;
import com.sakurarina.sakuramemorial.client.render.SakuraPillarConnectedBakedModel;
import com.sakurarina.sakuramemorial.client.render.SakuraRiuriConnectedBakedModel;
import com.sakurarina.sakuramemorial.client.render.SakuraRiuriPaneConnectedBakedModel;
import com.sakurarina.sakuramemorial.client.render.SakuraStandardConnectedBakedModel;
import com.sakurarina.sakuramemorial.client.render.drive.SakuraDriveCellModels;
import com.sakurarina.sakuramemorial.client.render.drive.SakuraMemorialDriveModel;
import com.sakurarina.sakuramemorial.client.render.drive.SakuraMemorialDriveRenderer;
import com.sakurarina.sakuramemorial.client.render.entity.AuroraArrowRenderer;
import com.sakurarina.sakuramemorial.client.render.entity.IcyBoltRenderer;
import com.sakurarina.sakuramemorial.client.render.entity.IcyRenderer;
import com.sakurarina.sakuramemorial.client.screen.SakuraMachineScreen;
import com.sakurarina.sakuramemorial.client.screen.SakuraMemorialDriveScreen;
import com.sakurarina.sakuramemorial.entity.ModEntities;
import com.sakurarina.sakuramemorial.fluid.ModFluids;
import com.sakurarina.sakuramemorial.item.ModCreativeModeTabs;
import com.sakurarina.sakuramemorial.item.ModDataComponents;
import com.sakurarina.sakuramemorial.item.ModItems;
import com.sakurarina.sakuramemorial.loot.ModLootModifiers;
import com.sakurarina.sakuramemorial.machine.ModUpgrades;
import com.sakurarina.sakuramemorial.machine.SakuraMachineType;
import com.sakurarina.sakuramemorial.menu.ModMenus;
import com.sakurarina.sakuramemorial.network.ModNetwork;
import com.sakurarina.sakuramemorial.recipe.ModRecipes;
import com.sakurarina.sakuramemorial.worldgen.ModWorldgen;
import com.mojang.logging.LogUtils;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.RegisterClientTooltipComponentFactoriesEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterItemDecorationsEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

import org.slf4j.Logger;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.style.StyleManager;
import com.sakurarina.sakuramemorial.ae2.strategy.SakuraMemorialBusStrategies;
import com.sakurarina.sakuramemorial.block.MnemosyneNodeBlock;
import com.sakurarina.sakuramemorial.client.ClientConfigScreenRegistrar;
import com.sakurarina.sakuramemorial.client.model.BlueCaterpillarModel;
import com.sakurarina.sakuramemorial.client.model.CardSoldierModel;
import com.sakurarina.sakuramemorial.client.model.CheshireCatModel;
import com.sakurarina.sakuramemorial.client.model.ChessPieceModel;
import com.sakurarina.sakuramemorial.client.model.ChessQueenModel;
import com.sakurarina.sakuramemorial.client.model.CroquetHedgehogModel;
import com.sakurarina.sakuramemorial.client.model.DodoModel;
import com.sakurarina.sakuramemorial.client.model.DormouseModel;
import com.sakurarina.sakuramemorial.client.model.GryphonModel;
import com.sakurarina.sakuramemorial.client.model.HumptyDumptyModel;
import com.sakurarina.sakuramemorial.client.model.JabberwockModel;
import com.sakurarina.sakuramemorial.client.model.MadHatterModel;
import com.sakurarina.sakuramemorial.client.model.MarchHareModel;
import com.sakurarina.sakuramemorial.client.model.MockTurtleModel;
import com.sakurarina.sakuramemorial.client.model.QueenOfHeartsModel;
import com.sakurarina.sakuramemorial.client.model.TweedleTwinModel;
import com.sakurarina.sakuramemorial.client.model.WhiteRabbitModel;
import com.sakurarina.sakuramemorial.client.render.AstralSpireCoreRenderer;
import com.sakurarina.sakuramemorial.client.render.AstralSpireUnitConnectedBakedModel;
import com.sakurarina.sakuramemorial.client.render.AuthorFumoRenderer;
import com.sakurarina.sakuramemorial.client.render.MnemosyneAthenaeumCoreRenderer;
import com.sakurarina.sakuramemorial.client.render.MnemosyneLecternRenderer;
import com.sakurarina.sakuramemorial.client.render.MnemosyneStainedGlassConnectedBakedModel;
import com.sakurarina.sakuramemorial.client.render.MnemosyneUnitConnectedBakedModel;
import com.sakurarina.sakuramemorial.client.render.MultiblockPreviewSceneRenderer;
import com.sakurarina.sakuramemorial.client.render.PermafrostIridescentGlassConnectedBakedModel;
import com.sakurarina.sakuramemorial.client.render.PermafrostPantheonAltarRenderer;
import com.sakurarina.sakuramemorial.client.render.PermafrostPantheonUnitConnectedBakedModel;
import com.sakurarina.sakuramemorial.client.render.SakuraWonderlandCoreRenderer;
import com.sakurarina.sakuramemorial.client.render.SakuraWonderlandUnitConnectedBakedModel;
import com.sakurarina.sakuramemorial.client.render.SomniumPlanisphereCoreRenderer;
import com.sakurarina.sakuramemorial.client.render.SomniumPlanisphereUnitConnectedBakedModel;
import com.sakurarina.sakuramemorial.client.render.WonderlandDimensionEffects;
import com.sakurarina.sakuramemorial.client.render.entity.BlueCaterpillarRenderer;
import com.sakurarina.sakuramemorial.client.render.entity.CardSoldierRenderer;
import com.sakurarina.sakuramemorial.client.render.entity.CheshireCatRenderer;
import com.sakurarina.sakuramemorial.client.render.entity.ChessPieceRenderer;
import com.sakurarina.sakuramemorial.client.render.entity.CroquetHedgehogRenderer;
import com.sakurarina.sakuramemorial.client.render.entity.DodoRenderer;
import com.sakurarina.sakuramemorial.client.render.entity.DormouseRenderer;
import com.sakurarina.sakuramemorial.client.render.entity.GryphonRenderer;
import com.sakurarina.sakuramemorial.client.render.entity.HumptyDumptyRenderer;
import com.sakurarina.sakuramemorial.client.render.entity.JabberwockRenderer;
import com.sakurarina.sakuramemorial.client.render.entity.MadHatterRenderer;
import com.sakurarina.sakuramemorial.client.render.entity.MarchHareRenderer;
import com.sakurarina.sakuramemorial.client.render.entity.MockTurtleRenderer;
import com.sakurarina.sakuramemorial.client.render.entity.QueenCardProjectileRenderer;
import com.sakurarina.sakuramemorial.client.render.entity.QueenOfHeartsRenderer;
import com.sakurarina.sakuramemorial.client.render.entity.RedQueenRenderer;
import com.sakurarina.sakuramemorial.client.render.entity.TweedleTwinRenderer;
import com.sakurarina.sakuramemorial.client.render.entity.WhiteQueenRenderer;
import com.sakurarina.sakuramemorial.client.render.entity.WhiteRabbitRenderer;
import com.sakurarina.sakuramemorial.client.screen.AstralSpireControllerScreen;
import com.sakurarina.sakuramemorial.client.screen.AstralSpireDownloadScreen;
import com.sakurarina.sakuramemorial.client.screen.ChronoWatchAcceleratorScreen;
import com.sakurarina.sakuramemorial.client.screen.FourSuitCelestialAnchorScreen;
import com.sakurarina.sakuramemorial.client.screen.LookingGlassPatternProviderScreen;
import com.sakurarina.sakuramemorial.client.screen.MnemosyneCoreScreen;
import com.sakurarina.sakuramemorial.client.screen.MnemosyneIoPortScreen;
import com.sakurarina.sakuramemorial.client.screen.MnemosyneLecternScreen;
import com.sakurarina.sakuramemorial.client.screen.MnemosyneNodeScreen;
import com.sakurarina.sakuramemorial.client.screen.MnemosyneUnitConfigScreen;
import com.sakurarina.sakuramemorial.client.screen.MultiblockLinkScreen;
import com.sakurarina.sakuramemorial.client.screen.PermafrostPantheonControllerScreen;
import com.sakurarina.sakuramemorial.client.screen.PermafrostPantheonUnitScreen;
import com.sakurarina.sakuramemorial.client.screen.SakuraMemorialInterfaceScreen;
import com.sakurarina.sakuramemorial.client.screen.SakuraMemorialPatternProviderScreen;
import com.sakurarina.sakuramemorial.client.screen.SakuraWonderlandCoreScreen;
import com.sakurarina.sakuramemorial.client.screen.SakuraWonderlandPatternUnitScreen;
import com.sakurarina.sakuramemorial.client.screen.SomniumCraftConfirmScreen;
import com.sakurarina.sakuramemorial.client.screen.SomniumIgnoreComponentUnitScreen;
import com.sakurarina.sakuramemorial.client.screen.SomniumPlanisphereControllerScreen;
import com.sakurarina.sakuramemorial.client.screen.WonderlandReceivingLevelScreen;
import com.sakurarina.sakuramemorial.client.tooltip.ClientInfiniteResourceTooltipComponent;
import com.sakurarina.sakuramemorial.compat.ae2wtlib.Ae2WtLibBridge;
import com.sakurarina.sakuramemorial.compat.ae2wtlib.Ae2WtLibClientCompat;
import com.sakurarina.sakuramemorial.compat.curios.CuriosBridge;
import com.sakurarina.sakuramemorial.compat.guideme.GuideMeBridge;
import com.sakurarina.sakuramemorial.config.SakuraClientConfig;
import com.sakurarina.sakuramemorial.config.SakuraCommonConfig;
import com.sakurarina.sakuramemorial.config.SakuraServerConfig;
import com.sakurarina.sakuramemorial.event.CosmiliteOmniToolWrenchCompat;
import com.sakurarina.sakuramemorial.item.AuroraBowItem;
import com.sakurarina.sakuramemorial.item.ChronoWeatherStaffItem;
import com.sakurarina.sakuramemorial.item.CosmiliteOmniToolItem;
import com.sakurarina.sakuramemorial.item.CryoSaberItem;
import com.sakurarina.sakuramemorial.item.DreamwandItem;
import com.sakurarina.sakuramemorial.item.EnvironmentCardItem;
import com.sakurarina.sakuramemorial.item.MemorialRiuriArmorItem;
import com.sakurarina.sakuramemorial.item.ModArmorMaterials;
import com.sakurarina.sakuramemorial.item.SakuraMemoryCardItem;
import com.sakurarina.sakuramemorial.item.WhiteRabbitEggItem;
import com.sakurarina.sakuramemorial.item.tooltip.InfiniteResourceTooltipComponent;
import com.sakurarina.sakuramemorial.menu.MnemosyneLecternMenu;
import com.sakurarina.sakuramemorial.menu.MnemosyneSlotSemantics;
import com.sakurarina.sakuramemorial.multiblock.AstralSpireBlueprint;
import com.sakurarina.sakuramemorial.multiblock.AstralSpireCellTier;
import com.sakurarina.sakuramemorial.multiblock.AstralSpireUnitKind;
import com.sakurarina.sakuramemorial.multiblock.MnemosyneAthenaeumBlueprint;
import com.sakurarina.sakuramemorial.multiblock.MnemosyneStorageUnitCellHandler;
import com.sakurarina.sakuramemorial.multiblock.MnemosyneUnitKind;
import com.sakurarina.sakuramemorial.multiblock.MultiblockChunkLoadingService;
import com.sakurarina.sakuramemorial.multiblock.PermafrostPantheonBlueprint;
import com.sakurarina.sakuramemorial.multiblock.PermafrostPantheonUnitKind;
import com.sakurarina.sakuramemorial.multiblock.SakuraWonderlandBlueprint;
import com.sakurarina.sakuramemorial.multiblock.SakuraWonderlandUnitKind;
import com.sakurarina.sakuramemorial.multiblock.SomniumPlanisphereBlueprint;
import com.sakurarina.sakuramemorial.multiblock.SomniumPlanisphereUnitKind;
import com.sakurarina.sakuramemorial.sound.ModSounds;
import java.util.List;
import java.util.Set;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockModelShaper;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.client.event.RegisterDimensionSpecialEffectsEvent;
import net.neoforged.neoforge.client.event.RegisterDimensionTransitionScreenEvent;
import net.neoforged.neoforge.common.NeoForgeMod;

@Mod(SakuraMemorial.MOD_ID)
public class SakuraMemorial {

    public static final String MOD_ID = "sakuramemorial";
    public static final Logger LOGGER = LogUtils.getLogger();

    public SakuraMemorial(IEventBus modEventBus, ModContainer modContainer) {
        NeoForgeMod.enableMilkFluid();
        modContainer.registerConfig(ModConfig.Type.COMMON,
                SakuraCommonConfig.SPEC);
        modContainer.registerConfig(ModConfig.Type.SERVER,
                SakuraServerConfig.SPEC);
        modContainer.registerConfig(ModConfig.Type.CLIENT,
                SakuraClientConfig.SPEC);
        modEventBus.addListener(this::onConfigLoading);
        modEventBus.addListener(this::onConfigReloading);
        modEventBus.addListener(this::commonSetup);
        NeoForge.EVENT_BUS.register(this);

        ModCreativeModeTabs.register(modEventBus);
        ModDataComponents.register(modEventBus);
        ModSounds.register(modEventBus);
        ModArmorMaterials.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModItems.register(modEventBus);
        ModFluids.register(modEventBus);
        ModEntities.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        MnemosyneSlotSemantics.init();
        ModMenus.register(modEventBus);
        ModRecipes.register(modEventBus);
        ModLootModifiers.register(modEventBus);
        ModWorldgen.register(modEventBus);

        // Must register AE2WTLib AddTerminalEvent handler before RegisterEvent(ITEM) fires.
        Ae2WtLibBridge.registerTerminalHandler();

        modEventBus.addListener(this::addCreative);
        modEventBus.addListener(ModEntities::registerAttributes);
        modEventBus.addListener(ModEntities::registerSpawnPlacements);
        modEventBus.addListener(ModAEKeyTypes::register);
        modEventBus.addListener(ModBlockEntities::registerCapabilities);
        modEventBus.addListener(MultiblockChunkLoadingService::registerTicketControllers);
        modEventBus.addListener(ModNetwork::register);

        if (FMLEnvironment.dist == Dist.CLIENT) {
            ClientConfigScreenRegistrar.register(modContainer);
            GuideMeBridge.initClient();
        }
    }

    private void onConfigLoading(ModConfigEvent.Loading event) {
        if (event.getConfig().getSpec() == SakuraCommonConfig.SPEC) {
            SakuraCommonConfig.bake();
        } else if (event.getConfig().getSpec() == SakuraServerConfig.SPEC) {
            SakuraServerConfig.bake();
        } else if (event.getConfig().getSpec() == SakuraClientConfig.SPEC) {
            SakuraClientConfig.bake();
        }
    }

    private void onConfigReloading(ModConfigEvent.Reloading event) {
        if (event.getConfig().getSpec() == SakuraCommonConfig.SPEC) {
            SakuraCommonConfig.bake();
        } else if (event.getConfig().getSpec() == SakuraServerConfig.SPEC) {
            SakuraServerConfig.bake();
        } else if (event.getConfig().getSpec() == SakuraClientConfig.SPEC) {
            SakuraClientConfig.bake();
        }
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("[Sakura Memorial] Hello from the other side ~");
        SakuraMachineType.logAe2LtOverloadTntStatus();
        event.enqueueWork(() -> {
            ModUpgrades.register();
            ModAEKeyTypes.registerSlotCapacities();
            StorageCells.addCellHandler(CreativeSakuraMemorialCellItem.CELL_HANDLER);
            StorageCells.addCellHandler(SakuraInfiniteCellItem.CELL_HANDLER);
            StorageCells.addCellHandler(MnemosyneStorageUnitCellHandler.INSTANCE);
            SakuraDriveCellModels.register();
            SakuraMemorialBusStrategies.register();
            CosmiliteOmniToolWrenchCompat.registerCreateGogglesCompat();
            GridLinkables.register(
                    ModItems.SAKURA_MEMORIAL_CARD.get(),
                    SakuraMemoryCardItem.LINKABLE_HANDLER
            );
            GridLinkables.register(
                    ModItems.CRYO_SABER.get(),
                    CryoSaberItem.LINKABLE_HANDLER
            );
            GridLinkables.register(
                    ModItems.AURORA_BOW.get(),
                    AuroraBowItem.LINKABLE_HANDLER
            );
            GridLinkables.register(
                    ModItems.COSMILITE_OMNI_TOOL.get(),
                    CosmiliteOmniToolItem.LINKABLE_HANDLER
            );
            GridLinkables.register(
                    ModItems.MEMORIAL_RIURI_VEIL.get(),
                    MemorialRiuriArmorItem.LINKABLE_HANDLER
            );
            GridLinkables.register(
                    ModItems.MEMORIAL_RIURI_PLUME.get(),
                    MemorialRiuriArmorItem.LINKABLE_HANDLER
            );
            GridLinkables.register(
                    ModItems.MEMORIAL_RIURI_SILKS.get(),
                    MemorialRiuriArmorItem.LINKABLE_HANDLER
            );
            GridLinkables.register(
                    ModItems.MEMORIAL_RIURI_CHIMES.get(),
                    MemorialRiuriArmorItem.LINKABLE_HANDLER
            );
            CuriosBridge.registerCurioPredicates();
            CuriosBridge.registerGridLinkable();
            GridLinkables.register(
                    ModItems.DREAMWAND.get(),
                    DreamwandItem.LINKABLE_HANDLER
            );
            GridLinkables.register(
                    ModItems.CHRONO_WEATHER_STAFF.get(),
                    ChronoWeatherStaffItem.LINKABLE_HANDLER
            );
            GridLinkables.register(
                    ModBlocks.MNEMOSYNE_NODE.asItem(),
                    MnemosyneNodeBlock.LINKABLE_HANDLER
            );
            if (ModItems.WIRELESS_MNEMOSYNE_TERMINAL != null) {
                Ae2WtLibBridge
                        .registerGridLinkable(ModItems.WIRELESS_MNEMOSYNE_TERMINAL.get());
            }
            DispenserBlock.registerBehavior(
                    ModItems.WHITE_RABBIT_EGG.get(),
                    new DefaultDispenseItemBehavior() {
                        @Override
                        protected ItemStack execute(
                                BlockSource source,
                                ItemStack stack) {
                            Direction dir = source.state()
                                    .getValue(DispenserBlock.FACING);
                            BlockPos pos = source.pos().relative(dir);
                            if (WhiteRabbitEggItem
                                    .spawnRabbit(source.level(), stack, null, pos, dir != Direction.DOWN)) {
                                stack.shrink(1);
                                source.level().gameEvent(null, GameEvent.ENTITY_PLACE, pos);
                            }
                            return stack;
                        }
                    }
            );
            for (var eggHolder : List.of(
                    ModItems.CARD_SOLDIER_SPAWN_EGG,
                    ModItems.CHESHIRE_CAT_SPAWN_EGG,
                    ModItems.MAD_HATTER_SPAWN_EGG,
                    ModItems.MARCH_HARE_SPAWN_EGG,
                    ModItems.BLUE_CATERPILLAR_SPAWN_EGG,
                    ModItems.QUEEN_OF_HEARTS_SPAWN_EGG,
                    ModItems.JABBERWOCK_SPAWN_EGG,
                    ModItems.CHESS_PIECE_SPAWN_EGG,
                    ModItems.TWEEDLE_TWIN_SPAWN_EGG,
                    ModItems.HUMPTY_DUMPTY_SPAWN_EGG,
                    ModItems.DORMOUSE_SPAWN_EGG,
                    ModItems.DODO_SPAWN_EGG,
                    ModItems.MOCK_TURTLE_SPAWN_EGG,
                    ModItems.GRYPHON_SPAWN_EGG,
                    ModItems.WHITE_QUEEN_SPAWN_EGG,
                    ModItems.RED_QUEEN_SPAWN_EGG
            )) {
                var eggItem = eggHolder.get();
                DispenserBlock.registerBehavior(
                        eggItem,
                        new DefaultDispenseItemBehavior() {
                            @Override
                            protected ItemStack execute(
                                    BlockSource source,
                                    ItemStack stack) {
                                Direction dir = source.state()
                                        .getValue(DispenserBlock.FACING);
                                BlockPos pos = source.pos().relative(dir);
                                if (eggItem.spawnMob(source.level(), stack, null, pos, dir != Direction.DOWN)) {
                                    stack.shrink(1);
                                    source.level().gameEvent(null, GameEvent.ENTITY_PLACE, pos);
                                }
                                return stack;
                            }
                        }
                );
            }
        });
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {

    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("[Sakura Memorial] Ciallo～(∠・ω<)⌒★");
    }
    @SubscribeEvent
    public void onServerStoping(ServerStoppingEvent event) {
        LOGGER.info("[Sakura Memorial] Genshin Impact, Deactivates!");
    }

    @EventBusSubscriber(modid = MOD_ID, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            GuideMeBridge.initClient();
            event.enqueueWork(() -> {
                AEKeyRendering.register(
                        SakuraMemorialKeyType.INSTANCE,
                        SakuraMemorialKey.class,
                        SakuraMemorialKeyRenderHandler.INSTANCE
                );
                ItemBlockRenderTypes.setRenderLayer(
                        ModFluids.SLIME.source().get(),
                        RenderType.translucent()
                );
                ItemBlockRenderTypes.setRenderLayer(
                        ModFluids.SLIME.flowing().get(),
                        RenderType.translucent()
                );
                ItemBlockRenderTypes.setRenderLayer(
                        ModFluids.POWDER_SNOW.source().get(),
                        RenderType.translucent()
                );
                ItemBlockRenderTypes.setRenderLayer(
                        ModFluids.POWDER_SNOW.flowing().get(),
                        RenderType.translucent()
                );
                ItemBlockRenderTypes.setRenderLayer(
                        ModFluids.GLACIAL_AETHER.source().get(),
                        RenderType.translucent()
                );
                ItemBlockRenderTypes.setRenderLayer(
                        ModFluids.GLACIAL_AETHER.flowing().get(),
                        RenderType.translucent()
                );
                ItemBlockRenderTypes.setRenderLayer(
                        ModFluids.LIQUID_MEMORY.source().get(),
                        RenderType.translucent()
                );
                ItemBlockRenderTypes.setRenderLayer(
                        ModFluids.LIQUID_MEMORY.flowing().get(),
                        RenderType.translucent()
                );
                ItemBlockRenderTypes.setRenderLayer(
                        ModFluids.STELLAR_PERMAFROST.source().get(),
                        RenderType.translucent()
                );
                ItemBlockRenderTypes.setRenderLayer(
                        ModFluids.STELLAR_PERMAFROST.flowing().get(),
                        RenderType.translucent()
                );
                ItemProperties.register(
                        ModItems.CRYO_SABER.get(),
                        ResourceLocation.fromNamespaceAndPath(MOD_ID, "blade_state"),
                        (stack, level, entity, seed) -> {
                            if (!CryoSaberItem.hasPowerForAttack(stack)) {
                                return 2.0F;
                            }
                            if (!CryoSaberItem.hasFluid(stack)) {
                                return 1.0F;
                            }
                            return 0.0F;
                        }
                );
                ItemProperties.register(
                        ModItems.AURORA_BOW.get(),
                        ResourceLocation.fromNamespaceAndPath(MOD_ID, "offline"),
                        (stack, level, entity, seed) -> AuroraBowItem.hasPowerForNormalAttack(stack) ? 0.0F : 1.0F
                );
                ItemProperties.register(
                        ModItems.AURORA_BOW.get(),
                        ResourceLocation.withDefaultNamespace("pulling"),
                        (stack, level, entity, seed) -> entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F
                );
                ItemProperties.register(
                        ModItems.AURORA_BOW.get(),
                        ResourceLocation.withDefaultNamespace("pull"),
                        (stack, level, entity, seed) -> {
                            if (entity == null || entity.getUseItem() != stack) {
                                return 0.0F;
                            }
                            return (float) (stack.getUseDuration(entity) - entity.getUseItemRemainingTicks())
                                    / (float) AuroraBowItem.SKY_FULL_CHARGE_TICKS;
                        }
                );
                ItemProperties.register(
                        ModItems.COSMILITE_OMNI_TOOL.get(),
                        ResourceLocation.fromNamespaceAndPath(MOD_ID, "offline"),
                        (stack, level, entity, seed) -> ModItems.COSMILITE_OMNI_TOOL.get().hasPowerForStandardAction(stack) ? 0.0F : 1.0F
                );
                ItemProperties.register(
                        ModItems.CHRONO_WEATHER_STAFF.get(),
                        ResourceLocation.fromNamespaceAndPath(MOD_ID, "offline"),
                        (stack, level, entity, seed) -> ChronoWeatherStaffItem.isPowered(stack) ? 0.0F : 1.0F
                );
                for (var armorItem : List.of(
                        ModItems.MEMORIAL_RIURI_VEIL.get(),
                        ModItems.MEMORIAL_RIURI_PLUME.get(),
                        ModItems.MEMORIAL_RIURI_SILKS.get(),
                        ModItems.MEMORIAL_RIURI_CHIMES.get()
                )) {
                    ItemProperties.register(
                            armorItem,
                            ResourceLocation.fromNamespaceAndPath(MOD_ID, "offline"),
                            (stack, level, entity, seed) -> MemorialRiuriArmorItem.isPowered(stack) ? 0.0F : 1.0F
                    );
                }
                CuriosBridge.registerClientItemProperties();
                CuriosBridge.registerClientRenderers();
            });
        }

        @SubscribeEvent
        public static void registerItemDecorations(RegisterItemDecorationsEvent event) {
            event.register(ModItems.CRYO_SABER.get(), new CryoSaberItemDecorator());
        }

        @SubscribeEvent
        public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
            // AE2's BasicStorageCell::getColor and PortableCellItem::getColor return 24-bit RGB (alpha = 0).
            // Convert RGB to opaque ARGB (0xAARRGGBB) as required by Minecraft 1.21.1.
            for (var portable : ModItems.PORTABLE_CELLS.values()) {
                event.register(
                        (stack, tintIndex) -> FastColor.ARGB32.opaque(PortableCellItem.getColor(stack, tintIndex)),
                        portable.get()
                );
            }
            for (var cell : ModItems.STORAGE_CELLS.values()) {
                event.register(
                        (stack, tintIndex) -> FastColor.ARGB32.opaque(BasicStorageCell.getColor(stack, tintIndex)),
                        cell.get()
                );
            }
            for (var infCell : ModItems.INFINITE_CELLS.values()) {
                event.register(
                        (stack, tintIndex) -> FastColor.ARGB32.opaque(SakuraInfiniteCellItem.getColor(stack, tintIndex)),
                        infCell.get()
                );
            }
            event.register(
                    (stack, tintIndex) -> FastColor.ARGB32.opaque(CreativeSakuraMemorialCellItem.getColor(stack, tintIndex)),
                    ModItems.CREATIVE_SAKURA_MEMORIAL_CELL.get()
            );
            event.register(
                    (stack, tintIndex) -> FastColor.ARGB32.opaque(
                            EnvironmentCardItem.getColor(stack, tintIndex)),
                    ModItems.BIOME_CARD.get(),
                    ModItems.DIMENSION_CARD.get(),
                    ModItems.HEIGHT_CARD.get()
            );
        }

        @SubscribeEvent
        public static void registerGeometryLoaders(ModelEvent.RegisterGeometryLoaders event) {
            event.register(
                    ResourceLocation.fromNamespaceAndPath(MOD_ID, "sakura_memorial_drive"),
                    SakuraMemorialDriveModel.Loader.INSTANCE
            );
        }

        @SubscribeEvent
        public static void registerDimensionEffects(RegisterDimensionSpecialEffectsEvent event) {
            event.register(
                    ModWorldgen.id("alice_in_wonderland"),
                    new WonderlandDimensionEffects()
            );
        }

        @SubscribeEvent
        public static void registerDimensionTransitionScreens(
                RegisterDimensionTransitionScreenEvent event) {
            event.registerIncomingEffect(
                    ModWorldgen.ALICE_IN_WONDERLAND_LEVEL,
                    (supplier, reason) -> new WonderlandReceivingLevelScreen(supplier, reason, true)
            );
            event.registerOutgoingEffect(
                    ModWorldgen.ALICE_IN_WONDERLAND_LEVEL,
                    (supplier, reason) -> new WonderlandReceivingLevelScreen(supplier, reason, false)
            );
        }

        @SubscribeEvent
        public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
            event.registerLayerDefinition(IcyModel.LAYER_LOCATION, IcyModel::createBodyLayer);
            event.registerLayerDefinition(
                    WhiteRabbitModel.LAYER_LOCATION,
                    WhiteRabbitModel::createBodyLayer);
            event.registerLayerDefinition(
                    CardSoldierModel.LAYER_LOCATION,
                    CardSoldierModel::createBodyLayer);
            event.registerLayerDefinition(
                    CheshireCatModel.LAYER_LOCATION,
                    CheshireCatModel::createBodyLayer);
            event.registerLayerDefinition(
                    MadHatterModel.LAYER_LOCATION,
                    MadHatterModel::createBodyLayer);
            event.registerLayerDefinition(
                    MarchHareModel.LAYER_LOCATION,
                    MarchHareModel::createBodyLayer);
            event.registerLayerDefinition(
                    BlueCaterpillarModel.LAYER_LOCATION,
                    BlueCaterpillarModel::createBodyLayer);
            event.registerLayerDefinition(
                    QueenOfHeartsModel.LAYER_LOCATION,
                    QueenOfHeartsModel::createBodyLayer);
            event.registerLayerDefinition(
                    JabberwockModel.LAYER_LOCATION,
                    JabberwockModel::createBodyLayer);
            event.registerLayerDefinition(
                    ChessPieceModel.LAYER_LOCATION,
                    ChessPieceModel::createBodyLayer);
            event.registerLayerDefinition(
                    TweedleTwinModel.LAYER_LOCATION,
                    TweedleTwinModel::createBodyLayer);
            event.registerLayerDefinition(
                    HumptyDumptyModel.LAYER_LOCATION,
                    HumptyDumptyModel::createBodyLayer);
            event.registerLayerDefinition(
                    DormouseModel.LAYER_LOCATION,
                    DormouseModel::createBodyLayer);
            event.registerLayerDefinition(
                    CroquetHedgehogModel.LAYER_LOCATION,
                    CroquetHedgehogModel::createBodyLayer);
            event.registerLayerDefinition(
                    DodoModel.LAYER_LOCATION,
                    DodoModel::createBodyLayer);
            event.registerLayerDefinition(
                    MockTurtleModel.LAYER_LOCATION,
                    MockTurtleModel::createBodyLayer);
            event.registerLayerDefinition(
                    GryphonModel.LAYER_LOCATION,
                    GryphonModel::createBodyLayer);
            event.registerLayerDefinition(
                    ChessQueenModel.WHITE_LAYER,
                    ChessQueenModel::createBodyLayer);
            event.registerLayerDefinition(
                    ChessQueenModel.RED_LAYER,
                    ChessQueenModel::createBodyLayer);
        }

        @SubscribeEvent
        public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
            event.registerBlockEntityRenderer(
                    ModBlockEntities.SAKURA_MEMORIAL_DRIVE.get(),
                    SakuraMemorialDriveRenderer::new
            );
            event.registerBlockEntityRenderer(
                    ModBlockEntities.ASTRAL_PEDESTAL.get(),
                    AstralPedestalRenderer::new
            );
            event.registerBlockEntityRenderer(
                    ModBlockEntities.ASTRAL_SPIRE_CONTROLLER.get(),
                    AstralSpireCoreRenderer::new
            );
            event.registerBlockEntityRenderer(
                    ModBlockEntities.PERMAFROST_PANTHEON_CONTROLLER.get(),
                    PermafrostPantheonAltarRenderer::new
            );
            event.registerBlockEntityRenderer(
                    ModBlockEntities.SOMNIUM_PLANISPHERE_CONTROLLER.get(),
                    SomniumPlanisphereCoreRenderer::new
            );
            event.registerBlockEntityRenderer(
                    ModBlockEntities.SAKURA_WONDERLAND_CORE.get(),
                    SakuraWonderlandCoreRenderer::new
            );
            event.registerBlockEntityRenderer(
                    ModBlockEntities.MNEMOSYNE_ATHENAEUM_CORE.get(),
                    MnemosyneAthenaeumCoreRenderer::new
            );
            event.registerBlockEntityRenderer(
                    ModBlockEntities.getMnemosyneUnitType(MnemosyneUnitKind.LECTERN),
                    MnemosyneLecternRenderer::new
            );
            event.registerBlockEntityRenderer(
                    ModBlockEntities.AUTHOR_FUMO.get(),
                    AuthorFumoRenderer::new
            );
            event.registerEntityRenderer(ModEntities.ICY.get(), IcyRenderer::new);
            event.registerEntityRenderer(ModEntities.WHITE_RABBIT.get(),
                    WhiteRabbitRenderer::new);
            event.registerEntityRenderer(ModEntities.CARD_SOLDIER.get(),
                    CardSoldierRenderer::new);
            event.registerEntityRenderer(ModEntities.CHESHIRE_CAT.get(),
                    CheshireCatRenderer::new);
            event.registerEntityRenderer(ModEntities.MAD_HATTER.get(),
                    MadHatterRenderer::new);
            event.registerEntityRenderer(ModEntities.MARCH_HARE.get(),
                    MarchHareRenderer::new);
            event.registerEntityRenderer(ModEntities.BLUE_CATERPILLAR.get(),
                    BlueCaterpillarRenderer::new);
            event.registerEntityRenderer(ModEntities.QUEEN_OF_HEARTS.get(),
                    QueenOfHeartsRenderer::new);
            event.registerEntityRenderer(ModEntities.QUEEN_CARD_PROJECTILE.get(),
                    QueenCardProjectileRenderer::new);
            event.registerEntityRenderer(ModEntities.JABBERWOCK.get(),
                    JabberwockRenderer::new);
            event.registerEntityRenderer(ModEntities.CHESS_PIECE.get(),
                    ChessPieceRenderer::new);
            event.registerEntityRenderer(ModEntities.TWEEDLE_TWIN.get(),
                    TweedleTwinRenderer::new);
            event.registerEntityRenderer(ModEntities.HUMPTY_DUMPTY.get(),
                    HumptyDumptyRenderer::new);
            event.registerEntityRenderer(ModEntities.DORMOUSE.get(),
                    DormouseRenderer::new);
            event.registerEntityRenderer(ModEntities.CROQUET_HEDGEHOG.get(),
                    CroquetHedgehogRenderer::new);
            event.registerEntityRenderer(ModEntities.DODO.get(),
                    DodoRenderer::new);
            event.registerEntityRenderer(ModEntities.MOCK_TURTLE.get(),
                    MockTurtleRenderer::new);
            event.registerEntityRenderer(ModEntities.GRYPHON.get(),
                    GryphonRenderer::new);
            event.registerEntityRenderer(ModEntities.WHITE_QUEEN.get(),
                    WhiteQueenRenderer::new);
            event.registerEntityRenderer(ModEntities.RED_QUEEN.get(),
                    RedQueenRenderer::new);
            event.registerEntityRenderer(ModEntities.ICY_BOLT.get(), IcyBoltRenderer::new);
            event.registerEntityRenderer(ModEntities.CRYSTAL_ARROW.get(),
                    ctx -> new AuroraArrowRenderer<>(ctx, AuroraArrowRenderer.CRYSTAL_ARROW_TEXTURE));
            event.registerEntityRenderer(ModEntities.EXPLOSIVE_ARROW.get(),
                    ctx -> new AuroraArrowRenderer<>(ctx, AuroraArrowRenderer.EXPLOSIVE_ARROW_TEXTURE));
            event.registerEntityRenderer(ModEntities.REBOUND_ARROW.get(),
                    ctx -> new AuroraArrowRenderer<>(ctx, AuroraArrowRenderer.REBOUND_ARROW_TEXTURE));
            event.registerEntityRenderer(ModEntities.SKY_ARROW.get(),
                    ctx -> new AuroraArrowRenderer<>(ctx, AuroraArrowRenderer.CRYSTAL_ARROW_TEXTURE));
        }

        @SubscribeEvent
        public static void registerAdditionalModels(ModelEvent.RegisterAdditional event) {
            for (ModelResourceLocation moldModel : ClientModuleIconResolver.allMoldModelLocations()) {
                event.register(moldModel);
            }
            for (ResourceLocation driveModel : SakuraDriveCellModels.allModels()) {
                event.register(ModelResourceLocation.standalone(driveModel));
            }
            for (ModelResourceLocation mnemosyneObj :
                    MnemosyneAthenaeumCoreRenderer.allObjModels()) {
                event.register(mnemosyneObj);
            }
            for (ModelResourceLocation wonderlandObj :
                    SakuraWonderlandCoreRenderer.allObjModels()) {
                event.register(wonderlandObj);
            }
            for (ModelResourceLocation somniumObj :
                    SomniumPlanisphereCoreRenderer.allObjModels()) {
                event.register(somniumObj);
            }
            for (ModelResourceLocation permafrostObj :
                    PermafrostPantheonAltarRenderer.allObjModels()) {
                event.register(permafrostObj);
            }
            for (ModelResourceLocation astralObj :
                    AstralSpireCoreRenderer.allObjModels()) {
                event.register(astralObj);
            }
        }

        @SubscribeEvent
        public static void onModifyBakingResult(ModelEvent.ModifyBakingResult event) {
            ClientModuleIconResolver.clearCache();
            MultiblockPreviewSceneRenderer.invalidateAll();
            ModelResourceLocation filledLoc = ModelResourceLocation.inventory(ModItems.FILLED_MODULE.getId());
            BakedModel existing = event.getModels().get(filledLoc);
            if (existing != null) {
                event.getModels().put(filledLoc, new SakuraModuleBakedModel(existing));
            }
            wrapConnectedRiuriModel(event, ModBlocks.SAKURA_RIURI.get());
            wrapConnectedRiuriModel(event, ModBlocks.SAKURA_MEMORIAL_RIURI.get());
            wrapConnectedRiuriModel(event, ModBlocks.LOOKING_GLASS_BLOCK.get());
            wrapConnectedRiuriPaneModel(event, ModBlocks.SAKURA_RIURI_PANE.get());
            wrapConnectedRiuriPaneModel(event, ModBlocks.SAKURA_MEMORIAL_RIURI_PANE.get());

            // Standard 5-tile CTM blocks (base blocks without no-CTM flag, tiles/cracked tiles, chiseled blocks)
            Set<Block> astralTilesGroup = Set.of(
                    ModBlocks.ASTRAL_TILES.get(),
                    ModBlocks.CRACKED_ASTRAL_TILES.get()
            );
            Set<Block> sakuraTilesGroup = Set.of(
                    ModBlocks.SAKURA_TILES.get(),
                    ModBlocks.CRACKED_SAKURA_TILES.get()
            );
            for (var ctmBlock : List.of(
                    ModBlocks.SAKURA_CRYSTAL_BLOCK,
                    ModBlocks.SAKURA_CRYSTAL_TILES,
                    ModBlocks.CHISELED_SAKURA_CRYSTAL_BLOCK,
                    ModBlocks.SAKURA_PEARL_BLOCK,
                    ModBlocks.SAKURA_PEARL_TILES,
                    ModBlocks.CHISELED_SAKURA_PEARL_BLOCK,
                    ModBlocks.GLACIAL_PRISM_BLOCK,
                    ModBlocks.CHISELED_GLACIAL_PRISM_BLOCK,
                    ModBlocks.ASTRAL_BLOCK,
                    ModBlocks.ASTRAL_TILES,
                    ModBlocks.CRACKED_ASTRAL_TILES,
                    ModBlocks.CHISELED_ASTRAL_BLOCK,
                    ModBlocks.SAKURA_BLOCK,
                    ModBlocks.SAKURA_TILES,
                    ModBlocks.CRACKED_SAKURA_TILES,
                    ModBlocks.CHISELED_SAKURA_BLOCK,
                    ModBlocks.LOOKING_GLASS_CRYSTAL_BLOCK,
                    ModBlocks.IVORY_CHESS_TILE,
                    ModBlocks.ONYX_CHESS_TILE
            )) {
                Set<Block> group = Set.of();
                if (astralTilesGroup.contains(ctmBlock.get())) {
                    group = astralTilesGroup;
                } else if (sakuraTilesGroup.contains(ctmBlock.get())) {
                    group = sakuraTilesGroup;
                }
                wrapStandardCtmModel(event, ctmBlock.get(), ctmBlock.getId().getPath(), group);
            }

            // Axial CTM pillars
            for (var pillarBlock : List.of(
                    ModBlocks.SAKURA_CRYSTAL_PILLAR,
                    ModBlocks.SAKURA_PEARL_PILLAR,
                    ModBlocks.GLACIAL_PRISM_PILLAR,
                    ModBlocks.ASTRAL_PILLAR,
                    ModBlocks.SAKURA_PILLAR,
                    ModBlocks.IVORY_CHESS_PILLAR,
                    ModBlocks.ONYX_CHESS_PILLAR
            )) {
                wrapPillarCtmModel(event, pillarBlock.get(), pillarBlock.getId().getPath());
            }

            // Astral Convergence Spire Casing (5-tile CTM)
            wrapStandardCtmModel(event,
                    ModBlocks.ASTRAL_CONVERGENCE_SPIRE_CASING.get(),
                    "astral_convergence_spire_casing",
                    Set.of());

            // Astral Convergence Spire unified cross-block CTM across Controller & ALL functional wall units
            Set<Block> spireWallGroup =
                    AstralSpireBlueprint.getWallCtmBlockSet();
            wrapSpireWallCtmModel(event, ModBlocks.ASTRAL_CONVERGENCE_SPIRE_CONTROLLER.get(),
                    "astral_convergence_spire_core", true, spireWallGroup);
            for (var kind : AstralSpireUnitKind.values()) {
                Block blk = kind.getBlockOrNull();
                if (blk != null) {
                    wrapSpireWallCtmModel(event, blk, kind.getId(), false, spireWallGroup);
                }
            }
            for (var tier : AstralSpireCellTier.values()) {
                wrapSpireWallCtmModel(event, tier.getBlock(), tier.getId(), false, spireWallGroup);
            }

            // Permafrost Pantheon Casing (5-tile CTM) & Iridescent Glass (Translucent CTM)
            wrapStandardCtmModel(event,
                    ModBlocks.PERMAFROST_PANTHEON_CASING.get(),
                    "permafrost_pantheon_casing",
                    Set.of());
            wrapPermafrostIridescentGlassModel(event, ModBlocks.PERMAFROST_PANTHEON_IRIDESCENT_GLASS.get());

            // Permafrost Pantheon unified cross-block 32x32 CTM across Controller & ALL functional units
            Set<Block> pantheonWallGroup =
                    PermafrostPantheonBlueprint.getWallCtmBlockSet();
            wrapPantheonWallCtmModel(event, ModBlocks.PERMAFROST_PANTHEON_CONTROLLER.get(),
                    "permafrost_pantheon_core", true, pantheonWallGroup);
            for (var kind : PermafrostPantheonUnitKind.values()) {
                Block blk = kind.getBlockOrNull();
                if (blk != null) {
                    wrapPantheonWallCtmModel(event, blk, kind.getId(), false, pantheonWallGroup);
                }
            }

            // Somnium Planisphere unified cross-block 32x32 CTM across Casing, Controller & ALL functional units
            Set<Block> planisphereWallGroup =
                    SomniumPlanisphereBlueprint.getWallCtmBlockSet();
            wrapPlanisphereWallCtmModel(event, ModBlocks.SOMNIUM_PLANISPHERE_CASING.get(),
                    "somnium_planisphere_casing", false, false, planisphereWallGroup);
            wrapPlanisphereWallCtmModel(event, ModBlocks.SOMNIUM_PLANISPHERE_CONTROLLER.get(),
                    "somnium_planisphere_core", true, true, planisphereWallGroup);
            for (var kind : SomniumPlanisphereUnitKind.values()) {
                Block blk = kind.getBlockOrNull();
                if (blk != null) {
                    wrapPlanisphereWallCtmModel(event, blk, kind.getId(), false, true, planisphereWallGroup);
                }
            }

            // Sakura Wonderland Border Block (standard 5-tile CTM) & unified cross-block 32x32 CTM across Core & ALL functional units
            wrapStandardCtmModel(event,
                    ModBlocks.SAKURA_WONDERLAND_BORDER_BLOCK.get(),
                    "sakura_wonderland_border_block",
                    Set.of());
            Set<Block> wonderlandWallGroup =
                    SakuraWonderlandBlueprint.getWallCtmBlockSet();
            wrapWonderlandWallCtmModel(event, ModBlocks.SAKURA_WONDERLAND_CORE.get(),
                    "sakura_wonderland_core", true, wonderlandWallGroup);
            for (var kind : SakuraWonderlandUnitKind.values()) {
                Block blk = kind.getBlockOrNull();
                if (blk != null) {
                    wrapWonderlandWallCtmModel(event, blk, kind.getId(), false, wonderlandWallGroup);
                }
            }

            // Mnemosyne Athenaeum Casing (5-tile CTM), Stained Glass (translucent 16x16 CTM), & unified unit wall CTM
            wrapStandardCtmModel(event,
                    ModBlocks.MNEMOSYNE_ATHENAEUM_CASING.get(),
                    "mnemosyne_athenaeum_casing",
                    Set.of());
            wrapMnemosyneStainedGlassModel(event, ModBlocks.MNEMOSYNE_ATHENAEUM_STAINED_GLASS.get());
            Set<Block> mnemosyneWallGroup =
                    MnemosyneAthenaeumBlueprint.getWallCtmBlockSet();
            wrapMnemosyneUnitCtmModel(event, ModBlocks.MNEMOSYNE_ATHENAEUM_CORE.get(), mnemosyneWallGroup);
            for (var kind : MnemosyneUnitKind.values()) {
                if (kind == MnemosyneUnitKind.LECTERN
                        || !kind.isRegistered()) {
                    continue;
                }
                Block blk = kind.getBlockOrNull();
                if (blk != null) {
                    wrapMnemosyneUnitCtmModel(event, blk, mnemosyneWallGroup);
                }
            }
        }

        private static void wrapMnemosyneStainedGlassModel(
                ModelEvent.ModifyBakingResult event,
                Block block
        ) {
            for (var state : block.getStateDefinition().getPossibleStates()) {
                ModelResourceLocation loc = BlockModelShaper.stateToModelLocation(state);
                BakedModel existing = event.getModels().get(loc);
                if (existing != null && !(existing instanceof MnemosyneStainedGlassConnectedBakedModel)) {
                    event.getModels().put(loc,
                            new MnemosyneStainedGlassConnectedBakedModel(existing));
                }
            }
        }

        private static void wrapMnemosyneUnitCtmModel(
                ModelEvent.ModifyBakingResult event,
                Block block,
                Set<Block> wallGroup
        ) {
            for (var state : block.getStateDefinition().getPossibleStates()) {
                ModelResourceLocation loc = BlockModelShaper.stateToModelLocation(state);
                BakedModel existing = event.getModels().get(loc);
                if (existing != null && !(existing instanceof MnemosyneUnitConnectedBakedModel)) {
                    event.getModels().put(loc,
                            new MnemosyneUnitConnectedBakedModel(existing, wallGroup));
                }
            }
        }

        private static void wrapWonderlandWallCtmModel(
                ModelEvent.ModifyBakingResult event,
                Block block,
                String texName,
                boolean coreMode,
                Set<Block> wallGroup
        ) {
            for (var state : block.getStateDefinition().getPossibleStates()) {
                ModelResourceLocation loc = BlockModelShaper.stateToModelLocation(state);
                BakedModel existing = event.getModels().get(loc);
                if (existing != null && !(existing instanceof SakuraWonderlandUnitConnectedBakedModel)) {
                    event.getModels().put(loc,
                            new SakuraWonderlandUnitConnectedBakedModel(
                                    existing, texName, coreMode, wallGroup));
                }
            }
        }

        private static void wrapPlanisphereWallCtmModel(
                ModelEvent.ModifyBakingResult event,
                Block block,
                String texName,
                boolean controllerMode,
                boolean supportsOnline,
                Set<Block> wallGroup
        ) {
            for (var state : block.getStateDefinition().getPossibleStates()) {
                ModelResourceLocation loc = BlockModelShaper.stateToModelLocation(state);
                BakedModel existing = event.getModels().get(loc);
                if (existing != null && !(existing instanceof SomniumPlanisphereUnitConnectedBakedModel)) {
                    event.getModels().put(loc,
                            new SomniumPlanisphereUnitConnectedBakedModel(
                                    existing, texName, controllerMode, supportsOnline, wallGroup));
                }
            }
        }

        private static void wrapPantheonWallCtmModel(
                ModelEvent.ModifyBakingResult event,
                Block block,
                String texName,
                boolean controllerMode,
                Set<Block> wallGroup
        ) {
            for (var state : block.getStateDefinition().getPossibleStates()) {
                ModelResourceLocation loc = BlockModelShaper.stateToModelLocation(state);
                BakedModel existing = event.getModels().get(loc);
                if (existing != null && !(existing instanceof PermafrostPantheonUnitConnectedBakedModel)) {
                    event.getModels().put(loc,
                            new PermafrostPantheonUnitConnectedBakedModel(
                                    existing, texName, controllerMode, wallGroup));
                }
            }
        }

        private static void wrapPermafrostIridescentGlassModel(
                ModelEvent.ModifyBakingResult event,
                Block block
        ) {
            for (var state : block.getStateDefinition().getPossibleStates()) {
                ModelResourceLocation loc = BlockModelShaper.stateToModelLocation(state);
                BakedModel existing = event.getModels().get(loc);
                if (existing != null && !(existing instanceof PermafrostIridescentGlassConnectedBakedModel)) {
                    event.getModels().put(loc,
                            new PermafrostIridescentGlassConnectedBakedModel(existing));
                }
            }
        }

        private static void wrapSpireWallCtmModel(
                ModelEvent.ModifyBakingResult event,
                Block block,
                String texName,
                boolean controllerMode,
                Set<Block> wallGroup
        ) {
            for (var state : block.getStateDefinition().getPossibleStates()) {
                ModelResourceLocation loc = BlockModelShaper.stateToModelLocation(state);
                BakedModel existing = event.getModels().get(loc);
                if (existing != null && !(existing instanceof AstralSpireUnitConnectedBakedModel)) {
                    event.getModels().put(loc,
                            new AstralSpireUnitConnectedBakedModel(
                                    existing, texName, controllerMode, wallGroup));
                }
            }
        }

        private static void wrapConnectedRiuriModel(ModelEvent.ModifyBakingResult event, Block block) {
            for (var state : block.getStateDefinition().getPossibleStates()) {
                ModelResourceLocation loc = BlockModelShaper.stateToModelLocation(state);
                BakedModel existing = event.getModels().get(loc);
                if (existing != null && !(existing instanceof SakuraRiuriConnectedBakedModel)) {
                    event.getModels().put(loc, new SakuraRiuriConnectedBakedModel(existing));
                }
            }
        }

        private static void wrapConnectedRiuriPaneModel(ModelEvent.ModifyBakingResult event, Block block) {
            for (var state : block.getStateDefinition().getPossibleStates()) {
                ModelResourceLocation loc = BlockModelShaper.stateToModelLocation(state);
                BakedModel existing = event.getModels().get(loc);
                if (existing != null && !(existing instanceof SakuraRiuriPaneConnectedBakedModel)) {
                    event.getModels().put(loc, new SakuraRiuriPaneConnectedBakedModel(existing));
                }
            }
        }

        private static void wrapStandardCtmModel(
                ModelEvent.ModifyBakingResult event,
                Block block,
                String texName,
                Set<Block> compatibleGroup
        ) {
            for (var state : block.getStateDefinition().getPossibleStates()) {
                ModelResourceLocation loc = BlockModelShaper.stateToModelLocation(state);
                BakedModel existing = event.getModels().get(loc);
                if (existing != null && !(existing instanceof SakuraStandardConnectedBakedModel)) {
                    event.getModels().put(loc, new SakuraStandardConnectedBakedModel(existing, texName, compatibleGroup));
                }
            }
        }

        private static void wrapPillarCtmModel(ModelEvent.ModifyBakingResult event, Block block, String pillarName) {
            for (var state : block.getStateDefinition().getPossibleStates()) {
                ModelResourceLocation loc = BlockModelShaper.stateToModelLocation(state);
                BakedModel existing = event.getModels().get(loc);
                if (existing != null && !(existing instanceof SakuraPillarConnectedBakedModel)) {
                    event.getModels().put(loc, new SakuraPillarConnectedBakedModel(existing, pillarName));
                }
            }
        }

        @SubscribeEvent
        public static void registerTooltipComponents(RegisterClientTooltipComponentFactoriesEvent event) {
            event.register(
                    InfiniteResourceTooltipComponent.class,
                    ClientInfiniteResourceTooltipComponent::new
            );
        }

        @SubscribeEvent
        public static void registerScreens(RegisterMenuScreensEvent event) {
            for (SakuraMachineType machineType : SakuraMachineType.values()) {
                event.register(ModMenus.getType(machineType), SakuraMachineScreen::new);
            }
            event.register(ModMenus.SAKURA_MEMORIAL_DRIVE.get(), SakuraMemorialDriveScreen::new);
            event.register(ModMenus.SAKURA_MEMORIAL_PATTERN_PROVIDER.get(),
                    SakuraMemorialPatternProviderScreen::new);
            event.register(ModMenus.LOOKING_GLASS_PATTERN_PROVIDER.get(),
                    LookingGlassPatternProviderScreen::new);
            event.register(ModMenus.CHRONO_WATCH_ACCELERATOR.get(),
                    ChronoWatchAcceleratorScreen::new);
            event.register(ModMenus.FOUR_SUIT_CELESTIAL_ANCHOR.get(),
                    FourSuitCelestialAnchorScreen::new);
            event.register(ModMenus.SAKURA_MEMORIAL_INTERFACE.get(),
                    SakuraMemorialInterfaceScreen::new);
            event.register(ModMenus.ASTRAL_SPIRE_CONTROLLER.get(),
                    AstralSpireControllerScreen::new);
            event.register(ModMenus.ASTRAL_SPIRE_DOWNLOAD.get(),
                    AstralSpireDownloadScreen::new);
            event.register(ModMenus.PERMAFROST_PANTHEON_CONTROLLER.get(),
                    PermafrostPantheonControllerScreen::new);
            event.register(ModMenus.PERMAFROST_PANTHEON_UNIT.get(),
                    PermafrostPantheonUnitScreen::new);
            event.register(ModMenus.SOMNIUM_PLANISPHERE_CONTROLLER.get(),
                    SomniumPlanisphereControllerScreen::new);
            event.register(ModMenus.SOMNIUM_CRAFT_CONFIRM.get(),
                    SomniumCraftConfirmScreen::new);
            event.register(ModMenus.SOMNIUM_IGNORE_COMPONENT_UNIT.get(),
                    SomniumIgnoreComponentUnitScreen::new);
            event.register(ModMenus.SAKURA_WONDERLAND_CORE.get(),
                    SakuraWonderlandCoreScreen::new);
            event.register(ModMenus.SAKURA_WONDERLAND_PATTERN_UNIT.get(),
                    SakuraWonderlandPatternUnitScreen::new);
            event.register(ModMenus.MULTIBLOCK_LINK_UNIT.get(),
                    MultiblockLinkScreen::new);
            event.register(ModMenus.MNEMOSYNE_CORE.get(),
                    MnemosyneCoreScreen::new);
            event.register(ModMenus.MNEMOSYNE_NODE.get(),
                    MnemosyneNodeScreen::new);
            event.register(ModMenus.MNEMOSYNE_IO_PORT.get(),
                    MnemosyneIoPortScreen::new);
            event.register(ModMenus.MNEMOSYNE_UNIT_CONFIG.get(),
                    MnemosyneUnitConfigScreen::new);
            event.<MnemosyneLecternMenu, MnemosyneLecternScreen>register(
                    ModMenus.MNEMOSYNE_LECTERN.get(), (menu, inv, title) -> {
                        ScreenStyle style =
                                StyleManager.loadStyleDoc("/screens/sakuramemorial/mnemosyne_lectern.json");
                        if (Ae2WtLibBridge.isLoaded()) {
                            return Ae2WtLibClientCompat
                                    .createWutLecternScreen(menu, inv, title, style);
                        }
                        return new MnemosyneLecternScreen(menu, inv, title, style);
                    });
        }

        @SubscribeEvent
        public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
            event.registerItem(new IClientItemExtensions() {
                private SakuraModuleItemRenderer renderer;

                @Override
                public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                    if (renderer == null) {
                        renderer = new SakuraModuleItemRenderer();
                    }
                    return renderer;
                }
            }, ModItems.FILLED_MODULE.get());

            event.registerItem(new IClientItemExtensions() {
                @Override
                public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                    return AuthorFumoRenderer.getItemRenderer();
                }
            }, ModBlocks.AUTHOR_FUMO.asItem(),
                    ModBlocks.RIURI_FUMO.asItem(),
                    ModBlocks.SHIORI_FUMO.asItem(),
                    ModBlocks.VIVIAN_FUMO.asItem(),
                    ModBlocks.FROSTELLA_FUMO.asItem(),
                    ModBlocks.AYA_FUMO.asItem(),
                    ModBlocks.ANN_FUMO.asItem(),
                    ModBlocks.FREYNIA_FUMO.asItem(),
                    ModBlocks.SHADOW_MISTRESS_FUMO.asItem(),
                    ModBlocks.YINXIN_FUMO.asItem(),
                    ModBlocks.ARTEMIS_FUMO.asItem(),
                    ModBlocks.FLAMING_SPIRIT_FUMO.asItem(),
                    ModBlocks.MERCENARY_F_FUMO.asItem(),
                    ModBlocks.GINA_FUMO.asItem(),
                    ModBlocks.ZHIMENG_FUMO.asItem(),
                    ModBlocks.EDITH_FUMO.asItem(),
                    ModBlocks.ICY_FUMO.asItem());

            for (ModFluids.FluidEntry entry : ModFluids.ALL_FLUIDS) {
                event.registerFluidType(new IClientFluidTypeExtensions() {
                    @Override
                    public ResourceLocation getStillTexture() {
                        return entry.stillTexture();
                    }

                    @Override
                    public ResourceLocation getFlowingTexture() {
                        return entry.flowTexture();
                    }

                    @Override
                    public int getTintColor() {
                        return entry.tintColor();
                    }
                }, entry.type().get());
            }
        }
    }
}
