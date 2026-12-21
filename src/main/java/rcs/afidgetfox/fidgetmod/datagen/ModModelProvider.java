package rcs.afidgetfox.fidgetmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.block.Block;
import net.minecraft.data.client.*;
import net.minecraft.util.Identifier;
import rcs.afidgetfox.fidgetmod.block.ModBlocks;
import rcs.afidgetfox.fidgetmod.item.ModItems;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator gen) {
        BlockStateModelGenerator.BlockTexturePool fidgetmodPool =
                gen.registerCubeAllModelTexturePool(ModBlocks.SAPPHIRE_BLOCK);
                gen.registerCubeAllModelTexturePool(ModBlocks.MOON_CHEESE_BLOCK);
                gen.registerCubeAllModelTexturePool(ModBlocks.DRIED_MOON_CHEESE_BLOCK);
                gen.registerCubeAllModelTexturePool(ModBlocks.MOON_ROCK);


        Block energizerCoreBlock = ModBlocks.EMERALD_OVERCHARGER;
        Identifier energizerCoreModel = TexturedModel.ORIENTABLE.upload(energizerCoreBlock, gen.modelCollector);
        gen.blockStateCollector.accept(
                VariantsBlockStateSupplier.create(energizerCoreBlock,
                                BlockStateVariant.create().put(VariantSettings.MODEL, energizerCoreModel))
                        .coordinate(BlockStateModelGenerator.createNorthDefaultHorizontalRotationStates())
        );
        Block depletedEnergizerBlock = ModBlocks.DEPLETED_EMERALD_OVERCHARGER;
        Identifier depletedEnergizerModel = TexturedModel.ORIENTABLE.upload(depletedEnergizerBlock, gen.modelCollector);
        gen.blockStateCollector.accept(
                VariantsBlockStateSupplier.create(depletedEnergizerBlock,
                                BlockStateVariant.create().put(VariantSettings.MODEL, depletedEnergizerModel))
                        .coordinate(BlockStateModelGenerator.createNorthDefaultHorizontalRotationStates())
        );
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.SAPPHIRE, Models.GENERATED);
        itemModelGenerator.register(ModItems.RAINBOW_CRYSTAL, Models.GENERATED);
        itemModelGenerator.register(ModItems.STARLIGHT_CRYSTAL, Models.GENERATED);
        itemModelGenerator.register(ModItems.STARLIGHT_DUST, Models.GENERATED);
        itemModelGenerator.register(ModItems.IRON_ROD, Models.HANDHELD);

        itemModelGenerator.register(ModItems.VALLEY_MIST, Models.GENERATED);
        itemModelGenerator.register(ModItems.MOON_CHEESE, Models.GENERATED);

        itemModelGenerator.register(ModItems.EMERALD_SWORD, Models.HANDHELD);
        itemModelGenerator.register(ModItems.EMERALD_PICKAXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.EMERALD_AXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.EMERALD_SHOVEL, Models.HANDHELD);
        itemModelGenerator.register(ModItems.EMERALD_HOE, Models.HANDHELD);

        itemModelGenerator.register(ModItems.OVERCHARGED_EMERALD_SWORD, Models.HANDHELD);
        itemModelGenerator.register(ModItems.OVERCHARGED_EMERALD_PICKAXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.OVERCHARGED_EMERALD_AXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.OVERCHARGED_EMERALD_SHOVEL, Models.HANDHELD);
        itemModelGenerator.register(ModItems.OVERCHARGED_EMERALD_HOE, Models.HANDHELD);


    }
}
