package com.coco802.cheat;

import com.coco802.cheat.gui.CheatMenuScreen;
import com.coco802.cheat.gui.HudOverlay;
import com.coco802.cheat.hacks.HackManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.glfw.GLFW;

public class Coco802CheatClient implements ClientModInitializer {

    public static final String MOD_ID = "coco802cheat";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

    public static KeyMapping openMenuKey;

    @Override
    public void onInitializeClient() {
        LOGGER.info("[Coco802 Cheat] Initialising...");

        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.coco802cheat.openmenu",
                GLFW.GLFW_KEY_N,
                "key.categories.coco802cheat"
        ));

        HackManager.getInstance().init();
        HudOverlay.register();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.consumeClick()) {
                if (client.screen == null) {
                    client.setScreen(new CheatMenuScreen());
                }
            }
        });

        LOGGER.info("[Coco802 Cheat] Ready.");
    }
}
