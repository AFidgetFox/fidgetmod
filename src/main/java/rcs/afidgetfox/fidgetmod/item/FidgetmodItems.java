package rcs.afidgetfox.fidgetmod.item;

import com.sun.jna.platform.unix.X11;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import rcs.afidgetfox.fidgetmod.Fidgetmod;

public class FidgetmodItems {
    public static final Item PINK_GARNET = registerItem("pink_garnet", new Item(new Item.Settings()));
    public static final Item RAW_PINK_GARNET = registerItem("raw_pink_garnet", new Item(new Item.Settings()));
    public static final Item EMERALD_SWORD = registerItem("emerald_sword",
            new Item(new Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers(FidgetmodToolMaterials
                            .EMERALD,3, -2.4F))));
    public static final Item EMERALD_PICKAXE = registerItem("emerald_pickaxe",
            new Item(new Item.Settings().attributeModifiers(PickaxeItem.createAttributeModifiers(FidgetmodToolMaterials
                    .EMERALD,1, -2.8F))));
    public static final Item EMERALD_AXE = registerItem("emerald_axe",
            new Item(new Item.Settings().attributeModifiers(AxeItem.createAttributeModifiers(FidgetmodToolMaterials
                    .EMERALD,1.5f, -3.0F))));
    public static final Item EMERALD_SHOVEL = registerItem("emerald_shovel",
            new Item(new Item.Settings().attributeModifiers(ShovelItem.createAttributeModifiers(FidgetmodToolMaterials
                    .EMERALD,6, -3.2F))));
    public static final Item EMERALD_HOE = registerItem("emerald_hoe",
            new Item(new Item.Settings().attributeModifiers(HoeItem.createAttributeModifiers(FidgetmodToolMaterials
                    .EMERALD,0, -3F))));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(Fidgetmod.MOD_ID,name), item);
    }
    public static void registerModItems() {
        Fidgetmod.LOGGER.info("Registering Mod Items for " + Fidgetmod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(PINK_GARNET);
            entries.add(RAW_PINK_GARNET);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
            entries.add(EMERALD_SWORD);

        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.add(EMERALD_PICKAXE);
            entries.add(EMERALD_AXE);
            entries.add(EMERALD_SHOVEL);
            entries.add(EMERALD_HOE);
        });
    }
}
