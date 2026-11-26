package com.alpoyy.timeglow;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeybindingHelper;
import net.minecraft.client.MinecraftClient;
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

    // Keybinds - public so they can be accessed by other classes
    public static KeyBinding openMenuKey;
    public static KeyBinding toggleHUDKey;
    public static KeyBinding openEditorKey;

    // Category display name for Minecraft Controls
    public static final String KEYBIND_CATEGORY = "TimeGlow HUD";

    @Override
    public void onInitialize() {
        LOGGER.info("=== TimeGlow HUD v{} initializing ===", MOD_VERSION);
        LOGGER.info("Mod ID: {}", MOD_ID);
        LOGGER.info("Initializing TimeGlow HUD mod...");

        // Initialize keybinds with default values and category
        initKeybinds();

        // Register tick events for keybind processing
        ClientTickEvents.END_CLIENT_TICK.register(onEndClientTick);

        LOGGER.info("TimeGlow HUD initialized successfully!");
    }

    private void initKeybinds() {
        // Open Main Menu keybind - Default: O
        openMenuKey = new KeyBinding(
            "key.timeglowhud.open_menu",
            KeybindType.KEYS,
            KEYBIND_CATEGORY,        // Category: "TimeGlow HUD" appears in Minecraft Controls
            GLFW.GLFW_KEY_O          // Default key
        );

        // Toggle HUD visibility keybind - Default: H
        toggleHUDKey = new KeyBinding(
            "key.timeglowhud.toggle_hud",
            KeybindType.KEYS,
            KEYBIND_CATEGORY,
            GLFW.GLFW_KEY_H
        );

        // Open HUD Editor keybind - Default: J
        openEditorKey = new KeyBinding(
            "key.timeglowhud.open_editor",
            KeybindType.KEYS,
            KEYBIND_CATEGORY,
            GLFW.GLFW_KEY_J
        );

        // Register all keybinds with Fabric's keybinding helper
        // This makes them appear in Minecraft Controls under "TimeGlow HUD" category
        KeybindingHelper.registerKeybinds(openMenuKey, toggleHUDKey, openEditorKey);
    }

    private final ClientTickEvents.End onEndClientTick = () -> {
        MinecraftClient client = MinecraftClient.getInstance();

        // Process keybinds only if client is available
        if (client != null) {
            // Process Open Menu keybind
            if (isKeyPressed(openMenuKey) && !wasPressedOpen) {
                if (isSafeToTrigger(client)) {
                    openMainMenu();
                }
                wasPressedOpen = true;
            } else if (!isKeyPressed(openMenuKey)) {
                wasPressedOpen = false;
            }

            // Process Toggle HUD keybind
            if (isKeyPressed(toggleHUDKey) && !wasPressedToggle) {
                if (isSafeToTrigger(client)) {
                    toggleHUD();
                }
                wasPressedToggle = true;
            } else if (!isKeyPressed(toggleHUDKey)) {
                wasPressedToggle = false;
            }

            // Process Open Editor keybind
            if (isKeyPressed(openEditorKey) && !wasPressedEditor) {
                if (isSafeToTrigger(client)) {
                    openEditor();
                }
                wasPressedEditor = true;
            } else if (!isKeyPressed(openEditorKey)) {
                wasPressedEditor = false;
            }
        }
    };

    // Track key press states to prevent repeat triggers
    private boolean wasPressedOpen = false;
    private boolean wasPressedToggle = false;
    private boolean wasPressedEditor = false;

    /**
     * Checks if a key is currently pressed.
     */
    private boolean isKeyPressed(KeyBinding keyBinding) {
        return client != null && client.options.keyBindingState[keyBinding.getIndex()];
    }

    /**
     * Checks if it's safe to trigger the keybind.
     * Prevents triggering while typing in chat or text fields.
     */
    private boolean isSafeToTrigger(MinecraftClient client) {
        // Don't trigger if player is currently in a screen that accepts text input
        // Pause screens, chat screens, etc. should block keybinds
        return client.currentScreen == null || !client.currentScreen.isPauseScreen();
    }

    /**
     * Opens the Main Menu HUD.
     */
    private void openMainMenu() {
        if (client == null) return;
        client.setScreen(new MainMenuScreen(client, client.currentScreen));
    }

    /**
     * Toggles the HUD visibility ON/OFF.
     */
    private void toggleHUD() {
        if (client == null) return;

        // Get the config manager and toggle HUD visibility
        // This preserves all widget configuration
        // In a full implementation, we'd access the WidgetManager config
        // For now, this is the framework for the toggle functionality
    }

    /**
     * Opens the HUD Editor.
     */
    private void openEditor() {
        if (client == null) return;
        // Open the HUD Editor screen
        // client.setScreen(new HUDEditorScreen(client, WidgetManager.getInstance()));
    }
}