package rcs.afidgetfox.fidgetmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;
import rcs.afidgetfox.fidgetmod.block.ModBlocks;
import rcs.afidgetfox.fidgetmod.item.ModItems;

import java.awt.*;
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
                .offerTo(exporter,"iron_rod");



        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModItems.EMERALD_SWORD)
                .pattern("E")
                .pattern("E")
                .pattern("i")
                .input('E', Items.EMERALD).criterion(hasItem(Items.EMERALD), conditionsFromItem(Items.EMERALD))
                .input('i', ModItems.IRON_ROD).criterion(hasItem(ModItems.IRON_ROD), conditionsFromItem(ModItems.IRON_ROD))
                .offerTo(exporter,"emerald_sword");

        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModItems.EMERALD_PICKAXE)
                .pattern("EEE")
                .pattern(" i ")
                .pattern(" i ")
                .input('E', Items.EMERALD).criterion(hasItem(Items.EMERALD), conditionsFromItem(Items.EMERALD))
                .input('i', ModItems.IRON_ROD).criterion(hasItem(ModItems.IRON_ROD), conditionsFromItem(ModItems.IRON_ROD))
                .offerTo(exporter,"emerald_pickaxe");

        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModItems.EMERALD_AXE)
                .pattern("EE")
                .pattern("Ei")
                .pattern(" i")
                .input('E', Items.EMERALD).criterion(hasItem(Items.EMERALD), conditionsFromItem(Items.EMERALD))
                .input('i', ModItems.IRON_ROD).criterion(hasItem(ModItems.IRON_ROD), conditionsFromItem(ModItems.IRON_ROD))
                .offerTo(exporter,"emerald_axe");

        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModItems.EMERALD_SHOVEL)
                .pattern("E")
                .pattern("i")
                .pattern("i")
                .input('E', Items.EMERALD).criterion(hasItem(Items.EMERALD), conditionsFromItem(Items.EMERALD))
                .input('i', ModItems.IRON_ROD).criterion(hasItem(ModItems.IRON_ROD), conditionsFromItem(ModItems.IRON_ROD))
                .offerTo(exporter,"emerald_shovel");

        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModItems.EMERALD_HOE)
                .pattern("EE ")
                .pattern(" i ")
                .pattern(" i ")
                .input('E', Items.EMERALD).criterion(hasItem(Items.EMERALD), conditionsFromItem(Items.EMERALD))
                .input('i', ModItems.IRON_ROD).criterion(hasItem(ModItems.IRON_ROD), conditionsFromItem(ModItems.IRON_ROD))
                .offerTo(exporter,"emerald_hoe");



        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.SAPPHIRE_BLOCK)
                .pattern("RRR")
                .pattern("RRR")
                .pattern("RRR")
                .input('R', ModItems.SAPPHIRE)
                .criterion(hasItem(ModItems.SAPPHIRE), conditionsFromItem(ModItems.SAPPHIRE))
                .offerTo(exporter,"sapphire_block_from_sapphires");



        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.STARLIGHT_CRYSTAL)
                .pattern("SSS")
                .pattern("SSS")
                .pattern("SSS")
                .input('S', ModItems.STARLIGHT_DUST)
                .criterion(hasItem(ModItems.STARLIGHT_DUST), conditionsFromItem(ModItems.STARLIGHT_DUST))
                .offerTo(exporter, "starlight_crystal_from_dust");

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.STARLIGHT_DUST, 9)
                .input(ModItems.STARLIGHT_CRYSTAL)
                .criterion(hasItem(ModItems.STARLIGHT_CRYSTAL), conditionsFromItem(ModItems.STARLIGHT_CRYSTAL))
                .offerTo(exporter,"starlight_dust_from_crystal");

        /*List<ItemConvertible> PINK_GARNET_SMELTABLES = List.of(ModItems.RAW_PINK_GARNET);

        offerSmelting(exporter, PINK_GARNET_SMELTABLES, RecipeCategory.MISC, ModItems.PINK_GARNET, 0.25f, 200, "pink_garnet");
        offerBlasting(exporter, PINK_GARNET_SMELTABLES, RecipeCategory.MISC, ModItems.PINK_GARNET, 0.25f, 100, "pink_garnet");*/
    }

}
