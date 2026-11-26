package com.alpoyy.timeglow.common;

import net.minecraft.client.MinecraftClient;
import net.minecraft.world.World;

public class WidgetManager {
    private final Widget widget;
    private final TimeManager timeManager;
    private final ThemeManager themeManager;

    public WidgetManager() {
        this.widget = new Widget() {};
        this.timeManager = new TimeManager();
        this.themeManager = new ThemeManager();
    }

    public WidgetManager(Widget widget) {
        this.widget = widget;
        this.timeManager = new TimeManager();
        this.themeManager = new ThemeManager();
    }

    /**
     * Gets the current widget instance.
     */
    public Widget getWidget() {
        return widget;
    }

    /**
     * Gets the time manager.
     */
    public TimeManager getTimeManager() {
        return timeManager;
    }

    /**
     * Gets the theme manager.
     */
    public ThemeManager getThemeManager() {
        return themeManager;
    }

    /**
     * Updates the widget state each tick.
     * This includes time-based theme updates.
     */
    public void update() {
        // Update time manager state
        // Theme will be updated based on world time
    }

    /**
     * Gets the formatted Minecraft time "HH:MM".
     */
    public String getFormattedTime(World world) {
        if (world == null) {
            return "00:00";
        }
        return timeManager.getFormattedTime(world);
    }

    /**
     * Gets the current time phase.
     */
    public TimePhase getTimePhase(World world) {
        if (world == null) {
            return TimePhase.NIGHT;
        }
        return timeManager.getTimePhase(world);
    }

    /**
     * Gets the current theme preset based on world time.
     */
    public ThemeManager.ThemePreset getCurrentPreset(World world) {
        if (world == null) {
            return ThemeManager.ThemePreset.MORNING;
        }
        return themeManager.getCurrentPreset(world);
    }

    /**
     * Gets the icon state/name for the current time phase.
     */
    public String getIconState(World world) {
        if (world == null) {
            return "night";
        }
        return themeManager.getIconState(world);
    }

    /**
     * Gets the icon name for the current time phase.
     */
    public String getIconName(World world) {
        if (world == null) {
            return "moon";
        }
        return themeManager.getIconName(world);
    }

    /**
     * Gets the display text combining icon and time.
     */
    public String getDisplayText(World world) {
        if (world == null) {
            return "00:00";
        }
        return themeManager.getDisplayText(world);
    }

    /**
     * Gets the background tint color for current theme.
     */
    public int getBackgroundTintColor(World world) {
        if (world == null) {
            return new Color(0, 0, 0, 200).getRGB();
        }
        ThemeManager.ThemePreset preset = getCurrentPreset(world);
        return preset.backgroundTint != null ? preset.backgroundTint.getRGB() : new Color(0, 0, 0, 200).getRGB();
    }

    /**
     * Gets the border color for current theme.
     */
    public int getBorderColor(World world) {
        if (world == null) {
            return new Color(200, 100, 255, 255).getRGB();
        }
        ThemeManager.ThemePreset preset = getCurrentPreset(world);
        return preset.borderColor != null ? preset.borderColor.getRGB() : new Color(200, 100, 255, 255).getRGB();
    }

    /**
     * Gets the glow color for current theme.
     */
    public int getGlowColor(World world) {
        if (world == null) {
            return new Color(150, 50, 255, 255).getRGB();
        }
        ThemeManager.ThemePreset preset = getCurrentPreset(world);
        return preset.glowColor != null ? preset.glowColor.getRGB() : new Color(150, 50, 255, 255).getRGB();
    }

    /**
     * Gets the secondary accent color for current theme.
     */
    public int getSecondaryAccentColor(World world) {
        if (world == null) {
            return new Color(255, 255, 255, 255).getRGB();
        }
        ThemeManager.ThemePreset preset = getCurrentPreset(world);
        return preset.secondaryAccent != null ? preset.secondaryAccent.getRGB() : new Color(255, 255, 255, 255).getRGB();
    }

    /**
     * Resets the widget position and size to defaults.
     */
    public void reset() {
        widget.resetPosition();
        widget.resetSize();
        themeManager.setAutomaticMode(true);
    }

    /**
     * Checks if the widget is enabled.
     */
    public boolean isEnabled() {
        return widget.isEnabled();
    }

    /**
     * Sets the enabled state.
     */
    public void setEnabled(boolean enabled) {
        widget.setEnabled(enabled);
    }

    /**
     * Checks if the widget is visible.
     */
    public boolean isVisible() {
        return widget.isVisible();
    }

    /**
     * Sets the visible state.
     */
    public void setVisible(boolean visible) {
        widget.setVisible(visible);
    }

    /**
     * Gets the widget layout.
     */
    public WidgetLayout getLayout() {
        return widget.getLayout();
    }

    /**
     * Sets the widget layout.
     */
    public void setLayout(WidgetLayout layout) {
        widget.setLayout(layout);
    }

    /**
     * Centers the widget on screen.
     */
    public void center() {
        widget.centerOnScreen();
    }
}