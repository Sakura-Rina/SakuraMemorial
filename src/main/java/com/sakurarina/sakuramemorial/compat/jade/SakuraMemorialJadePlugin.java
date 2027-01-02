package com.sakurarina.sakuramemorial.compat.jade;

import com.sakurarina.sakuramemorial.SakuraMemorial;
import com.sakurarina.sakuramemorial.block.SakuraEnergyCellBlock;
import com.sakurarina.sakuramemorial.block.SakuraMachineBlock;
import com.sakurarina.sakuramemorial.block.SakuraMemorialDriveBlock;
import com.sakurarina.sakuramemorial.block.StructureProtectedBlock;
import com.sakurarina.sakuramemorial.block.entity.SakuraEnergyCellBlockEntity;
import com.sakurarina.sakuramemorial.block.entity.SakuraMachineBlockEntity;
import com.sakurarina.sakuramemorial.block.entity.SakuraMemorialDriveBlockEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.JadeIds;
import snownee.jade.api.WailaPlugin;
import snownee.jade.api.theme.IThemeHelper;
import com.sakurarina.sakuramemorial.block.AstralSpireControllerBlock;
import com.sakurarina.sakuramemorial.block.AstralSpireEnergyCellBlock;
import com.sakurarina.sakuramemorial.block.AstralSpireUnitBlock;
import com.sakurarina.sakuramemorial.block.MnemosyneAthenaeumCoreBlock;
import com.sakurarina.sakuramemorial.block.MnemosyneAthenaeumUnitBlock;
import com.sakurarina.sakuramemorial.block.MnemosyneNodeBlock;
import com.sakurarina.sakuramemorial.block.PermafrostPantheonControllerBlock;
import com.sakurarina.sakuramemorial.block.PermafrostPantheonUnitBlock;
import com.sakurarina.sakuramemorial.block.SakuraMemorialInterfaceBlock;
import com.sakurarina.sakuramemorial.block.SakuraMemorialPatternProviderBlock;
import com.sakurarina.sakuramemorial.block.SakuraWonderlandCoreBlock;
import com.sakurarina.sakuramemorial.block.SakuraWonderlandUnitBlock;
import com.sakurarina.sakuramemorial.block.SomniumPlanisphereControllerBlock;
import com.sakurarina.sakuramemorial.block.SomniumPlanisphereUnitBlock;
import com.sakurarina.sakuramemorial.block.entity.AstralSpireControllerBlockEntity;
import com.sakurarina.sakuramemorial.block.entity.AstralSpireEnergyCellBlockEntity;
import com.sakurarina.sakuramemorial.block.entity.AstralSpireUnitBlockEntity;
import com.sakurarina.sakuramemorial.block.entity.MnemosyneAthenaeumCoreBlockEntity;
import com.sakurarina.sakuramemorial.block.entity.MnemosyneAthenaeumUnitBlockEntity;
import com.sakurarina.sakuramemorial.block.entity.MnemosyneNodeBlockEntity;
import com.sakurarina.sakuramemorial.block.entity.PermafrostPantheonControllerBlockEntity;
import com.sakurarina.sakuramemorial.block.entity.PermafrostPantheonUnitBlockEntity;
import com.sakurarina.sakuramemorial.block.entity.SakuraMemorialInterfaceBlockEntity;
import com.sakurarina.sakuramemorial.block.entity.SakuraMemorialPatternProviderBlockEntity;
import com.sakurarina.sakuramemorial.block.entity.SakuraWonderlandCoreBlockEntity;
import com.sakurarina.sakuramemorial.block.entity.SakuraWonderlandUnitBlockEntity;
import com.sakurarina.sakuramemorial.block.entity.SomniumPlanisphereControllerBlockEntity;
import com.sakurarina.sakuramemorial.block.entity.SomniumPlanisphereUnitBlockEntity;

/**
 * Isolated Jade plugin. Only discovered and loaded by Jade when Jade is installed.
 */
@WailaPlugin
public class SakuraMemorialJadePlugin implements IWailaPlugin {

