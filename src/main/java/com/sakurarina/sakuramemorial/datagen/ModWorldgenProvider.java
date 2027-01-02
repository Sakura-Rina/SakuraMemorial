package com.sakurarina.sakuramemorial.datagen;

import com.sakurarina.sakuramemorial.SakuraMemorial;
import com.sakurarina.sakuramemorial.worldgen.ModWorldgen;
import com.sakurarina.sakuramemorial.worldgen.SakuraTemplateStructure;
import com.sakurarina.sakuramemorial.worldgen.processor.LostAstralShipProcessor;
import com.sakurarina.sakuramemorial.worldgen.processor.PolarObservatoryProcessor;
import com.sakurarina.sakuramemorial.worldgen.processor.SakuraMemorialHallProcessor;
import com.sakurarina.sakuramemorial.worldgen.processor.TreeOfMiraclesProcessor;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import com.sakurarina.sakuramemorial.block.ModBlocks;
import com.sakurarina.sakuramemorial.entity.ModEntities;
import com.sakurarina.sakuramemorial.sound.ModSounds;
import com.sakurarina.sakuramemorial.worldgen.ModLootTables;
import com.sakurarina.sakuramemorial.worldgen.feature.WonderlandGiantMushroomFeature;
import com.sakurarina.sakuramemorial.worldgen.processor.AliceWonderlandStructureProcessor;
import java.util.ArrayList;
import java.util.OptionalLong;
import java.util.function.Consumer;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.Music;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.JukeboxSong;
import net.minecraft.world.level.biome.AmbientParticleSettings;
import net.minecraft.world.level.biome.BiomeGenerationSettings;
import net.minecraft.world.level.biome.BiomeSpecialEffects;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.levelgen.DensityFunctions;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.NoiseRouter;
import net.minecraft.world.level.levelgen.NoiseSettings;
import net.minecraft.world.level.levelgen.Noises;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.carver.ConfiguredWorldCarver;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.CherryFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FancyFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.CherryTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.ForkingTrunkPlacer;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.HeightRangePlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.placement.RarityFilter;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockMatchTest;

/**
 * Generates datapack worldgen registries ({@code processor_list},
 * {@code structure}, {@code structure_set})
 * for all 4 Sakura Memorial worldgen structures.
 */
public final class ModWorldgenProvider extends DatapackBuiltinEntriesProvider {

        public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
                        .add(Registries.PROCESSOR_LIST, ModWorldgenProvider::bootstrapProcessors)
                        .add(Registries.STRUCTURE, ModWorldgenProvider::bootstrapStructures)
                        .add(Registries.STRUCTURE_SET, ModWorldgenProvider::bootstrapStructureSets)
                        .add(Registries.CONFIGURED_FEATURE, ModWorldgenProvider::bootstrapConfiguredFeatures)
                        .add(Registries.PLACED_FEATURE, ModWorldgenProvider::bootstrapPlacedFeatures)
                        .add(Registries.BIOME, ModWorldgenProvider::bootstrapBiomes)
                        .add(Registries.DIMENSION_TYPE, ModWorldgenProvider::bootstrapDimensionTypes)
                        .add(Registries.NOISE_SETTINGS, ModWorldgenProvider::bootstrapNoiseSettings)
                        .add(Registries.JUKEBOX_SONG, ModWorldgenProvider::bootstrapJukeboxSongs);

