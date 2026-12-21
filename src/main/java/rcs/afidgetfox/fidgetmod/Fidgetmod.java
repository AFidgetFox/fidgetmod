package rcs.afidgetfox.fidgetmod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import rcs.afidgetfox.fidgetmod.block.ModBlocks;
import rcs.afidgetfox.fidgetmod.item.ModItemGroups;
import rcs.afidgetfox.fidgetmod.item.ModItems;

public class Fidgetmod implements ModInitializer {
	public static final String MOD_ID = "fidgetmod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItemGroups.registerItemGroups();
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();

		FuelRegistry.INSTANCE.add(ModItems.STARLIGHT_CRYSTAL,30000);
		FuelRegistry.INSTANCE.add(ModItems.STARLIGHT_DUST,33333);
	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}
