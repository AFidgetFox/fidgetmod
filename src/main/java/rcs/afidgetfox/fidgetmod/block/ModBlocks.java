package rcs.afidgetfox.fidgetmod.block;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import rcs.afidgetfox.fidgetmod.Fidgetmod;
import rcs.afidgetfox.fidgetmod.block.custom.DepletedEnergizerCore;
import rcs.afidgetfox.fidgetmod.block.custom.EnergizerCore;

public class ModBlocks {

    public static final Block SAPPHIRE_BLOCK = registerBlock("sapphire_block",
            new Block(AbstractBlock.Settings.create()
                    .strength(4f)
                    .requiresTool()
                    .sounds(BlockSoundGroup.STONE)
            ));
    public static final Block DEPLETED_EMERALD_OVERCHARGER = registerBlock("depleted_emerald_overcharger",
            new DepletedEnergizerCore(AbstractBlock.Settings.create()
                    .strength(4f)
                    .requiresTool()
                    .sounds(BlockSoundGroup.AMETHYST_BLOCK)
            ));
    public static final Block EMERALD_OVERCHARGER = registerBlock("emerald_overcharger",
            new EnergizerCore(AbstractBlock.Settings.create()
                    .strength(4f)
                    .requiresTool()
                    .sounds(BlockSoundGroup.AMETHYST_BLOCK)

                    ));

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(Fidgetmod.MOD_ID, name), block);
    }

    private static void registerBlockItem(String name, Block block){
        Registry.register(Registries.ITEM, Identifier.of(Fidgetmod.MOD_ID, name), new BlockItem(block, new Item.Settings()));
    }

    public static void registerModBlocks(){
        Fidgetmod.LOGGER.info("Registering Mod Blocks for " + Fidgetmod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
            entries.add(ModBlocks.SAPPHIRE_BLOCK);

        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> {
            entries.add(ModBlocks.EMERALD_OVERCHARGER);
            /*entries.add(ModBlocks.DEPLETED_ENERGIZER_CORE);*/

        });

    }
}
