package com.alpoyy.timeglow.client.screens;

import com.alpoyy.timeglow.common.*;
import com.alpoyy.timeglow.common.widget.WidgetLayout;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.*;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.*;
import net.minecraft.util.Identifier;

import java.util.*;

public class MainMenuScreen extends Screen {
    private final Screen parent;
    private final MinecraftClient client;
    private final WidgetManager widgetManager;
    private final ThemeManager themeManager;

    // Button dimensions and padding
    private static final int BUTTON_WIDTH = 200;
    private static final int BUTTON_HEIGHT = 20;
    private static final int HORIZONTAL_PADDING = 20;
    private static final int VERTICAL_PADDING = 15;
    private static final int TITLE_Y_OFFSET = 20;

    // Screen state
    private int scrollOffset;
    private boolean dataChanged;

    public MainMenuScreen(Screen parent, MinecraftClient client) {
        super(new Text("TimeGlow HUD"));
        this.parent = parent;
        this.client = client;
        this.widgetManager = new WidgetManager();
        this.themeManager = new ThemeManager();
        this.scrollOffset = 0;
        this.dataChanged = false;
    }

    public MainMenuScreen(Screen parent, MinecraftClient client, WidgetManager widgetManager, ThemeManager themeManager) {
        super(new Text("TimeGlow HUD"));
        this.parent = parent;
        this.client = client;
        this.widgetManager = widgetManager;
        this.themeManager = themeManager;
        this.scrollOffset = 0;
        this.dataChanged = false;
    }

    @Override
    protected void init() {
        super.init();
        int centerX = this.width / 2;
        int startY = 50;
        int buttonY = startY;

        // Add navigation buttons
        addButtons(centerX, startY, buttonY);
    }

    private void addButtons(int centerX, int startY, int buttonY) {
        // Widget Settings button
        buttonY = addButton(centerX, buttonY, "Widget Settings", () -> {
            openWidgetSettings();
        });

        // HUD Editor button
        buttonY = addButton(centerX, buttonY, "HUD Editor", () -> {
            openHUDEditor();
        });

        // Appearance button
        buttonY = addButton(centerX, buttonY, "Appearance", () -> {
            openAppearanceScreen();
        });

        // Time Settings button
        buttonY = addButton(centerX, buttonY, "Time Settings", () -> {
            openTimeSettings();
        });

        // About button
        buttonY = addButton(centerX, buttonY, "About", () -> {
            openAboutScreen();
        });

        // Reset Settings button
        buttonY = addButton(centerX, buttonY, "Reset Settings", () -> {
            resetSettings();
        });
    }

    private int addButton(int centerX, int y, String text, Runnable onClick) {
        int buttonX = centerX - BUTTON_WIDTH / 2;
        Button button = new Button(
            buttonX, y, BUTTON_WIDTH, BUTTON_HEIGHT,
            Text.literal(text),
            onClick
        ) {
            @Override
            public void render(GraphicsContext graphics, int mouseX, int mouseY, float delta) {
                // Custom rendering with dark glass style
                int alpha = 200;
                int hoveredColor = new Color(40, 40, 80, alpha).getRGB();
                int defaultColor = new Color(30, 30, 60, alpha).getRGB();

                // Check if mouse is hovering
                if (isHovering(mouseX, mouseY)) {
                    graphics.fill(button.x, button.y, button.x + button.width, button.y + button.height, hoveredColor);
                } else {
                    graphics.fill(button.x, button.y, button.x + button.width, button.y + button.height, defaultColor);
                }

                // Render button text
                int textX = button.x + (button.width - getTextWidth()) / 2;
                int textY = button.y + (button.height - 8) / 2 + 1;
                graphics.drawText(getMinecraft().getTextRenderer(), getMessage(), textX, textY, -1);
            }
        };
        this.addDrawableChild(button);
        return button.y + BUTTON_HEIGHT + VERTICAL_PADDING;
    }

    @Override
    public void render(int mouseX, int mouseY, float delta) {
        // Render background with dark glass style
        int guiWidth = this.width;
        int guiHeight = this.height;
        int alpha = 200;

        // Dark purple translucent background
        int backgroundColor = new Color(17, 17, 35, alpha).getRGB();
        this.fill(0, 0, guiWidth, guiHeight, backgroundColor);

        // Neon border at top
        int borderColor = new Color(100, 0, 255, 255).getRGB();
        this.fill(0, 0, guiWidth, 4, borderColor);
        this.fill(0, guiHeight - 4, guiWidth, guiHeight, borderColor);

        // Title
        String title = "TimeGlow HUD";
        int titleX = (guiWidth - getTextWidth(title)) / 2;
        int titleY = 15;
        this.drawCenteredTextWithShadow(this.textRenderer, title, titleX, titleY, -1);

        // Version info
        String versionInfo = "v0.1.0";
        int versionX = (guiWidth - getTextWidth(versionInfo)) / 2;
        int versionY = 30;
        this.drawCenteredTextWithShadow(this.textRenderer, versionInfo, versionX, versionY, 8453920); // Gray color

        // Description
        String description = "Minecraft digital clock widget dengan otomatis berubah ikon, warna, dan glow berdasarkan waktu Minecraft";
        int descX = (guiWidth - getTextWidth(description)) / 2;
        int descY = 40;
        this.drawCenteredTextWithShadow(this.textRenderer, description, descX, descY, 8453920);

        super.render(mouseX, mouseY, delta);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
            onClose();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean charTyped(char chr, int key) {
        if (chr == InputUtil.methodGetStringKey() || chr == 28) { // Enter
            onClose();
            return true;
        }
        return super.charTyped(chr, key);
    }

    private void onClose() {
        if (dataChanged) {
            // Ask to save changes or discard
            // For now, just close
        }
        client.setScreen(parent);
    }

    // --- Screen opening methods ---

    private void openWidgetSettings() {
        WidgetSettingsScreen widgetSettingsScreen = new WidgetSettingsScreen(this, widgetManager);
        client.setScreen(widgetSettingsScreen);
    }

    private void openHUDEditor() {
        HUDEditorScreen editorScreen = new HUDEditorScreen(this, widgetManager);
        client.setScreen(editorScreen);
    }

    private void openAppearanceScreen() {
        AppearanceScreen appearanceScreen = new AppearanceScreen(this, widgetManager, themeManager);
        client.setScreen(appearanceScreen);
    }

    private void openTimeSettings() {
        TimeSettingsScreen timeSettingsScreen = new TimeSettingsScreen(this, widgetManager, themeManager);
        client.setScreen(timeSettingsScreen);
    }

    private void openAboutScreen() {
        AboutScreen aboutScreen = new AboutScreen(this);
        client.setScreen(aboutScreen);
    }

    private void resetSettings() {
        widgetManager.getConfigManager().resetToDefaults();
        widgetManager.getThemeManager().setAutomaticMode(true);
        widgetManager.getWidget().resetPosition();
        widgetManager.getWidget().resetSize();
        dataChanged = true;
        // Refresh the current screen
        init();
    }
}