package com.alpoyy.timeglow.common;

import com.alpoyy.timeglow.common.TimePhase;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Formatting;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Manages theme colors based on Minecraft time phases.
 * Supports both automatic (time-based) and manual (user-selected) theme modes.
 */
public class ThemeManager {
    private final TimeManager timeManager;
    private boolean automaticMode;
    private ThemePreset currentPreset;
    private long lastTransitionTime;
    private long transitionDuration;
    private float transitionProgress;

    // Color presets for each time phase - matching the design system
    private static final Map<TimePhase, ThemePreset> PRESET_MAP;

    static {
        PRESET_MAP = new HashMap<>();
        PRESET_MAP.put(TimePhase.MORNING, new ThemePreset(
                "Morning",
                new Color(0x9FA8DA), // Lavender soft purple
                new Color(0xFFB347), // Amber/orange highlights
                new Color(0xFFD700), // Gold accent
                new Color(0x8BC34A), // Light green decorative
                TimePhase.MORNING.getBaseColor()
        ));
        PRESET_MAP.put(TimePhase.DAY, new ThemePreset(
                "Daylight",
                new Color(0xA0E7FF), // Cyan light blue
                new Color(0xFFFFFF), // White-blue glow
                new Color(0xD0E7FF), // Bright blue accent
                new Color(0x1976D2), // Strong cyan
                TimePhase.DAY.getBaseColor()
        ));
        PRESET_MAP.put(TimePhase.EVENING, new ThemePreset(
                "Sunset",
                new Color(0xFF8C42), // Coral/soft red
                new Color(0xFF6B6B), // Warm amber
                new Color(0xFFA726), // Orange-red gradient
                new Color(0xFB8C00), // Warm amber accent
                TimePhase.EVENING.getBaseColor()
        ));
        PRESET_MAP.put(TimePhase.NIGHT, new ThemePreset(
                "Night",
                new Color(0x7B68EE), // Dark purple/violet
                new Color(0x9B59B6), // Neon purple glow
                new Color(0x6C5CE7), // Deep purple accent
                new Color(0x5D4157), // Dark glass
                TimePhase.NIGHT.getBaseColor()
        ));
    }

    public ThemeManager() {
        this.timeManager = new TimeManager();
        this.automaticMode = true;
        this.currentPreset = ThemePreset.MORNING;
        this.transitionDuration = 2000; // 2 seconds default
        this.lastTransitionTime = System.currentTimeMillis();
        this.transitionProgress = 0.0f;
    }

    public ThemeManager(boolean automaticMode) {
        this.timeManager = new TimeManager();
        this.automaticMode = automaticMode;
        this.currentPreset = ThemePreset.MORNING;
        this.transitionDuration = 2000;
        this.lastTransitionTime = System.currentTimeMillis();
        this.transitionProgress = 0.0f;
    }

    /**
     * Gets the current theme preset based on Minecraft world time.
     */
    public ThemePreset getCurrentPreset(net.minecraft.world.World world) {
        if (automaticMode && world != null) {
            TimePhase phase = timeManager.getTimePhase(world);
            currentPreset = PRESET_MAP.getOrDefault(phase, ThemePreset.MORNING);
            updateTransition(world);
        }
        return currentPreset;
    }

    /**
     * Updates the transition progress based on time elapsed.
     */
    private void updateTransition(net.minecraft.world.World world) {
        if (world == null) {
            transitionProgress = 0.0f;
            return;
        }

        long now = System.currentTimeMillis();
        long elapsed = now - lastTransitionTime;
        transitionProgress = Math.min(elapsed / (float) transitionDuration, 1.0f);

        // If transition is complete, update the preset and reset timer
        if (transitionProgress >= 1.0f) {
            transitionProgress = 0.0f;
            lastTransitionTime = now;
            // Preset will be updated on next call
        }
    }

    /**
     * Gets the current theme preset (manual mode returns the selected preset).
     */
    public ThemePreset getSelectedPreset() {
        return automaticMode ? currentPreset : ThemePreset.MANUAL;
    }

    /**
     * Sets automatic mode (colors change with Minecraft time).
     */
    public void setAutomaticMode(boolean automaticMode) {
        this.automaticMode = automaticMode;
        if (automaticMode) {
            // Will be triggered on next world access
        }
    }

    /**
     * Sets manual mode with a specific preset.
     */
    public void setManualPreset(ThemePreset preset) {
        this.automaticMode = false;
        this.currentPreset = preset;
    }

    /**
     * Sets the transition duration in milliseconds.
     */
    public void setTransitionDuration(long duration) {
        this.transitionDuration = duration;
    }

