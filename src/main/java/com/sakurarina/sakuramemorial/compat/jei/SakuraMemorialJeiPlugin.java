package com.sakurarina.sakuramemorial.compat.jei;

import appeng.api.stacks.GenericStack;
import com.sakurarina.sakuramemorial.SakuraMemorial;
import com.sakurarina.sakuramemorial.ae2.key.SakuraMemorialKey;
import com.sakurarina.sakuramemorial.block.ModBlocks;
import com.sakurarina.sakuramemorial.client.screen.SakuraMachineScreen;
import com.sakurarina.sakuramemorial.compat.ae2.Ae2RecipeCompat;
import com.sakurarina.sakuramemorial.compat.external.DataEnergisticsCompat;
import com.sakurarina.sakuramemorial.compat.external.DraconicEvolutionCompat;
import com.sakurarina.sakuramemorial.compat.external.SoftModRecipeBridge;
import com.sakurarina.sakuramemorial.fluid.ModFluids;
import com.sakurarina.sakuramemorial.item.ModDataComponents;
import com.sakurarina.sakuramemorial.item.ModItems;
import com.sakurarina.sakuramemorial.item.cell.CustomInfiniteSpec;
import com.sakurarina.sakuramemorial.item.cell.SakuraInfiniteCellType;
import com.sakurarina.sakuramemorial.machine.SakuraMachineMode;
import com.sakurarina.sakuramemorial.machine.SakuraMachineType;
import com.sakurarina.sakuramemorial.module.ModuleRecipeGroups;
import com.sakurarina.sakuramemorial.multiblock.MnemosyneUnitKind;
import com.sakurarina.sakuramemorial.recipe.CrystalGrowthRegistry;
import com.sakurarina.sakuramemorial.recipe.ModRecipes;
import com.sakurarina.sakuramemorial.recipe.SakuraMachineRecipe;
import com.sakurarina.sakuramemorial.recipe.SakuraMixerRecipeHelper;
import com.sakurarina.sakuramemorial.recipe.VanillaPackingRecipeHelper;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.handlers.IGhostIngredientHandler;
import mezz.jei.api.gui.handlers.IGuiClickableArea;
import mezz.jei.api.gui.handlers.IGuiContainerHandler;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.ingredients.ITypedIngredient;
import mezz.jei.api.ingredients.subtypes.ISubtypeInterpreter;
import mezz.jei.api.ingredients.subtypes.UidContext;
import mezz.jei.api.neoforge.NeoForgeTypes;
import mezz.jei.api.recipe.IFocusFactory;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IModIngredientRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.registration.ISubtypeRegistration;
import mezz.jei.api.runtime.IJeiRuntime;
import mezz.jei.api.runtime.IRecipesGui;
import net.neoforged.neoforge.fluids.FluidStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.crafting.SizedIngredient;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.client.gui.AEBaseScreen;
import appeng.core.definitions.AEParts;
import appeng.menu.slot.FakeSlot;
import com.sakurarina.sakuramemorial.block.entity.SakuraMachineBlockEntity;
import com.sakurarina.sakuramemorial.block.entity.SomniumPlanisphereUnitBlockEntity;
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
import com.sakurarina.sakuramemorial.client.screen.SakuraMemorialDriveScreen;
import com.sakurarina.sakuramemorial.client.screen.SakuraMemorialInterfaceScreen;
import com.sakurarina.sakuramemorial.client.screen.SakuraMemorialPatternProviderScreen;
import com.sakurarina.sakuramemorial.client.screen.SakuraWonderlandCoreScreen;
import com.sakurarina.sakuramemorial.client.screen.SakuraWonderlandPatternUnitScreen;
import com.sakurarina.sakuramemorial.client.screen.SomniumCraftConfirmScreen;
import com.sakurarina.sakuramemorial.client.screen.SomniumIgnoreComponentUnitScreen;
import com.sakurarina.sakuramemorial.client.screen.SomniumPlanisphereControllerScreen;
import com.sakurarina.sakuramemorial.compat.external.AdAstraRecipeCompat;
import com.sakurarina.sakuramemorial.compat.external.AddonPatternConverterBridge;
import com.sakurarina.sakuramemorial.compat.external.ApotheosisRecipeCompat;
import com.sakurarina.sakuramemorial.compat.external.ArsNouveauRecipeCompat;
import com.sakurarina.sakuramemorial.compat.external.CreateRecipeCompat;
import com.sakurarina.sakuramemorial.compat.external.EvilCraftRecipeCompat;
import com.sakurarina.sakuramemorial.compat.external.ExtendedCraftingAndDelightRecipeCompat;
import com.sakurarina.sakuramemorial.compat.external.ExtremeReactorsRecipeCompat;
import com.sakurarina.sakuramemorial.compat.external.FluxDustRecipeCompat;
import com.sakurarina.sakuramemorial.compat.external.ForbiddenArcanusRecipeCompat;
import com.sakurarina.sakuramemorial.compat.external.ImmersiveEngineeringRecipeCompat;
import com.sakurarina.sakuramemorial.compat.external.IndustrialForegoingRecipeCompat;
import com.sakurarina.sakuramemorial.compat.external.MalumRecipeCompat;
import com.sakurarina.sakuramemorial.compat.external.MysticalAgricultureRecipeCompat;
import com.sakurarina.sakuramemorial.compat.external.NuclearCraftRecipeCompat;
import com.sakurarina.sakuramemorial.compat.external.OccultismRecipeCompat;
import com.sakurarina.sakuramemorial.compat.external.OritechRecipeCompat;
import com.sakurarina.sakuramemorial.compat.external.PneumaticCraftRecipeCompat;
import com.sakurarina.sakuramemorial.compat.external.ProductiveBeesRecipeCompat;
import com.sakurarina.sakuramemorial.compat.mekanism.DreamweaverChemicalBridge;
import com.sakurarina.sakuramemorial.compat.mekanism.MekanismRecipeBridge;
import com.sakurarina.sakuramemorial.compat.mekanism.MekanismRecipeCompat;
import com.sakurarina.sakuramemorial.compat.mekanism.PhasorChemicalBridge;
import com.sakurarina.sakuramemorial.config.SakuraServerConfig;
import com.sakurarina.sakuramemorial.item.SakuraModuleItem;
import com.sakurarina.sakuramemorial.menu.MnemosyneLecternMenu;
import com.sakurarina.sakuramemorial.menu.ModMenus;
import com.sakurarina.sakuramemorial.menu.SakuraMachineMenu;
import com.sakurarina.sakuramemorial.network.MnemosynePayloads;
import com.sakurarina.sakuramemorial.network.SakuraInterfacePayloads;
import com.sakurarina.sakuramemorial.network.SetAstralSpireDownloadFilterPayload;
import com.sakurarina.sakuramemorial.network.SetSomniumIgnoreFilterPayload;
import com.sakurarina.sakuramemorial.network.TransferSakuraMachineRecipePayload;
import com.sakurarina.sakuramemorial.recipe.DreamweaverRecipeMatcher;
import com.sakurarina.sakuramemorial.recipe.GlobalRecipeSortCache;
import com.sakurarina.sakuramemorial.recipe.PermafrostPantheonRecipe;
import com.sakurarina.sakuramemorial.recipe.PlantCultivationRegistry;
import com.sakurarina.sakuramemorial.recipe.SakuraBottlingRecipeHelper;
import com.sakurarina.sakuramemorial.recipe.SakuraEmporiumRegistry;
import com.sakurarina.sakuramemorial.recipe.SakuraStarbreakerRightClickHelper;
import com.sakurarina.sakuramemorial.recipe.SakuraStarbreakerSpecialHelper;
import com.sakurarina.sakuramemorial.recipe.SakuraTideveilRegistry;
import com.sakurarina.sakuramemorial.recipe.SakuraVacuumRecipeHelper;
import com.sakurarina.sakuramemorial.recipe.WireMoldRecipeHelper;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.SmithingRecipe;
import net.minecraft.world.item.crafting.StonecutterRecipe;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.network.PacketDistributor;

/**
 * JEI integration plugin for Sakura Memorial.
 * - All processing machines use dedicated Sakura Memorial JEI categories that clearly display the
 *   required Function Slot module/mold/press, without polluting vanilla or other mods' JEI categories.
 * - Sakura Calciner and Sakura Synthesizer display adapted vanilla smelting and smithing recipes
 *   inside their dedicated categories rather than on vanilla workstation categories.
 */
@JeiPlugin
public class SakuraMemorialJeiPlugin implements IModPlugin {

    private static final ResourceLocation PLUGIN_ID =
            ResourceLocation.fromNamespaceAndPath(SakuraMemorial.MOD_ID, "jei_plugin");

    private static volatile IJeiRuntime jeiRuntimeRef;

    private static final Map<SakuraMachineType, RecipeType<SakuraJeiRecipe>> RECIPE_TYPES =
            new EnumMap<>(SakuraMachineType.class);

    static {
        for (SakuraMachineType machineType : SakuraMachineType.values()) {
            if (machineType == SakuraMachineType.SAKURA_GALVANIZER
                    || machineType == SakuraMachineType.SAKURA_GENERATOR
                    || machineType == SakuraMachineType.SAKURA_HARMONIZER
                    || machineType == SakuraMachineType.SAKURA_STARBREAKER) {
                continue;
            }
            RECIPE_TYPES.put(machineType, SakuraMachineJeiCategory.createRecipeType(machineType));
        }
    }

    @Override
    public ResourceLocation getPluginUid() {
        return PLUGIN_ID;
    }

    @Override
    public void registerItemSubtypes(ISubtypeRegistration registration) {
        registration.registerSubtypeInterpreter(ModItems.FILLED_MODULE.get(), new ISubtypeInterpreter<ItemStack>() {
            @Override
            public Object getSubtypeData(ItemStack stack, UidContext context) {
                ResourceLocation group = ModuleRecipeGroups.getRecipeGroup(stack);
                return group != null ? group.toString() : "unset";
            }

            @Override
            @Deprecated
            public String getLegacyStringSubtypeInfo(ItemStack stack, UidContext context) {
                ResourceLocation group = ModuleRecipeGroups.getRecipeGroup(stack);
                return group != null ? group.toString() : "unset";
            }
        });

        ISubtypeInterpreter<ItemStack> customInfiniteInterpreter = new ISubtypeInterpreter<ItemStack>() {
            private String key(ItemStack stack) {
                CustomInfiniteSpec spec = stack.get(ModDataComponents.CUSTOM_INFINITE_SPEC.get());
                if (spec == null || (spec.isEmpty() && spec.customTitle().isEmpty() && spec.ledColor() < 0)) {
                    return "empty";
                }
                return spec.customTitle() + "|" + spec.ledColor() + "|" + String.join(",", spec.entries());
            }

            @Override
            public Object getSubtypeData(ItemStack stack, UidContext context) {
                return key(stack);
            }

            @Override
            @Deprecated
            public String getLegacyStringSubtypeInfo(ItemStack stack, UidContext context) {
                return key(stack);
            }
        };
        var customCell = ModItems.INFINITE_CELLS.get(SakuraInfiniteCellType.CUSTOM);
        if (customCell != null) {
            registration.registerSubtypeInterpreter(customCell.get(), customInfiniteInterpreter);
        }
        if (MnemosyneUnitKind.INFINITE_CUSTOM.isRegistered()) {
            registration.registerSubtypeInterpreter(MnemosyneUnitKind.INFINITE_CUSTOM.getBlock().asItem(),
                    customInfiniteInterpreter);
        }
    }

