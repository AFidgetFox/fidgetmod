package rcs.afidgetfox.fidgetmod.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import rcs.afidgetfox.fidgetmod.Fidgetmod;
import rcs.afidgetfox.fidgetmod.item.custom.MoonCheese;
import rcs.afidgetfox.fidgetmod.item.custom.ValleyMist;

public class ModItems {
    public static final Item SAPPHIRE = registerItem("sapphire", new Item(new Item.Settings()));
    public static final Item RAINBOW_CRYSTAL = registerItem("rainbow_crystal", new Item(new Item.Settings()));
    public static final Item STARLIGHT_CRYSTAL = registerItem("starlight_crystal", new Item(new Item.Settings()));
    public static final Item STARLIGHT_DUST = registerItem("starlight_dust", new Item(new Item.Settings()));
    public static final Item IRON_ROD = registerItem("iron_rod", new Item(new Item.Settings()));


    public static final Item VALLEY_MIST = registerItem("valley_mist",
            new ValleyMist(new Item.Settings().food(ModFoodComponents.VALLEY_MIST)));

    public static final Item MOON_CHEESE = registerItem("moon_cheese",
            new MoonCheese(new Item.Settings().food(ModFoodComponents.MOON_CHEESE)));

    public static final SwordItem EMERALD_SWORD = registerItem("emerald_sword",
            new SwordItem(ModToolMaterials.EMERALD, new Item.Settings()
                    .attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterials
                            .EMERALD, 3, -2.4F))));

    public static final PickaxeItem EMERALD_PICKAXE = registerItem("emerald_pickaxe",
            new PickaxeItem(ModToolMaterials.EMERALD, new Item.Settings()
                    .attributeModifiers(PickaxeItem.createAttributeModifiers(ModToolMaterials
                            .EMERALD, 1.0F, -2.8F))));

    public static final AxeItem EMERALD_AXE = registerItem("emerald_axe",
            new AxeItem(ModToolMaterials.EMERALD, new Item.Settings()
                    .attributeModifiers(AxeItem.createAttributeModifiers(ModToolMaterials
                            .EMERALD, 5.0F, -3.0F))));

    public static final ShovelItem EMERALD_SHOVEL = registerItem("emerald_shovel",
            new ShovelItem(ModToolMaterials.EMERALD, new Item.Settings()
                    .attributeModifiers(ShovelItem.createAttributeModifiers(ModToolMaterials
                            .EMERALD, 1.5F, -3.0F))));

    public static final HoeItem EMERALD_HOE = registerItem("emerald_hoe",
            new HoeItem(ModToolMaterials.EMERALD, new Item.Settings()
                    .attributeModifiers(HoeItem.createAttributeModifiers(ModToolMaterials
                            .EMERALD, -3.0F, 0.0F))));


    public static final SwordItem OVERCHARGED_EMERALD_SWORD = registerItem("overcharged_emerald_sword",
            new SwordItem(ModToolMaterials.EMERALD, new Item.Settings()
                    .attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterials
                            .EMERALD, 3, -2.4F))));

    public static final PickaxeItem OVERCHARGED_EMERALD_PICKAXE = registerItem("overcharged_emerald_pickaxe",
            new PickaxeItem(ModToolMaterials.EMERALD, new Item.Settings()
                    .attributeModifiers(PickaxeItem.createAttributeModifiers(ModToolMaterials
                            .EMERALD, 1.0F, -2.8F))));

    public static final AxeItem OVERCHARGED_EMERALD_AXE = registerItem("overcharged_emerald_axe",
            new AxeItem(ModToolMaterials.EMERALD, new Item.Settings()
                    .attributeModifiers(AxeItem.createAttributeModifiers(ModToolMaterials
                            .EMERALD, 5.0F, -3.0F))));

    public static final ShovelItem OVERCHARGED_EMERALD_SHOVEL = registerItem("overcharged_emerald_shovel",
            new ShovelItem(ModToolMaterials.EMERALD, new Item.Settings()
                    .attributeModifiers(ShovelItem.createAttributeModifiers(ModToolMaterials
                            .EMERALD, 1.5F, -3.0F))));

    public static final HoeItem OVERCHARGED_EMERALD_HOE = registerItem("overcharged_emerald_hoe",
            new HoeItem(ModToolMaterials.EMERALD, new Item.Settings()
                    .attributeModifiers(HoeItem.createAttributeModifiers(ModToolMaterials
                            .EMERALD, -3.0F, 0.0F))));

    private static <T extends Item> T registerItem(String name, T item) {
        return Registry.register(Registries.ITEM, Identifier.of(Fidgetmod.MOD_ID, name), item);
    }
    public static void registerModItems() {
        Fidgetmod.LOGGER.info("Registering Mod Items for " + Fidgetmod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {
           entries.addAfter(Items.HONEY_BOTTLE, VALLEY_MIST, MOON_CHEESE);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.addAfter(Items.STICK, IRON_ROD);
            entries.addAfter(Items.DIAMOND, SAPPHIRE, RAINBOW_CRYSTAL);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
            entries.addAfter(Items.NETHERITE_SWORD, EMERALD_SWORD, OVERCHARGED_EMERALD_SWORD);
            entries.addAfter(Items.NETHERITE_AXE, EMERALD_AXE, OVERCHARGED_EMERALD_AXE);

        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.addAfter(Items.NETHERITE_HOE,

                    EMERALD_PICKAXE,
                    EMERALD_AXE,
                    EMERALD_SHOVEL,
                    EMERALD_HOE,

                    OVERCHARGED_EMERALD_PICKAXE,
                    OVERCHARGED_EMERALD_AXE,
                    OVERCHARGED_EMERALD_SHOVEL,
                    OVERCHARGED_EMERALD_HOE

            );

        });
    }

}
