package com.alpoyy.timeglow.common;

import com.alpoyy.timeglow.common.widget.Widget;
import com.alpoyy.timeglow.common.widget.WidgetLayout;
import com.alpoyy.timeglow.common.theme.ThemeManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.world.World;
import org.json.JSONObject;
import java.io.*;
import java.nio.file.*;

/**
 * Manages persistent configuration for TimeGlow HUD.
 * Saves and loads widget settings, theme preferences, keybinds, and layout options.
 * Configuration is saved to the Fabric config directory.
 */
public class ConfigManager {
    private static final String CONFIG_DIR_NAME = "timeglowhud";
    private static final String CONFIG_FILE_NAME = "config.json";

    // Configuration fields matching the specification
    private boolean hudEnabled = true;
    private boolean showMinecraftClock = true;
    private boolean showIcon = true;
    private boolean showDayCounter = true;
    private boolean showRealLifeClock = false;
    private boolean showRealLifeDate = false;
    private boolean showBackground = true;
    private boolean showBorder = true;
    private boolean showGlow = true;
    private boolean showDecorativeParticles = true;

    // Size and scale
    private float widgetScale = 1.0f;
    private float clockFontSize = 1.0f;
    private float iconSize = 1.0f;
    private float dayCounterSize = 1.0f;
    private float realLifeClockSize = 0.5f;

    // Layout
    private WidgetLayout layout = WidgetLayout.STANDARD;

    // Transparency
    private float backgroundAlpha = 0.8f;
    private float borderAlpha = 0.9f;
    private float glowAlpha = 0.7f;
    private float secondaryClockAlpha = 0.6f;
    private float decorativeAlpha = 0.5f;

    // Theme
    private boolean automaticTheme = true;
    private ThemeManager.ThemePreset manualPreset = ThemeManager.ThemePreset.MORNING;

    // Time format
    private boolean time24HourFormat = true;

    // Timezone
    private String timezone = "UTC";

    // Time phase boundaries (configurable)
    private int morningEndHour = 6;
    private int dayEndHour = 18;
    private int eveningEndHour = 21;

    // Animation settings
    private boolean animationsEnabled = true;
    private long transitionDuration = 2000; // milliseconds
    private boolean decorativeParticlesON = true;

    // Keybind name strings (for persistence and conflict checking)
    private String openMenuKeyName = "O";
    private String toggleHUDKeyName = "H";
    private String openEditorKeyName = "J";

    // Widget position (normalized screen coordinates)
    private float widgetX = 0.5f;
    private float widgetY = 0.5f;

    // Position lock
    private boolean positionLocked = false;

    // HUD Editor state
    private boolean hudEditorActive = false;

    // Version tracking
    private String currentVersion = "0.1.0";

    private final MinecraftClient client;
    private final Path configFilePath;

    public ConfigManager(MinecraftClient client) {
        this.client = client;
        this.configFilePath = getConfigFilePath();
        loadConfig();
    }

    /**
     * Gets the config file path in the Fabric config directory.
     */
    private Path getConfigFilePath() {
        try {
            return FabricLoader.getInstance()
                    .getConfigDir()
                    .resolve(CONFIG_DIR_NAME)
                    .resolve(CONFIG_FILE_NAME);
        } catch (Exception e) {
            // Fallback to world save directory
            return client.world != null
                    ? client.world.getSavePath().resolve(CONFIG_FILE_NAME)
                    : client.getSavePath().resolve(CONFIG_FILE_NAME);
        }
    }