    @Override
    public void registerIngredients(IModIngredientRegistration registration) {
        registration.register(
                SakuraMemorialKeyJeiIngredients.TYPE,
                SakuraMemorialKeyJeiIngredients.INGREDIENTS,
                SakuraMemorialKeyJeiIngredients.HELPER,
                SakuraMemorialKeyJeiIngredients.RENDERER,
                SakuraMemorialKeyJeiIngredients.CODEC
        );
        registration.register(
                SakuraMemorialKeyJeiIngredients.EXTERNAL_TYPE,
                List.of(),
                SakuraMemorialKeyJeiIngredients.EXTERNAL_HELPER,
                SakuraMemorialKeyJeiIngredients.EXTERNAL_RENDERER,
                SakuraMemorialKeyJeiIngredients.EXTERNAL_CODEC
        );
        SakuraMemorialKeyJeiIngredients.registerAe2JeiConverterIfLoaded();
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        IGuiHelper guiHelper = registration.getJeiHelpers().getGuiHelper();
        for (Map.Entry<SakuraMachineType, RecipeType<SakuraJeiRecipe>> entry : RECIPE_TYPES.entrySet()) {
            registration.addRecipeCategories(new SakuraMachineJeiCategory(
                    entry.getKey(),
                    entry.getValue(),
                    guiHelper
            ));
        }
        registration.addRecipeCategories(new SakuraGeneratorJeiCategory(guiHelper));
        registration.addRecipeCategories(new AstralSpireJeiCategory(guiHelper));
        registration.addRecipeCategories(new PermafrostPantheonJeiCategory(guiHelper));
        registration.addRecipeCategories(new MultiblocksJeiCategory(guiHelper, () -> jeiRuntimeRef));
        registration.addRecipeCategories(new AnnihilationHarvestJeiCategory(guiHelper));
        registration.addRecipeCategories(new VanillaToolRightClickJeiCategory(guiHelper));
        registration.addRecipeCategories(new InfiniteResourceJeiCategory(guiHelper));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        Level level = Minecraft.getInstance().level;
        if (level == null) {
            return;
        }
        // Ensure all wildcard Tag-driven caches are freshly scanned against the synced client tags
        SoftModRecipeBridge.refreshDynamicTagCaches();
        VanillaPackingRecipeHelper.invalidateTagCache();
        PlantCultivationRegistry.invalidateCache();
        SakuraEmporiumRegistry.invalidateCache();
        Map<SakuraMachineType, List<SakuraJeiRecipe>> byMachine = new EnumMap<>(SakuraMachineType.class);
        for (SakuraMachineType type : RECIPE_TYPES.keySet()) {
            byMachine.put(type, new ArrayList<>());
        }

        // 1. Custom SakuraMachineRecipes (sorted deterministically with Memorial Riuri Armor right after Cosmilite Omni-Tool)
        List<RecipeHolder<SakuraMachineRecipe>> customHolders = new ArrayList<>(
                level.getRecipeManager().getAllRecipesFor(ModRecipes.SAKURA_MACHINE_TYPE.get()));
        customHolders.sort(Comparator
                .comparingInt((RecipeHolder<SakuraMachineRecipe> h) -> getCustomJeiOrderPriority(h.id()))
                .thenComparing(h -> h.id().toString()));
        for (RecipeHolder<SakuraMachineRecipe> holder : customHolders) {
            SakuraMachineRecipe recipe = holder.value();
            List<SakuraJeiRecipe> list = byMachine.get(recipe.machine());
            if (list != null) {
                list.add(SakuraJeiRecipe.fromMachineRecipe(holder));
            }
        }

        // 1b. Sakura Calciner: vanilla Smelting, Blasting, Smoking & Campfire Cooking module recipes
        collectVanillaCalcinerJeiRecipes(level, byMachine.get(SakuraMachineType.SAKURA_CALCINER));

        // 2. Sakura Collapsor: 3 strict fixed recipes
        addCollapsorJeiRecipes(byMachine.get(SakuraMachineType.SAKURA_COLLAPSOR));

        // 3. Sakura Germinator: unified crystal growth catalog + dynamic plant cultivation catalog
        byMachine.get(SakuraMachineType.SAKURA_GERMINATOR).addAll(CrystalGrowthRegistry.collectJeiRecipes());
        byMachine.get(SakuraMachineType.SAKURA_GERMINATOR).addAll(
                PlantCultivationRegistry.collectJeiRecipes());

        // 4. AE2 Inscriber (3 modes: Press -> Synthesizer, Crushing -> Disintegrator, Combining -> Polymerizer)
        // Displayed in Sakura Memorial's own machine JEI categories instead of AE2's Inscriber catalysts.
        List<SakuraJeiRecipe> synthesizerRecipes = byMachine.get(SakuraMachineType.SAKURA_SYNTHESIZER);
        addInscriberRecipesDeduplicated(synthesizerRecipes,
                Ae2RecipeCompat.collectInscriberPressJeiRecipes(level));
        // Universal 2x2, 3x3 & Unpacking crafting recipes (deduplicated against manual recipes)
        synthesizerRecipes.addAll(
                VanillaPackingRecipeHelper.collectPackingAndUnpackingJeiRecipes(level, synthesizerRecipes));
        // AllTheOres Plate / Rod / Gear molding recipes (only when alltheores is loaded)
        synthesizerRecipes.addAll(
                SoftModRecipeBridge.collectAllTheOresSynthesizerJeiRecipes(synthesizerRecipes));
        // Universal Tag-driven Wire Mold recipes (c:wires/<mat> from c:ingots/<mat>)
        synthesizerRecipes.addAll(
                WireMoldRecipeHelper.collectJeiRecipes(synthesizerRecipes));

        // AllTheOres molten fluid casting & solid/raw-ore melting recipes for Sakura Phasor
        byMachine.get(SakuraMachineType.SAKURA_PHASOR)
                .addAll(SoftModRecipeBridge.collectAllTheOresPhasorJeiRecipes());
        // ECO Large Integrated Working Station recipes for Sakura Dreamweaver
        byMachine.get(SakuraMachineType.SAKURA_DREAMWEAVER)
                .addAll(SoftModRecipeBridge.collectEcoLargeWorkingStationJeiRecipes(level));
        // Heavy Water Module: 1,000 mB Water -> 1,000 mB Mekanism Heavy Water (dedicated Phasor JEI page)
        if (ModList.get().isLoaded("mekanism")) {
            Fluid heavyWater =
                    BuiltInRegistries.FLUID.get(ResourceLocation.parse("mekanism:heavy_water"));
            if (heavyWater != Fluids.EMPTY) {
                byMachine.get(SakuraMachineType.SAKURA_PHASOR).add(new SakuraJeiRecipe(
                        SakuraMachineType.SAKURA_PHASOR, SakuraMachineMode.FLUID_TO_SOLID,
                        ModuleRecipeGroups.ingredientOf(ModuleRecipeGroups.MEK_HEAVY_WATER), Optional.empty(),
                        List.of(),
                        Optional.of(SizedFluidIngredient.of(Fluids.WATER, 1000)),
                        List.of(),
                        Optional.of(new FluidStack(heavyWater, 1000)),
                        MekanismRecipeCompat
                                .computeMachineEnergyAe("electricPump", 100L, 200),
                        20, null, null
                ));
            }
        }

        byMachine.get(SakuraMachineType.SAKURA_DISINTEGRATOR)
                .addAll(Ae2RecipeCompat.collectInscriberCrushingJeiRecipes(level));
        byMachine.get(SakuraMachineType.SAKURA_POLYMERIZER)
                .addAll(Ae2RecipeCompat.collectInscriberProcessorJeiRecipes(level));

        // 5. Sakura Refluentor + unified cross-mod JEI recipes (merged directly into Sakura Memorial machine pages)
        List<SakuraJeiRecipe> refluentorRecipes = byMachine.get(SakuraMachineType.SAKURA_REFLUENTOR);
        refluentorRecipes.addAll(Ae2RecipeCompat.collectChargerJeiRecipes(level));
        refluentorRecipes.addAll(Ae2RecipeCompat.collectTransformJeiRecipes(level));
        refluentorRecipes.addAll(SoftModRecipeBridge.collectAe2GvtJeiRecipes());
        refluentorRecipes.addAll(SoftModRecipeBridge.collectAe2LtJeiRecipes(level));
        refluentorRecipes.addAll(SoftModRecipeBridge.collectDataEnergisticsConversionJeiRecipes(level));
        refluentorRecipes.addAll(SoftModRecipeBridge.collectExtendedAeCrystalFixerJeiRecipes(level));
        refluentorRecipes.addAll(SoftModRecipeBridge.collectPowahJeiRecipes(level));
        byMachine.get(SakuraMachineType.SAKURA_DREAMWEAVER)
                .addAll(SoftModRecipeBridge.collectEnderIoSlicingAndSoulBindingJeiRecipes(level));

        byMachine.get(SakuraMachineType.SAKURA_DISINTEGRATOR)
                .addAll(SoftModRecipeBridge.collectEnderIoSagMillJeiRecipes(level));
        byMachine.get(SakuraMachineType.SAKURA_POLYMERIZER)
                .addAll(SoftModRecipeBridge.collectEnderIoAlloyJeiRecipes(level));
        for (SakuraJeiRecipe aaRecipe : SoftModRecipeBridge.collectActuallyAdditionsJeiRecipes(level)) {
            List<SakuraJeiRecipe> target = byMachine.get(aaRecipe.machine());
            if (target != null) {
                target.add(aaRecipe);
            }
        }

        // Cross-mod AE2 addons, Mekanism/Mekmm & ExtendedCrafting / Avaritia / Farmer's Delight / Avaritia Delight
        collectCrossModAddonJeiRecipes(level, byMachine);
        for (SakuraJeiRecipe mekRecipe : MekanismRecipeBridge.collectJeiRecipes(level)) {
            List<SakuraJeiRecipe> target = byMachine.get(mekRecipe.machine());
            if (target != null) {
                target.add(mekRecipe);
            }
        }
        for (SakuraJeiRecipe t45 : ExtendedCraftingAndDelightRecipeCompat.collectAllJeiRecipes(level)) {
            List<SakuraJeiRecipe> target = byMachine.get(t45.machine());
            if (target != null) {
                target.add(t45);
            }
        }
        for (SakuraJeiRecipe ieRecipe : ImmersiveEngineeringRecipeCompat.collectAllJeiRecipes(level)) {
            List<SakuraJeiRecipe> target = byMachine.get(ieRecipe.machine());
            if (target != null) {
                target.add(ieRecipe);
            }
        }
        for (SakuraJeiRecipe ifRecipe : IndustrialForegoingRecipeCompat.collectAllJeiRecipes(level)) {
            List<SakuraJeiRecipe> target = byMachine.get(ifRecipe.machine());
            if (target != null) {
                target.add(ifRecipe);
            }
        }
        for (SakuraJeiRecipe maRecipe : MysticalAgricultureRecipeCompat.collectAllJeiRecipes(level)) {
            List<SakuraJeiRecipe> target = byMachine.get(maRecipe.machine());
            if (target != null) {
                target.add(maRecipe);
            }
        }
        for (SakuraJeiRecipe oriRecipe : OritechRecipeCompat.collectAllJeiRecipes(level)) {
            List<SakuraJeiRecipe> target = byMachine.get(oriRecipe.machine());
            if (target != null) {
                target.add(oriRecipe);
            }
        }
        for (SakuraJeiRecipe pncRecipe : PneumaticCraftRecipeCompat.collectAllJeiRecipes(level)) {
            List<SakuraJeiRecipe> target = byMachine.get(pncRecipe.machine());
            if (target != null) {
                target.add(pncRecipe);
            }
        }
        for (SakuraJeiRecipe erRecipe : ExtremeReactorsRecipeCompat.collectAllJeiRecipes(level)) {
            List<SakuraJeiRecipe> target = byMachine.get(erRecipe.machine());
            if (target != null) {
                target.add(erRecipe);
            }
        }
        for (SakuraJeiRecipe fluxRecipe : FluxDustRecipeCompat.collectAllJeiRecipes()) {
            List<SakuraJeiRecipe> target = byMachine.get(fluxRecipe.machine());
            if (target != null) {
                target.add(fluxRecipe);
            }
        }
        for (SakuraJeiRecipe ncRecipe : NuclearCraftRecipeCompat.collectAllJeiRecipes(level)) {
            List<SakuraJeiRecipe> target = byMachine.get(ncRecipe.machine());
            if (target != null) {
                target.add(ncRecipe);
            }
        }
        byMachine.get(SakuraMachineType.SAKURA_DISINTEGRATOR).addAll(
                OccultismRecipeCompat.collectSingleInputJeiRecipes(
                        level, "occultism:crushing", ModuleRecipeGroups.OCCULTISM_CRUSHING,
                        SakuraMachineType.SAKURA_DISINTEGRATOR, SakuraMachineMode.CRUSHING, 1000.0, 40));
        byMachine.get(SakuraMachineType.SAKURA_DISINTEGRATOR).addAll(
                OccultismRecipeCompat.collectSingleInputJeiRecipes(
                        level, "occultism:crystallize", ModuleRecipeGroups.OCCULTISM_CRYSTALLIZE,
                        SakuraMachineType.SAKURA_DISINTEGRATOR, SakuraMachineMode.CRUSHING, 1000.0, 40));
        byMachine.get(SakuraMachineType.SAKURA_DISINTEGRATOR).addAll(
                OccultismRecipeCompat.collectSingleInputJeiRecipes(
                        level, "occultism:miner", ModuleRecipeGroups.OCCULTISM_MINER,
                        SakuraMachineType.SAKURA_DISINTEGRATOR, SakuraMachineMode.CRUSHING, 2000.0, 60));
        byMachine.get(SakuraMachineType.SAKURA_REFLUENTOR).addAll(
                OccultismRecipeCompat.collectSingleInputJeiRecipes(
                        level, "occultism:spirit_fire", ModuleRecipeGroups.OCCULTISM_SPIRIT_FIRE,
                        SakuraMachineType.SAKURA_REFLUENTOR, SakuraMachineMode.ENLIGHTENING, 800.0, 20));
        byMachine.get(SakuraMachineType.SAKURA_FABRICATOR).addAll(
                OccultismRecipeCompat.collectRitualJeiRecipes(level));
        byMachine.get(SakuraMachineType.SAKURA_DREAMWEAVER).addAll(
                ForbiddenArcanusRecipeCompat.collectHephaestusForgeJeiRecipes(level));
        byMachine.get(SakuraMachineType.SAKURA_DREAMWEAVER).addAll(
                ForbiddenArcanusRecipeCompat.collectEssenceConversionJeiRecipes());
        byMachine.get(SakuraMachineType.SAKURA_DREAMWEAVER).addAll(
                ArsNouveauRecipeCompat.collectAllJeiRecipes(level));
        byMachine.get(SakuraMachineType.SAKURA_CALCINER).addAll(
                ForbiddenArcanusRecipeCompat.collectClibanoJeiRecipes(level));
        for (SakuraJeiRecipe malumRecipe : MalumRecipeCompat.collectAllJeiRecipes(level)) {
            List<SakuraJeiRecipe> target = byMachine.get(malumRecipe.machine());
            if (target != null) {
                target.add(malumRecipe);
            }
        }
        byMachine.get(SakuraMachineType.SAKURA_PHASOR).addAll(
                EvilCraftRecipeCompat.collectBloodInfuserJeiRecipes(level));
        byMachine.get(SakuraMachineType.SAKURA_REFLUENTOR).addAll(
                EvilCraftRecipeCompat.collectEnvironmentalAccumulatorJeiRecipes(level));
        byMachine.get(SakuraMachineType.SAKURA_DISINTEGRATOR).addAll(
                ApotheosisRecipeCompat.collectSalvagingJeiRecipes(level));
        byMachine.get(SakuraMachineType.SAKURA_DREAMWEAVER).addAll(
                ApotheosisRecipeCompat.collectInfusionJeiRecipes(level));
        for (SakuraJeiRecipe pbRecipe : ProductiveBeesRecipeCompat.collectAllJeiRecipes(level)) {
            List<SakuraJeiRecipe> target = byMachine.get(pbRecipe.machine());
            if (target != null) {
                target.add(pbRecipe);
            }
        }
        for (SakuraJeiRecipe adAstraRecipe : AdAstraRecipeCompat.collectAllJeiRecipes(level)) {
            List<SakuraJeiRecipe> target = byMachine.get(adAstraRecipe.machine());
            if (target != null) {
                target.add(adAstraRecipe);
            }
        }

        // 6. Sakura Mixer: dedicated category (Water Filling + all vanilla/modded PotionBrewing recipes)
        byMachine.get(SakuraMachineType.SAKURA_MIXER)
                .addAll(SakuraMixerRecipeHelper.collectJeiRecipes(level));

        // 6b. Sakura Calciner: dedicated category for EnderIO single-item smelting (plus any custom SakuraMachineRecipe)
        byMachine.get(SakuraMachineType.SAKURA_CALCINER)
                .addAll(SoftModRecipeBridge.collectEnderIoSingleSmeltingJeiRecipes(level));

        // 6c. Sakura Bottling Station & Sakura Vacuum Station & Sakura Tideveil
        byMachine.get(SakuraMachineType.SAKURA_BOTTLING_STATION)
                .addAll(SakuraBottlingRecipeHelper.collectJeiRecipes());
        byMachine.get(SakuraMachineType.SAKURA_VACUUM_STATION)
                .addAll(SakuraVacuumRecipeHelper.collectJeiRecipes(level));
        byMachine.get(SakuraMachineType.SAKURA_TIDEVEIL)
                .addAll(SakuraTideveilRegistry.collectJeiRecipes(level));
        byMachine.get(SakuraMachineType.SAKURA_EMPORIUM)
                .addAll(SakuraEmporiumRegistry.collectJeiRecipes(level));

        // 7. Sakura Fabricator: Draconic Evolution Fusion Crafting (when loaded)
        if (ModList.get().isLoaded(DraconicEvolutionCompat.MOD_ID)) {
            byMachine.get(SakuraMachineType.SAKURA_FABRICATOR)
                    .addAll(SoftModRecipeBridge.collectDraconicFusionJeiRecipes(level));
        }

        // 8. Sakura Dreamweaver: built-in default recipes + Create compacting (deduplicated) & sequenced_assembly
        List<SakuraJeiRecipe> dreamweaverRecipes = byMachine.get(SakuraMachineType.SAKURA_DREAMWEAVER);
        if (dreamweaverRecipes != null) {
            dreamweaverRecipes.add(new SakuraJeiRecipe(
                    SakuraMachineType.SAKURA_DREAMWEAVER, SakuraMachineMode.DREAMWEAVING,
                    Ingredient.of(ModItems.BLANK_MODULE.get()), Optional.empty(),
                    List.of(SizedIngredient.of(ModItems.SAKURA_INGOT.get(), 1)), Optional.empty(),
                    List.of(new ItemStack(ModItems.SAKURA_MEMORIAL_ALLOY.get(), 1)), Optional.empty(),
                    4000.0, 40, null, null, null,
                    new GenericStack(SakuraMemorialKey.SAKURA_MEMORIAL, 1000L)
            ));
            dreamweaverRecipes.add(new SakuraJeiRecipe(
                    SakuraMachineType.SAKURA_DREAMWEAVER, SakuraMachineMode.DREAMWEAVING,
                    Ingredient.of(ModItems.BLANK_MODULE.get()), Optional.empty(),
                    List.of(SizedIngredient.of(ModBlocks.SAKURA_BLOCK.get(), 1)), Optional.empty(),
                    List.of(new ItemStack(ModBlocks.SAKURA_MEMORIAL_BLOCK.get(), 1)), Optional.empty(),
                    16000.0, 80, null, null, null,
                    new GenericStack(SakuraMemorialKey.SAKURA_MEMORIAL, 8000L)
            ));
            if (ModList.get().isLoaded("data_energistics")) {
                AEKey deXp = SakuraStarbreakerSpecialHelper.getExperienceKey();
                if (deXp != null) {
                    dreamweaverRecipes.add(new SakuraJeiRecipe(
                            SakuraMachineType.SAKURA_DREAMWEAVER, SakuraMachineMode.DREAMWEAVING,
                            Ingredient.of(ModItems.BLANK_MODULE.get()), Optional.empty(),
                            List.of(), Optional.empty(),
                            List.of(), Optional.empty(),
                            100.0, 20, null, null, null,
                            new GenericStack(deXp, 1000L)
                    ).withGenericKeyOutputs(List.of(new GenericStack(
                            SakuraMemorialKey.CHRONO_ECHO, 1000L
                    ))).withRecipeId(ResourceLocation.fromNamespaceAndPath(
                            SakuraMemorial.MOD_ID, "dreamweaver_default/data_energistics_experience_chrono_echo"
                    )));
                }
                AEKey deBlood = SakuraStarbreakerSpecialHelper.getBloodKey();
                if (deBlood != null) {
                    dreamweaverRecipes.add(new SakuraJeiRecipe(
                            SakuraMachineType.SAKURA_DREAMWEAVER, SakuraMachineMode.DREAMWEAVING,
                            Ingredient.of(ModItems.BLANK_MODULE.get()), Optional.empty(),
                            List.of(), Optional.empty(),
                            List.of(), Optional.empty(),
                            100.0, 20, null, null, null,
                            new GenericStack(deBlood, 1000L)
                    ).withGenericKeyOutputs(List.of(new GenericStack(
                            SakuraMemorialKey.VITALITY_PRIMA, 1000L
                    ))).withRecipeId(ResourceLocation.fromNamespaceAndPath(
                            SakuraMemorial.MOD_ID, "dreamweaver_default/data_energistics_blood_vitality_prima"
                    )));
                }
            }
            if (ModList.get().isLoaded("ae2lt")) {
                AEKey hvKey = SakuraStarbreakerSpecialHelper.getHighVoltageLightningKey();
                AEKey ehvKey = SakuraStarbreakerSpecialHelper.getExtremeHighVoltageLightningKey();
                if (hvKey != null) {
                    dreamweaverRecipes.add(new SakuraJeiRecipe(
                            SakuraMachineType.SAKURA_DREAMWEAVER, SakuraMachineMode.DREAMWEAVING,
                            Ingredient.of(ModItems.BLANK_MODULE.get()), Optional.empty(),
                            List.of(), Optional.empty(),
                            List.of(), Optional.empty(),
                            64_000.0, 100, null, null
                    ).withGenericKeyInputs(List.of(new GenericStack(
                            SakuraMemorialKey.VOLTAIC_SURGE,
                            DreamweaverRecipeMatcher.AE2LT_HV_VOLTAIC_COST
                    ))).withGenericKeyOutputs(List.of(new GenericStack(hvKey, 1L)))
                    .withRecipeId(ResourceLocation.fromNamespaceAndPath(
                            SakuraMemorial.MOD_ID, "dreamweaver_default/voltaic_surge_to_hv_lightning"
                    )));
                }
                if (hvKey != null && ehvKey != null) {
                    dreamweaverRecipes.add(new SakuraJeiRecipe(
                            SakuraMachineType.SAKURA_DREAMWEAVER, SakuraMachineMode.DREAMWEAVING,
                            Ingredient.of(ModItems.BLANK_MODULE.get()), Optional.empty(),
                            List.of(), Optional.empty(),
                            List.of(), Optional.empty(),
                            512_000.0, 200, null, null
                    ).withGenericKeyInputs(List.of(
                            new GenericStack(hvKey, DreamweaverRecipeMatcher.AE2LT_EHV_HV_COST),
                            new GenericStack(SakuraMemorialKey.VOLTAIC_SURGE, DreamweaverRecipeMatcher.AE2LT_EHV_VOLTAIC_COST)
                    )).withGenericKeyOutputs(List.of(new GenericStack(ehvKey, 1L)))
                    .withRecipeId(ResourceLocation.fromNamespaceAndPath(
                            SakuraMemorial.MOD_ID, "dreamweaver_default/hv_lightning_to_ehv_lightning"
                    )));
                }
            }
            if (ModList.get().isLoaded("create")) {
                dreamweaverRecipes.addAll(CreateRecipeCompat.collectCompactingJeiRecipes(level));
                dreamweaverRecipes.addAll(CreateRecipeCompat.collectSequencedAssemblyJeiRecipes(level));
                for (SakuraJeiRecipe createRecipe : CreateRecipeCompat.collectOtherCreateJeiRecipes(level)) {
                    List<SakuraJeiRecipe> target = byMachine.get(createRecipe.machine());
                    if (target != null) {
                        target.add(createRecipe);
                    }
                }
            }
        }

        for (Map.Entry<SakuraMachineType, RecipeType<SakuraJeiRecipe>> entry : RECIPE_TYPES.entrySet()) {
            registration.addRecipes(entry.getValue(), byMachine.get(entry.getKey()));
        }
        registration.addRecipes(SakuraGeneratorJeiCategory.RECIPE_TYPE, SakuraGeneratorJeiCategory.collectEntries());
        registration.addRecipes(AstralSpireJeiCategory.RECIPE_TYPE, AstralSpireJeiCategory.collectEntries());

        // Permafrost Pantheon exclusive recipes (ordered with Pattern Unit first)
        List<RecipeHolder<PermafrostPantheonRecipe>> pantheonRecipes =
                new ArrayList<>(level.getRecipeManager().getAllRecipesFor(ModRecipes.PERMAFROST_PANTHEON_TYPE.get()));
        pantheonRecipes.sort(Comparator
                .comparingInt((RecipeHolder<PermafrostPantheonRecipe> h) -> h.value().order())
                .thenComparing(h -> h.id().toString()));
        registration.addRecipes(PermafrostPantheonJeiCategory.RECIPE_TYPE, pantheonRecipes);
        registration.addRecipes(MultiblocksJeiCategory.RECIPE_TYPE, MultiblocksJeiCategory.collectEntries());
        registration.addRecipes(AnnihilationHarvestJeiCategory.RECIPE_TYPE, AnnihilationHarvestJeiCategory.collectEntries());
        registration.addRecipes(VanillaToolRightClickJeiCategory.RECIPE_TYPE,
                SakuraStarbreakerRightClickHelper.buildAllJeiEntries(level));
        registration.addRecipes(InfiniteResourceJeiCategory.RECIPE_TYPE, InfiniteResourceJeiCategory.collectEntries(level));
    }

