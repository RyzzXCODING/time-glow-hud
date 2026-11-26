package com.alpoyy.timeglow.client.screens;

import com.alpoyy.timeglow.common.*;
import com.alpoyy.timeglow.common.widget.WidgetLayout;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.*;

public class WidgetSettingsScreen extends Screen {
    private final Screen parent;
    private final MinecraftClient client;
    private final WidgetManager widgetManager;

    // Current form state - initialized from config
    private boolean hudEnabled;
    private boolean showMinecraftClock;
    private boolean showIcon;
    private boolean showDayCounter;
    private boolean showRealLifeClock;
    private boolean showRealLifeDate;
    private boolean showBackground;
    private boolean showBorder;
    private boolean showGlow;
    private boolean showDecorativeParticles;

    private float widgetScale;
    private float clockFontSize;
    private float iconSize;
    private float dayCounterSize;
    private float realLifeClockSize;

    private WidgetLayout layout;

    private float backgroundAlpha;
    private float borderAlpha;
    private float glowAlpha;
    private float secondaryClockAlpha;
    private float decorativeAlpha;

    private String openMenuKeyName;
    private String toggleHUDKeyName;
    private String openEditorKeyName;

    private float widgetX;
    private float widgetY;

    private boolean positionLocked;

    public WidgetSettingsScreen(Screen parent, WidgetManager widgetManager) {
        super(new Text("Widget Settings"));
        this.parent = parent;
        this.client = MinecraftClient.getInstance();
        this.widgetManager = widgetManager;
        initFromConfig();
    }

    private void initFromConfig() {
        ConfigManager config = widgetManager.getConfigManager();
        this.hudEnabled = config.isHudEnabled();
        this.showMinecraftClock = config.isShowMinecraftClock();
        this.showIcon = config.isShowIcon();
        this.showDayCounter = config.isShowDayCounter();
        this.showRealLifeClock = config.isShowRealLifeClock();
        this.showRealLifeDate = config.isShowRealLifeDate();
        this.showBackground = config.isShowBackground();
        this.showBorder = config.isShowBorder();
        this.showGlow = config.isShowGlow();
        this.showDecorativeParticles = config.isShowDecorativeParticles();

        this.widgetScale = config.getWidgetScale();
        this.clockFontSize = config.getClockFontSize();
        this.iconSize = config.getIconSize();
        this.dayCounterSize = config.getDayCounterSize();
        this.realLifeClockSize = config.getRealLifeClockSize();

        this.layout = config.getLayout();

        this.backgroundAlpha = config.getBackgroundAlpha();
        this.borderAlpha = config.getBorderAlpha();
        this.glowAlpha = config.getGlowAlpha();
        this.secondaryClockAlpha = config.getSecondaryClockAlpha();
        this.decorativeAlpha = config.getDecorativeAlpha();

        this.openMenuKeyName = config.getOpenMenuKeyName();
        this.toggleHUDKeyName = config.getToggleHUDKeyName();
        this.openEditorKeyName = config.getOpenEditorKeyName();

        this.widgetX = config.getWidgetX();
        this.widgetY = config.getWidgetY();

        this.positionLocked = config.isPositionLocked();
    }

