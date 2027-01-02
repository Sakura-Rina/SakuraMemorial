package com.sakurarina.sakuramemorial.mixin;

import com.sakurarina.sakuramemorial.item.MemorialRiuriArmorItem;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.SmithingRecipeInput;
import net.minecraft.world.item.crafting.SmithingTrimRecipe;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Prevents the fully-transparent Memorial Riuri Armor set from accepting armor trims
 * via Smithing Table trim recipes while preserving standard armor tags and enchantability.
 */
@Mixin(SmithingTrimRecipe.class)
public final class SmithingTrimRecipeMixin {

    @Inject(method = "isBaseIngredient", at = @At("HEAD"), cancellable = true)
    private void sakuramemorial$blockRiuriArmorTrimBase(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (!stack.isEmpty() && stack.getItem() instanceof MemorialRiuriArmorItem) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "matches(Lnet/minecraft/world/item/crafting/SmithingRecipeInput;Lnet/minecraft/world/level/Level;)Z",
            at = @At("HEAD"), cancellable = true)
    private void sakuramemorial$blockRiuriArmorTrimMatches(
            SmithingRecipeInput input, Level level, CallbackInfoReturnable<Boolean> cir
    ) {
        if (!input.base().isEmpty() && input.base().getItem() instanceof MemorialRiuriArmorItem) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "assemble(Lnet/minecraft/world/item/crafting/SmithingRecipeInput;Lnet/minecraft/core/HolderLookup$Provider;)Lnet/minecraft/world/item/ItemStack;",
            at = @At("HEAD"), cancellable = true)
    private void sakuramemorial$blockRiuriArmorTrimAssemble(
            SmithingRecipeInput input, HolderLookup.Provider registries, CallbackInfoReturnable<ItemStack> cir
    ) {
        if (!input.base().isEmpty() && input.base().getItem() instanceof MemorialRiuriArmorItem) {
            cir.setReturnValue(ItemStack.EMPTY);
        }
    }
}