    private static int getCustomJeiOrderPriority(ResourceLocation recipeId) {
        String path = recipeId.getPath();
        if (path.endsWith("/powder_snow")) return -22;
        if (path.endsWith("/glacial_prism")) return -20;
        if (path.endsWith("/stardust_shard")) return -19;
        if (path.endsWith("/memorial_folio")) return -18;
        if (path.endsWith("/acolyte_relic")) return -17;
        if (path.endsWith("/liquid_memory")) return -16;
        if (path.endsWith("/stellar_permafrost")) return -15;
        if (path.endsWith("/miracle_wafer")) return -14;
        if (path.endsWith("/miracle_processor")) return -13;
        if (path.endsWith("/cryo_saber")) return 98;
        if (path.endsWith("/aurora_bow")) return 99;
        if (path.endsWith("/cosmilite_omni_tool")) return 100;
        if (path.endsWith("/memorial_riuri_veil")) return 101;
        if (path.endsWith("/memorial_riuri_plume")) return 102;
        if (path.endsWith("/memorial_riuri_silks")) return 103;
        if (path.endsWith("/memorial_riuri_chimes")) return 104;
        if (path.endsWith("/cryo_soul")) return 105;
        if (path.endsWith("/dreamwand")) return 106;
        return 0;
    }

    private static void collectVanillaCalcinerJeiRecipes(Level level, List<SakuraJeiRecipe> out) {
        if (out == null) {
            return;
        }
        collectVanillaCookingGroup(level, "minecraft:smelting",
                ModuleRecipeGroups.FURNACE, SakuraMachineMode.SMELTING, "calciner_smelting", out);
        collectVanillaCookingGroup(level, "minecraft:blasting",
                ModuleRecipeGroups.BLAST_FURNACE, SakuraMachineMode.BLASTING, "calciner_blasting", out);
        collectVanillaCookingGroup(level, "minecraft:smoking",
                ModuleRecipeGroups.SMOKER, SakuraMachineMode.SMOKING, "calciner_smoking", out);
        collectVanillaCookingGroup(level, "minecraft:campfire_cooking",
                ModuleRecipeGroups.CAMPFIRE, SakuraMachineMode.CAMPFIRE, "calciner_campfire", out);
    }

    private static void collectVanillaCookingGroup(
            Level level,
            String recipeTypeId,
            ResourceLocation moduleGroup,
            SakuraMachineMode mode,
            String idPrefix,
            List<SakuraJeiRecipe> out
    ) {
        Ingredient fn = ModuleRecipeGroups.ingredientOf(moduleGroup);
        for (RecipeHolder<?> holder : GlobalRecipeSortCache
                .getSortedExternalRecipes(level, recipeTypeId)) {
            if (!(holder.value() instanceof AbstractCookingRecipe recipe)) {
                continue;
            }
            if (recipe.isSpecial() || recipe.getIngredients().isEmpty() || recipe.getIngredients().getFirst().isEmpty()) {
                continue;
            }
            ItemStack result = recipe.getResultItem(level.registryAccess());
            if (result == null || result.isEmpty()) {
                continue;
            }
            int cookTime = Math.max(1, recipe.getCookingTime());
            double energyAe = cookTime
                    * SakuraMachineBlockEntity.VANILLA_SMELT_AE_PER_TICK;
            ResourceLocation synthId = ResourceLocation.fromNamespaceAndPath(
                    SakuraMemorial.MOD_ID,
                    idPrefix + "/" + holder.id().getNamespace() + "_" + holder.id().getPath().replace('/', '_')
            );
            out.add(new SakuraJeiRecipe(
                    SakuraMachineType.SAKURA_CALCINER,
                    mode,
                    fn,
                    Optional.empty(),
                    List.of(new SizedIngredient(recipe.getIngredients().getFirst(), 1)),
                    Optional.empty(),
                    List.of(result.copy()),
                    Optional.empty(),
                    energyAe,
                    cookTime,
                    null,
                    null
            ).withRecipeId(synthId));
        }
    }

    private static void addCollapsorJeiRecipes(List<SakuraJeiRecipe> list) {
        Item matterBall = BuiltInRegistries.ITEM.get(ResourceLocation.parse("ae2:matter_ball"));
        Item singularity = BuiltInRegistries.ITEM.get(ResourceLocation.parse("ae2:singularity"));
        if (matterBall != Items.AIR) {
            list.add(new SakuraJeiRecipe(
                    SakuraMachineType.SAKURA_COLLAPSOR, SakuraMachineMode.CONDENSE,
                    ModuleRecipeGroups.ingredientOf(ModuleRecipeGroups.MATTER_BALL), Optional.empty(),
                    List.of(SizedIngredient.of(Items.COBBLESTONE, VanillaPackingRecipeHelper.COLLAPSOR_ITEM_MATTER_COST)),
                    Optional.empty(),
                    List.of(new ItemStack(matterBall, 1)), Optional.empty(),
                    2000.0, 60, null, null,
                    "jei.sakuramemorial.collapsor.any_item"
            ));
            list.add(new SakuraJeiRecipe(
                    SakuraMachineType.SAKURA_COLLAPSOR, SakuraMachineMode.CONDENSE,
                    ModuleRecipeGroups.ingredientOf(ModuleRecipeGroups.MATTER_BALL), Optional.empty(),
                    List.of(),
                    Optional.of(SizedFluidIngredient.of(Fluids.WATER, VanillaPackingRecipeHelper.COLLAPSOR_FLUID_MATTER_COST)),
                    List.of(new ItemStack(matterBall, 1)), Optional.empty(),
                    2000.0, 60, null, null,
                    "jei.sakuramemorial.collapsor.any_fluid"
            ));
        }
        if (matterBall != Items.AIR && singularity != Items.AIR) {
            list.add(new SakuraJeiRecipe(
                    SakuraMachineType.SAKURA_COLLAPSOR, SakuraMachineMode.CONDENSE,
                    ModuleRecipeGroups.ingredientOf(ModuleRecipeGroups.SINGULARITY), Optional.empty(),
                    List.of(SizedIngredient.of(matterBall, 64)), Optional.empty(),
                    List.of(new ItemStack(singularity, 1)), Optional.empty(),
                    8000.0, 100, null, null
            ));
        }
        if (singularity != Items.AIR && ModList.get().isLoaded("data_energistics")) {
            DataEnergisticsCompat.getSingularityBlock().ifPresent(blockItem -> list.add(new SakuraJeiRecipe(
                    SakuraMachineType.SAKURA_COLLAPSOR, SakuraMachineMode.CONDENSE,
                    ModuleRecipeGroups.ingredientOf(ModuleRecipeGroups.SINGULARITY_BLOCK), Optional.empty(),
                    List.of(SizedIngredient.of(singularity, 32)), Optional.empty(),
                    List.of(new ItemStack(blockItem, 1)), Optional.empty(),
                    32000.0, 160, null, null
            )));
        }
    }