    @Override
    protected void init() {
        super.init();
        int centerX = this.width / 2;
        int startY = 30;
        int widgetY = startY;

        // ---- Visibility Controls ----
        String sectionHeader = "Visibility Controls";
        int headerX = (this.width - getTextWidth(sectionHeader)) / 2;
        this.drawCenteredTextWithShadow(this.textRenderer, sectionHeader, headerX, widgetY, -1);
        widgetY += 18;

        // Toggle buttons for visibility - simplified
        // In a full implementation, these would be proper toggle buttons
        // For now, we just display the current state as read-only info
        widgetY += 20;
        this.drawCenteredTextWithShadow(this.textRenderer, "HUD Enabled: " + (hudEnabled ? "ON" : "OFF"), centerX, widgetY, -1);
        widgetY += 18;
        this.drawCenteredTextWithShadow(this.textRenderer, "Show Minecraft Clock: " + (showMinecraftClock ? "ON" : "OFF"), centerX, widgetY, -1);
        widgetY += 18;
        this.drawCenteredTextWithShadow(this.textRenderer, "Show Icon: " + (showIcon ? "ON" : "OFF"), centerX, widgetY, -1);
        widgetY += 18;
        this.drawCenteredTextWithShadow(this.textRenderer, "Show Day Counter: " + (showDayCounter ? "ON" : "OFF"), centerX, widgetY, -1);
        widgetY += 18;
        this.drawCenteredTextWithShadow(this.textRenderer, "Show Real-Life Clock: " + (showRealLifeClock ? "ON" : "OFF"), centerX, widgetY, -1);
        widgetY += 18;
        this.drawCenteredTextWithShadow(this.textRenderer, "Show Real-Life Date: " + (showRealLifeDate ? "ON" : "OFF"), centerX, widgetY, -1);
        widgetY += 18;
        this.drawCenteredTextWithShadow(this.textRenderer, "Show Background: " + (showBackground ? "ON" : "OFF"), centerX, widgetY, -1);
        widgetY += 18;
        this.drawCenteredTextWithShadow(this.textRenderer, "Show Border: " + (showBorder ? "ON" : "OFF"), centerX, widgetY, -1);
        widgetY += 18;
        this.drawCenteredTextWithShadow(this.textRenderer, "Show Glow: " + (showGlow ? "ON" : "OFF"), centerX, widgetY, -1);
        widgetY += 18;
        this.drawCenteredTextWithShadow(this.textRenderer, "Show Decorative Particles: " + (showDecorativeParticles ? "ON" : "OFF"), centerX, widgetY, -1);
        widgetY += 15;

        // ---- Size Controls ----
        sectionHeader = "Size Controls";
        headerX = (this.width - getTextWidth(sectionHeader)) / 2;
        this.drawCenteredTextWithShadow(this.textRenderer, sectionHeader, headerX, widgetY, -1);
        widgetY += 18;

        // Widget scale display
        widgetY += 12;
        this.drawCenteredTextWithShadow(this.textRenderer, "Widget Scale: " + String.format("%.1f", widgetScale), centerX, widgetY, -1);
        widgetY += 20;
        // Clock font size
        widgetY += 12;
        this.drawCenteredTextWithShadow(this.textRenderer, "Clock Font Size: " + String.format("%.1f", clockFontSize), centerX, widgetY, -1);
        widgetY += 20;
        // Icon size
        widgetY += 12;
        this.drawCenteredTextWithShadow(this.textRenderer, "Icon Size: " + String.format("%.1f", iconSize), centerX, widgetY, -1);
        widgetY += 20;
        // Day counter size
        widgetY += 12;
        this.drawCenteredTextWithShadow(this.textRenderer, "Day Counter Size: " + String.format("%.1f", dayCounterSize), centerX, widgetY, -1);
        widgetY += 20;
        // Real-life clock size
        widgetY += 12;
        this.drawCenteredTextWithShadow(this.textRenderer, "Real-Life Clock Size: " + String.format("%.1f", realLifeClockSize), centerX, widgetY, -1);
        widgetY += 15;

        // ---- Layout Controls ----
        sectionHeader = "Layout Controls";
        headerX = (this.width - getTextWidth(sectionHeader)) / 2;
        this.drawCenteredTextWithShadow(this.textRenderer, sectionHeader, headerX, widgetY, -1);
        widgetY += 18;

        // Layout options
        for (WidgetLayout wl : WidgetLayout.values()) {
            boolean isSelected = layout == wl;
            String display = wl.getDisplayName() + (isSelected ? " ✓" : "");
            this.drawCenteredTextWithShadow(this.textRenderer, display, centerX, widgetY, -1);
            widgetY += 20;
        }
        widgetY += 8;

        // ---- Transparency Controls ----
        sectionHeader = "Transparency Controls";
        headerX = (this.width - getTextWidth(sectionHeader)) / 2;
        this.drawCenteredTextWithShadow(this.textRenderer, sectionHeader, headerX, widgetY, -1);
        widgetY += 18;

        // Alpha values display
        widgetY += 12;
        this.drawCenteredTextWithShadow(this.textRenderer, "Background Alpha: " + String.format("%.2f", backgroundAlpha), centerX, widgetY, -1);
        widgetY += 20;
        widgetY += 12;
        this.drawCenteredTextWithShadow(this.textRenderer, "Border Alpha: " + String.format("%.2f", borderAlpha), centerX, widgetY, -1);
        widgetY += 20;
        widgetY += 12;
        this.drawCenteredTextWithShadow(this.textRenderer, "Glow Alpha: " + String.format("%.2f", glowAlpha), centerX, widgetY, -1);
        widgetY += 20;
        widgetY += 12;
        this.drawCenteredTextWithShadow(this.textRenderer, "Secondary Clock Alpha: " + String.format("%.2f", secondaryClockAlpha), centerX, widgetY, -1);
        widgetY += 20;
        widgetY += 12;
        this.drawCenteredTextWithShadow(this.textRenderer, "Decorative Alpha: " + String.format("%.2f", decorativeAlpha), centerX, widgetY, -1);
        widgetY += 15;

        // ---- Apply/Reset Buttons ----
        int buttonY = widgetY + 20;
        addButton(centerX - 100, buttonY, "Apply", this::applyChanges);
        buttonY += 35;
        addButton(centerX - 100, buttonY, "Reset Settings", this::resetSettings);
    }

