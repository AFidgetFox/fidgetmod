package rcs.afidgetfox.fidgetmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;
import rcs.afidgetfox.fidgetmod.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture){
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {

        getOrCreateTagBuilder(ItemTags.SWORDS).add(ModItems.EMERALD_SWORD);
        getOrCreateTagBuilder(ItemTags.PICKAXES).add(ModItems.EMERALD_PICKAXE);
        getOrCreateTagBuilder(ItemTags.AXES).add(ModItems.EMERALD_AXE);
        getOrCreateTagBuilder(ItemTags.SHOVELS).add(ModItems.EMERALD_SHOVEL);
        getOrCreateTagBuilder(ItemTags.HOES).add(ModItems.EMERALD_HOE);

        getOrCreateTagBuilder(ItemTags.SWORDS).add(ModItems.OVERCHARGED_EMERALD_SWORD);
        getOrCreateTagBuilder(ItemTags.PICKAXES).add(ModItems.OVERCHARGED_EMERALD_PICKAXE);
        getOrCreateTagBuilder(ItemTags.AXES).add(ModItems.OVERCHARGED_EMERALD_AXE);
        getOrCreateTagBuilder(ItemTags.SHOVELS).add(ModItems.OVERCHARGED_EMERALD_SHOVEL);
        getOrCreateTagBuilder(ItemTags.HOES).add(ModItems.OVERCHARGED_EMERALD_HOE);
    }
}