        public ModWorldgenProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
                super(output, registries, BUILDER, Set.of(SakuraMemorial.MOD_ID));
        }

        private static void bootstrapProcessors(BootstrapContext<StructureProcessorList> context) {
                context.register(
                                ModWorldgen.SAKURA_MEMORIAL_HALL_PROCESSORS,
                                new StructureProcessorList(List.of(SakuraMemorialHallProcessor.INSTANCE)));
                context.register(
                                ModWorldgen.POLAR_OBSERVATORY_PROCESSORS,
                                new StructureProcessorList(List.of(PolarObservatoryProcessor.INSTANCE)));
                context.register(
                                ModWorldgen.LOST_ASTRAL_SHIP_PROCESSORS,
                                new StructureProcessorList(List.of(LostAstralShipProcessor.INSTANCE)));
                context.register(
                                ModWorldgen.TREE_OF_MIRACLES_PROCESSORS,
                                new StructureProcessorList(List.of(TreeOfMiraclesProcessor.INSTANCE)));
                context.register(
                                ModWorldgen.WHITE_RABBIT_HOUSE_PROCESSORS,
                                new StructureProcessorList(List.of(
                                                new AliceWonderlandStructureProcessor(
                                                                ModLootTables.WHITE_RABBIT_HOUSE_CHEST))));
                context.register(
                                ModWorldgen.MAD_TEA_PARTY_PAVILION_PROCESSORS,
                                new StructureProcessorList(List.of(
                                                new AliceWonderlandStructureProcessor(
                                                                ModLootTables.MAD_TEA_PARTY_CHEST))));
                context.register(
                                ModWorldgen.CATERPILLAR_MUSHROOM_SANCTUARY_PROCESSORS,
                                new StructureProcessorList(List.of(
                                                new AliceWonderlandStructureProcessor(
                                                                ModLootTables.CATERPILLAR_SANCTUARY_CHEST))));
                context.register(
                                ModWorldgen.QUEEN_CROQUET_PALACE_PROCESSORS,
                                new StructureProcessorList(List.of(
                                                new AliceWonderlandStructureProcessor(
                                                                ModLootTables.QUEEN_CROQUET_PALACE_CHEST))));
                context.register(
                                ModWorldgen.JABBERWOCK_TUMTUM_LAIR_PROCESSORS,
                                new StructureProcessorList(List.of(
                                                new AliceWonderlandStructureProcessor(
                                                                ModLootTables.JABBERWOCK_TUMTUM_LAIR_CHEST))));
                context.register(
                                ModWorldgen.LOOKING_GLASS_CHESS_BOARD_PROCESSORS,
                                new StructureProcessorList(List.of(
                                                new AliceWonderlandStructureProcessor(
                                                                ModLootTables.LOOKING_GLASS_CHESS_BOARD_CHEST))));
                context.register(
                                ModWorldgen.HUMPTY_HIGH_WALL_PROCESSORS,
                                new StructureProcessorList(List.of(
                                                new AliceWonderlandStructureProcessor(
                                                                ModLootTables.HUMPTY_HIGH_WALL_CHEST))));
                context.register(
                                ModWorldgen.POOL_OF_TEARS_PROCESSORS,
                                new StructureProcessorList(List.of(
                                                new AliceWonderlandStructureProcessor(
                                                                ModLootTables.POOL_OF_TEARS_CHEST))));
                context.register(
                                ModWorldgen.LOBSTER_QUADRILLE_COVE_PROCESSORS,
                                new StructureProcessorList(List.of(
                                                new AliceWonderlandStructureProcessor(
                                                                ModLootTables.LOBSTER_QUADRILLE_COVE_CHEST))));
        }

        private static void bootstrapStructures(BootstrapContext<Structure> context) {
                HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
                HolderGetter<StructureProcessorList> processors = context.lookup(Registries.PROCESSOR_LIST);

                // 1. Sakura Memorial Hall (43 x 31 x 43, Y=0..2 subterranean plinth ->
                // groundLevelDelta = 3)
                context.register(
                                ModWorldgen.SAKURA_MEMORIAL_HALL,
                                new SakuraTemplateStructure(
                                                new Structure.StructureSettings(
                                                                biomes.getOrThrow(ModWorldgen.HAS_SAKURA_MEMORIAL_HALL),
                                                                Map.of(),
                                                                GenerationStep.Decoration.SURFACE_STRUCTURES,
                                                                TerrainAdjustment.BEARD_THIN),
                                                ModWorldgen.id("sakura_memorial_hall"),
                                                SakuraTemplateStructure.PlacementMode.OVERWORLD_SURFACE,
                                                3,
                                                processors.getOrThrow(ModWorldgen.SAKURA_MEMORIAL_HALL_PROCESSORS)));

                // 2. Polar Observatory (37 x 28 x 37, Y=0..2 subterranean plinth ->
                // groundLevelDelta = 3)
                context.register(
                                ModWorldgen.POLAR_OBSERVATORY,
                                new SakuraTemplateStructure(
                                                new Structure.StructureSettings(
                                                                biomes.getOrThrow(ModWorldgen.HAS_POLAR_OBSERVATORY),
                                                                Map.of(),
                                                                GenerationStep.Decoration.SURFACE_STRUCTURES,
                                                                TerrainAdjustment.BEARD_THIN),
                                                ModWorldgen.id("polar_observatory"),
                                                SakuraTemplateStructure.PlacementMode.OVERWORLD_SURFACE,
                                                3,
                                                processors.getOrThrow(ModWorldgen.POLAR_OBSERVATORY_PROCESSORS)));

                // 3. Lost Astral Ship (41 x 17 x 19, Y=0..2 keel & under-hull ->
                // groundLevelDelta = 3)
                context.register(
                                ModWorldgen.LOST_ASTRAL_SHIP,
                                new SakuraTemplateStructure(
                                                new Structure.StructureSettings(
                                                                biomes.getOrThrow(ModWorldgen.HAS_LOST_ASTRAL_SHIP),
                                                                Map.of(),
                                                                GenerationStep.Decoration.SURFACE_STRUCTURES,
                                                                TerrainAdjustment.NONE),
                                                ModWorldgen.id("lost_astral_ship"),
                                                SakuraTemplateStructure.PlacementMode.NETHER_SHELF,
                                                3,
                                                processors.getOrThrow(ModWorldgen.LOST_ASTRAL_SHIP_PROCESSORS)));

                // 4. Tree of Miracles (85 x 75 x 85 umbrella World Tree via vertical 2-part
                // trunk and 8-direction canopy wings)
                context.register(
                                ModWorldgen.TREE_OF_MIRACLES,
                                new SakuraTemplateStructure(
                                                new Structure.StructureSettings(
                                                                biomes.getOrThrow(ModWorldgen.HAS_TREE_OF_MIRACLES),
                                                                Map.of(),
                                                                GenerationStep.Decoration.SURFACE_STRUCTURES,
                                                                TerrainAdjustment.BEARD_THIN),
                                                ModWorldgen.id("tree_of_miracles_lower"),
                                                Optional.of(ModWorldgen.id("tree_of_miracles_upper")),
                                                38,
                                                List.of(
                                                                new SakuraTemplateStructure.AttachedPiece(ModWorldgen
                                                                                .id("tree_of_miracles_canopy_n"), 8, 46,
                                                                                -20),
                                                                new SakuraTemplateStructure.AttachedPiece(ModWorldgen
                                                                                .id("tree_of_miracles_canopy_s"), 8, 46,
                                                                                39),
                                                                new SakuraTemplateStructure.AttachedPiece(ModWorldgen
                                                                                .id("tree_of_miracles_canopy_w"), -20,
                                                                                46, 8),
                                                                new SakuraTemplateStructure.AttachedPiece(ModWorldgen
                                                                                .id("tree_of_miracles_canopy_e"), 39,
                                                                                49, 8),
                                                                new SakuraTemplateStructure.AttachedPiece(ModWorldgen
                                                                                .id("tree_of_miracles_canopy_nw"), -15,
                                                                                46, -15),
                                                                new SakuraTemplateStructure.AttachedPiece(ModWorldgen
                                                                                .id("tree_of_miracles_canopy_ne"), 33,
                                                                                46, -15),
                                                                new SakuraTemplateStructure.AttachedPiece(ModWorldgen
                                                                                .id("tree_of_miracles_canopy_sw"), -15,
                                                                                46, 33),
                                                                new SakuraTemplateStructure.AttachedPiece(ModWorldgen
                                                                                .id("tree_of_miracles_canopy_se"), 33,
                                                                                46, 33)),
                                                SakuraTemplateStructure.PlacementMode.END_ISLAND,
                                                3,
                                                processors.getOrThrow(ModWorldgen.TREE_OF_MIRACLES_PROCESSORS)));

                // 5. White Rabbit's House (21 x 16 x 21)
                context.register(
                                ModWorldgen.WHITE_RABBIT_HOUSE,
                                new SakuraTemplateStructure(
                                                new Structure.StructureSettings(
                                                                biomes.getOrThrow(ModWorldgen.HAS_WHITE_RABBIT_HOUSE),
                                                                Map.of(),
                                                                GenerationStep.Decoration.SURFACE_STRUCTURES,
                                                                TerrainAdjustment.BEARD_THIN),
                                                ModWorldgen.id("white_rabbit_house"),
                                                SakuraTemplateStructure.PlacementMode.OVERWORLD_SURFACE,
                                                2,
                                                processors.getOrThrow(ModWorldgen.WHITE_RABBIT_HOUSE_PROCESSORS)));

                // 6. Mad Hatter's Tea-Party Pavilion (27 x 14 x 19)
                context.register(
                                ModWorldgen.MAD_TEA_PARTY_PAVILION,
                                new SakuraTemplateStructure(
                                                new Structure.StructureSettings(
                                                                biomes.getOrThrow(
                                                                                ModWorldgen.HAS_MAD_TEA_PARTY_PAVILION),
                                                                Map.of(),
                                                                GenerationStep.Decoration.SURFACE_STRUCTURES,
                                                                TerrainAdjustment.BEARD_THIN),
                                                ModWorldgen.id("mad_tea_party_pavilion"),
                                                SakuraTemplateStructure.PlacementMode.OVERWORLD_SURFACE,
                                                2,
                                                processors.getOrThrow(ModWorldgen.MAD_TEA_PARTY_PAVILION_PROCESSORS)));

                // 7. Caterpillar's Blue Mushroom Sanctuary (23 x 22 x 23)
                context.register(
                                ModWorldgen.CATERPILLAR_MUSHROOM_SANCTUARY,
                                new SakuraTemplateStructure(
                                                new Structure.StructureSettings(
                                                                biomes.getOrThrow(
                                                                                ModWorldgen.HAS_CATERPILLAR_MUSHROOM_SANCTUARY),
                                                                Map.of(),
                                                                GenerationStep.Decoration.SURFACE_STRUCTURES,
                                                                TerrainAdjustment.BEARD_THIN),
                                                ModWorldgen.id("caterpillar_mushroom_sanctuary"),
                                                SakuraTemplateStructure.PlacementMode.OVERWORLD_SURFACE,
                                                2,
                                                processors.getOrThrow(
                                                                ModWorldgen.CATERPILLAR_MUSHROOM_SANCTUARY_PROCESSORS)));

                // 8. Queen of Hearts' Grand Royal Citadel (137 x 96 x 161)
                context.register(
                                ModWorldgen.QUEEN_CROQUET_PALACE,
                                new SakuraTemplateStructure(
                                                new Structure.StructureSettings(
                                                                biomes.getOrThrow(ModWorldgen.HAS_QUEEN_CROQUET_PALACE),
                                                                Map.of(),
                                                                GenerationStep.Decoration.SURFACE_STRUCTURES,
                                                                TerrainAdjustment.BEARD_THIN),
                                                ModWorldgen.id("queen_croquet_palace"),
                                                SakuraTemplateStructure.PlacementMode.OVERWORLD_SURFACE,
                                                3,
                                                processors.getOrThrow(ModWorldgen.QUEEN_CROQUET_PALACE_PROCESSORS)));

                // 9. Jabberwock's Tumtum Lair (31 x 28 x 35)
                context.register(
                                ModWorldgen.JABBERWOCK_TUMTUM_LAIR,
                                new SakuraTemplateStructure(
                                                new Structure.StructureSettings(
                                                                biomes.getOrThrow(
                                                                                ModWorldgen.HAS_JABBERWOCK_TUMTUM_LAIR),
                                                                Map.of(),
                                                                GenerationStep.Decoration.SURFACE_STRUCTURES,
                                                                TerrainAdjustment.BEARD_THIN),
                                                ModWorldgen.id("jabberwock_tumtum_lair"),
                                                SakuraTemplateStructure.PlacementMode.OVERWORLD_SURFACE,
                                                3,
                                                processors.getOrThrow(ModWorldgen.JABBERWOCK_TUMTUM_LAIR_PROCESSORS)));

                // 10. Looking-Glass Promotion Chessboard (29 x 14 x 35)
                context.register(
                                ModWorldgen.LOOKING_GLASS_CHESS_BOARD,
                                new SakuraTemplateStructure(
                                                new Structure.StructureSettings(
                                                                biomes.getOrThrow(
                                                                                ModWorldgen.HAS_LOOKING_GLASS_CHESS_BOARD),
                                                                Map.of(),
                                                                GenerationStep.Decoration.SURFACE_STRUCTURES,
                                                                TerrainAdjustment.BEARD_THIN),
                                                ModWorldgen.id("looking_glass_chess_board"),
                                                SakuraTemplateStructure.PlacementMode.OVERWORLD_SURFACE,
                                                3,
                                                processors.getOrThrow(
                                                                ModWorldgen.LOOKING_GLASS_CHESS_BOARD_PROCESSORS)));

                // 11. Humpty Dumpty's High Wall (19 x 14 x 15)
                context.register(
                                ModWorldgen.HUMPTY_HIGH_WALL,
                                new SakuraTemplateStructure(
                                                new Structure.StructureSettings(
                                                                biomes.getOrThrow(ModWorldgen.HAS_HUMPTY_HIGH_WALL),
                                                                Map.of(),
                                                                GenerationStep.Decoration.SURFACE_STRUCTURES,
                                                                TerrainAdjustment.BEARD_THIN),
                                                ModWorldgen.id("humpty_high_wall"),
                                                SakuraTemplateStructure.PlacementMode.OVERWORLD_SURFACE,
                                                3,
                                                processors.getOrThrow(ModWorldgen.HUMPTY_HIGH_WALL_PROCESSORS)));

                // 12. Pool of Tears (29 x 12 x 29)
                context.register(
                                ModWorldgen.POOL_OF_TEARS,
                                new SakuraTemplateStructure(
                                                new Structure.StructureSettings(
                                                                biomes.getOrThrow(ModWorldgen.HAS_POOL_OF_TEARS),
                                                                Map.of(),
                                                                GenerationStep.Decoration.SURFACE_STRUCTURES,
                                                                TerrainAdjustment.BEARD_THIN),
                                                ModWorldgen.id("pool_of_tears"),
                                                SakuraTemplateStructure.PlacementMode.OVERWORLD_SURFACE,
                                                5,
                                                processors.getOrThrow(ModWorldgen.POOL_OF_TEARS_PROCESSORS)));

                // 13. Lobster Quadrille Cove (31 x 15 x 31)
                context.register(
                                ModWorldgen.LOBSTER_QUADRILLE_COVE,
                                new SakuraTemplateStructure(
                                                new Structure.StructureSettings(
                                                                biomes.getOrThrow(
                                                                                ModWorldgen.HAS_LOBSTER_QUADRILLE_COVE),
                                                                Map.of(),
                                                                GenerationStep.Decoration.SURFACE_STRUCTURES,
                                                                TerrainAdjustment.BEARD_THIN),
                                                ModWorldgen.id("lobster_quadrille_cove"),
                                                SakuraTemplateStructure.PlacementMode.OVERWORLD_SURFACE,
                                                4,
                                                processors.getOrThrow(ModWorldgen.LOBSTER_QUADRILLE_COVE_PROCESSORS)));
        }

        private static void bootstrapStructureSets(BootstrapContext<StructureSet> context) {
                HolderGetter<Structure> structures = context.lookup(Registries.STRUCTURE);

                context.register(
                                ModWorldgen.SAKURA_MEMORIAL_HALL_SET,
                                new StructureSet(
                                                structures.getOrThrow(ModWorldgen.SAKURA_MEMORIAL_HALL),
                                                new RandomSpreadStructurePlacement(24, 10, RandomSpreadType.LINEAR,
                                                                20260401)));

                context.register(
                                ModWorldgen.POLAR_OBSERVATORY_SET,
                                new StructureSet(
                                                structures.getOrThrow(ModWorldgen.POLAR_OBSERVATORY),
                                                new RandomSpreadStructurePlacement(28, 10, RandomSpreadType.LINEAR,
                                                                20260402)));

                context.register(
                                ModWorldgen.LOST_ASTRAL_SHIP_SET,
                                new StructureSet(
                                                structures.getOrThrow(ModWorldgen.LOST_ASTRAL_SHIP),
                                                new RandomSpreadStructurePlacement(26, 10, RandomSpreadType.LINEAR,
                                                                20260403)));

                context.register(
                                ModWorldgen.TREE_OF_MIRACLES_SET,
                                new StructureSet(
                                                structures.getOrThrow(ModWorldgen.TREE_OF_MIRACLES),
                                                new RandomSpreadStructurePlacement(34, 16, RandomSpreadType.TRIANGULAR,
                                                                20260404)));

                context.register(
                                ModWorldgen.WHITE_RABBIT_HOUSE_SET,
                                new StructureSet(
                                                structures.getOrThrow(ModWorldgen.WHITE_RABBIT_HOUSE),
                                                new RandomSpreadStructurePlacement(14, 6, RandomSpreadType.LINEAR,
                                                                20260501)));

                context.register(
                                ModWorldgen.MAD_TEA_PARTY_PAVILION_SET,
                                new StructureSet(
                                                structures.getOrThrow(ModWorldgen.MAD_TEA_PARTY_PAVILION),
                                                new RandomSpreadStructurePlacement(14, 6, RandomSpreadType.LINEAR,
                                                                20260502)));

                context.register(
                                ModWorldgen.CATERPILLAR_MUSHROOM_SANCTUARY_SET,
                                new StructureSet(
                                                structures.getOrThrow(ModWorldgen.CATERPILLAR_MUSHROOM_SANCTUARY),
                                                new RandomSpreadStructurePlacement(15, 6, RandomSpreadType.LINEAR,
                                                                20260503)));

                context.register(
                                ModWorldgen.QUEEN_CROQUET_PALACE_SET,
                                new StructureSet(
                                                structures.getOrThrow(ModWorldgen.QUEEN_CROQUET_PALACE),
                                                new RandomSpreadStructurePlacement(36, 16, RandomSpreadType.TRIANGULAR,
                                                                20260504)));

                context.register(
                                ModWorldgen.JABBERWOCK_TUMTUM_LAIR_SET,
                                new StructureSet(
                                                structures.getOrThrow(ModWorldgen.JABBERWOCK_TUMTUM_LAIR),
                                                new RandomSpreadStructurePlacement(20, 8, RandomSpreadType.LINEAR,
                                                                20260505)));

                context.register(
                                ModWorldgen.LOOKING_GLASS_CHESS_BOARD_SET,
                                new StructureSet(
                                                structures.getOrThrow(ModWorldgen.LOOKING_GLASS_CHESS_BOARD),
                                                new RandomSpreadStructurePlacement(18, 7, RandomSpreadType.LINEAR,
                                                                20260506)));

                context.register(
                                ModWorldgen.HUMPTY_HIGH_WALL_SET,
                                new StructureSet(
                                                structures.getOrThrow(ModWorldgen.HUMPTY_HIGH_WALL),
                                                new RandomSpreadStructurePlacement(18, 7, RandomSpreadType.LINEAR,
                                                                20260507)));

                context.register(
                                ModWorldgen.POOL_OF_TEARS_SET,
                                new StructureSet(
                                                structures.getOrThrow(ModWorldgen.POOL_OF_TEARS),
                                                new RandomSpreadStructurePlacement(19, 8, RandomSpreadType.LINEAR,
                                                                20260508)));

                context.register(
                                ModWorldgen.LOBSTER_QUADRILLE_COVE_SET,
                                new StructureSet(
                                                structures.getOrThrow(ModWorldgen.LOBSTER_QUADRILLE_COVE),
                                                new RandomSpreadStructurePlacement(20, 8, RandomSpreadType.LINEAR,
                                                                20260509)));
        }

        // ==================== Alice in Wonderland Worldgen ====================

        private static void bootstrapConfiguredFeatures(
                        BootstrapContext<ConfiguredFeature<?, ?>> context) {
                var logState = ModBlocks.TUMTUM_LOG.get().defaultBlockState();
                var teaLogState = ModBlocks.TEA_BLOSSOM_LOG.get().defaultBlockState();
                var tumtumLeaves = ModBlocks.TUMTUM_LEAVES.get()
                                .defaultBlockState();
                var teaLeaves = ModBlocks.TEA_BLOSSOM_LEAVES.get()
                                .defaultBlockState();
                var soilState = ModBlocks.WONDERLAND_SOIL.get().defaultBlockState();

                // 1. Tumtum Tree (forking fairytale plum-violet canopy)
                context.register(
                                ModWorldgen.TUMTUM_TREE,
                                new ConfiguredFeature<>(
                                                Feature.TREE,
                                                new TreeConfiguration.TreeConfigurationBuilder(
                                                                BlockStateProvider
                                                                                .simple(logState),
                                                                new ForkingTrunkPlacer(
                                                                                6, 2, 2),
                                                                BlockStateProvider
                                                                                .simple(tumtumLeaves),
                                                                new FancyFoliagePlacer(
                                                                                ConstantInt
                                                                                                .of(2),
                                                                                ConstantInt
                                                                                                .of(0),
                                                                                3),
                                                                new TwoLayersFeatureSize(
                                                                                1, 0, 2))
                                                                .dirt(BlockStateProvider
                                                                                .simple(soilState))
                                                                .ignoreVines()
                                                                .build()));

                // 2. Tea-Blossom Tree (branching golden-pink cherry canopy with zero decaying
                // leaves)
                context.register(
                                ModWorldgen.TEA_BLOSSOM_TREE,
                                new ConfiguredFeature<>(
                                                Feature.TREE,
                                                new TreeConfiguration.TreeConfigurationBuilder(
                                                                BlockStateProvider
                                                                                .simple(teaLogState),
                                                                new CherryTrunkPlacer(
                                                                                6, 2, 1,
                                                                                UniformInt
                                                                                                .of(2, 3),
                                                                                UniformInt
                                                                                                .of(2, 3),
                                                                                UniformInt
                                                                                                .of(-3, -2),
                                                                                ConstantInt
                                                                                                .of(1)),
                                                                BlockStateProvider
                                                                                .simple(teaLeaves),
                                                                new CherryFoliagePlacer(
                                                                                ConstantInt
                                                                                                .of(3),
                                                                                ConstantInt
                                                                                                .of(0),
                                                                                ConstantInt
                                                                                                .of(4),
                                                                                0.30F, 1.0F, 0.14F, 0.0F),
                                                                new TwoLayersFeatureSize(
                                                                                1, 0, 2))
                                                                .dirt(BlockStateProvider
                                                                                .simple(soilState))
                                                                .ignoreVines()
                                                                .build()));

                // 3. Caterpillar Luminous Giant Mushrooms (Blue & Pink)
                context.register(
                                ModWorldgen.WONDERLAND_BLUE_GIANT_MUSHROOM,
                                new ConfiguredFeature<>(
                                                ModWorldgen.WONDERLAND_GIANT_MUSHROOM_FEATURE.get(),
                                                new WonderlandGiantMushroomFeature.Config(
                                                                false)));
                context.register(
                                ModWorldgen.WONDERLAND_PINK_GIANT_MUSHROOM,
                                new ConfiguredFeature<>(
                                                ModWorldgen.WONDERLAND_GIANT_MUSHROOM_FEATURE.get(),
                                                new WonderlandGiantMushroomFeature.Config(
                                                                true)));

                // 4. Looking-Glass, Sakura, Glacial & Astral Ores (replacing wonderland_stone)
                var wonderlandStoneTarget = new BlockMatchTest(
                                ModBlocks.WONDERLAND_STONE.get());
                context.register(
                                ModWorldgen.LOOKING_GLASS_ORE_CF,
                                new ConfiguredFeature<>(
                                                Feature.ORE,
                                                new OreConfiguration(
                                                                List.of(OreConfiguration
                                                                                .target(
                                                                                                wonderlandStoneTarget,
                                                                                                ModBlocks.LOOKING_GLASS_ORE
                                                                                                                .get()
                                                                                                                .defaultBlockState())),
                                                                7)));
                context.register(
                                ModWorldgen.SAKURA_ORE_CF,
                                new ConfiguredFeature<>(
                                                Feature.ORE,
                                                new OreConfiguration(
                                                                List.of(OreConfiguration
                                                                                .target(
                                                                                                wonderlandStoneTarget,
                                                                                                ModBlocks.SAKURA_ORE
                                                                                                                .get()
                                                                                                                .defaultBlockState())),
                                                                8)));
                context.register(
                                ModWorldgen.GLACIAL_ORE_CF,
                                new ConfiguredFeature<>(
                                                Feature.ORE,
                                                new OreConfiguration(
                                                                List.of(OreConfiguration
                                                                                .target(
                                                                                                wonderlandStoneTarget,
                                                                                                ModBlocks.GLACIAL_ORE
                                                                                                                .get()
                                                                                                                .defaultBlockState())),
                                                                7)));
                context.register(
                                ModWorldgen.ASTRAL_ORE_CF,
                                new ConfiguredFeature<>(
                                                Feature.ORE,
                                                new OreConfiguration(
                                                                List.of(OreConfiguration
                                                                                .target(
                                                                                                wonderlandStoneTarget,
                                                                                                ModBlocks.ASTRAL_ORE
                                                                                                                .get()
                                                                                                                .defaultBlockState())),
                                                                5,
                                                                0.25F)));
                context.register(
                                ModWorldgen.GLACIAL_PRISM_SPIRE_CF,
                                new ConfiguredFeature<>(
                                                ModWorldgen.WONDERLAND_GLACIAL_PRISM_SPIRE_FEATURE.get(),
                                                NoneFeatureConfiguration.INSTANCE));
                context.register(
                                ModWorldgen.LIQUID_MEMORY_SPRING_CF,
                                new ConfiguredFeature<>(
                                                ModWorldgen.WONDERLAND_LIQUID_MEMORY_SPRING_FEATURE.get(),
                                                NoneFeatureConfiguration.INSTANCE));

                // 5. Wonderland Rose Patch (white / painted / red roses)
                var roseStates = new WeightedStateProvider(
                                SimpleWeightedRandomList.<BlockState>builder()
                                                .add(ModBlocks.WONDERLAND_WHITE_ROSE
                                                                .get().defaultBlockState(), 2)
                                                .add(ModBlocks.WONDERLAND_PAINTED_ROSE
                                                                .get().defaultBlockState(), 2)
                                                .add(ModBlocks.WONDERLAND_RED_ROSE
                                                                .get().defaultBlockState(), 3)
                                                .build());
                context.register(
                                ModWorldgen.WONDERLAND_ROSES_CF,
                                new ConfiguredFeature<>(
                                                Feature.FLOWER,
                                                new RandomPatchConfiguration(
                                                                42, 6, 3,
                                                                PlacementUtils
                                                                                .onlyWhenEmpty(
                                                                                                Feature.SIMPLE_BLOCK,
                                                                                                new SimpleBlockConfiguration(
                                                                                                                roseStates)))));

                // 6. Small Glowing Mushrooms Patch
                var mushStates = new WeightedStateProvider(
                                SimpleWeightedRandomList.<BlockState>builder()
                                                .add(ModBlocks.WONDERLAND_BLUE_MUSHROOM
                                                                .get().defaultBlockState(), 3)
                                                .add(ModBlocks.WONDERLAND_PINK_MUSHROOM
                                                                .get().defaultBlockState(), 2)
                                                .build());
                context.register(
                                ModWorldgen.WONDERLAND_SMALL_MUSHROOMS_CF,
                                new ConfiguredFeature<>(
                                                Feature.RANDOM_PATCH,
                                                new RandomPatchConfiguration(
                                                                28, 6, 3,
                                                                PlacementUtils
                                                                                .onlyWhenEmpty(
                                                                                                Feature.SIMPLE_BLOCK,
                                                                                                new SimpleBlockConfiguration(
                                                                                                                mushStates)))));

                // 7. Rose Parterre & Card-Suit Obelisk
                context.register(
                                ModWorldgen.ROSE_PARTERRE_CF,
                                new ConfiguredFeature<>(
                                                ModWorldgen.WONDERLAND_ROSE_PARTERRE_FEATURE.get(),
                                                NoneFeatureConfiguration.INSTANCE));
                context.register(
                                ModWorldgen.CARD_OBELISK_CF,
                                new ConfiguredFeature<>(
                                                ModWorldgen.WONDERLAND_CARD_OBELISK_FEATURE.get(),
                                                NoneFeatureConfiguration.INSTANCE));
                context.register(
                                ModWorldgen.CHESSBOARD_PAINT_CF,
                                new ConfiguredFeature<>(
                                                ModWorldgen.WONDERLAND_CHESSBOARD_PAINT_FEATURE.get(),
                                                NoneFeatureConfiguration.INSTANCE));
        }

        private static void bootstrapPlacedFeatures(
                        BootstrapContext<PlacedFeature> context) {
                var cf = context.lookup(Registries.CONFIGURED_FEATURE);

                var treeSurface = List.of(
                                InSquarePlacement.spread(),
                                PlacementUtils.HEIGHTMAP_OCEAN_FLOOR,
                                BiomeFilter.biome());

                context.register(ModWorldgen.TUMTUM_TREE_PLACED,
                                new PlacedFeature(
                                                cf.getOrThrow(ModWorldgen.TUMTUM_TREE),
                                                List.of(
                                                                CountPlacement
                                                                                .of(2),
                                                                InSquarePlacement
                                                                                .spread(),
                                                                PlacementUtils.HEIGHTMAP_OCEAN_FLOOR,
                                                                BlockPredicateFilter
                                                                                .forPredicate(
                                                                                                BlockPredicate
                                                                                                                .matchesBlocks(
                                                                                                                                Direction.DOWN
                                                                                                                                                .getNormal(),
                                                                                                                                ModBlocks.WONDERLAND_GRASS_BLOCK
                                                                                                                                                .get(),
                                                                                                                                ModBlocks.WONDERLAND_SOIL
                                                                                                                                                .get())),
                                                                BiomeFilter
                                                                                .biome())));

                context.register(ModWorldgen.TEA_BLOSSOM_TREE_PLACED,
                                new PlacedFeature(
                                                cf.getOrThrow(ModWorldgen.TEA_BLOSSOM_TREE),
                                                List.of(
                                                                RarityFilter
                                                                                .onAverageOnceEvery(2),
                                                                InSquarePlacement
                                                                                .spread(),
                                                                PlacementUtils.HEIGHTMAP_OCEAN_FLOOR,
                                                                BlockPredicateFilter
                                                                                .forPredicate(
                                                                                                BlockPredicate
                                                                                                                .matchesBlocks(
                                                                                                                                Direction.DOWN
                                                                                                                                                .getNormal(),
                                                                                                                                ModBlocks.WONDERLAND_GRASS_BLOCK
                                                                                                                                                .get(),
                                                                                                                                ModBlocks.WONDERLAND_SOIL
                                                                                                                                                .get())),
                                                                BiomeFilter
                                                                                .biome())));

                context.register(ModWorldgen.TEA_BLOSSOM_GROVE_PLACED,
                                new PlacedFeature(
                                                cf.getOrThrow(ModWorldgen.TEA_BLOSSOM_TREE),
                                                List.of(
                                                                CountPlacement
                                                                                .of(4),
                                                                InSquarePlacement
                                                                                .spread(),
                                                                PlacementUtils.HEIGHTMAP_OCEAN_FLOOR,
                                                                BlockPredicateFilter
                                                                                .forPredicate(
                                                                                                BlockPredicate
                                                                                                                .matchesBlocks(
                                                                                                                                Direction.DOWN
                                                                                                                                                .getNormal(),
                                                                                                                                ModBlocks.WONDERLAND_GRASS_BLOCK
                                                                                                                                                .get(),
                                                                                                                                ModBlocks.WONDERLAND_SOIL
                                                                                                                                                .get())),
                                                                BiomeFilter
                                                                                .biome())));

                context.register(ModWorldgen.WONDERLAND_BLUE_GIANT_MUSHROOM_PLACED,
                                new PlacedFeature(
                                                cf.getOrThrow(ModWorldgen.WONDERLAND_BLUE_GIANT_MUSHROOM),
                                                prependCount(2, treeSurface)));

                context.register(ModWorldgen.WONDERLAND_PINK_GIANT_MUSHROOM_PLACED,
                                new PlacedFeature(
                                                cf.getOrThrow(ModWorldgen.WONDERLAND_PINK_GIANT_MUSHROOM),
                                                List.of(
                                                                RarityFilter
                                                                                .onAverageOnceEvery(2),
                                                                InSquarePlacement
                                                                                .spread(),
                                                                PlacementUtils.HEIGHTMAP_OCEAN_FLOOR,
                                                                BiomeFilter
                                                                                .biome())));

                context.register(ModWorldgen.LOOKING_GLASS_ORE_PLACED,
                                new PlacedFeature(
                                                cf.getOrThrow(ModWorldgen.LOOKING_GLASS_ORE_CF),
                                                List.of(
                                                                CountPlacement
                                                                                .of(10),
                                                                InSquarePlacement
                                                                                .spread(),
                                                                HeightRangePlacement
                                                                                .uniform(
                                                                                                VerticalAnchor
                                                                                                                .absolute(-32),
                                                                                                VerticalAnchor
                                                                                                                .absolute(64)),
                                                                BiomeFilter
                                                                                .biome())));

                context.register(ModWorldgen.SAKURA_ORE_PLACED,
                                new PlacedFeature(
                                                cf.getOrThrow(ModWorldgen.SAKURA_ORE_CF),
                                                List.of(
                                                                CountPlacement
                                                                                .of(10),
                                                                InSquarePlacement
                                                                                .spread(),
                                                                HeightRangePlacement
                                                                                .triangle(
                                                                                                VerticalAnchor
                                                                                                                .absolute(-24),
                                                                                                VerticalAnchor
                                                                                                                .absolute(68)),
                                                                BiomeFilter
                                                                                .biome())));

                context.register(ModWorldgen.GLACIAL_ORE_PLACED,
                                new PlacedFeature(
                                                cf.getOrThrow(ModWorldgen.GLACIAL_ORE_CF),
                                                List.of(
                                                                CountPlacement
                                                                                .of(8),
                                                                InSquarePlacement
                                                                                .spread(),
                                                                HeightRangePlacement
                                                                                .triangle(
                                                                                                VerticalAnchor
                                                                                                                .absolute(-48),
                                                                                                VerticalAnchor
                                                                                                                .absolute(48)),
                                                                BiomeFilter
                                                                                .biome())));

                context.register(ModWorldgen.ASTRAL_ORE_PLACED,
                                new PlacedFeature(
                                                cf.getOrThrow(ModWorldgen.ASTRAL_ORE_CF),
                                                List.of(
                                                                CountPlacement
                                                                                .of(6),
                                                                InSquarePlacement
                                                                                .spread(),
                                                                HeightRangePlacement
                                                                                .triangle(
                                                                                                VerticalAnchor
                                                                                                                .absolute(-64),
                                                                                                VerticalAnchor
                                                                                                                .absolute(20)),
                                                                BiomeFilter
                                                                                .biome())));

                context.register(ModWorldgen.GLACIAL_PRISM_SPIRE_PLACED,
                                new PlacedFeature(
                                                cf.getOrThrow(ModWorldgen.GLACIAL_PRISM_SPIRE_CF),
                                                List.of(
                                                                RarityFilter
                                                                                .onAverageOnceEvery(24),
                                                                InSquarePlacement
                                                                                .spread(),
                                                                PlacementUtils.HEIGHTMAP_OCEAN_FLOOR,
                                                                BiomeFilter
                                                                                .biome())));

                context.register(ModWorldgen.LIQUID_MEMORY_SPRING_PLACED,
                                new PlacedFeature(
                                                cf.getOrThrow(ModWorldgen.LIQUID_MEMORY_SPRING_CF),
                                                List.of(
                                                                RarityFilter
                                                                                .onAverageOnceEvery(26),
                                                                InSquarePlacement
                                                                                .spread(),
                                                                PlacementUtils.HEIGHTMAP_OCEAN_FLOOR,
                                                                BiomeFilter
                                                                                .biome())));

                context.register(ModWorldgen.WONDERLAND_ROSES_PLACED,
                                new PlacedFeature(
                                                cf.getOrThrow(ModWorldgen.WONDERLAND_ROSES_CF),
                                                List.of(
                                                                RarityFilter
                                                                                .onAverageOnceEvery(2),
                                                                InSquarePlacement
                                                                                .spread(),
                                                                PlacementUtils.HEIGHTMAP_WORLD_SURFACE,
                                                                BiomeFilter
                                                                                .biome())));

                context.register(ModWorldgen.WONDERLAND_SMALL_MUSHROOMS_PLACED,
                                new PlacedFeature(
                                                cf.getOrThrow(ModWorldgen.WONDERLAND_SMALL_MUSHROOMS_CF),
                                                List.of(
                                                                CountPlacement
                                                                                .of(2),
                                                                InSquarePlacement
                                                                                .spread(),
                                                                PlacementUtils.HEIGHTMAP_WORLD_SURFACE,
                                                                BiomeFilter
                                                                                .biome())));

                context.register(ModWorldgen.ROSE_PARTERRE_PLACED,
                                new PlacedFeature(
                                                cf.getOrThrow(ModWorldgen.ROSE_PARTERRE_CF),
                                                List.of(
                                                                RarityFilter
                                                                                .onAverageOnceEvery(10),
                                                                InSquarePlacement
                                                                                .spread(),
                                                                PlacementUtils.HEIGHTMAP_OCEAN_FLOOR,
                                                                BiomeFilter
                                                                                .biome())));

                context.register(ModWorldgen.CARD_OBELISK_PLACED,
                                new PlacedFeature(
                                                cf.getOrThrow(ModWorldgen.CARD_OBELISK_CF),
                                                List.of(
                                                                RarityFilter
                                                                                .onAverageOnceEvery(5),
                                                                InSquarePlacement
                                                                                .spread(),
                                                                PlacementUtils.HEIGHTMAP_OCEAN_FLOOR,
                                                                BiomeFilter
                                                                                .biome())));

                context.register(ModWorldgen.CHESSBOARD_PAINT_PLACED,
                                new PlacedFeature(
                                                cf.getOrThrow(ModWorldgen.CHESSBOARD_PAINT_CF),
                                                List.of(BiomeFilter
                                                                .biome())));
        }

        private static List<PlacementModifier> prependCount(
                        int count, List<PlacementModifier> base) {
                ArrayList<PlacementModifier> out = new ArrayList<>();
                out.add(CountPlacement.of(count));
                out.addAll(base);
                return out;
        }

        private static void bootstrapBiomes(BootstrapContext<Biome> context) {
                var placed = context.lookup(Registries.PLACED_FEATURE);
                var carvers = context.lookup(Registries.CONFIGURED_CARVER);

                // 1. White Rabbit Meadow
                context.register(ModWorldgen.WONDERLAND_RABBIT_MEADOW,
                                buildWonderlandBiome(placed, carvers,
                                                0.75F, 0.55F,
                                                0xF8B8E6, 0xFFB8E2, 0x7FE3FF, 0x2F9CE8,
                                                0x6FE6A4, 0x7FF0B0,
                                                new AmbientParticleSettings(
                                                                ParticleTypes.CHERRY_LEAVES,
                                                                0.002F),
                                                gen -> {
                                                        gen.addFeature(GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.GLACIAL_PRISM_SPIRE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.LIQUID_MEMORY_SPRING_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.LOOKING_GLASS_ORE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.SAKURA_ORE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.GLACIAL_ORE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.ASTRAL_ORE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.TEA_BLOSSOM_TREE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.WONDERLAND_ROSES_PLACED));
                                                },
                                                spawns -> {
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        ModEntities.WHITE_RABBIT
                                                                                                        .get(),
                                                                                        6, 1, 2));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        ModEntities.MARCH_HARE
                                                                                                        .get(),
                                                                                        4, 1, 2));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        ModEntities.DODO
                                                                                                        .get(),
                                                                                        5, 2, 3));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        ModEntities.TWEEDLE_TWIN
                                                                                                        .get(),
                                                                                        4, 1, 2));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        ModEntities.MOCK_TURTLE
                                                                                                        .get(),
                                                                                        4, 1, 2));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        ModEntities.GRYPHON
                                                                                                        .get(),
                                                                                        3, 1, 2));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        EntityType.RABBIT,
                                                                                        8, 2, 4));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        EntityType.SHEEP,
                                                                                        8, 2, 4));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        EntityType.HORSE,
                                                                                        5, 2, 3));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        EntityType.CHICKEN,
                                                                                        6, 2, 4));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        EntityType.PIG,
                                                                                        5, 2, 3));
                                                }));

                // 2. Tulgey Mushroom Wood
                context.register(ModWorldgen.TULGEY_MUSHROOM_WOOD,
                                buildWonderlandBiome(placed, carvers,
                                                0.45F, 0.85F,
                                                0xC8A8FF, 0xA888FF, 0x5CE8F5, 0x2B72D6,
                                                0x4EC4A8, 0x7E8FF5,
                                                new AmbientParticleSettings(
                                                                ParticleTypes.SPORE_BLOSSOM_AIR,
                                                                0.008F),
                                                gen -> {
                                                        gen.addFeature(GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.GLACIAL_PRISM_SPIRE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.LIQUID_MEMORY_SPRING_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.LOOKING_GLASS_ORE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.SAKURA_ORE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.GLACIAL_ORE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.ASTRAL_ORE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.WONDERLAND_BLUE_GIANT_MUSHROOM_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.WONDERLAND_PINK_GIANT_MUSHROOM_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.TUMTUM_TREE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.WONDERLAND_SMALL_MUSHROOMS_PLACED));
                                                },
                                                spawns -> {
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        ModEntities.CHESHIRE_CAT
                                                                                                        .get(),
                                                                                        6, 1, 2));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        ModEntities.BLUE_CATERPILLAR
                                                                                                        .get(),
                                                                                        5, 1, 1));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        EntityType.MOOSHROOM,
                                                                                        6, 2, 3));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        EntityType.FROG,
                                                                                        7, 2, 4));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        EntityType.FOX,
                                                                                        6, 1, 3));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        EntityType.RABBIT,
                                                                                        6, 2, 3));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        EntityType.SNIFFER,
                                                                                        2, 1, 2));
                                                }));

                // 3. Mad Tea-Party Grove
                context.register(ModWorldgen.MAD_TEA_PARTY_GROVE,
                                buildWonderlandBiome(placed, carvers,
                                                0.85F, 0.45F,
                                                0xFFD4E8, 0xFFC2DC, 0x9EF0E8, 0x45A8E0,
                                                0x8CE89A, 0xFF9ED4,
                                                new AmbientParticleSettings(
                                                                ParticleTypes.CHERRY_LEAVES,
                                                                0.006F),
                                                gen -> {
                                                        gen.addFeature(GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.LIQUID_MEMORY_SPRING_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.LOOKING_GLASS_ORE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.SAKURA_ORE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.GLACIAL_ORE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.ASTRAL_ORE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.TEA_BLOSSOM_GROVE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.WONDERLAND_ROSES_PLACED));
                                                },
                                                spawns -> {
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        ModEntities.MARCH_HARE
                                                                                                        .get(),
                                                                                        7, 1, 3));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        ModEntities.MAD_HATTER
                                                                                                        .get(),
                                                                                        3, 1, 1));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        ModEntities.WHITE_RABBIT
                                                                                                        .get(),
                                                                                        4, 1, 2));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        ModEntities.DORMOUSE
                                                                                                        .get(),
                                                                                        6, 1, 2));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        ModEntities.TWEEDLE_TWIN
                                                                                                        .get(),
                                                                                        4, 1, 2));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        ModEntities.MOCK_TURTLE
                                                                                                        .get(),
                                                                                        4, 1, 2));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        ModEntities.GRYPHON
                                                                                                        .get(),
                                                                                        3, 1, 2));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        EntityType.RABBIT,
                                                                                        8, 2, 4));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        EntityType.FOX,
                                                                                        6, 1, 3));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        EntityType.CAT,
                                                                                        5, 1, 2));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        EntityType.SHEEP,
                                                                                        6, 2, 3));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        EntityType.CHICKEN,
                                                                                        6, 2, 4));
                                                }));

                // 4. Queen's Rose Labyrinth
                context.register(ModWorldgen.QUEEN_ROSE_LABYRINTH,
                                buildWonderlandBiome(placed, carvers,
                                                0.80F, 0.70F,
                                                0xFFAED0, 0xFF94BE, 0x86D8F5, 0x357CD9,
                                                0x58D68D, 0x52BE80,
                                                new AmbientParticleSettings(
                                                                ParticleTypes.END_ROD,
                                                                0.002F),
                                                gen -> {
                                                        gen.addFeature(GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.LIQUID_MEMORY_SPRING_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.LOOKING_GLASS_ORE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.SAKURA_ORE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.GLACIAL_ORE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.ASTRAL_ORE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.SURFACE_STRUCTURES,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.ROSE_PARTERRE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.WONDERLAND_ROSES_PLACED));
                                                },
                                                spawns -> {
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        ModEntities.CARD_SOLDIER
                                                                                                        .get(),
                                                                                        10, 2, 4));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        ModEntities.WHITE_RABBIT
                                                                                                        .get(),
                                                                                        3, 1, 2));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        ModEntities.CROQUET_HEDGEHOG
                                                                                                        .get(),
                                                                                        6, 1, 3));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        EntityType.RABBIT,
                                                                                        8, 2, 4));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        EntityType.CAT,
                                                                                        6, 1, 2));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        EntityType.SHEEP,
                                                                                        6, 2, 3));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        EntityType.HORSE,
                                                                                        4, 1, 2));
                                                }));

                // 5. Looking-Glass Chessboard Fields
                context.register(ModWorldgen.CHESSBOARD_FIELDS,
                                buildWonderlandBiome(placed, carvers,
                                                0.50F, 0.25F,
                                                0xE8D8FF, 0xD8B8FF, 0xB8E8FF, 0x6AA8F0,
                                                0xD4B8FF, 0xC8D4FF,
                                                new AmbientParticleSettings(
                                                                ParticleTypes.END_ROD,
                                                                0.003F),
                                                gen -> {
                                                        gen.addFeature(GenerationStep.Decoration.TOP_LAYER_MODIFICATION,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.CHESSBOARD_PAINT_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.GLACIAL_PRISM_SPIRE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.LOOKING_GLASS_ORE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.SAKURA_ORE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.GLACIAL_ORE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.ASTRAL_ORE_PLACED));
                                                        gen.addFeature(GenerationStep.Decoration.SURFACE_STRUCTURES,
                                                                        placed.getOrThrow(
                                                                                        ModWorldgen.CARD_OBELISK_PLACED));
                                                },
                                                spawns -> {
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        ModEntities.CARD_SOLDIER
                                                                                                        .get(),
                                                                                        10, 2, 4));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        ModEntities.CHESHIRE_CAT
                                                                                                        .get(),
                                                                                        3, 1, 1));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        ModEntities.CHESS_PIECE
                                                                                                        .get(),
                                                                                        5, 1, 2));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        ModEntities.WHITE_QUEEN
                                                                                                        .get(),
                                                                                        2, 1, 1));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        ModEntities.RED_QUEEN
                                                                                                        .get(),
                                                                                        2, 1, 1));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        EntityType.HORSE,
                                                                                        7, 2, 3));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        EntityType.SHEEP,
                                                                                        7, 2, 4));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        EntityType.RABBIT,
                                                                                        6, 2, 3));
                                                        spawns.addSpawn(MobCategory.CREATURE,
                                                                        new MobSpawnSettings.SpawnerData(
                                                                                        EntityType.COW,
                                                                                        5, 2, 3));
                                                }));
        }

        private static Biome buildWonderlandBiome(
                        HolderGetter<PlacedFeature> placed,
                        HolderGetter<ConfiguredWorldCarver<?>> carvers,
                        float temperature,
                        float downfall,
                        int fogColor,
                        int skyColor,
                        int waterColor,
                        int waterFogColor,
                        int grassColor,
                        int foliageColor,
                        AmbientParticleSettings particle,
                        Consumer<BiomeGenerationSettings.Builder> features,
                        Consumer<MobSpawnSettings.Builder> spawns) {
                var gen = new BiomeGenerationSettings.Builder(placed, carvers);
                features.accept(gen);
                var mobSpawns = new MobSpawnSettings.Builder();
                spawns.accept(mobSpawns);
                var effects = new BiomeSpecialEffects.Builder()
                                .fogColor(fogColor)
                                .skyColor(skyColor)
                                .waterColor(waterColor)
                                .waterFogColor(waterFogColor)
                                .grassColorOverride(grassColor)
                                .foliageColorOverride(foliageColor)
                                .ambientParticle(particle)
                                .backgroundMusic(new Music(
                                                ModSounds.WONDERLAND_BGM,
                                                6000, 14000, false))
                                .build();
                return new Biome.BiomeBuilder()
                                .hasPrecipitation(false)
                                .temperature(temperature)
                                .downfall(downfall)
                                .specialEffects(effects)
                                .mobSpawnSettings(mobSpawns.build())
                                .generationSettings(gen.build())
                                .build();
        }

        private static void bootstrapDimensionTypes(
                        BootstrapContext<DimensionType> context) {
                context.register(
                                ModWorldgen.ALICE_IN_WONDERLAND_TYPE,
                                new DimensionType(
                                                OptionalLong.of(11500L), // Eternal golden-rose 6-o'clock
                                                                                   // tea-party twilight
                                                true, // hasSkyLight
                                                false, // hasCeiling
                                                false, // ultraWarm
                                                true, // natural
                                                1.0, // coordinateScale
                                                true, // bedWorks (beds do not explode)
                                                true, // respawnAnchorWorks
                                                -64, // minY
                                                384, // height
                                                384, // logicalHeight
                                                BlockTags.INFINIBURN_OVERWORLD,
                                                ModWorldgen.id("alice_in_wonderland"),
                                                0.12F, // gentle ambient light
                                                new DimensionType.MonsterSettings(
                                                                false, false,
                                                                UniformInt.of(0, 7),
                                                                0)));
        }

        private static void bootstrapNoiseSettings(
                        BootstrapContext<NoiseGeneratorSettings> context) {
                var noises = context.lookup(Registries.NOISE);

                var yGrad = DensityFunctions.yClampedGradient(56, 112, 1.0, -1.0);
                var hills = DensityFunctions.add(
                                DensityFunctions.mul(
                                                DensityFunctions.noise(
                                                                noises.getOrThrow(
                                                                                Noises.CONTINENTALNESS),
                                                                0.25, 0.0),
                                                DensityFunctions.constant(0.55)),
                                DensityFunctions.mul(
                                                DensityFunctions.noise(
                                                                noises.getOrThrow(
                                                                                Noises.EROSION),
                                                                0.5, 0.0),
                                                DensityFunctions.constant(0.28)));
                var detail = DensityFunctions.mul(
                                DensityFunctions.noise(
                                                noises.getOrThrow(Noises.RIDGE),
                                                0.85, 0.35),
                                DensityFunctions.constant(0.16));
                var initialDensity = DensityFunctions.add(yGrad, hills);
                var finalDensity = DensityFunctions.add(initialDensity, detail);

                var tempNoise = DensityFunctions.noise(
                                noises.getOrThrow(Noises.TEMPERATURE), 0.25, 0.0);
                var humidNoise = DensityFunctions.noise(
                                noises.getOrThrow(Noises.VEGETATION), 0.25, 0.0);
                var contNoise = DensityFunctions.noise(
                                noises.getOrThrow(Noises.CONTINENTALNESS), 0.25,
                                0.0);
                var erosNoise = DensityFunctions.noise(
                                noises.getOrThrow(Noises.EROSION), 0.25, 0.0);
                var ridgeNoise = DensityFunctions.noise(
                                noises.getOrThrow(Noises.RIDGE), 0.25, 0.0);

                var router = new NoiseRouter(
                                DensityFunctions.zero(),
                                DensityFunctions.zero(),
                                DensityFunctions.zero(),
                                DensityFunctions.zero(),
                                tempNoise,
                                humidNoise,
                                contNoise,
                                erosNoise,
                                yGrad,
                                ridgeNoise,
                                initialDensity,
                                finalDensity,
                                DensityFunctions.zero(),
                                DensityFunctions.zero(),
                                DensityFunctions.zero());

                var bedrockRule = SurfaceRules.ifTrue(
                                SurfaceRules.verticalGradient(
                                                "bedrock_floor",
                                                VerticalAnchor.bottom(),
                                                VerticalAnchor.aboveBottom(5)),
                                SurfaceRules.state(
                                                Blocks.BEDROCK.defaultBlockState()));

                var chessboardTop = SurfaceRules.ifTrue(
                                SurfaceRules.isBiome(ModWorldgen.CHESSBOARD_FIELDS),
                                SurfaceRules.ifTrue(
                                                SurfaceRules.ON_FLOOR,
                                                SurfaceRules.state(
                                                                ModBlocks.IVORY_CHESS_TILE
                                                                                .get().defaultBlockState())));

                var grassAndSoil = SurfaceRules.sequence(
                                SurfaceRules.ifTrue(
                                                SurfaceRules.ON_FLOOR,
                                                SurfaceRules.ifTrue(
                                                                SurfaceRules
                                                                                .waterBlockCheck(-1, 0),
                                                                SurfaceRules.state(
                                                                                ModBlocks.WONDERLAND_GRASS_BLOCK
                                                                                                .get()
                                                                                                .defaultBlockState()))),
                                SurfaceRules.ifTrue(
                                                SurfaceRules.UNDER_FLOOR,
                                                SurfaceRules.state(
                                                                ModBlocks.WONDERLAND_SOIL
                                                                                .get().defaultBlockState())));

                var surfaceRules = SurfaceRules.sequence(
                                bedrockRule,
                                SurfaceRules.ifTrue(
                                                SurfaceRules
                                                                .abovePreliminarySurface(),
                                                SurfaceRules.sequence(
                                                                chessboardTop,
                                                                grassAndSoil)));

                context.register(
                                ModWorldgen.ALICE_IN_WONDERLAND_NOISE,
                                new NoiseGeneratorSettings(
                                                NoiseSettings.create(-64, 384, 1, 2),
                                                ModBlocks.WONDERLAND_STONE.get()
                                                                .defaultBlockState(),
                                                Blocks.WATER.defaultBlockState(),
                                                router,
                                                surfaceRules,
                                                List.of(),
                                                62, // seaLevel
                                                false, // disableMobGeneration
                                                false, // aquifersEnabled
                                                false, // oreVeinsEnabled
                                                false // useLegacyRandomSource
                                ));
        }

        private static void bootstrapJukeboxSongs(BootstrapContext<JukeboxSong> context) {
                context.register(
                                ModSounds.GOLDEN_SIX_OCLOCK_WALTZ_KEY,
                                new JukeboxSong(
                                                ModSounds.GOLDEN_SIX_OCLOCK_WALTZ,
                                                Component.translatable(
                                                                "jukebox_song.sakuramemorial.golden_six_oclock_waltz"),
                                                64.0F,
                                                13));
        }
}
