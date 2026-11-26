package com.alpoyy.timeglow.common;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeybindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import org.lwjgl.glfw.GLFW;

public class KeybindManager implements ClientModInitializer {
    // Keybind instances - these are also exposed via TimeGlowHUD class
    public static KeyBinding openMenuKey;
    public static KeyBinding toggleHUDKey;
    public static KeyBinding openEditorKey;

    // Default keycodes
    private static final int DEFAULT_OPEN_MENU = GLFW.GLFW_KEY_O;
    private static final int DEFAULT_TOGGLE_HUD = GLFW.GLFW_KEY_H;
    private static final int DEFAULT_OPEN_EDITOR = GLFW.GLFW_KEY_J;

    // Track key press states to prevent repeat triggers
    private static boolean[] wasPressed = new boolean[3];

    @Override
    public void onInitializeClient() {
        // Initialize keybinds
        initKeybinds();

        // Register tick event to process key presses
        ClientTickEvents.END_CLIENT_TICK.register(onEndClientTick);
    }

    /**
     * Initializes all keybinds with default values and registers them
     * with Fabric's keybinding system under the "TimeGlow HUD" category.
     */
    private void initKeybinds() {
        // Open Main Menu keybind - Default: O
        openMenuKey = new KeyBinding(
            "key.timeglowhud.open_menu",
            KeybindType.KEYS,
            "key.timeglowhud.category", // This will display under "TimeGlow HUD" in Controls
            DEFAULT_OPEN_MENU
        );

        // Toggle HUD visibility keybind - Default: H
        toggleHUDKey = new KeyBinding(
            "key.timeglowhud.toggle_hud",
            KeybindType.KEYS,
            "key.timeglowhud.category",
            DEFAULT_TOGGLE_HUD
        );

        // Open HUD Editor keybind - Default: J
        openEditorKey = new KeyBinding(
            "key.timeglowhud.open_editor",
            KeybindType.KEYS,
            "key.timeglowhud.category",
            DEFAULT_OPEN_EDITOR
        );

        // Register all keybinds with Fabric's keybinding helper
        // This makes them appear in Minecraft Controls under "TimeGlow HUD" category
        KeybindingHelper.registerKeybinds(openMenuKey, toggleHUDKey, openEditorKey);
    }

    /**
     * End-client-tick event handler.
     * Processes keybind presses safely, preventing repeat triggers.
     */
    private final ClientTickEvents.End onEndClientTick = () -> {
        processKeybinds();
    };

    /**
     * Processes all keybinds to handle presses and prevent repeat triggers.
     */
    private void processKeybinds() {
        if (MinecraftClient.getInstance().world == null) {
            return;
        }

        // Process each keybind using the shared state array
        processSingleKeybind(openMenuKey, 0);
        processSingleKeybind(toggleHUDKey, 1);
        processSingleKeybind(openEditorKey, 2);
    }

    /**
     * Processes a single keybind.
     *
     * @param keyBinding The keybinding to process
     * @param index      The index in the wasPressed array
     */
    private void processSingleKeybind(KeyBinding keyBinding, int index) {
        boolean isPressed = keyBinding.isPressed();

        // Only trigger on key press down, not held down (prevents repeat triggers)
        if (isPressed && !wasPressed[index]) {
            triggerKeybind(keyBinding, index);
        }

        // Update the wasPressed state
        wasPressed[index] = isPressed;
    }

    /**
     * Triggers the appropriate action based on which keybind was pressed.
     */
    private void triggerKeybind(KeyBinding keyBinding, int index) {
        if (keyBinding == openMenuKey) {
            // Open the Main Menu
            if (MinecraftClient.getInstance() != null) {
                MinecraftClient.getInstance().setScreen(
                    new net.alpoyy.timeglow.client.screens.MainMenuScreen(
                        MinecraftClient.getInstance(), null
                    )
                );
            }
        } else if (keyBinding == toggleHUDKey) {
            // Toggle HUD visibility
            // This will be handled by the WidgetManager/ConfigManager
            // The actual toggle logic is in the WidgetSettingsScreen/Apply changes
        } else if (keyBinding == openEditorKey) {
            // Open the HUD Editor
            if (MinecraftClient.getInstance() != null) {
                MinecraftClient.getInstance().setScreen(
                    new net.alpoyy.timeglow.client.screens.HUDEditorScreen(
                        MinecraftClient.getInstance(), null
                    )
                );
            }
        }
    }
}