    private static void addInscriberRecipesDeduplicated(List<SakuraJeiRecipe> target, List<SakuraJeiRecipe> incoming) {
        Set<Item> existingOutputs = new HashSet<>();
        for (SakuraJeiRecipe existing : target) {
            if (existing.itemOutputs().size() == 1 && !existing.itemOutputs().getFirst().isEmpty()) {
                existingOutputs.add(existing.itemOutputs().getFirst().getItem());
            }
        }
        for (SakuraJeiRecipe recipe : incoming) {
            if (recipe.itemOutputs().size() == 1 && existingOutputs.contains(recipe.itemOutputs().getFirst().getItem())) {
                continue;
            }
            target.add(recipe);
        }
    }

    private static void collectCrossModAddonJeiRecipes(Level level, Map<SakuraMachineType, List<SakuraJeiRecipe>> byMachine) {
        addAddonJei(level, byMachine, "ae2ts", List.of("ae2ts:transform"), SakuraMachineType.SAKURA_REFLUENTOR, ModuleRecipeGroups.AE2TS_TRANSFORM);
        byMachine.get(SakuraMachineType.SAKURA_REFLUENTOR).addAll(CrystalGrowthRegistry.collectAe2csSeedJeiRecipes());
        addAddonJei(level, byMachine, "ae2lt", List.of("ae2lt:firmament_conversion"), SakuraMachineType.SAKURA_REFLUENTOR, ModuleRecipeGroups.AE2LT_FIRMAMENT_CONVERSION);
        addAddonJei(level, byMachine, "ae2lt", List.of("ae2lt:lightning_assembly"), SakuraMachineType.SAKURA_DREAMWEAVER, ModuleRecipeGroups.AE2LT_LIGHTNING_ASSEMBLY);
        addAddonJei(level, byMachine, "ae2lt", List.of("ae2lt:lightning_simulation"), SakuraMachineType.SAKURA_DREAMWEAVER, ModuleRecipeGroups.AE2LT_LIGHTNING_SIMULATION);
        addAddonJei(level, byMachine, "ae2lt", List.of("ae2lt:overload_processing"), SakuraMachineType.SAKURA_DREAMWEAVER, ModuleRecipeGroups.AE2LT_OVERLOAD_PROCESSING);
        addAddonJei(level, byMachine, "data_energistics", List.of("data_energistics:data_reassembler"), SakuraMachineType.SAKURA_DREAMWEAVER, ModuleRecipeGroups.DATA_REASSEMBLER);
        addAddonJei(level, byMachine, "data_energistics", List.of("data_energistics:data_charge_press", "data_energistics:data_integrated_charger", "data_energistics:data_charger"), SakuraMachineType.SAKURA_DREAMWEAVER, ModuleRecipeGroups.DATA_INTEGRATED_CHARGER);
        addAddonJei(level, byMachine, "ae2_gvt", List.of("ae2_gvt:gravity_processing"), SakuraMachineType.SAKURA_DREAMWEAVER, ModuleRecipeGroups.AE2_GVT_GRAVITY_FACTORY);
        addAddonJei(level, byMachine, "extendedae", List.of("extendedae:circuit_cutter"), SakuraMachineType.SAKURA_SYNTHESIZER, ModuleRecipeGroups.CIRCUIT_CUTTER);
        addAddonJei(level, byMachine, "extendedae", List.of("extendedae:crystal_assembler"), SakuraMachineType.SAKURA_DREAMWEAVER, ModuleRecipeGroups.CRYSTAL_ASSEMBLER);
        addAddonJei(level, byMachine, "extendedae_plus", List.of("extendedae_plus:super_circuit_cutter", "extendedae_plus:circuit_cutter_plus"), SakuraMachineType.SAKURA_SYNTHESIZER, ModuleRecipeGroups.CIRCUIT_CUTTER_PLUS);
        addAddonJei(level, byMachine, "extendedae_plus", List.of("extendedae_plus:super_crystal_assembler", "extendedae_plus:crystal_assembler_plus"), SakuraMachineType.SAKURA_DREAMWEAVER, ModuleRecipeGroups.CRYSTAL_ASSEMBLER_PLUS);
        addAddonJei(level, byMachine, "advanced_ae", List.of("advanced_ae:reaction", "advanced_ae:reaction_chamber"), SakuraMachineType.SAKURA_DREAMWEAVER, ModuleRecipeGroups.ADVANCED_AE_REACTION);
        addAddonJei(level, byMachine, "neoecoae", List.of("neoecoae:integrated_working_station"), SakuraMachineType.SAKURA_DREAMWEAVER, ModuleRecipeGroups.ECO_WORKING_STATION);
        addAddonJei(level, byMachine, "neoecoprototype", List.of("neoecoprototype:processor_assembler", "neoecoprototype:ec9_processor_assembler"), SakuraMachineType.SAKURA_POLYMERIZER, ModuleRecipeGroups.ECOP_PROCESSOR_ASSEMBLER);
        addAddonJei(level, byMachine, "neoecoprototype", List.of("neoecoprototype:dissociation"), SakuraMachineType.SAKURA_DISINTEGRATOR, ModuleRecipeGroups.METEORITE_DISSOCIATOR);
        addAddonJei(level, byMachine, "ae2cs", List.of("ae2cs:circuit_etcher_recipe", "ae2cs:circuit_etcher"), SakuraMachineType.SAKURA_POLYMERIZER, ModuleRecipeGroups.CIRCUIT_ETCHER);
        addAddonJei(level, byMachine, "ae2cs", List.of("ae2cs:crystal_aggregator_recipe", "ae2cs:crystal_aggregator"), SakuraMachineType.SAKURA_POLYMERIZER, ModuleRecipeGroups.CRYSTAL_AGGREGATOR);
        addAddonJei(level, byMachine, "ae2cs", List.of("ae2cs:crystal_infuser_recipe", "ae2cs:crystal_infuser"), SakuraMachineType.SAKURA_DISINTEGRATOR, ModuleRecipeGroups.CRYSTAL_INFUSER);
        addAddonJei(level, byMachine, "ae2cs", List.of("ae2cs:crystal_pulverizer_recipe", "ae2cs:crystal_pulverizer"), SakuraMachineType.SAKURA_DISINTEGRATOR, ModuleRecipeGroups.CRYSTAL_PULVERIZER);
        addAddonJei(level, byMachine, "ae2cs", List.of("ae2:entropy", "ae2cs:entropy_variation_reaction_chamber"), SakuraMachineType.SAKURA_PHASOR, ModuleRecipeGroups.ENTROPY_REACTION_CHAMBER);
        addAddonJei(level, byMachine, "ae2cs", List.of("ae2cs:pulse_centrifuge_recipe", "ae2cs:pulse_centrifuge"), SakuraMachineType.SAKURA_DISINTEGRATOR, ModuleRecipeGroups.PULSE_CENTRIFUGE);
        addAddonJei(level, byMachine, "appgen", List.of("appgen:synthesizing"), SakuraMachineType.SAKURA_DREAMWEAVER, ModuleRecipeGroups.GENESIS_SYNTHESIZER);
    }

