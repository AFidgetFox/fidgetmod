package rcs.afidgetfox.fidgetmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;
import rcs.afidgetfox.fidgetmod.block.ModBlocks;
import rcs.afidgetfox.fidgetmod.item.ModItems;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate(RecipeExporter exporter) {

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.IRON_ROD)
                .pattern("i")
                .pattern("i")
                .input('i', Items.IRON_INGOT).criterion(hasItem(Items.IRON_INGOT), conditionsFromItem(Items.IRON_INGOT))
                .offerTo(exporter);



        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModItems.EMERALD_SWORD)
                .pattern("E")
                .pattern("E")
                .pattern("i")
                .input('E', Items.EMERALD).criterion(hasItem(Items.EMERALD), conditionsFromItem(Items.EMERALD))
                .input('i', ModItems.IRON_ROD).criterion(hasItem(ModItems.IRON_ROD), conditionsFromItem(ModItems.IRON_ROD))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModItems.EMERALD_PICKAXE)
                .pattern("EEE")
                .pattern(" i ")
                .pattern(" i ")
                .input('E', Items.EMERALD).criterion(hasItem(Items.EMERALD), conditionsFromItem(Items.EMERALD))
                .input('i', ModItems.IRON_ROD).criterion(hasItem(ModItems.IRON_ROD), conditionsFromItem(ModItems.IRON_ROD))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModItems.EMERALD_AXE)
                .pattern("EE")
                .pattern("Ei")
                .pattern(" i")
                .input('E', Items.EMERALD).criterion(hasItem(Items.EMERALD), conditionsFromItem(Items.EMERALD))
                .input('i', ModItems.IRON_ROD).criterion(hasItem(ModItems.IRON_ROD), conditionsFromItem(ModItems.IRON_ROD))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModItems.EMERALD_SHOVEL)
                .pattern("E")
                .pattern("i")
                .pattern("i")
                .input('E', Items.EMERALD).criterion(hasItem(Items.EMERALD), conditionsFromItem(Items.EMERALD))
                .input('i', ModItems.IRON_ROD).criterion(hasItem(ModItems.IRON_ROD), conditionsFromItem(ModItems.IRON_ROD))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModItems.EMERALD_HOE)
                .pattern("EE ")
                .pattern(" i ")
                .pattern(" i ")
                .input('E', Items.EMERALD).criterion(hasItem(Items.EMERALD), conditionsFromItem(Items.EMERALD))
                .input('i', ModItems.IRON_ROD).criterion(hasItem(ModItems.IRON_ROD), conditionsFromItem(ModItems.IRON_ROD))
                .offerTo(exporter);



        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.RAW_PINK_GARNET_BLOCK)
                .pattern("RRR")
                .pattern("RRR")
                .pattern("RRR")
                .input('R', ModItems.RAW_PINK_GARNET)
                .criterion(hasItem(ModItems.RAW_PINK_GARNET), conditionsFromItem(ModItems.RAW_PINK_GARNET))
                .offerTo(exporter);

        List<ItemConvertible> PINK_GARNET_SMELTABLES = List.of(ModItems.RAW_PINK_GARNET);

        offerSmelting(exporter, PINK_GARNET_SMELTABLES, RecipeCategory.MISC, ModItems.PINK_GARNET, 0.25f, 200, "pink_garnet");
        offerBlasting(exporter, PINK_GARNET_SMELTABLES, RecipeCategory.MISC, ModItems.PINK_GARNET, 0.25f, 100, "pink_garnet");
    }

}