    @Override
    public void register(IWailaCommonRegistration registration) {
        registration.registerBlockDataProvider(SakuraMachineJadeProvider.INSTANCE, SakuraMachineBlockEntity.class);
        registration.registerEnergyStorage(SakuraMachineJadeEnergyProvider.INSTANCE, SakuraMachineBlockEntity.class);
        registration.registerBlockDataProvider(SakuraDriveJadeProvider.INSTANCE, SakuraMemorialDriveBlockEntity.class);
        registration.registerBlockDataProvider(SakuraPatternProviderJadeProvider.INSTANCE,
                SakuraMemorialPatternProviderBlockEntity.class);
        registration.registerBlockDataProvider(SakuraInterfaceJadeProvider.INSTANCE,
                SakuraMemorialInterfaceBlockEntity.class);
        registration.registerBlockDataProvider(SakuraEnergyCellJadeProvider.INSTANCE, SakuraEnergyCellBlockEntity.class);
        registration.registerBlockDataProvider(AstralSpireJadeProvider.INSTANCE,
                AstralSpireControllerBlockEntity.class);
        registration.registerBlockDataProvider(AstralSpireJadeProvider.INSTANCE,
                AstralSpireUnitBlockEntity.class);
        registration.registerBlockDataProvider(AstralSpireJadeProvider.INSTANCE,
                AstralSpireEnergyCellBlockEntity.class);
        registration.registerBlockDataProvider(PermafrostPantheonJadeProvider.INSTANCE,
                PermafrostPantheonControllerBlockEntity.class);
        registration.registerBlockDataProvider(PermafrostPantheonJadeProvider.INSTANCE,
                PermafrostPantheonUnitBlockEntity.class);
        registration.registerBlockDataProvider(SomniumPlanisphereJadeProvider.INSTANCE,
                SomniumPlanisphereControllerBlockEntity.class);
        registration.registerBlockDataProvider(SomniumPlanisphereJadeProvider.INSTANCE,
                SomniumPlanisphereUnitBlockEntity.class);
        registration.registerBlockDataProvider(SakuraWonderlandJadeProvider.INSTANCE,
                SakuraWonderlandCoreBlockEntity.class);
        registration.registerBlockDataProvider(SakuraWonderlandJadeProvider.INSTANCE,
                SakuraWonderlandUnitBlockEntity.class);
        registration.registerBlockDataProvider(MnemosyneJadeProvider.INSTANCE,
                MnemosyneAthenaeumCoreBlockEntity.class);
        registration.registerBlockDataProvider(MnemosyneJadeProvider.INSTANCE,
                MnemosyneAthenaeumUnitBlockEntity.class);
        registration.registerBlockDataProvider(MnemosyneJadeProvider.INSTANCE,
                MnemosyneNodeBlockEntity.class);
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerBlockComponent(SakuraMachineJadeProvider.INSTANCE, SakuraMachineBlock.class);
        registration.registerBlockComponent(SakuraMachineJadeEnergyProvider.NativeBarPreserver.INSTANCE, SakuraMachineBlock.class);
        registration.registerEnergyStorageClient(SakuraMachineJadeEnergyProvider.INSTANCE);
        registration.registerBlockComponent(SakuraDriveJadeProvider.INSTANCE, SakuraMemorialDriveBlock.class);
        registration.registerBlockComponent(SakuraPatternProviderJadeProvider.INSTANCE,
                SakuraMemorialPatternProviderBlock.class);
        registration.registerBlockComponent(SakuraInterfaceJadeProvider.INSTANCE,
                SakuraMemorialInterfaceBlock.class);
        registration.registerBlockComponent(SakuraEnergyCellJadeProvider.INSTANCE, SakuraEnergyCellBlock.class);
        registration.registerBlockComponent(StructureProtectedJadeProvider.INSTANCE, StructureProtectedBlock.class);
        registration.registerBlockComponent(AstralSpireJadeProvider.INSTANCE,
                AstralSpireControllerBlock.class);
        registration.registerBlockComponent(AstralSpireJadeProvider.INSTANCE,
                AstralSpireUnitBlock.class);
        registration.registerBlockComponent(AstralSpireJadeProvider.INSTANCE,
                AstralSpireEnergyCellBlock.class);
        registration.registerBlockComponent(PermafrostPantheonJadeProvider.INSTANCE,
                PermafrostPantheonControllerBlock.class);
        registration.registerBlockComponent(PermafrostPantheonJadeProvider.INSTANCE,
                PermafrostPantheonUnitBlock.class);
        registration.registerBlockComponent(SomniumPlanisphereJadeProvider.INSTANCE,
                SomniumPlanisphereControllerBlock.class);
        registration.registerBlockComponent(SomniumPlanisphereJadeProvider.INSTANCE,
                SomniumPlanisphereUnitBlock.class);
        registration.registerBlockComponent(SakuraWonderlandJadeProvider.INSTANCE,
                SakuraWonderlandCoreBlock.class);
        registration.registerBlockComponent(SakuraWonderlandJadeProvider.INSTANCE,
                SakuraWonderlandUnitBlock.class);
        registration.registerBlockComponent(MnemosyneJadeProvider.INSTANCE,
                MnemosyneAthenaeumCoreBlock.class);
        registration.registerBlockComponent(MnemosyneJadeProvider.INSTANCE,
                MnemosyneAthenaeumUnitBlock.class);
        registration.registerBlockComponent(MnemosyneJadeProvider.INSTANCE,
                MnemosyneNodeBlock.class);

        registration.addItemModNameCallback(stack -> {
            if (!stack.isEmpty()) {
                ResourceLocation id = BuiltInRegistries.ITEM.getKey(stack.getItem());
                if (SakuraMemorial.MOD_ID.equals(id.getNamespace())) {
                    return Component.translatable("sakuramemorial.mod_name").getString();
                }
            }
            return null;
        });

        registration.addTooltipCollectedCallback((box, accessor) -> {
            if (accessor instanceof BlockAccessor blockAccessor) {
                ResourceLocation blockId = BuiltInRegistries.BLOCK.getKey(blockAccessor.getBlock());
                if (SakuraMemorial.MOD_ID.equals(blockId.getNamespace())) {
                    box.getTooltip().replace(
                            JadeIds.CORE_MOD_NAME,
                            IThemeHelper.get().modName(Component.translatable("sakuramemorial.mod_name"))
                    );
                }
            } else if (accessor instanceof EntityAccessor entityAccessor) {
                ResourceLocation entityId = BuiltInRegistries.ENTITY_TYPE.getKey(entityAccessor.getEntity().getType());
                if (SakuraMemorial.MOD_ID.equals(entityId.getNamespace())) {
                    box.getTooltip().replace(
                            JadeIds.CORE_MOD_NAME,
                            IThemeHelper.get().modName(Component.translatable("sakuramemorial.mod_name"))
                    );
                }
            }
        });
    }
}