    private static void addAddonJei(
            Level level,
            Map<SakuraMachineType, List<SakuraJeiRecipe>> byMachine,
            String modId,
            List<String> recipeTypeIds,
            SakuraMachineType machine,
            ResourceLocation moduleGroup
    ) {
        List<SakuraJeiRecipe> target = byMachine.get(machine);
        if (target != null) {
            target.addAll(SoftModRecipeBridge.collectGenericAddonJeiRecipes(level, modId, recipeTypeIds, machine, moduleGroup));
        }
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        // Dedicated Sakura Memorial categories: register each machine + Permafrost Pantheon controller
        ItemStack pantheonController = new ItemStack(ModBlocks.PERMAFROST_PANTHEON_CONTROLLER.get());
        for (Map.Entry<SakuraMachineType, RecipeType<SakuraJeiRecipe>> entry : RECIPE_TYPES.entrySet()) {
            registration.addRecipeCatalyst(new ItemStack(entry.getKey().getBlock()), entry.getValue());
            registration.addRecipeCatalyst(pantheonController.copy(), entry.getValue());
        }
        registration.addRecipeCatalyst(new ItemStack(SakuraMachineType.SAKURA_GENERATOR.getBlock()), SakuraGeneratorJeiCategory.RECIPE_TYPE);
        if (SakuraServerConfig.isSpireInheritBasicGeneratorFuels()) {
            registration.addRecipeCatalyst(new ItemStack(ModBlocks.ASTRAL_CONVERGENCE_SPIRE_CONTROLLER.get()), SakuraGeneratorJeiCategory.RECIPE_TYPE);
        }
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.ASTRAL_CONVERGENCE_SPIRE_CONTROLLER.get()), AstralSpireJeiCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.ASTRAL_CONVERGENCE_SPIRE_COOLANT_UNIT.get()), AstralSpireJeiCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.ASTRAL_CONVERGENCE_SPIRE_SOLID_FUEL_UNIT.get()), AstralSpireJeiCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.ASTRAL_CONVERGENCE_SPIRE_FLUID_FUEL_UNIT.get()), AstralSpireJeiCategory.RECIPE_TYPE);
        if (ModBlocks.ASTRAL_CONVERGENCE_SPIRE_CHEMICAL_FUEL_UNIT != null) {
            registration.addRecipeCatalyst(new ItemStack(ModBlocks.ASTRAL_CONVERGENCE_SPIRE_CHEMICAL_FUEL_UNIT.get()), AstralSpireJeiCategory.RECIPE_TYPE);
        }

        // Permafrost Pantheon exclusive category catalysts
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.PERMAFROST_PANTHEON_CONTROLLER.get()), PermafrostPantheonJeiCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.PERMAFROST_PANTHEON_PATTERN_UNIT.get()), PermafrostPantheonJeiCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.PERMAFROST_PANTHEON_MODULE_UNIT.get()), PermafrostPantheonJeiCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.PERMAFROST_PANTHEON_CATALYST_UNIT.get()), PermafrostPantheonJeiCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.PERMAFROST_PANTHEON_ITEM_INPUT_UNIT.get()), PermafrostPantheonJeiCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.PERMAFROST_PANTHEON_FLUID_INPUT_UNIT.get()), PermafrostPantheonJeiCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModItems.DREAMWAND.get()), MultiblocksJeiCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(AEParts.ANNIHILATION_PLANE), AnnihilationHarvestJeiCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.SAKURA_STARBREAKER.get()), AnnihilationHarvestJeiCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.SAKURA_STARBREAKER.get()), VanillaToolRightClickJeiCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(
                ModuleRecipeGroups.createFilled(
                        ModuleRecipeGroups.VANILLA_TOOL_RIGHT_CLICK),
                VanillaToolRightClickJeiCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(
                ModuleRecipeGroups.createFilled(
                        ModuleRecipeGroups.WAXING),
                VanillaToolRightClickJeiCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.ASTRAL_CONVERGENCE_SPIRE_CONTROLLER.get()), AnnihilationHarvestJeiCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.PERMAFROST_PANTHEON_CONTROLLER.get()), AnnihilationHarvestJeiCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.SOMNIUM_PLANISPHERE_CONTROLLER.get()), AnnihilationHarvestJeiCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.SAKURA_WONDERLAND_CORE.get()), AnnihilationHarvestJeiCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModItems.BIOME_CARD.get()), AnnihilationHarvestJeiCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModItems.DIMENSION_CARD.get()), AnnihilationHarvestJeiCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModItems.HEIGHT_CARD.get()), AnnihilationHarvestJeiCategory.RECIPE_TYPE);
        for (ItemStack extHarvestCatalyst : AnnihilationHarvestJeiCategory.collectExternalCatalysts()) {
            registration.addRecipeCatalyst(extHarvestCatalyst, AnnihilationHarvestJeiCategory.RECIPE_TYPE);
        }
        registration.addRecipeCatalyst(new ItemStack(ModItems.INFINITE_CELLS.get(SakuraInfiniteCellType.CUSTOM).get()), InfiniteResourceJeiCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(ModItems.CREATIVE_SAKURA_MEMORIAL_CELL.get()), InfiniteResourceJeiCategory.RECIPE_TYPE);
        if (MnemosyneUnitKind.INFINITE_CUSTOM.isRegistered()) {
            registration.addRecipeCatalyst(new ItemStack(MnemosyneUnitKind.INFINITE_CUSTOM.getBlock()), InfiniteResourceJeiCategory.RECIPE_TYPE);
        }
        if (MnemosyneUnitKind.STORAGE_EVERYTHING.isRegistered()) {
            registration.addRecipeCatalyst(new ItemStack(MnemosyneUnitKind.STORAGE_EVERYTHING.getBlock()), InfiniteResourceJeiCategory.RECIPE_TYPE);
        }
        for (ItemStack extCatalyst : InfiniteResourceJeiCategory.collectExternalCatalysts()) {
            registration.addRecipeCatalyst(extCatalyst, InfiniteResourceJeiCategory.RECIPE_TYPE);
        }
    }

    @Override
    public void onRuntimeAvailable(IJeiRuntime jeiRuntime) {
        jeiRuntimeRef = jeiRuntime;
        // JEI 19.x sorts ItemStacks strictly by CreativeModeTab order (see ModCreativeModeTabs).
        // Hide mod item variants with custom DataComponents / non-empty NBT (e.g. configured filled_module)
        // from the JEI sidebar while keeping base items visible and preserving Creative Tab & R/U lookups.
        var ingredientManager = jeiRuntime.getIngredientManager();
        List<ItemStack> variantItemsToHide = new ArrayList<>();
        for (ItemStack stack : ingredientManager.getAllIngredients(VanillaTypes.ITEM_STACK)) {
            if (stack.isEmpty()) {
                continue;
            }
            ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(stack.getItem());
            if (!SakuraMemorial.MOD_ID.equals(itemId.getNamespace())) {
                continue;
            }
            if (!stack.getComponentsPatch().isEmpty()) {
                variantItemsToHide.add(stack);
            }
        }
        if (!variantItemsToHide.isEmpty()) {
            jeiRuntime.getJeiHelpers().getIngredientVisibility().hideIngredients(
                    VanillaTypes.ITEM_STACK,
                    variantItemsToHide,
                    List.of(UidContext.Ingredient)
            );
        }

        // Fluids (strict registration order)
        List<FluidStack> modFluids = new ArrayList<>();
        for (ModFluids.FluidEntry entry : ModFluids.ALL_FLUIDS) {
            modFluids.add(new FluidStack(entry.source().get(), 1000));
        }
        if (!modFluids.isEmpty()) {
            jeiRuntime.getIngredientManager().removeIngredientsAtRuntime(NeoForgeTypes.FLUID_STACK, modFluids);
            jeiRuntime.getIngredientManager().addIngredientsAtRuntime(NeoForgeTypes.FLUID_STACK, modFluids);
        }

        // AEKeys (strict registration order)
        if (!SakuraMemorialKeyJeiIngredients.INGREDIENTS.isEmpty()) {
            jeiRuntime.getIngredientManager().removeIngredientsAtRuntime(
                    SakuraMemorialKeyJeiIngredients.TYPE, SakuraMemorialKeyJeiIngredients.INGREDIENTS);
            jeiRuntime.getIngredientManager().addIngredientsAtRuntime(
                    SakuraMemorialKeyJeiIngredients.TYPE, SakuraMemorialKeyJeiIngredients.INGREDIENTS);
        }
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        registration.addGuiContainerHandler(SakuraMachineScreen.class, new IGuiContainerHandler<>() {
            @Override
            public List<Rect2i> getGuiExtraAreas(SakuraMachineScreen screen) {
                SakuraMachineType type = screen.getMenu().getMachineType();
                List<Rect2i> areas = new ArrayList<>();
                areas.add(new Rect2i(
                        screen.getGuiLeft() + type.getGuiWidth(),
                        screen.getGuiTop(),
                        SakuraMachineType.UPGRADE_PANEL_WIDTH,
                        SakuraMachineType.UPGRADE_PANEL_HEIGHT
                ));
                areas.add(new Rect2i(
                        screen.getGuiLeft() - SakuraMachineScreen.LEFT_WING_W,
                        screen.getGuiTop(),
                        SakuraMachineScreen.LEFT_WING_W,
                        screen.getTopLeftWingHeight()
                ));
                if (screen.isIoConfigOpen()) {
                    areas.add(new Rect2i(
                            screen.getGuiLeft() - SakuraMachineScreen.IO_PANEL_W,
                            screen.getGuiTop() + screen.getIoPanelOffsetY(),
                            SakuraMachineScreen.IO_PANEL_W,
                            SakuraMachineScreen.IO_PANEL_H
                    ));
                }
                if (screen.isWhitelistOpen()) {
                    areas.add(new Rect2i(
                            screen.getGuiLeft() - SakuraMachineScreen.WHITELIST_PANEL_W,
                            screen.getGuiTop() + screen.getWhitelistPanelOffsetY(),
                            SakuraMachineScreen.WHITELIST_PANEL_W,
                            SakuraMachineScreen.WHITELIST_PANEL_H
                    ));
                }
                return areas;
            }

            @Override
            public Collection<IGuiClickableArea> getGuiClickableAreas(SakuraMachineScreen screen, double guiMouseX, double guiMouseY) {
                SakuraMachineType type = screen.getMenu().getMachineType();
                if (!RECIPE_TYPES.containsKey(type)) {
                    return List.of();
                }
                Rect2i area = new Rect2i(type.getProgressX(), type.getProgressY(), 18, 18);
                return List.of(new IGuiClickableArea() {
                    @Override
                    public Rect2i getArea() {
                        return area;
                    }

                    @Override
                    public void getTooltip(ITooltipBuilder tooltip) {
                        int max = screen.getMenu().getMaxProgress();
                        int prog = screen.getMenu().getProgress();
                        if (max > 0 && prog > 0) {
                            int pct = Math.min(100, (prog * 100) / max);
                            tooltip.add(Component.translatable("gui.sakuramemorial.jade.progress", pct + "%"));
                        }
                        tooltip.add(Component.translatable("gui.sakuramemorial.show_recipes"));
                    }

                    @Override
                    public void onClick(IFocusFactory focusFactory, IRecipesGui recipesGui) {
                        RecipeType<SakuraJeiRecipe> recipeType = RECIPE_TYPES.get(type);
                        if (recipeType != null) {
                            recipesGui.showTypes(List.of(recipeType));
                        }
                    }
                });
            }
        });

        registration.addGhostIngredientHandler(SakuraMachineScreen.class, new IGhostIngredientHandler<>() {
            @Override
            public <I> List<Target<I>> getTargetsTyped(SakuraMachineScreen gui, ITypedIngredient<I> ingredient, boolean doStart) {
                if (!gui.isWhitelistOpen()) {
                    return List.of();
                }
                ItemStack resolved = convertJeiIngredientToWhitelistStack(ingredient.getIngredient());
                if (resolved.isEmpty()) {
                    return List.of();
                }
                int count = SakuraMachineBlockEntity.WHITELIST_SLOTS;
                List<Target<I>> targets = new ArrayList<>(count);
                for (int i = 0; i < count; i++) {
                    final int slotIdx = i;
                    final Rect2i area = new Rect2i(gui.getWhitelistSlotX(i), gui.getWhitelistSlotY(i), 18, 18);
                    targets.add(new Target<>() {
                        @Override
                        public Rect2i getArea() {
                            return area;
                        }

                        @Override
                        public void accept(I value) {
                            ItemStack stack = convertJeiIngredientToWhitelistStack(value);
                            if (!stack.isEmpty()) {
                                gui.setWhitelistSlotFromClient(slotIdx, stack);
                            }
                        }
                    });
                }
                return targets;
            }

            @Override
            public void onComplete() {
            }
        });

        registration.addGhostIngredientHandler(SakuraMemorialInterfaceScreen.class, new IGhostIngredientHandler<>() {
            @Override
            public <I> List<Target<I>> getTargetsTyped(
                    SakuraMemorialInterfaceScreen gui,
                    ITypedIngredient<I> ingredient,
                    boolean doStart
            ) {
                if (gui.isAmountPopupOpen()) {
                    return List.of();
                }
                GenericStack resolved = convertJeiIngredientToGenericStack(ingredient.getIngredient());
                if (resolved == null) {
                    return List.of();
                }
                int visCount = gui.getVisibleConfigSlotCount();
                List<Target<I>> targets = new ArrayList<>(visCount);
                for (int visIdx = 0; visIdx < visCount; visIdx++) {
                    final int globalSlot = gui.getGlobalConfigSlot(visIdx);
                    final Rect2i area = gui.getVisibleConfigSlotRect(visIdx);
                    targets.add(new Target<>() {
                        @Override
                        public Rect2i getArea() {
                            return area;
                        }

                        @Override
                        public void accept(I value) {
                            GenericStack dropped = convertJeiIngredientToGenericStack(value);
                            if (dropped != null && dropped.what() != null && dropped.amount() > 0L) {
                                PacketDistributor.sendToServer(
                                        new SakuraInterfacePayloads.SetInterfaceConfigPayload(
                                                gui.getMenu().containerId, globalSlot, dropped));
                            }
                        }
                    });
                }
                return targets;
            }

            @Override
            public void onComplete() {
            }
        });

        registration.addGuiContainerHandler(SakuraMemorialInterfaceScreen.class, new IGuiContainerHandler<>() {
            @Override
            public List<Rect2i> getGuiExtraAreas(SakuraMemorialInterfaceScreen screen) {
                List<Rect2i> areas = new ArrayList<>();
                areas.add(new Rect2i(
                        screen.getGuiLeft() - SakuraMachineScreen.LEFT_WING_W,
                        screen.getGuiTop(),
                        SakuraMachineScreen.LEFT_WING_W,
                        screen.getLeftWingHeight()
                ));
                if (screen.isPriorityPanelOpen()) {
                    areas.add(screen.getPriorityPanelRect());
                }
                return areas;
            }
        });

        // Fallback JEI ghost-drop handler for AE2 screens (Import/Export/Storage Bus, Interface, Pattern Terminal, etc.)
        // when ae2jeiintegration is not installed, ensuring SakuraMemorialKey ingredients can always be dragged into AE2 filter slots.
        if (!ModList.get().isLoaded("ae2jeiintegration")) {
            registerFallbackAe2GhostHandler(registration);
        }

        registration.addGuiContainerHandler(SakuraMemorialDriveScreen.class, new IGuiContainerHandler<>() {
            @Override
            public List<Rect2i> getGuiExtraAreas(SakuraMemorialDriveScreen screen) {
                List<Rect2i> areas = new ArrayList<>();
                areas.add(new Rect2i(
                        screen.getGuiLeft() - SakuraMachineScreen.LEFT_WING_W,
                        screen.getGuiTop(),
                        SakuraMachineScreen.LEFT_WING_W,
                        screen.getWingHeight()
                ));
                if (screen.isPriorityPanelOpen()) {
                    areas.add(screen.getPriorityPanelRect());
                }
                return areas;
            }
        });

        registration.addGuiContainerHandler(SakuraMemorialPatternProviderScreen.class, new IGuiContainerHandler<>() {
            @Override
            public List<Rect2i> getGuiExtraAreas(SakuraMemorialPatternProviderScreen screen) {
                List<Rect2i> areas = new ArrayList<>();
                areas.add(new Rect2i(
                        screen.getGuiLeft() - SakuraMachineScreen.LEFT_WING_W,
                        screen.getGuiTop(),
                        SakuraMachineScreen.LEFT_WING_W,
                        screen.getLeftWingHeight()
                ));
                if (screen.isPriorityPanelOpen()) {
                    areas.add(screen.getPriorityPanelRect());
                }
                return areas;
            }
        });

        registration.addGuiContainerHandler(AstralSpireControllerScreen.class, new IGuiContainerHandler<>() {
            @Override
            public List<Rect2i> getGuiExtraAreas(AstralSpireControllerScreen screen) {
                int wh = screen.getWingHeight();
                if (wh <= 0) return List.of();
                return List.of(new Rect2i(
                        screen.getGuiLeft() - SakuraMachineScreen.LEFT_WING_W,
                        screen.getGuiTop(),
                        SakuraMachineScreen.LEFT_WING_W,
                        wh
                ));
            }

            @Override
            public Collection<IGuiClickableArea> getGuiClickableAreas(
                    AstralSpireControllerScreen screen,
                    double guiMouseX,
                    double guiMouseY
            ) {
                Rect2i area = screen.getJeiClickArea();
                return List.of(new IGuiClickableArea() {
                    @Override
                    public Rect2i getArea() {
                        return area;
                    }

                    @Override
                    public void getTooltip(ITooltipBuilder tooltip) {
                        tooltip.add(Component.translatable("gui.sakuramemorial.show_recipes"));
                    }

                    @Override
                    public void onClick(IFocusFactory focusFactory, IRecipesGui recipesGui) {
                        recipesGui.showTypes(List.of(AstralSpireJeiCategory.RECIPE_TYPE));
                    }
                });
            }
        });

        registration.addGuiContainerHandler(AstralSpireDownloadScreen.class, new IGuiContainerHandler<>() {
            @Override
            public List<Rect2i> getGuiExtraAreas(AstralSpireDownloadScreen screen) {
                int wh = screen.getWingHeight();
                if (wh <= 0) return List.of();
                return List.of(new Rect2i(
                        screen.getGuiLeft() - SakuraMachineScreen.LEFT_WING_W,
                        screen.getGuiTop(),
                        SakuraMachineScreen.LEFT_WING_W,
                        wh
                ));
            }
        });

        registration.addGuiContainerHandler(SomniumIgnoreComponentUnitScreen.class, new IGuiContainerHandler<>() {
            @Override
            public List<Rect2i> getGuiExtraAreas(SomniumIgnoreComponentUnitScreen screen) {
                int wh = screen.getWingHeight();
                if (wh <= 0) return List.of();
                return List.of(new Rect2i(
                        screen.getGuiLeft() - SakuraMachineScreen.LEFT_WING_W,
                        screen.getGuiTop(),
                        SakuraMachineScreen.LEFT_WING_W,
                        wh
                ));
            }
        });

        registration.addGhostIngredientHandler(SomniumIgnoreComponentUnitScreen.class, new IGhostIngredientHandler<>() {
            @Override
            public <I> List<Target<I>> getTargetsTyped(
                    SomniumIgnoreComponentUnitScreen gui,
                    ITypedIngredient<I> ingredient,
                    boolean doStart
            ) {
                Object raw = ingredient.getIngredient();
                if (!(raw instanceof ItemStack stack) || stack.isEmpty()
                        || !SomniumPlanisphereUnitBlockEntity
                                .isAllowedIgnoreWhitelistItem(stack.getItem())) {
                    return List.of();
                }
                ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(stack.getItem());
                List<Target<I>> targets = new ArrayList<>(SomniumPlanisphereUnitBlockEntity.IGNORE_WHITELIST_SLOTS);
                for (int i = 0; i < SomniumPlanisphereUnitBlockEntity.IGNORE_WHITELIST_SLOTS; i++) {
                    final int slotIdx = i;
                    final Rect2i area = gui.getGhostSlotRect(slotIdx);
                    targets.add(new Target<>() {
                        @Override
                        public Rect2i getArea() {
                            return area;
                        }

                        @Override
                        public void accept(I value) {
                            PacketDistributor.sendToServer(
                                    new SetSomniumIgnoreFilterPayload(
                                            gui.getMenu().containerId, slotIdx, false, false, itemId));
                        }
                    });
                }
                return targets;
            }

            @Override
            public void onComplete() {
            }
        });

        registration.addGhostIngredientHandler(AstralSpireDownloadScreen.class, new IGhostIngredientHandler<>() {
            @Override
            public <I> List<Target<I>> getTargetsTyped(
                    AstralSpireDownloadScreen gui,
                    ITypedIngredient<I> ingredient,
                    boolean doStart
            ) {
                if (!gui.isFuelTabActive()) {
                    return List.of();
                }
                int targetCat = resolveSpireDownloadCategory(ingredient.getIngredient());
                if (targetCat < 0) {
                    return List.of();
                }
                List<Target<I>> targets = new ArrayList<>(4);
                for (int i = 0; i < 4; i++) {
                    final int slotIdx = i;
                    final int cat = targetCat;
                    final Rect2i area = gui.getGhostSlotRect(cat, slotIdx);
                    targets.add(new Target<>() {
                        @Override
                        public Rect2i getArea() {
                            return area;
                        }

                        @Override
                        public void accept(I value) {
                            ResourceLocation id = resolveSpireDownloadId(value, cat);
                            if (id != null) {
                                PacketDistributor.sendToServer(
                                        new SetAstralSpireDownloadFilterPayload(
                                                gui.getMenu().containerId, cat, slotIdx, false, id));
                            }
                        }
                    });
                }
                return targets;
            }

            @Override
            public void onComplete() {
            }
        });

        registration.addGuiContainerHandler(PermafrostPantheonControllerScreen.class, new IGuiContainerHandler<>() {
            @Override
            public List<Rect2i> getGuiExtraAreas(PermafrostPantheonControllerScreen screen) {
                List<Rect2i> areas = new ArrayList<>();
                int wh = screen.getWingHeight();
                if (wh > 0) {
                    areas.add(new Rect2i(
                            screen.getGuiLeft() - SakuraMachineScreen.LEFT_WING_W,
                            screen.getGuiTop(),
                            SakuraMachineScreen.LEFT_WING_W,
                            wh
                    ));
                }
                Rect2i popup = screen.getReservePopupRect();
                if (popup != null) {
                    areas.add(popup);
                }
                return areas;
            }

            @Override
            public Collection<IGuiClickableArea> getGuiClickableAreas(
                    PermafrostPantheonControllerScreen screen,
                    double guiMouseX,
                    double guiMouseY
            ) {
                Rect2i area = screen.getJeiClickArea();
                return List.of(new IGuiClickableArea() {
                    @Override
                    public Rect2i getArea() {
                        return area;
                    }

                    @Override
                    public void getTooltip(ITooltipBuilder tooltip) {
                        tooltip.add(Component.translatable("gui.sakuramemorial.show_recipes"));
                    }

                    @Override
                    public void onClick(IFocusFactory focusFactory, IRecipesGui recipesGui) {
                        recipesGui.showTypes(List.of(PermafrostPantheonJeiCategory.RECIPE_TYPE));
                    }
                });
            }
        });

        registration.addGuiContainerHandler(PermafrostPantheonUnitScreen.class, new IGuiContainerHandler<>() {
            @Override
            public List<Rect2i> getGuiExtraAreas(PermafrostPantheonUnitScreen screen) {
                int wh = screen.getWingHeight();
                if (wh <= 0) return List.of();
                return List.of(new Rect2i(
                        screen.getGuiLeft() - SakuraMachineScreen.LEFT_WING_W,
                        screen.getGuiTop(),
                        SakuraMachineScreen.LEFT_WING_W,
                        wh
                ));
            }
        });

        registration.addGuiContainerHandler(SakuraWonderlandCoreScreen.class, new IGuiContainerHandler<>() {
            @Override
            public List<Rect2i> getGuiExtraAreas(SakuraWonderlandCoreScreen screen) {
                List<Rect2i> areas = new ArrayList<>();
                int wh = screen.getWingHeight();
                if (wh > 0) {
                    areas.add(new Rect2i(
                            screen.getGuiLeft() - SakuraMachineScreen.LEFT_WING_W,
                            screen.getGuiTop(),
                            SakuraMachineScreen.LEFT_WING_W,
                            wh
                    ));
                }
                Rect2i popup = screen.getReservePopupRect();
                if (popup != null) {
                    areas.add(popup);
                }
                return areas;
            }
        });

        registration.addGuiContainerHandler(SakuraWonderlandPatternUnitScreen.class, new IGuiContainerHandler<>() {
            @Override
            public List<Rect2i> getGuiExtraAreas(SakuraWonderlandPatternUnitScreen screen) {
                int wh = screen.getWingHeight();
                if (wh <= 0) return List.of();
                return List.of(new Rect2i(
                        screen.getGuiLeft() - SakuraMachineScreen.LEFT_WING_W,
                        screen.getGuiTop(),
                        SakuraMachineScreen.LEFT_WING_W,
                        wh
                ));
            }
        });

        registration.addGuiContainerHandler(LookingGlassPatternProviderScreen.class, new IGuiContainerHandler<>() {
            @Override
            public List<Rect2i> getGuiExtraAreas(LookingGlassPatternProviderScreen screen) {
                List<Rect2i> areas = new ArrayList<>();
                int wh = screen.getWingHeight();
                if (wh > 0) {
                    areas.add(new Rect2i(
                            screen.getGuiLeft() - SakuraMachineScreen.LEFT_WING_W,
                            screen.getGuiTop(),
                            SakuraMachineScreen.LEFT_WING_W,
                            wh
                    ));
                }
                if (screen.isPriorityPanelOpen()) {
                    areas.add(screen.getPriorityPanelRect());
                }
                return areas;
            }
        });

        registration.addGuiContainerHandler(ChronoWatchAcceleratorScreen.class, new IGuiContainerHandler<>() {
            @Override
            public List<Rect2i> getGuiExtraAreas(ChronoWatchAcceleratorScreen screen) {
                int wh = screen.getWingHeight();
                if (wh <= 0) return List.of();
                return List.of(new Rect2i(
                        screen.getGuiLeft() - SakuraMachineScreen.LEFT_WING_W,
                        screen.getGuiTop(),
                        SakuraMachineScreen.LEFT_WING_W,
                        wh
                ));
            }
        });

        registration.addGuiContainerHandler(FourSuitCelestialAnchorScreen.class, new IGuiContainerHandler<>() {
            @Override
            public List<Rect2i> getGuiExtraAreas(FourSuitCelestialAnchorScreen screen) {
                int wh = screen.getWingHeight();
                if (wh <= 0) return List.of();
                return List.of(new Rect2i(
                        screen.getGuiLeft() - SakuraMachineScreen.LEFT_WING_W,
                        screen.getGuiTop(),
                        SakuraMachineScreen.LEFT_WING_W,
                        wh
                ));
            }
        });

        registration.addGuiContainerHandler(SomniumPlanisphereControllerScreen.class, new IGuiContainerHandler<>() {
            @Override
            public List<Rect2i> getGuiExtraAreas(SomniumPlanisphereControllerScreen screen) {
                int wh = screen.getWingHeight();
                if (wh <= 0) return List.of();
                return List.of(new Rect2i(
                        screen.getGuiLeft() - SakuraMachineScreen.LEFT_WING_W,
                        screen.getGuiTop(),
                        SakuraMachineScreen.LEFT_WING_W,
                        wh
                ));
            }

            @Override
            public Optional<? extends mezz.jei.api.runtime.IClickableIngredient<?>> getClickableIngredientUnderMouse(
                    mezz.jei.api.gui.builder.IClickableIngredientFactory builder,
                    SomniumPlanisphereControllerScreen screen,
                    double mouseX,
                    double mouseY
            ) {
                var hit = screen.getHoveredIngredient(mouseX, mouseY);
                if (hit == null || hit.key() == null) {
                    return Optional.empty();
                }
                return createClickableIngredientForAeKey(builder, hit.key(), hit.area());
            }
        });

        registration.addGuiContainerHandler(SomniumCraftConfirmScreen.class, new IGuiContainerHandler<>() {
            @Override
            public List<Rect2i> getGuiExtraAreas(SomniumCraftConfirmScreen screen) {
                int wh = screen.getWingHeight();
                if (wh <= 0) return List.of();
                return List.of(new Rect2i(
                        screen.getGuiLeft() - SakuraMachineScreen.LEFT_WING_W,
                        screen.getGuiTop(),
                        SakuraMachineScreen.LEFT_WING_W,
                        wh
                ));
            }

            @Override
            public Optional<? extends mezz.jei.api.runtime.IClickableIngredient<?>> getClickableIngredientUnderMouse(
                    mezz.jei.api.gui.builder.IClickableIngredientFactory builder,
                    SomniumCraftConfirmScreen screen,
                    double mouseX,
                    double mouseY
            ) {
                var hit = screen.getHoveredIngredient(mouseX, mouseY);
                if (hit == null || hit.key() == null) {
                    return Optional.empty();
                }
                return createClickableIngredientForAeKey(builder, hit.key(), hit.area());
            }
        });

        registration.addGuiContainerHandler(MnemosyneCoreScreen.class, new IGuiContainerHandler<>() {
            @Override
            public List<Rect2i> getGuiExtraAreas(MnemosyneCoreScreen screen) {
                List<Rect2i> areas = new ArrayList<>();
                int wh = screen.getWingHeight();
                if (wh > 0) {
                    areas.add(new Rect2i(
                            screen.getGuiLeft() - SakuraMachineScreen.LEFT_WING_W,
                            screen.getGuiTop(),
                            SakuraMachineScreen.LEFT_WING_W,
                            wh
                    ));
                }
                Rect2i popup = screen.getReservePopupRect();
                if (popup != null) {
                    areas.add(popup);
                }
                return areas;
            }
        });

        registration.addGuiContainerHandler(MnemosyneIoPortScreen.class, new IGuiContainerHandler<>() {
            @Override
            public List<Rect2i> getGuiExtraAreas(MnemosyneIoPortScreen screen) {
                List<Rect2i> areas = new ArrayList<>();
                int wh = screen.getWingHeight();
                if (wh > 0) {
                    areas.add(new Rect2i(
                            screen.getGuiLeft() - SakuraMachineScreen.LEFT_WING_W,
                            screen.getGuiTop(),
                            SakuraMachineScreen.LEFT_WING_W,
                            wh
                    ));
                }
                Rect2i popup = screen.getReservePopupRect();
                if (popup != null) {
                    areas.add(popup);
                }
                return areas;
            }
        });

        registration.addGuiContainerHandler(MnemosyneUnitConfigScreen.class, new IGuiContainerHandler<>() {
            @Override
            public List<Rect2i> getGuiExtraAreas(MnemosyneUnitConfigScreen screen) {
                List<Rect2i> areas = new ArrayList<>();
                int wh = screen.getWingHeight();
                if (wh > 0) {
                    areas.add(new Rect2i(
                            screen.getGuiLeft() - SakuraMachineScreen.LEFT_WING_W,
                            screen.getGuiTop(),
                            SakuraMachineScreen.LEFT_WING_W,
                            wh
                    ));
                }
                if (screen.isPriorityPanelOpen()) {
                    areas.add(screen.getPriorityPanelRect());
                }
                return areas;
            }
        });

        registration.addGuiContainerHandler(MnemosyneNodeScreen.class, new IGuiContainerHandler<>() {
            @Override
            public List<Rect2i> getGuiExtraAreas(MnemosyneNodeScreen screen) {
                int wh = screen.getWingHeight();
                if (wh <= 0) return List.of();
                return List.of(new Rect2i(
                        screen.getGuiLeft() - SakuraMachineScreen.LEFT_WING_W,
                        screen.getGuiTop(),
                        SakuraMachineScreen.LEFT_WING_W,
                        wh
                ));
            }
        });

        registration.addGuiContainerHandler(MultiblockLinkScreen.class, new IGuiContainerHandler<>() {
            @Override
            public List<Rect2i> getGuiExtraAreas(MultiblockLinkScreen screen) {
                int wh = screen.getWingHeight();
                if (wh <= 0) return List.of();
                return List.of(new Rect2i(
                        screen.getGuiLeft() - SakuraMachineScreen.LEFT_WING_W,
                        screen.getGuiTop(),
                        SakuraMachineScreen.LEFT_WING_W,
                        wh
                ));
            }
        });

        registration.addGuiContainerHandler(MnemosyneLecternScreen.class, new IGuiContainerHandler<>() {
            @Override
            public List<Rect2i> getGuiExtraAreas(MnemosyneLecternScreen screen) {
                return screen.getExtraJeiAreas();
            }

            @Override
            public Optional<? extends mezz.jei.api.runtime.IClickableIngredient<?>> getClickableIngredientUnderMouse(
                    mezz.jei.api.gui.builder.IClickableIngredientFactory builder,
                    MnemosyneLecternScreen screen,
                    double mouseX,
                    double mouseY
            ) {
                var hit = screen.getGhostIngredientUnderMouse(mouseX, mouseY);
                if (hit == null || hit.stack() == null || hit.stack().what() == null) {
                    return Optional.empty();
                }
                return createClickableIngredientForAeKey(builder, hit.stack().what(), hit.area());
            }
        });

        registration.addGhostIngredientHandler(MnemosyneUnitConfigScreen.class, new IGhostIngredientHandler<>() {
            @Override
            public <I> List<Target<I>> getTargetsTyped(
                    MnemosyneUnitConfigScreen gui,
                    ITypedIngredient<I> ingredient,
                    boolean doStart
            ) {
                var kind = gui.getMenu().getKind();
                if (kind == MnemosyneUnitKind.CABIN
                        || kind == MnemosyneUnitKind.QUANTUM_CRAFTER
                        || kind == MnemosyneUnitKind.CHANNEL
                        || kind == MnemosyneUnitKind.STORAGE_OMNIVERSE
                        || kind == MnemosyneUnitKind.STORAGE_EVERYTHING) {
                    return List.of();
                }
                GenericStack resolved = convertJeiIngredientToGenericStack(ingredient.getIngredient());
                if (resolved == null) {
                    return List.of();
                }
                int cfgCount = Math.max(0, gui.getMenu().slots.size() - 36);
                List<Target<I>> targets = new ArrayList<>(cfgCount);
                for (int i = 0; i < cfgCount; i++) {
                    final int slotIdx = i;
                    Slot s = gui.getMenu().slots.get(i);
                    final Rect2i area = new Rect2i(gui.getGuiLeft() + s.x, gui.getGuiTop() + s.y, 16, 16);
                    targets.add(new Target<>() {
                        @Override
                        public Rect2i getArea() {
                            return area;
                        }

                        @Override
                        public void accept(I value) {
                            GenericStack dropped = convertJeiIngredientToGenericStack(value);
                            if (dropped != null && dropped.what() != null && dropped.amount() > 0L) {
                                PacketDistributor.sendToServer(
                                        new MnemosynePayloads.SetUnitGhostSlot(
                                                gui.getMenu().containerId, slotIdx, dropped));
                            }
                        }
                    });
                }
                return targets;
            }

            @Override
            public void onComplete() {
            }
        });

        registration.addGhostIngredientHandler(MnemosyneLecternScreen.class, new IGhostIngredientHandler<>() {
            @Override
            public <I> List<Target<I>> getTargetsTyped(
                    MnemosyneLecternScreen gui,
                    ITypedIngredient<I> ingredient,
                    boolean doStart
            ) {
                GenericStack resolved = convertJeiIngredientToGenericStack(ingredient.getIngredient());
                if (resolved == null) {
                    return List.of();
                }
                List<MnemosyneLecternScreen.GhostTarget> ghostTargets =
                        gui.getPatternGhostTargets();
                if (ghostTargets.isEmpty()) {
                    return List.of();
                }
                List<Target<I>> targets = new ArrayList<>(ghostTargets.size());
                for (var gt : ghostTargets) {
                    targets.add(new Target<>() {
                        @Override
                        public Rect2i getArea() {
                            return gt.area();
                        }

                        @Override
                        public void accept(I value) {
                            GenericStack dropped = convertJeiIngredientToGenericStack(value);
                            if (dropped != null && dropped.what() != null && dropped.amount() > 0L) {
                                PacketDistributor.sendToServer(
                                        new MnemosynePayloads.LecternGhostSlot(
                                                gt.targetKind(), gt.slotIndex(), dropped, dropped.amount()));
                            }
                        }
                    });
                }
                return targets;
            }

            @Override
            public void onComplete() {
            }
        });
    }

    @Override
    public void registerRecipeTransferHandlers(mezz.jei.api.registration.IRecipeTransferRegistration registration) {
        registration.addUniversalRecipeTransferHandler(
                new mezz.jei.api.recipe.transfer.IUniversalRecipeTransferHandler<MnemosyneLecternMenu>() {
                    @Override
                    public Class<? extends MnemosyneLecternMenu> getContainerClass() {
                        return MnemosyneLecternMenu.class;
                    }

                    @Override
                    public Optional<MenuType<MnemosyneLecternMenu>> getMenuType() {
                        return Optional.of(ModMenus.MNEMOSYNE_LECTERN_TYPE);
                    }

                    @Override
                    @org.jetbrains.annotations.Nullable
                    public mezz.jei.api.recipe.transfer.IRecipeTransferError transferRecipe(
                            MnemosyneLecternMenu container,
                            Object recipe,
                            mezz.jei.api.gui.ingredient.IRecipeSlotsView recipeSlots,
                            Player player,
                            boolean maxTransfer,
                            boolean doTransfer
                    ) {
                        boolean isCraftingRecipe = recipe instanceof RecipeHolder<?> rh
                                && rh.value() instanceof CraftingRecipe;
                        boolean isStonecutter = recipe instanceof RecipeHolder<?> rh
                                && rh.value() instanceof StonecutterRecipe;
                        boolean isSmithing = recipe instanceof RecipeHolder<?> rh
                                && rh.value() instanceof SmithingRecipe;

                        boolean targetPatternMode;
                        int encMode;
                        if (container.getActiveTab() == MnemosyneLecternMenu.TAB_CRAFTING && isCraftingRecipe) {
                            targetPatternMode = false;
                            encMode = MnemosyneLecternMenu.PAT_MODE_CRAFTING;
                        } else {
                            targetPatternMode = true;
                            if (isCraftingRecipe) encMode = MnemosyneLecternMenu.PAT_MODE_CRAFTING;
                            else if (isStonecutter) encMode = MnemosyneLecternMenu.PAT_MODE_STONECUTTING;
                            else if (isSmithing) encMode = MnemosyneLecternMenu.PAT_MODE_SMITHING;
                            else encMode = MnemosyneLecternMenu.PAT_MODE_PROCESSING;
                        }

                        if (!doTransfer) {
                            return null;
                        }

                        List<GenericStack> inputs = new ArrayList<>();
                        List<GenericStack> outputs = new ArrayList<>();
                        for (var slotView : recipeSlots.getSlotViews(mezz.jei.api.recipe.RecipeIngredientRole.INPUT)) {
                            GenericStack gs = slotView.getDisplayedIngredient()
                                    .map(ti -> convertJeiIngredientToGenericStack(ti.getIngredient(), true))
                                    .orElse(null);
                            if (targetPatternMode && encMode == MnemosyneLecternMenu.PAT_MODE_PROCESSING) {
                                if (gs != null) inputs.add(gs);
                            } else {
                                // Preserve exact 3x3 and smithing slot positions
                                inputs.add(gs);
                            }
                        }
                        for (var slotView : recipeSlots.getSlotViews(mezz.jei.api.recipe.RecipeIngredientRole.OUTPUT)) {
                            GenericStack gs = slotView.getDisplayedIngredient()
                                    .map(ti -> convertJeiIngredientToGenericStack(ti.getIngredient(), true))
                                    .orElse(null);
                            if (gs != null) outputs.add(gs);
                        }

                        // For Sakura Memorial strictly zero-input catalyst-only recipes (e.g. waterless planting),
                        // include the non-consumed catalyst in both inputs and outputs so AE2 processing patterns are encodable.
                        // Recipes with fluid inputs (e.g. Crystal Growth with 1 mB water) rely on Pantheon's Catalyst Unit directly.
                        if (targetPatternMode
                                && encMode == MnemosyneLecternMenu.PAT_MODE_PROCESSING
                                && recipe instanceof SakuraJeiRecipe sjr
                                && sjr.catalyst().isPresent()
                                && inputs.isEmpty()) {
                            for (var slotView : recipeSlots.getSlotViews(mezz.jei.api.recipe.RecipeIngredientRole.CATALYST)) {
                                GenericStack catGs = slotView.getDisplayedIngredient()
                                        .map(ti -> convertJeiIngredientToGenericStack(ti.getIngredient(), true))
                                        .orElse(null);
                                if (catGs != null
                                        && catGs.what() instanceof AEItemKey ik
                                        && !(ik.getItem() instanceof SakuraModuleItem)) {
                                    GenericStack oneCat = new GenericStack(ik, 1L);
                                    inputs.add(0, oneCat);
                                    outputs.add(oneCat);
                                    break;
                                }
                            }
                        }

                        PacketDistributor.sendToServer(
                                new MnemosynePayloads.LecternJeiTransfer(
                                        targetPatternMode, encMode, inputs, outputs, maxTransfer));

                        // Useless Mod Advanced Alloy Furnace JEI transfer -> directly encode & convert to Omniversal Pattern
                        if (targetPatternMode && ModList.get().isLoaded("useless_mod") && recipe != null) {
                            String rCls = recipe.getClass().getName().toLowerCase(Locale.ROOT);
                            if (recipe instanceof RecipeHolder<?> rh && rh.value() != null) {
                                rCls = rh.value().getClass().getName().toLowerCase(Locale.ROOT)
                                        + " " + rh.id().toString().toLowerCase(Locale.ROOT);
                            }
                            if (rCls.contains("useless") && (rCls.contains("alloy") || rCls.contains("omniversal"))) {
                                PacketDistributor.sendToServer(
                                        new MnemosynePayloads.LecternAction(
                                                MnemosynePayloads.LecternAction.ACT_CONVERT_ADDON_PATTERN,
                                                AddonPatternConverterBridge.TARGET_USELESS_MOD,
                                                "from_grid",
                                                ItemStack.EMPTY));
                            }
                        }
                        return null;
                    }
                }
        );

        // JEI '+' recipe transfer for all Sakura Memorial Machines (including 9x9 Sakura Fabricator)
        final var transferHelper = registration.getTransferHelper();
        for (Map.Entry<SakuraMachineType, RecipeType<SakuraJeiRecipe>> entry : RECIPE_TYPES.entrySet()) {
            final SakuraMachineType targetMachine = entry.getKey();
            final RecipeType<SakuraJeiRecipe> recipeType = entry.getValue();
            registration.addRecipeTransferHandler(
                    new mezz.jei.api.recipe.transfer.IRecipeTransferHandler<SakuraMachineMenu, SakuraJeiRecipe>() {
                        @Override
                        public Class<? extends SakuraMachineMenu> getContainerClass() {
                            return SakuraMachineMenu.class;
                        }

                        @Override
                        public Optional<MenuType<SakuraMachineMenu>> getMenuType() {
                            return Optional.of(ModMenus.getType(targetMachine));
                        }

                        @Override
                        public RecipeType<SakuraJeiRecipe> getRecipeType() {
                            return recipeType;
                        }

                        @Override
                        @org.jetbrains.annotations.Nullable
                        public mezz.jei.api.recipe.transfer.IRecipeTransferError transferRecipe(
                                mezz.jei.api.recipe.transfer.IRecipeTransferContext<SakuraJeiRecipe, SakuraMachineMenu> context,
                                boolean doTransfer
                        ) {
                            mezz.jei.api.recipe.transfer.IRecipeTransferError err = performSakuraMachineTransfer(
                                    context.getContainer(),
                                    context.getRecipe(),
                                    context.getRecipeSlots(),
                                    context.getPlayer(),
                                    context.isMaxTransfer(),
                                    doTransfer,
                                    targetMachine,
                                    transferHelper
                            );
                            if (doTransfer && err == null) {
                                context.completeRecipeTransfer(mezz.jei.api.recipe.transfer.RecipeTransferResult.SUCCESS);
                            }
                            return err;
                        }

                        @Override
                        @SuppressWarnings({"all", "removal"})
                        @org.jetbrains.annotations.Nullable
                        public mezz.jei.api.recipe.transfer.IRecipeTransferError transferRecipe(
                                SakuraMachineMenu container,
                                SakuraJeiRecipe recipe,
                                mezz.jei.api.gui.ingredient.IRecipeSlotsView recipeSlots,
                                Player player,
                                boolean maxTransfer,
                                boolean doTransfer
                        ) {
                            return performSakuraMachineTransfer(
                                    container, recipe, recipeSlots, player, maxTransfer, doTransfer, targetMachine, transferHelper);
                        }
                    },
                    recipeType
            );
        }
    }

    @org.jetbrains.annotations.Nullable
    private static mezz.jei.api.recipe.transfer.IRecipeTransferError performSakuraMachineTransfer(
            SakuraMachineMenu container,
            SakuraJeiRecipe recipe,
            mezz.jei.api.gui.ingredient.IRecipeSlotsView recipeSlots,
            Player player,
            boolean maxTransfer,
            boolean doTransfer,
            SakuraMachineType targetMachine,
            mezz.jei.api.recipe.transfer.IRecipeTransferHandlerHelper transferHelper
    ) {
        if (container.getMachineType() != targetMachine || recipe.machine() != targetMachine) {
            return transferHelper.createInternalError();
        }
        List<SizedIngredient> inputs = recipe.itemInputs();
        int maxIn = targetMachine.getItemInputCount();
        if (inputs.isEmpty() || maxIn <= 0) {
            return transferHelper.createInternalError();
        }

        List<TransferSakuraMachineRecipePayload.SlotRequirement> reqs =
                new ArrayList<>();
        List<mezz.jei.api.gui.ingredient.IRecipeSlotView> itemInputSlotViews = new ArrayList<>();
        for (var sv : recipeSlots.getSlotViews(mezz.jei.api.recipe.RecipeIngredientRole.INPUT)) {
            if (sv.getDisplayedItemStack().isPresent()
                    || sv.getIngredients(VanillaTypes.ITEM_STACK).findAny().isPresent()) {
                itemInputSlotViews.add(sv);
            }
        }
        List<mezz.jei.api.gui.ingredient.IRecipeSlotView> missingViews = new ArrayList<>();
        int viewCursor = 0;
        for (int i = 0; i < Math.min(inputs.size(), maxIn); i++) {
            SizedIngredient sized = inputs.get(i);
            if (sized.ingredient().isEmpty()) {
                continue;
            }
            mezz.jei.api.gui.ingredient.IRecipeSlotView matchedView =
                    viewCursor < itemInputSlotViews.size() ? itemInputSlotViews.get(viewCursor++) : null;
            ItemStack[] raw = sized.getItems();
            List<ItemStack> cands = new ArrayList<>(Math.min(32, raw.length));
            for (ItemStack st : raw) {
                if (!st.isEmpty() && cands.size() < 32) {
                    cands.add(st.copyWithCount(1));
                }
            }
            if (cands.isEmpty()) {
                continue;
            }
            int have = countAvailableInPlayerOrSlot(player, container, i, cands);
            if (have < sized.count()) {
                if (matchedView != null) {
                    missingViews.add(matchedView);
                }
            }
            reqs.add(new TransferSakuraMachineRecipePayload.SlotRequirement(
                    i, cands, Math.max(1, sized.count())));
        }

        if (reqs.isEmpty()) {
            return transferHelper.createInternalError();
        }
        if (!missingViews.isEmpty()) {
            return transferHelper.createUserErrorForMissingSlots(
                    Component.translatable("jei.tooltip.error.recipe.transfer.missing"),
                    missingViews
            );
        }
        if (!doTransfer) {
            return null;
        }

        List<ItemStack> fnCands = new ArrayList<>();
        if (!recipe.functionItem().isEmpty()) {
            for (ItemStack st : recipe.functionItem().getItems()) {
                if (!st.isEmpty() && fnCands.size() < 32) {
                    fnCands.add(st.copyWithCount(1));
                }
            }
        }
        PacketDistributor.sendToServer(
                new TransferSakuraMachineRecipePayload(
                        container.containerId, reqs, fnCands, maxTransfer));
        return null;
    }

    private static int countAvailableInPlayerOrSlot(
            Player player,
            SakuraMachineMenu container,
            int inputSlotIdx,
            List<ItemStack> candidates
    ) {
        int total = 0;
        var be = container.getBlockEntity();
        if (be != null && inputSlotIdx >= 0 && inputSlotIdx < be.getInputItems().getSlots()) {
            ItemStack inMachine = be.getInputItems().getStackInSlot(inputSlotIdx);
            if (!inMachine.isEmpty() && matchesCandidate(inMachine, candidates)) {
                total += inMachine.getCount();
            }
        }
        for (ItemStack st : player.getInventory().items) {
            if (!st.isEmpty() && matchesCandidate(st, candidates)) {
                total += st.getCount();
            }
        }
        return total;
    }

    private static boolean matchesCandidate(ItemStack stack, List<ItemStack> candidates) {
        for (ItemStack cand : candidates) {
            if (ItemStack.isSameItemSameComponents(stack, cand)) {
                return true;
            }
            if (cand.getComponentsPatch().isEmpty() && stack.is(cand.getItem())) {
                return true;
            }
        }
        return false;
    }

    private static int resolveSpireDownloadCategory(Object ingredient) {
        if (ingredient instanceof ItemStack st && !st.isEmpty()) {
            return 0;
        }
        if (ingredient instanceof FluidStack fs && !fs.isEmpty()) {
            return 1;
        }
        var chem = PhasorChemicalBridge.extractChemicalSpec(ingredient);
        if (chem != null && chem.chemicalId() != null) {
            return 2;
        }
        return -1;
    }

    @org.jetbrains.annotations.Nullable
    private static ResourceLocation resolveSpireDownloadId(Object ingredient, int cat) {
        if (cat == 0 && ingredient instanceof ItemStack st && !st.isEmpty()) {
            return BuiltInRegistries.ITEM.getKey(st.getItem());
        }
        if (cat == 1 && ingredient instanceof FluidStack fs && !fs.isEmpty()) {
            return BuiltInRegistries.FLUID.getKey(fs.getFluid());
        }
        if (cat == 2) {
            var chem = PhasorChemicalBridge.extractChemicalSpec(ingredient);
            if (chem != null) {
                return chem.chemicalId();
            }
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    private static void registerFallbackAe2GhostHandler(IGuiHandlerRegistration registration) {
        Class<AEBaseScreen<?>> screenClass =
                (Class<AEBaseScreen<?>>) (Class<?>) AEBaseScreen.class;
        registration.addGhostIngredientHandler(screenClass, new IGhostIngredientHandler<>() {
            @Override
            public <I> List<Target<I>> getTargetsTyped(
                    AEBaseScreen<?> gui, ITypedIngredient<I> ingredient, boolean doStart
            ) {
                if (!(ingredient.getIngredient() instanceof SakuraMemorialKeyJeiIngredients.SakuraMemorialKeyStack ks)) {
                    return List.of();
                }
                ItemStack wrapped = GenericStack.wrapInItemStack(ks.key(), Math.max(1L, ks.amount()));
                if (wrapped.isEmpty()) {
                    return List.of();
                }
                List<Target<I>> targets = new ArrayList<>();
                for (Slot slot : gui.getMenu().slots) {
                    if (slot.isActive() && slot instanceof FakeSlot fakeSlot
                            && fakeSlot.canSetFilterTo(wrapped)) {
                        Rect2i area = new Rect2i(gui.getGuiLeft() + fakeSlot.x, gui.getGuiTop() + fakeSlot.y, 16, 16);
                        targets.add(new Target<>() {
                            @Override
                            public Rect2i getArea() {
                                return area;
                            }

                            @Override
                            public void accept(I value) {
                                if (value instanceof SakuraMemorialKeyJeiIngredients.SakuraMemorialKeyStack dropped) {
                                    ItemStack dropWrapped = GenericStack.wrapInItemStack(dropped.key(), Math.max(1L, dropped.amount()));
                                    if (!dropWrapped.isEmpty()) {
                                        fakeSlot.setFilterTo(dropWrapped);
                                    }
                                }
                            }
                        });
                    }
                }
                return targets;
            }

            @Override
            public void onComplete() {
            }
        });
    }

    @org.jetbrains.annotations.Nullable
    private static GenericStack convertJeiIngredientToGenericStack(Object ingredient) {
        return convertJeiIngredientToGenericStack(ingredient, false);
    }

    @org.jetbrains.annotations.Nullable
    private static GenericStack convertJeiIngredientToGenericStack(Object ingredient, boolean preserveExactAmount) {
        if (ingredient == null) {
            return null;
        }
        if (ingredient instanceof ItemStack stack) {
            if (stack.isEmpty()) {
                return null;
            }
            GenericStack unwrapped = GenericStack.unwrapItemStack(stack);
            if (unwrapped != null && unwrapped.what() != null && unwrapped.amount() > 0L) {
                return unwrapped;
            }
            AEItemKey itemKey = AEItemKey.of(stack);
            long amt = preserveExactAmount ? Math.max(1L, stack.getCount()) : 1L;
            return itemKey != null ? new GenericStack(itemKey, amt) : null;
        }
        if (ingredient instanceof FluidStack fluid) {
            if (fluid.isEmpty()) {
                return null;
            }
            AEFluidKey fluidKey = AEFluidKey.of(fluid);
            long amt = preserveExactAmount ? Math.max(1L, fluid.getAmount()) : Math.max(1000L, fluid.getAmount());
            return fluidKey != null ? new GenericStack(fluidKey, amt) : null;
        }
        if (ingredient instanceof SakuraMemorialKeyJeiIngredients.SakuraMemorialKeyStack ks) {
            return ks.key() != null ? new GenericStack(ks.key(), Math.max(1L, ks.amount())) : null;
        }
        if (ingredient instanceof SakuraMemorialKeyJeiIngredients.ExternalGenericKeyStack eks) {
            return eks.key() != null ? new GenericStack(eks.key(), Math.max(1L, eks.amount())) : null;
        }
        if (ingredient instanceof AEKey aeKey) {
            long defaultAmt = aeKey instanceof AEFluidKey ? 1000L : 1L;
            return new GenericStack(aeKey, defaultAmt);
        }
        if (ingredient instanceof GenericStack gs) {
            return gs.what() != null && gs.amount() > 0L ? gs : null;
        }
        AEKey chemKey = DreamweaverChemicalBridge.toAeKey(ingredient);
        if (chemKey != null) {
            long chemAmt = 1000L;
            if (preserveExactAmount) {
                try {
                    Object amtObj = ingredient.getClass().getMethod("getAmount").invoke(ingredient);
                    if (amtObj instanceof Number n && n.longValue() > 0L) {
                        chemAmt = n.longValue();
                    }
                } catch (Throwable ignored) {
                }
            }
            return new GenericStack(chemKey, chemAmt);
        }
        if (ModList.get().isLoaded("ae2jeiintegration")) {
            try {
                Class<?> convertersClass = Class.forName("tamaized.ae2jeiintegration.api.integrations.jei.IngredientConverters");
                java.lang.reflect.Method getConverters = convertersClass.getMethod("getConverters");
                Object listObj = getConverters.invoke(null);
                if (listObj instanceof Iterable<?> converters) {
                    for (Object converter : converters) {
                        java.lang.reflect.Method getType = converter.getClass().getMethod("getIngredientType");
                        Object typeObj = getType.invoke(converter);
                        if (typeObj instanceof mezz.jei.api.ingredients.IIngredientType<?> ingType
                                && ingType.getIngredientClass().isInstance(ingredient)) {
                            java.lang.reflect.Method getStack = converter.getClass().getMethod("getStackFromIngredient", Object.class);
                            Object stackObj = getStack.invoke(converter, ingredient);
                            if (stackObj instanceof GenericStack gs && gs.what() != null && gs.amount() > 0L) {
                                return gs;
                            }
                        }
                    }
                }
            } catch (Throwable ignored) {
            }
        }
        return null;
    }

    private static ItemStack convertJeiIngredientToWhitelistStack(Object ingredient) {
        if (ingredient == null) {
            return ItemStack.EMPTY;
        }
        if (ingredient instanceof ItemStack stack) {
            return stack.isEmpty() ? ItemStack.EMPTY : stack.copyWithCount(1);
        }
        if (ingredient instanceof FluidStack fluid) {
            if (fluid.isEmpty()) {
                return ItemStack.EMPTY;
            }
            AEFluidKey fluidKey = AEFluidKey.of(fluid);
            return fluidKey != null ? GenericStack.wrapInItemStack(fluidKey, 1L) : ItemStack.EMPTY;
        }
        if (ingredient instanceof SakuraMemorialKeyJeiIngredients.SakuraMemorialKeyStack ks) {
            return GenericStack.wrapInItemStack(ks.key(), 1L);
        }
        if (ingredient instanceof SakuraMemorialKeyJeiIngredients.ExternalGenericKeyStack eks) {
            return GenericStack.wrapInItemStack(eks.key(), 1L);
        }
        if (ingredient instanceof AEKey aeKey) {
            return GenericStack.wrapInItemStack(aeKey, 1L);
        }
        if (ingredient instanceof GenericStack gs) {
            return GenericStack.wrapInItemStack(gs.what(), 1L);
        }
        // Mekanism ChemicalStack -> MekanismKey (AEKey)
        AEKey chemKey = DreamweaverChemicalBridge.toAeKey(ingredient);
        if (chemKey != null) {
            return GenericStack.wrapInItemStack(chemKey, 1L);
        }
        // Fallback: ae2jeiintegration IngredientConverters (supports any modded AEKey ingredient in JEI)
        if (ModList.get().isLoaded("ae2jeiintegration")) {
            try {
                Class<?> convertersClass = Class.forName("tamaized.ae2jeiintegration.api.integrations.jei.IngredientConverters");
                java.lang.reflect.Method getConverters = convertersClass.getMethod("getConverters");
                Object listObj = getConverters.invoke(null);
                if (listObj instanceof Iterable<?> converters) {
                    for (Object converter : converters) {
                        java.lang.reflect.Method getType = converter.getClass().getMethod("getIngredientType");
                        Object typeObj = getType.invoke(converter);
                        if (typeObj instanceof mezz.jei.api.ingredients.IIngredientType<?> ingType
                                && ingType.getIngredientClass().isInstance(ingredient)) {
                            java.lang.reflect.Method getStack = converter.getClass().getMethod("getStackFromIngredient", Object.class);
                            Object stackObj = getStack.invoke(converter, ingredient);
                            if (stackObj instanceof GenericStack gs) {
                                return GenericStack.wrapInItemStack(gs.what(), 1L);
                            }
                        }
                    }
                }
            } catch (Throwable ignored) {
            }
        }
        return ItemStack.EMPTY;
    }

    @SuppressWarnings("unchecked")
    private static Optional<? extends mezz.jei.api.runtime.IClickableIngredient<?>> createClickableIngredientForAeKey(
            mezz.jei.api.gui.builder.IClickableIngredientFactory builder,
            @org.jetbrains.annotations.Nullable AEKey key,
            Rect2i area
    ) {
        if (key == null) {
            return Optional.empty();
        }
        if (key instanceof AEItemKey ik) {
            return builder.createBuilder(ik.toStack(1)).buildWithArea(area);
        }
        if (key instanceof AEFluidKey fk) {
            return builder.createBuilder(NeoForgeTypes.FLUID_STACK, new FluidStack(fk.getFluid(), 1000))
                    .buildWithArea(area);
        }
        // Generic AEKey -> JEI ingredient via AE2JEIIntegration (Mekanism Chemicals, AppliedFlux FE, Data, etc.)
        try {
            Class<?> convertersClass = Class.forName("tamaized.ae2jeiintegration.api.integrations.jei.IngredientConverters");
            java.lang.reflect.Method getConverters = convertersClass.getMethod("getConverters");
            Object listObj = getConverters.invoke(null);
            if (listObj instanceof Iterable<?> converters) {
                GenericStack gs = new GenericStack(key, Math.max(1L, key.getAmountPerUnit()));
                for (Object converter : converters) {
                    java.lang.reflect.Method getIng = converter.getClass().getMethod("getIngredientFromStack", GenericStack.class);
                    Object ing = getIng.invoke(converter, gs);
                    if (ing != null) {
                        java.lang.reflect.Method getType = converter.getClass().getMethod("getIngredientType");
                        Object typeObj = getType.invoke(converter);
                        if (typeObj instanceof mezz.jei.api.ingredients.IIngredientType ingType) {
                            return builder.createBuilder(ingType, ing).buildWithArea(area);
                        }
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        return Optional.empty();
    }

    @SuppressWarnings("unchecked")
    private static Optional<? extends ITypedIngredient<?>> createTypedIngredientForAeKey(
            mezz.jei.api.runtime.IIngredientManager ingManager,
            @org.jetbrains.annotations.Nullable AEKey key
    ) {
        if (key == null) {
            return Optional.empty();
        }
        if (key instanceof AEItemKey ik) {
            return ingManager.createTypedIngredient(VanillaTypes.ITEM_STACK, ik.toStack(1), false);
        }
        if (key instanceof AEFluidKey fk) {
            return ingManager.createTypedIngredient(NeoForgeTypes.FLUID_STACK, new FluidStack(fk.getFluid(), 1000), false);
        }
        // Generic AEKey -> JEI ITypedIngredient via AE2JEIIntegration (Mekanism Chemicals, AppliedFlux FE, etc.)
        try {
            Class<?> convertersClass = Class.forName("tamaized.ae2jeiintegration.api.integrations.jei.IngredientConverters");
            java.lang.reflect.Method getConverters = convertersClass.getMethod("getConverters");
            Object listObj = getConverters.invoke(null);
            if (listObj instanceof Iterable<?> converters) {
                GenericStack gs = new GenericStack(key, Math.max(1L, key.getAmountPerUnit()));
                for (Object converter : converters) {
                    java.lang.reflect.Method getIng = converter.getClass().getMethod("getIngredientFromStack", GenericStack.class);
                    Object ing = getIng.invoke(converter, gs);
                    if (ing != null) {
                        java.lang.reflect.Method getType = converter.getClass().getMethod("getIngredientType");
                        Object typeObj = getType.invoke(converter);
                        if (typeObj instanceof mezz.jei.api.ingredients.IIngredientType ingType) {
                            Optional<? extends ITypedIngredient<?>> opt = ingManager.createTypedIngredient(ingType, ing, false);
                            if (opt.isPresent()) {
                                return opt;
                            }
                        }
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        return Optional.empty();
    }

    public static boolean addBookmark(@org.jetbrains.annotations.Nullable AEKey key) {
        IJeiRuntime rt = jeiRuntimeRef;
        if (rt == null || key == null) {
            return false;
        }
        try {
            var ingManager = rt.getIngredientManager();
            Optional<? extends ITypedIngredient<?>> typedOpt = createTypedIngredientForAeKey(ingManager, key);
            if (typedOpt.isEmpty()) {
                return false;
            }
            return addTypedBookmark(rt, ingManager, typedOpt.get());
        } catch (Throwable ignored) {
        }
        return false;
    }

    public static boolean addBookmark(ItemStack stack) {
        IJeiRuntime rt = jeiRuntimeRef;
        if (rt == null || stack == null || stack.isEmpty()) {
            return false;
        }
        try {
            var ingManager = rt.getIngredientManager();
            Optional<? extends ITypedIngredient<?>> typedOpt = Optional.empty();

            // Unwrap AE2 GenericStack icons so fluids / chemicals / custom AEKeys bookmark cleanly
            GenericStack unwrapped = GenericStack.unwrapItemStack(stack);
            if (unwrapped != null && unwrapped.what() != null) {
                typedOpt = createTypedIngredientForAeKey(ingManager, unwrapped.what());
            }
            if (typedOpt.isEmpty()) {
                typedOpt = ingManager.createTypedIngredient(VanillaTypes.ITEM_STACK, stack.copyWithCount(1), false);
            }
            if (typedOpt.isEmpty()) {
                return false;
            }
            return addTypedBookmark(rt, ingManager, typedOpt.get());
        } catch (Throwable ignored) {
        }
        return false;
    }

    private static boolean addTypedBookmark(
            IJeiRuntime rt,
            mezz.jei.api.runtime.IIngredientManager ingManager,
            ITypedIngredient<?> typed
    ) {
        try {
            Object overlay = rt.getBookmarkOverlay();
            // JEI 19: BookmarkOverlay#getBookmarkList() -> BookmarkList#add(IBookmark)
            try {
                java.lang.reflect.Method getList = overlay.getClass().getMethod("getBookmarkList");
                Object bookmarkList = getList.invoke(overlay);
                if (bookmarkList != null) {
                    Object uid = getIngredientUidUnchecked(ingManager, typed);
                    Class<?> ingBmCls = Class.forName("mezz.jei.gui.bookmarks.IngredientBookmark");
                    java.lang.reflect.Constructor<?> ctor = ingBmCls.getDeclaredConstructor(ITypedIngredient.class, Object.class);
                    ctor.setAccessible(true);
                    Object bookmark = ctor.newInstance(typed, uid);
                    Class<?> iBmCls = Class.forName("mezz.jei.gui.bookmarks.IBookmark");
                    java.lang.reflect.Method addMethod = bookmarkList.getClass().getMethod("add", iBmCls);
                    Object res = addMethod.invoke(bookmarkList, bookmark);
                    return Boolean.TRUE.equals(res) || bookmarkListContains(bookmarkList, bookmark, iBmCls);
                }
            } catch (Throwable ignored) {
            }

            // Legacy fallback
            for (var m : overlay.getClass().getMethods()) {
                if ((m.getName().equals("addBookmark") || m.getName().equals("toggleBookmark"))
                        && m.getParameterCount() == 1) {
                    m.invoke(overlay, typed);
                    return true;
                }
            }
        } catch (Throwable ignored) {
        }
        return false;
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static Object getIngredientUidUnchecked(mezz.jei.api.runtime.IIngredientManager manager, ITypedIngredient<?> typed) {
        mezz.jei.api.ingredients.IIngredientType type = typed.getType();
        return manager.getIngredientHelper(type).getUid(typed.getIngredient(), UidContext.Ingredient);
    }

    private static boolean bookmarkListContains(Object bookmarkList, Object bookmark, Class<?> iBmCls) {
        try {
            java.lang.reflect.Method contains = bookmarkList.getClass().getMethod("contains", iBmCls);
            return Boolean.TRUE.equals(contains.invoke(bookmarkList, bookmark));
        } catch (Throwable ignored) {
            return false;
        }
    }
}
