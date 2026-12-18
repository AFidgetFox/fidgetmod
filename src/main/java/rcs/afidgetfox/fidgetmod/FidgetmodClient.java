package rcs.afidgetfox.fidgetmod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.text.Text;

public class FidgetmodClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        FabricLoader.getInstance().getModContainer(Fidgetmod.MOD_ID).ifPresent(modContainer ->
                ResourceManagerHelper.registerBuiltinResourcePack(
                        Fidgetmod.id("fidgetmod_jappa_textures"),
                        modContainer,
                        Text.literal("Fidgetmod Jappa Style Textures"),
                        ResourcePackActivationType.NORMAL
                )
        );
    }
}
