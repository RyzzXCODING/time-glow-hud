package com.alpoyy.timeglow;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.object.v1.ClientRegistry;
import net.fabricmc.fabric.api.client.screen.v1.ScreenHandlerRegistry;
import net.fabricmc.fabric.api.client.keybind.v1.KeybindingHelper;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeybindType;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.text.Text;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TimeGlowHUD implements ModInitializer {
    public static final String MOD_ID = "timeglow";
    public static final String MOD_NAME = "TimeGlow HUD";
    public static final String MOD_VERSION = "0.1.0";

    // Logger
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    // Keybinds
    public static KeyBinding openMenuKey;
    public static KeyBinding toggleHUDKey;
    public static KeyBinding openEditorKey;

    @Override
    public void onInitialize() {
        LOGGER.info("=== TimeGlow HUD v{} initializing ===", MOD_VERSION);
        LOGGER.info("Mod ID: {}", MOD_ID);
        LOGGER.info("Initializing TimeGlow HUD mod...");

        // Initialize keybinds
        initKeybinds();

        // Register tick events
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            // Update logic here
        });

        LOGGER.info("TimeGlow HUD initialized successfully!");
    }

    private void initKeybinds() {
        openMenuKey = KeybindingHelper.registerKeybinding(
            new KeyBinding(
                "key.timeglowhud.open_menu",
                KeybindType.KEYS,
                "category.timeglowhud.default",
                "default.categories.timeglowhud"
            )
        );

        toggleHUDKey = KeybindingHelper.registerKeybinding(
            new KeyBinding(
                "key.timeglowhud.toggle_hud",
                KeybindType.KEYS,
                "category.timeglowhud.default",
                "default.categories.timeglowhud"
            )
        );

        openEditorKey = KeybindingHelper.registerKeybinding(
            new KeyBinding(
                "key.timeglowhud.open_editor",
                KeybindType.KEYS,
                "category.timeglowhud.default",
                "default.categories.timeglowhud"
            )
        );
    }
}