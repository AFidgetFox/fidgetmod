package rcs.afidgetfox.fidgetmod;

import net.fabricmc.api.ModInitializer;
import net.minecraft.util.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import rcs.afidgetfox.fidgetmod.block.ModBlocks;
import rcs.afidgetfox.fidgetmod.item.FidgetmodItemGroups;
import rcs.afidgetfox.fidgetmod.item.FidgetmodItems;

public class Fidgetmod implements ModInitializer {
	public static final String MOD_ID = "fidgetmod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		FidgetmodItemGroups.registerItemGroups();
		FidgetmodItems.registerModItems();
		ModBlocks.registerModBlocks();
	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}