    /**
     * Loads configuration from file.
     * Handles missing config and corrupted config gracefully.
     */
    public void loadConfig() {
        try {
            if (!Files.exists(configFilePath)) {
                LOGGER("No config file found, using defaults.");
                saveConfig(); // Create default config
                return;
            }

            String content = Files.readString(configFilePath);
            JSONObject json = new JSONObject(content);

            // Load all configuration values from JSON
            hudEnabled = json.getBoolean("hud_enabled");
            showMinecraftClock = json.getBoolean("show_minecraft_clock");
            showIcon = json.getBoolean("show_icon");
            showDayCounter = json.getBoolean("show_day_counter");
            showRealLifeClock = json.getBoolean("show_real_life_clock");
            showRealLifeDate = json.getBoolean("show_real_life_date");
            showBackground = json.getBoolean("show_background");
            showBorder = json.getBoolean("show_border");
            showGlow = json.getBoolean("show_glow");
            showDecorativeParticles = json.getBoolean("show_decorative_particles");

            // Size and scale
            widgetScale = (float) json.optDouble("widget_scale", 1.0);
            clockFontSize = (float) json.optDouble("clock_font_size", 1.0);
            iconSize = (float) json.optDouble("icon_size", 1.0);
            dayCounterSize = (float) json.optDouble("day_counter_size", 1.0);
            realLifeClockSize = (float) json.optDouble("real_life_clock_size", 0.5);

            // Layout
            String layoutName = json.optString("layout", "standard");
            layout = parseLayout(layoutName);

            // Transparency
            backgroundAlpha = (float) json.optDouble("background_alpha", 0.8);
            borderAlpha = (float) json.optDouble("border_alpha", 0.9);
            glowAlpha = (float) json.optDouble("glow_alpha", 0.7);
            secondaryClockAlpha = (float) json.optDouble("secondary_clock_alpha", 0.6);
            decorativeAlpha = (float) json.optDouble("decorative_alpha", 0.5);

            // Theme
            automaticTheme = json.getBoolean("automatic_theme");
            String presetName = json.optString("manual_preset", "morning");
            manualPreset = parsePreset(presetName);

            // Time format
            time24HourFormat = json.getBoolean("time_24_hour_format");

            // Timezone
            timezone = json.optString("timezone", "UTC");

            // Time phase boundaries
            morningEndHour = json.optInt("morning_end_hour", 6);
            dayEndHour = json.optInt("day_end_hour", 18);
            eveningEndHour = json.optInt("evening_end_hour", 21);

            // Animation settings
            animationsEnabled = json.getBoolean("animations_enabled");
            transitionDuration = json.optLong("transition_duration", 2000);
            decorativeParticlesON = json.getBoolean("decorative_particles_on");

            // Keybind names (string-based for persistence)
            openMenuKeyName = json.optString("open_menu_key", "O");
            toggleHUDKeyName = json.optString("toggle_hud_key", "H");
            openEditorKeyName = json.optString("open_editor_key", "J");

            // Widget position (normalized)
            widgetX = (float) json.optDouble("widget_x", 0.5);
            widgetY = (float) json.optDouble("widget_y", 0.5);

            // Position lock
            positionLocked = json.getBoolean("position_locked");

            // HUD Editor state
            hudEditorActive = json.getBoolean("hud_editor_active");

            // Version tracking
            currentVersion = json.optString("current_version", "0.1.0");

            LOGGER("Configuration loaded successfully from " + configFilePath);
        } catch (Exception e) {
            LOGGER("Failed to load config, using defaults. Error: " + e.getMessage());
            // If config is corrupted, use defaults
            useDefaults();
        }
    }

