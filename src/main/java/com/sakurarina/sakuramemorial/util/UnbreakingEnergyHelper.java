package com.sakurarina.sakuramemorial.util;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

/**
 * Shared AE-power discount formula for the Unbreaking enchantment across all powered tools and weapons:
 * reduces each AE draw deterministically by {@code 10%} per level, capped at {@code 80%} maximum reduction
 * (Unbreaking VIII+).
 */
public final class UnbreakingEnergyHelper {

    public static final double REDUCTION_PER_LEVEL = 0.10;
    public static final double MAX_REDUCTION = 0.80;

    private UnbreakingEnergyHelper() {
    }

    public static int getUnbreakingLevel(ItemStack stack, @Nullable Level level) {
        if (stack.isEmpty() || level == null) {
            return 0;
        }
        try {
            Holder<Enchantment> unbreaking = level.registryAccess()
                    .lookupOrThrow(Registries.ENCHANTMENT)
                    .getOrThrow(Enchantments.UNBREAKING);
            return stack.getEnchantmentLevel(unbreaking);
        } catch (Exception ignored) {
            return 0;
        }
    }

    public static double applyDiscount(ItemStack stack, @Nullable Level level, double baseCost) {
        if (baseCost <= 0.0) {
            return 0.0;
        }
        int unbreakingLevel = getUnbreakingLevel(stack, level);
        if (unbreakingLevel <= 0) {
            return baseCost;
        }
        double reduction = Math.min(MAX_REDUCTION, unbreakingLevel * REDUCTION_PER_LEVEL);
        return baseCost * (1.0 - reduction);
    }
}
