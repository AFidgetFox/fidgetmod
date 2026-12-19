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

public class ModItemGroups {
    public static final ItemGroup FIDGETMOD_ITEMS_GROUP = Registry.register(
            Registries.ITEM_GROUP,
            Identifier.of(Fidgetmod.MOD_ID, "fidgetmod_items"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ModItems.OVERCHARGED_EMERALD_SWORD))
                    .displayName(Text.translatable("itemgroup.fidgetmod.fidgetmod_items"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.IRON_ROD);
                        entries.add(ModItems.SAPPHIRE);
                        entries.add(ModItems.RAINBOW_CRYSTAL);
                        entries.add(ModItems.STARLIGHT_CRYSTAL);
                        entries.add(ModItems.STARLIGHT_DUST);

                        entries.add(ModItems.VALLEY_MIST);

                        entries.add(ModItems.EMERALD_SWORD);
                        entries.add(ModItems.EMERALD_PICKAXE);
                        entries.add(ModItems.EMERALD_AXE);
                        entries.add(ModItems.EMERALD_SHOVEL);
                        entries.add(ModItems.EMERALD_HOE);

                        entries.add(ModItems.OVERCHARGED_EMERALD_SWORD);
                        entries.add(ModItems.OVERCHARGED_EMERALD_PICKAXE);
                        entries.add(ModItems.OVERCHARGED_EMERALD_AXE);
                        entries.add(ModItems.OVERCHARGED_EMERALD_SHOVEL);
                        entries.add(ModItems.OVERCHARGED_EMERALD_HOE);
                    }).build());

    public static final ItemGroup FIDGETMOD_BLOCKS_GROUP = Registry.register(
            Registries.ITEM_GROUP,
            Identifier.of(Fidgetmod.MOD_ID, "fidgetmod_blocks"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ModBlocks.SAPPHIRE_BLOCK))
                    .displayName(Text.translatable("itemgroup.fidgetmod.fidgetmod_blocks"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModBlocks.SAPPHIRE_BLOCK);
                        entries.add(ModBlocks.EMERALD_OVERCHARGER);
                        entries.add(ModBlocks.DEPLETED_EMERALD_OVERCHARGER);
                    }).build());


    public static void registerItemGroups() {
        Fidgetmod.LOGGER.info("Registering Item Groups for " + Fidgetmod.MOD_ID);
    }
}