    /**
     * Saves configuration to file.
     * Creates the config directory if it doesn't exist.
     */
    public void saveConfig() {
        try {
            // Create config directory if it doesn't exist
            Path configDir = configFilePath.getParent();
            if (configDir != null) {
                Files.createDirectories(configDir);
            }

            // Build JSON object from configuration
            JSONObject json = new JSONObject();

            // Save all configuration values
            json.put("hud_enabled", hudEnabled);
            json.put("show_minecraft_clock", showMinecraftClock);
            json.put("show_icon", showIcon);
            json.put("show_day_counter", showDayCounter);
            json.put("show_real_life_clock", showRealLifeClock);
            json.put("show_real_life_date", showRealLifeDate);
            json.put("show_background", showBackground);
            json.put("show_border", showBorder);
            json.put("show_glow", showGlow);
            json.put("show_decorative_particles", showDecorativeParticles);

            // Size and scale
            json.put("widget_scale", widgetScale);
            json.put("clock_font_size", clockFontSize);
            json.put("icon_size", iconSize);
            json.put("day_counter_size", dayCounterSize);
            json.put("real_life_clock_size", realLifeClockSize);

            // Layout
            json.put("layout", layout.toString().toLowerCase());

            // Transparency
            json.put("background_alpha", backgroundAlpha);
            json.put("border_alpha", borderAlpha);
            json.put("glow_alpha", glowAlpha);
            json.put("secondary_clock_alpha", secondaryClockAlpha);
            json.put("decorative_alpha", decorativeAlpha);

            // Theme
            json.put("automatic_theme", automaticTheme);
            json.put("manual_preset", manualPreset.toString().toLowerCase());

            // Time format
            json.put("time_24_hour_format", time24HourFormat);

            // Timezone
            json.put("timezone", timezone);

            // Time phase boundaries
            json.put("morning_end_hour", morningEndHour);
            json.put("day_end_hour", dayEndHour);
            json.put("evening_end_hour", eveningEndHour);

            // Animation settings
            json.put("animations_enabled", animationsEnabled);
            json.put("transition_duration", transitionDuration);
            json.put("decorative_particles_on", decorativeParticlesON);

            // Keybind names
            json.put("open_menu_key", openMenuKeyName);
            json.put("toggle_hud_key", toggleHUDKeyName);
            json.put("open_editor_key", openEditorKeyName);

            // Widget position (normalized)
            json.put("widget_x", widgetX);
            json.put("widget_y", widgetY);

            // Position lock
            json.put("position_locked", positionLocked);

            // HUD Editor state
            json.put("hud_editor_active", hudEditorActive);

            // Version tracking
            json.put("current_version", currentVersion);

            // Write to file
            Files.writeString(configFilePath, json.toString(2)); // Pretty print with 2-space indent

            LOGGER("Configuration saved to " + configFilePath);
        } catch (Exception e) {
            LOGGER("Failed to save config: " + e.getMessage());
        }
    }

    /**
     * Resets all configuration to default values.
     */
    public void resetToDefaults() {
        useDefaults();
        saveConfig();
        LOGGER("Configuration reset to defaults.");
    }

    /**
     * Uses default configuration values.
     */
    private void useDefaults() {
        this.hudEnabled = true;
        this.showMinecraftClock = true;
        this.showIcon = true;
        this.showDayCounter = true;
        this.showRealLifeClock = false;
        this.showRealLifeDate = false;
        this.showBackground = true;
        this.showBorder = true;
        this.showGlow = true;
        this.showDecorativeParticles = true;

        this.widgetScale = 1.0f;
        this.clockFontSize = 1.0f;
        this.iconSize = 1.0f;
        this.dayCounterSize = 1.0f;
        this.realLifeClockSize = 0.5f;

        this.layout = WidgetLayout.STANDARD;

        this.backgroundAlpha = 0.8f;
        this.borderAlpha = 0.9f;
        this.glowAlpha = 0.7f;
        this.secondaryClockAlpha = 0.6f;
        this.decorativeAlpha = 0.5f;

        this.automaticTheme = true;
        this.manualPreset = ThemeManager.ThemePreset.MORNING;

        this.time24HourFormat = true;
        this.timezone = "UTC";

        this.morningEndHour = 6;
        this.dayEndHour = 18;
        this.eveningEndHour = 21;

        this.animationsEnabled = true;
        this.transitionDuration = 2000;
        this.decorativeParticlesON = true;

        this.openMenuKeyName = "O";
        this.toggleHUDKeyName = "H";
        this.openEditorKeyName = "J";

        this.widgetX = 0.5f;
        this.widgetY = 0.5f;

        this.positionLocked = false;
        this.hudEditorActive = false;
        this.currentVersion = "0.1.0";
    }

