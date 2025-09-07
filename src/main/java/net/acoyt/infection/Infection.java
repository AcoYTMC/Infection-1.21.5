package net.acoyt.infection;

import com.mojang.logging.LogUtils;
import net.acoyt.acornlib.api.ALib;
import net.acoyt.infection.init.ModItems;
import net.acoyt.infection.init.ModSounds;
import net.fabricmc.api.ModInitializer;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;

@SuppressWarnings("unused")
public class Infection implements ModInitializer {
	public static final String MOD_ID = "infection";
	public static final Logger LOGGER = LogUtils.getLogger();

	public void onInitialize() {
        ALib.registerModMenu(MOD_ID, 0x066c70);

        ModItems.init();
        ModSounds.init();
	}

    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }
}