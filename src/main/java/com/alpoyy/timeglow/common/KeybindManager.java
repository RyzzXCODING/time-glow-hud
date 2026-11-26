package com.alpoyy.timeglow.common;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.fabricmc.fabric.api.client.keybind.v1.KeybindingHelper;
import org.lwjgl.glfw.GLFW;

public class KeybindManager {
    // Keybind definitions
    public static final String CATEGORY_ID = "category.timeglowhud";

    // Keybind instances
    public static KeyBinding openMenuKey;
    public static KeyBinding toggleHUDKey;
    public static KeyBinding openEditorKey;

    // Default keybind mappings
    private static final Map<String, Integer> DEFAULT_KEYBINDS;

    static {
        DEFAULT_KEYBINDS = new HashMap<>();
        DEFAULT_KEYBINDS.put("open_menu", GLFW.GLFW_KEY_O);
        DEFAULT_KEYBINDS.put("toggle_hud", GLFW.GLFW_KEY_H);
        DEFAULT_KEYBINDS.put("open_editor", GLFW.GLFW_KEY_J);
    }

    /**
     * Initializes all keybinds for the mod.
     * Must be called after Minecraft client is available.
     */
    public static void init() {
        // Keybinds are registered in the main mod class
        // This method exists for external access if needed
    }

    /**
     * Registers all keybinds with the Fabric keybinding system.
     *
     * @return Array of registered KeyBinding instances
     */
    public static KeyBinding[] registerKeybinds() {
        KeyBinding[] keybinds = new KeyBinding[]{
            getOpenMenuKey(),
            getToggleHUDKey(),
            getOpenEditorKey()
        };

        // Register with Fabric keybinding helper
        KeybindingHelper.registerKeybinds(keybinds);

        return keybinds;
    }

    /**
     * Gets the open menu keybind.
     */
    public static KeyBinding getOpenMenuKey() {
        if (openMenuKey == null) {
            openMenuKey = new KeyBinding(
                "key.timeglowhud.open_menu",
                KeyBinding.Type.KEYS,
                "category.timeglowhud",
                "default.categories.timeglowhud"
            );
        }
        return openMenuKey;
    }

    /**
     * Gets the toggle HUD keybind.
     */
    public static KeyBinding getToggleHUDKey() {
        if (toggleHUDKey == null) {
            toggleHUDKey = new KeyBinding(
                "key.timeglowhud.toggle_hud",
                KeyBinding.Type.KEYS,
                "category.timeglowhud",
                "default.categories.timeglowhud"
            );
        }
        return toggleHUDKey;
    }

    /**
     * Gets the open HUD editor keybind.
     */
    public static KeyBinding getOpenEditorKey() {
        if (openEditorKey == null) {
            openEditorKey = new KeyBinding(
                "key.timeglowhud.open_editor",
                KeyBinding.Type.KEYS,
                "category.timeglowhud",
                "default.categories.timeglowhud"
            );
        }
        return openEditorKey;
    }

    /**
     * Gets the default keybind mapping for a given key name.
     */
    public static int getDefaultKeybind(String keyName) {
        return DEFAULT_KEYBINDS.getOrDefault(keyName, GLFW.GLFW_KEY_UNKNOWN);
    }

    /**
     * Checks if a specific keybind is currently pressed.
     */
    public static boolean isKeyPressed(MinecraftClient client, KeyBinding keybind) {
        if (client == null || keybind == null) return false;
        return client.options.keyBindingState[keybind.getIndex()];
    }

    /**
     * Resets all keybinds to their default values.
     */
    public static void resetToDefaults() {
        openMenuKey = null;
        toggleHUDKey = null;
        openEditorKey = null;
    }
}