    /**
     * Gets the configuration logger.
     */
    private void LOGGER(String message) {
        if (client != null && client.getLogger() != null) {
            client.getLogger().info("[TimeGlowHUD Config] " + message);
        } else {
            System.out.println("[TimeGlowHUD Config] " + message);
        }
    }

    // Getters and Setters for all configuration properties

    public boolean isHudEnabled() {
        return hudEnabled;
    }

    public void setHudEnabled(boolean hudEnabled) {
        this.hudEnabled = hudEnabled;
    }

    public boolean isShowMinecraftClock() {
        return showMinecraftClock;
    }

    public void setShowMinecraftClock(boolean showMinecraftClock) {
        this.showMinecraftClock = showMinecraftClock;
    }

    public boolean isShowIcon() {
        return showIcon;
    }

    public void setShowIcon(boolean showIcon) {
        this.showIcon = showIcon;
    }

    public boolean isShowDayCounter() {
        return showDayCounter;
    }

    public void setShowDayCounter(boolean showDayCounter) {
        this.showDayCounter = showDayCounter;
    }

    public boolean isShowRealLifeClock() {
        return showRealLifeClock;
    }

    public void setShowRealLifeClock(boolean showRealLifeClock) {
        this.showRealLifeClock = showRealLifeClock;
    }

    public boolean isShowRealLifeDate() {
        return showRealLifeDate;
    }

    public void setShowRealLifeDate(boolean showRealLifeDate) {
        this.showRealLifeDate = showRealLifeDate;
    }

    public boolean isShowBackground() {
        return showBackground;
    }

    public void setShowBackground(boolean showBackground) {
        this.showBackground = showBackground;
    }

    public boolean isShowBorder() {
        return showBorder;
    }

    public void setShowBorder(boolean showBorder) {
        this.showBorder = showBorder;
    }

    public boolean isShowGlow() {
        return showGlow;
    }

    public void setShowGlow(boolean showGlow) {
        this.showGlow = showGlow;
    }

    public boolean isShowDecorativeParticles() {
        return showDecorativeParticles;
    }

    public void setShowDecorativeParticles(boolean showDecorativeParticles) {
        this.showDecorativeParticles = showDecorativeParticles;
    }

    public float getWidgetScale() {
        return widgetScale;
    }

    public void setWidgetScale(float widgetScale) {
        this.widgetScale = widgetScale;
    }

    public float getClockFontSize() {
        return clockFontSize;
    }

    public void setClockFontSize(float clockFontSize) {
        this.clockFontSize = clockFontSize;
    }

    public float getIconSize() {
        return iconSize;
    }

    public void setIconSize(float iconSize) {
        this.iconSize = iconSize;
    }

    public float getDayCounterSize() {
        return dayCounterSize;
    }

    public void setDayCounterSize(float dayCounterSize) {
        this.dayCounterSize = dayCounterSize;
    }

    public float getRealLifeClockSize() {
        return realLifeClockSize;
    }

    public void setRealLifeClockSize(float realLifeClockSize) {
        this.realLifeClockSize = realLifeClockSize;
    }

    public WidgetLayout getLayout() {
        return layout;
    }

    public void setLayout(WidgetLayout layout) {
        this.layout = layout;
    }

    public float getBackgroundAlpha() {
        return backgroundAlpha;
    }

    public void setBackgroundAlpha(float backgroundAlpha) {
        this.backgroundAlpha = backgroundAlpha;
    }

    public float getBorderAlpha() {
        return borderAlpha;
    }

    public void setBorderAlpha(float borderAlpha) {
        this.borderAlpha = borderAlpha;
    }

    public float getGlowAlpha() {
        return glowAlpha;
    }

    public void setGlowAlpha(float glowAlpha) {
        this.glowAlpha = glowAlpha;
    }

    public float getSecondaryClockAlpha() {
        return secondaryClockAlpha;
    }

    public void setSecondaryClockAlpha(float secondaryClockAlpha) {
        this.secondaryClockAlpha = secondaryClockAlpha;
    }

    public float getDecorativeAlpha() {
        return decorativeAlpha;
    }

