package rcs.afidgetfox.fidgetmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;
import rcs.afidgetfox.fidgetmod.block.ModBlocks;
import rcs.afidgetfox.fidgetmod.util.ModTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public ModBlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }
    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE)
                .add(ModBlocks.SAPPHIRE_BLOCK)
                .add(ModBlocks.EMERALD_OVERCHARGER)
                .add(ModBlocks.DEPLETED_EMERALD_OVERCHARGER)
                .add(ModBlocks.DRIED_MOON_CHEESE_BLOCK);

        getOrCreateTagBuilder(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.DRIED_MOON_CHEESE_BLOCK)
                .add(ModBlocks.MOON_ROCK);

        getOrCreateTagBuilder(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.SAPPHIRE_BLOCK)
                .add(ModBlocks.EMERALD_OVERCHARGER)
                .add(ModBlocks.DEPLETED_EMERALD_OVERCHARGER);

        getOrCreateTagBuilder(ModTags.Blocks.NEEDS_EMERALD_TOOL)
                .forceAddTag(BlockTags.NEEDS_IRON_TOOL);

        getOrCreateTagBuilder(ModTags.Blocks.NEEDS_OVERCHARGED_EMERALD_TOOL)
                .forceAddTag(BlockTags.NEEDS_DIAMOND_TOOL);
    }
}
