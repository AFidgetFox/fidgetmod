package rcs.afidgetfox.fidgetmod.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import rcs.afidgetfox.fidgetmod.Fidgetmod;
import rcs.afidgetfox.fidgetmod.block.ModBlocks;

public class FidgetmodItemGroups {
    public static final ItemGroup FIDGETMOD_ITEMS_GROUP = Registry.register(
            Registries.ITEM_GROUP,
            Identifier.of(Fidgetmod.MOD_ID, "fidgetmod_items"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(FidgetmodItems.PINK_GARNET))
                    .displayName(Text.translatable("itemgroup.fidgetmod.fidgetmod_items"))
                    .entries((displayContext, entries) -> {
                        entries.add(FidgetmodItems.PINK_GARNET);
                        entries.add(FidgetmodItems.RAW_PINK_GARNET);
                        entries.add(FidgetmodItems.EMERALD_SWORD);
                        entries.add(FidgetmodItems.EMERALD_PICKAXE);
                        entries.add(FidgetmodItems.EMERALD_AXE);
                        entries.add(FidgetmodItems.EMERALD_SHOVEL);
                        entries.add(FidgetmodItems.EMERALD_HOE);
                    }).build());

    public static final ItemGroup FIDGETMOD_BLOCKS_GROUP = Registry.register(
            Registries.ITEM_GROUP,
            Identifier.of(Fidgetmod.MOD_ID, "fidgetmod_blocks"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ModBlocks.PINK_GARNET_BLOCK))
                    .displayName(Text.translatable("itemgroup.fidgetmod.fidgetmod_blocks"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModBlocks.PINK_GARNET_BLOCK);
                        entries.add(ModBlocks.RAW_PINK_GARNET_BLOCK);
                    }).build());


    public static void registerItemGroups() {
        Fidgetmod.LOGGER.info("Registering Item Groups for " + Fidgetmod.MOD_ID);
    }
}