    /**
     * Gets the current transition progress (0.0 to 1.0).
     */
    public float getTransitionProgress() {
        return transitionProgress;
    }

    /**
     * Gets interpolated color based on transition progress.
     */
    public Color getInterpolatedColor(ThemePreset preset, float progress) {
        // Interpolate between base color and accent color based on progress
        int r = (int) (preset.baseColor.getRed() + (preset.accentColor.getRed() - preset.baseColor.getRed()) * progress);
        int g = (int) (preset.baseColor.getGreen() + (preset.accentColor.getGreen() - preset.baseColor.getGreen()) * progress);
        int b = (int) (preset.baseColor.getBlue() + (preset.accentColor.getBlue() - preset.baseColor.getBlue()) * progress);
        return new Color(r, g, b);
    }

    /**
     * Gets the primary accent color for the current theme.
     */
    public Color getPrimaryAccent(net.minecraft.world.World world) {
        if (world == null) {
            return automaticMode ? getSelectedPreset().baseColor : getSelectedPreset().accentColor;
        }
        ThemePreset preset = getCurrentPreset(world);
        return getInterpolatedColor(preset, transitionProgress);
    }

    /**
     * Gets the border color for the current theme.
     */
    public Color getBorderColor(net.minecraft.world.World world) {
        if (world == null) {
            return automaticMode ? getSelectedPreset().borderColor : getSelectedPreset().accentColor;
        }
        ThemePreset preset = getCurrentPreset(world);
        // Border is slightly darker than accent with gradient
        return preset.borderColor;
    }

    /**
     * Gets the glow color for the current theme.
     */
    public Color getGlowColor(net.minecraft.world.World world) {
        if (world == null) {
            return automaticMode ? getSelectedPreset().glowColor : getSelectedPreset().accentColor;
        }
        ThemePreset preset = getCurrentPreset(world);
        return preset.glowColor;
    }

    /**
     * Gets the background tint color for the current theme.
     */
    public Color getBackgroundTint(net.minecraft.world.World world) {
        if (world == null) {
            return automaticMode ? getSelectedPreset().backgroundTint : Color.BLACK;
        }
        ThemePreset preset = getCurrentPreset(world);
        return preset.backgroundTint;
    }

    /**
     * Gets the secondary text accent color for the current theme.
     */
    public Color getSecondaryAccent(net.minecraft.world.World world) {
        if (world == null) {
            return automaticMode ? getSelectedPreset().secondaryAccent : Color.WHITE;
        }
        ThemePreset preset = getCurrentPreset(world);
        return preset.secondaryAccent;
    }

    /**
     * Gets the icon color/state for the current time phase.
     */
    public String getIconState(net.minecraft.world.World world) {
        if (world == null) {
            return "night";
        }
        TimePhase phase = timeManager.getTimePhase(world);
        return phase.name().toLowerCase();
    }

    /**
     * Gets the icon name for the current time phase.
     */
    public String getIconName(net.minecraft.world.World world) {
        if (world == null) {
            return "moon";
        }
        TimePhase phase = timeManager.getTimePhase(world);
        return switch (phase) {
            case MORNING -> "sunrise";
            case DAY -> "sun";
            case EVENING -> "sunset";
            case NIGHT -> "moon";
        };
    }

    /**
     * Gets the hour display text with appropriate AM/PM or time phase indicator.
     */
    public String getDisplayText(net.minecraft.world.World world) {
        if (world == null) {
            return "00:00";
        }
        TimePhase phase = timeManager.getTimePhase(world);
        String icon = getIconName(world);
        String time = timeManager.getFormattedTime(world);
        return String.format("%s %s", icon, time);
    }

    /**
     * Data class for theme preset colors.
     */
    public static class ThemePreset {
        public final String name;
        public final Color baseColor; // Background/primary tint
        public final Color accentColor; // Primary accent/glow
        public final Color borderColor; // Border color
        public final Color glowColor; // Glow effect color (derived from accent)
        public final Color secondaryAccent; // Secondary text accents
        public final Color backgroundTint; // Background tint

        public ThemePreset(String name, Color baseColor, Color accentColor, Color borderColor, Color secondaryAccent, Color backgroundTint) {
            this.name = name;
            this.baseColor = baseColor;
            this.accentColor = accentColor;
            this.borderColor = borderColor;
            // Derive glow color from accent color - make it slightly brighter/glowing
            this.glowColor = new Color(
                Math.min(255, accentColor.getRed() + 50),
                Math.min(255, accentColor.getGreen() + 50),
                Math.min(255, accentColor.getBlue() + 50)
            );
            this.secondaryAccent = secondaryAccent;
            this.backgroundTint = backgroundTint;
        }
    }
}