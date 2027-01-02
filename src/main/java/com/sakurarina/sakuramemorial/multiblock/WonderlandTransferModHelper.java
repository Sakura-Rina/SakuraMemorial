package com.sakurarina.sakuramemorial.multiblock;

import net.neoforged.fml.ModList;
import net.neoforged.neoforgespi.language.IModInfo;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Discovers all loaded mods whose dependency graph transitively includes Applied Energistics 2
 * ({@code ae2}, direct AE2 addons, and addons depending on other AE2 addons such as
 * {@code extendedae_plus -> extendedae -> ae2}) for the Sakura Wonderland pattern-transfer checklist.
 */
public final class WonderlandTransferModHelper {

    /**
     * Default checked source mod IDs (included automatically if loaded):
     * AE2, ExtendedAE, ExtendedAE-Plus, and AE2CS.
     */
    public static final List<String> DEFAULT_MOD_IDS = List.of(
            "ae2",
            "extendedae",
            "extendedae_plus",
            "ae2cs"
    );

    public record ModEntry(String modId, String displayName, boolean defaultEnabled) {
    }

    private static volatile List<ModEntry> cachedAe2Mods;

    private WonderlandTransferModHelper() {
    }

    /**
     * Returns all loaded mods that are {@code ae2} itself or transitively require {@code ae2}
     * (including mods that require another AE2-dependent mod), ordered with the default core mods first.
     */
    public static List<ModEntry> getAe2DependentMods() {
        List<ModEntry> cached = cachedAe2Mods;
        if (cached != null) {
            return cached;
        }
        ModList modList = ModList.get();
        if (modList == null) {
            return List.of();
        }
        List<IModInfo> allMods = modList.getMods();
        Map<String, IModInfo> loadedById = new LinkedHashMap<>();
        for (IModInfo info : allMods) {
            String id = normalize(info.getModId());
            if (!id.isEmpty() && !"minecraft".equals(id) && !"neoforge".equals(id)) {
                loadedById.putIfAbsent(id, info);
            }
        }

        // Seed with AE2 and any loaded default mods
        Set<String> aeCluster = new LinkedHashSet<>();
        for (String defId : DEFAULT_MOD_IDS) {
            if (loadedById.containsKey(defId)) {
                aeCluster.add(defId);
            }
        }

        // Transitive fixed-point expansion: include every mod with a REQUIRED dependency on any mod in aeCluster
        boolean changed = true;
        while (changed) {
            changed = false;
            for (Map.Entry<String, IModInfo> e : loadedById.entrySet()) {
                String id = e.getKey();
                if (aeCluster.contains(id)) {
                    continue;
                }
                for (IModInfo.ModVersion dep : e.getValue().getDependencies()) {
                    if (dep.getType() != IModInfo.DependencyType.REQUIRED) {
                        continue;
                    }
                    String depId = normalize(dep.getModId());
                    if (aeCluster.contains(depId)) {
                        aeCluster.add(id);
                        changed = true;
                        break;
                    }
                }
            }
        }

        Set<String> defaultSet = new LinkedHashSet<>(DEFAULT_MOD_IDS);
        List<ModEntry> defaultsFirst = new ArrayList<>();
        List<ModEntry> others = new ArrayList<>();
        for (String defId : DEFAULT_MOD_IDS) {
            IModInfo info = loadedById.get(defId);
            if (info != null) {
                defaultsFirst.add(new ModEntry(defId, safeDisplayName(info, defId), true));
            }
        }
        for (String id : aeCluster) {
            if (defaultSet.contains(id)) {
                continue;
            }
            IModInfo info = loadedById.get(id);
            if (info != null) {
                others.add(new ModEntry(id, safeDisplayName(info, id), false));
            }
        }
        others.sort(Comparator.comparing(e -> e.displayName().toLowerCase(Locale.ROOT)));

        List<ModEntry> result = new ArrayList<>(defaultsFirst.size() + others.size());
        result.addAll(defaultsFirst);
        result.addAll(others);
        List<ModEntry> immutable = List.copyOf(result);
        cachedAe2Mods = immutable;
        return immutable;
    }

    /**
     * Builds the default comma-separated whitelist containing only the loaded mods among
     * {@code ae2}, {@code extendedae}, {@code extendedae_plus}, and {@code ae2cs}.
     */
    public static String buildDefaultWhitelist() {
        List<String> ids = new ArrayList<>();
        ModList modList = ModList.get();
        for (String id : DEFAULT_MOD_IDS) {
            if (modList == null ? "ae2".equals(id) : modList.isLoaded(id)) {
                ids.add(id);
            }
        }
        if (ids.isEmpty()) {
            return "ae2";
        }
        return String.join(",", ids);
    }

    /** Returns the default selected set of currently loaded mod IDs. */
    public static Set<String> getDefaultSelectedModIds() {
        Set<String> out = new LinkedHashSet<>();
        for (ModEntry entry : getAe2DependentMods()) {
            if (entry.defaultEnabled()) {
                out.add(entry.modId());
            }
        }
        return out;
    }

    /** Parses a comma/whitespace-separated whitelist string into normalized mod IDs. */
    public static Set<String> parseModIdSet(String raw) {
        Set<String> set = new LinkedHashSet<>();
        if (raw == null || raw.isBlank()) {
            return set;
        }
        for (String token : raw.split("[,;\\s]+")) {
            String trimmed = normalize(token);
            if (!trimmed.isEmpty()) {
                set.add(trimmed);
            }
        }
        return set;
    }

    private static String normalize(String id) {
        return id == null ? "" : id.trim().toLowerCase(Locale.ROOT);
    }

    private static String safeDisplayName(IModInfo info, String fallbackId) {
        String name = info.getDisplayName();
        return (name == null || name.isBlank()) ? fallbackId : name.trim();
    }
}