    public void setDecorativeAlpha(float decorativeAlpha) {
        this.decorativeAlpha = decorativeAlpha;
    }

    public boolean isAutomaticTheme() {
        return automaticTheme;
    }

    public void setAutomaticTheme(boolean automaticTheme) {
        this.automaticTheme = automaticTheme;
    }

    public ThemeManager.ThemePreset getManualPreset() {
        return manualPreset;
    }

    public void setManualPreset(ThemeManager.ThemePreset manualPreset) {
        this.manualPreset = manualPreset;
    }

    public boolean isTime24HourFormat() {
        return time24HourFormat;
    }

    public void setTime24HourFormat(boolean time24HourFormat) {
        this.time24HourFormat = time24HourFormat;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public int getMorningEndHour() {
        return morningEndHour;
    }

    public void setMorningEndHour(int morningEndHour) {
        this.morningEndHour = morningEndHour;
    }

    public int getDayEndHour() {
        return dayEndHour;
    }

    public void setDayEndHour(int dayEndHour) {
        this.dayEndHour = dayEndHour;
    }

    public int getEveningEndHour() {
        return eveningEndHour;
    }

    public void setEveningEndHour(int eveningEndHour) {
        this.eveningEndHour = eveningEndHour;
    }

    public boolean isAnimationsEnabled() {
        return animationsEnabled;
    }

    public void setAnimationsEnabled(boolean animationsEnabled) {
        this.animationsEnabled = animationsEnabled;
    }

    public long getTransitionDuration() {
        return transitionDuration;
    }

    public void setTransitionDuration(long transitionDuration) {
        this.transitionDuration = transitionDuration;
    }

    public boolean isDecorativeParticlesON() {
        return decorativeParticlesON;
    }

    public void setDecorativeParticlesON(boolean decorativeParticlesON) {
        this.decorativeParticlesON = decorativeParticlesON;
    }

    public String getOpenMenuKeyName() {
        return openMenuKeyName;
    }

    public void setOpenMenuKeyName(String openMenuKeyName) {
        this.openMenuKeyName = openMenuKeyName;
    }

    public String getToggleHUDKeyName() {
        return toggleHUDKeyName;
    }

    public void setToggleHUDKeyName(String toggleHUDKeyName) {
        this.toggleHUDKeyName = toggleHUDKeyName;
    }

    public String getOpenEditorKeyName() {
        return openEditorKeyName;
    }

    public void setOpenEditorKeyName(String openEditorKeyName) {
        this.openEditorKeyName = openEditorKeyName;
    }

    public float getWidgetX() {
        return widgetX;
    }

    public void setWidgetX(float widgetX) {
        this.widgetX = widgetX;
    }

    public float getWidgetY() {
        return widgetY;
    }

    public void setWidgetY(float widgetY) {
        this.widgetY = widgetY;
    }

    public boolean isPositionLocked() {
        return positionLocked;
    }

    public void setPositionLocked(boolean positionLocked) {
        this.positionLocked = positionLocked;
    }

    public boolean isHudEditorActive() {
        return hudEditorActive;
    }

    public void setHudEditorActive(boolean hudEditorActive) {
        this.hudEditorActive = hudEditorActive;
    }

    public String getCurrentVersion() {
        return currentVersion;
    }

    public void setCurrentVersion(String currentVersion) {
        this.currentVersion = currentVersion;
    }

    /**
     * Parses a layout string to WidgetLayout enum.
     */
    private WidgetLayout parseLayout(String layoutName) {
        try {
            return WidgetLayout.valueOf(layoutName.toUpperCase());
        } catch (IllegalArgumentException e) {
            return WidgetLayout.STANDARD; // Default to standard
        }
    }

    /**
     * Parses a preset string to ThemePreset enum.
     */
    private ThemeManager.ThemePreset parsePreset(String presetName) {
        try {
            return ThemeManager.ThemePreset.valueOf(presetName.toUpperCase());
        } catch (IllegalArgumentException e) {
            return ThemeManager.ThemePreset.MORNING; // Default to morning
        }
    }
}