    private void addButton(int x, int y, String label, Runnable onClick) {
        Button button = new Button(
            x, y, 200, 20,
            Text.literal(label),
            onClick
        ) {
            @Override
            public void render(GraphicsContext graphics, int mouseX, int mouseY, float delta) {
                int alpha = 200;
                int hoveredColor = new Color(40, 100, 40, alpha).getRGB();
                int defaultColor = new Color(30, 80, 30, alpha).getRGB();

                if (isHovering(mouseX, mouseY)) {
                    graphics.fill(button.x, button.y, button.x + button.width, button.y + button.height, hoveredColor);
                } else {
                    graphics.fill(button.x, button.y, button.x + button.width, button.y + button.height, defaultColor);
                }

                int textX = button.x + (button.width - getTextWidth()) / 2;
                int textY = button.y + (button.height - 8) / 2 + 1;
                graphics.drawText(getMinecraft().getTextRenderer(), getMessage(), textX, textY, -1);
            }
        };
        this.addDrawableChild(button);
    }

    private void applyChanges() {
        // Save all settings to config
        ConfigManager config = widgetManager.getConfigManager();

        config.setHudEnabled(hudEnabled);
        config.setShowMinecraftClock(showMinecraftClock);
        config.setShowIcon(showIcon);
        config.setShowDayCounter(showDayCounter);
        config.setShowRealLifeClock(showRealLifeClock);
        config.setShowRealLifeDate(showRealLifeDate);
        config.setShowBackground(showBackground);
        config.setShowBorder(showBorder);
        config.setShowGlow(showGlow);
        config.setShowDecorativeParticles(showDecorativeParticles);

        config.setWidgetScale(widgetScale);
        config.setClockFontSize(clockFontSize);
        config.setIconSize(iconSize);
        config.setDayCounterSize(dayCounterSize);
        config.setRealLifeClockSize(realLifeClockSize);

        config.setLayout(layout);

        config.setBackgroundAlpha(backgroundAlpha);
        config.setBorderAlpha(borderAlpha);
        config.setGlowAlpha(glowAlpha);
        config.setSecondaryClockAlpha(secondaryClockAlpha);
        config.setDecorativeAlpha(decorativeAlpha);

        config.setOpenMenuKeyName(openMenuKeyName);
        config.setToggleHUDKeyName(toggleHUDKeyName);
        config.setOpenEditorKeyName(openEditorKeyName);

        config.setWidgetX(widgetX);
        config.setWidgetY(widgetY);

        config.setPositionLocked(positionLocked);

        config.saveConfig();

        // Refresh state
        initFromConfig();

        // Close screen and return to parent
        client.setScreen(parent);
    }

    private void resetSettings() {
        // Reset all to defaults
        initFromConfig();
        ConfigManager config = widgetManager.getConfigManager();
        config.useDefaults();
        config.saveConfig();

        // Refresh UI
        init();
        initFromConfig();

        // Close screen and return to parent
        client.setScreen(parent);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
            client.setScreen(parent);
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }
}