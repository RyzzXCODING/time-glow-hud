package com.alpoyy.timeglow.render;

import com.alpoyy.timeglow.common.TimeManager;
import com.alpoyy.timeglow.common.TimePhase;
import com.alpoyy.timeglow.common.ThemeManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Identifier;

import java.util.HashMap;
import java.util.Map;

/**
 * Handles icon rendering based on Minecraft time phases.
 * Icons change automatically according to the current time of day.
 */
public class IconRenderer {
    private final TimeManager timeManager;
    private final ThemeManager themeManager;

    // Map of icon identifiers for each time phase
    // In a full implementation, these would be actual texture icons
    // For now, we use character-based icons that are rendered with theme colors
    private static final Map<String, Identifier> ICON_MAP;

    static {
        ICON_MAP = new HashMap<>();
        // Initialize with placeholder/empty identifiers - actual textures
        // would be loaded from assets during mod initialization
        ICON_MAP.put("sunrise", null);
        ICON_MAP.put("sun", null);
        ICON_MAP.put("sunset", null);
        ICON_MAP.put("moon", null);
        ICON_MAP.put("clock", null);
        ICON_MAP.put("calendar", null);
    }

    public IconRenderer() {
        this.timeManager = new TimeManager();
        this.themeManager = new ThemeManager();
    }

    public IconRenderer(TimeManager timeManager, ThemeManager themeManager) {
        this.timeManager = timeManager;
        this.themeManager = themeManager;
    }

    /**
     * Gets the Identifier for the icon based on time phase and theme preset.
     *
     * @param iconState The time phase state (sunrise, sun, sunset, moon)
     * @param preset    The current theme preset
     * @return Identifier for the icon, or null if not available
     */
    public Identifier getIconIdentifier(String iconState, ThemeManager.ThemePreset preset) {
        // Try to get from the map
        Identifier id = ICON_MAP.get(iconState);
        if (id != null) {
            return id;
        }

        // For now, return null and the rendering code will use character-based icons
        // In a full implementation, this would load/return actual texture icons
        return null;
    }

    /**
     * Gets the icon character for the given state.
     * Used as fallback when textures are not available.
     */
    public String getIconCharacter(String iconState) {
        return switch (iconState.toLowerCase()) {
            case "sunrise" -> "☀";
            case "sun" -> "☼";
            case "sunset" -> "☾";
            case "moon" -> "☽";
            case "night" -> "☾";
            default -> "⏰";
        };
    }

    /**
     * Gets the icon color based on the theme preset.
     * This determines the color the icon will be rendered in.
     */
    public Color getIconColor(ThemeManager.ThemePreset preset) {
        if (preset == null) return Color.WHITE;
        return preset.accentColor != null ? preset.accentColor : Color.WHITE;
    }

    /**
     * Gets the appropriate icon state based on Minecraft world time.
     */
    public String getCurrentIconState(MinecraftClient client) {
        if (client.world == null) {
            return "night";
        }
        TimePhase phase = timeManager.getTimePhase(client.world);
        return phase.name().toLowerCase();
    }

    /**
     * Gets the appropriate icon name based on Minecraft world time.
     */
    public String getCurrentIconName(MinecraftClient client) {
        if (client.world == null) {
            return "moon";
        }
        TimePhase phase = timeManager.getTimePhase(client.world);
        return switch (phase) {
            case MORNING -> "sunrise";
            case DAY -> "sun";
            case EVENING -> "sunset";
            case NIGHT -> "moon";
        };
    }

    /**
     * Registers an icon texture identifier for a specific phase.
     * This allows resource packs and mod authors to provide custom icons.
     */
    public void registerIcon(String phase, Identifier identifier) {
        ICON_MAP.put(phase.toLowerCase(), identifier);
    }

    /**
     * Gets all registered icon states.
     */
    public String[] getAvailableIcons() {
        return new String[]{"sunrise", "sun", "sunset", "moon", "clock", "calendar"};
    }

    /**
     * Checks if a specific icon is available/registered.
     */
    public boolean hasIcon(String iconState) {
        return ICON_MAP.containsKey(iconState.toLowerCase());
    }
}