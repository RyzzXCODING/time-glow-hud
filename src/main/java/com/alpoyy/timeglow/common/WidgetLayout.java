package com.alpoyy.timeglow.common;

/**
 * Enum defining the available widget layout modes.
 * These layouts determine how the clock, icon, day counter, and real-life clock
 * are arranged within the widget.
 */
public enum WidgetLayout {
    STANDARD("Standard"),
    COMPACT("Compact"),
    HORIZONTAL("Horizontal"),
    VERTICAL("Vertical"),
    CLOCK_ONLY("Clock-only");

    private final String displayName;

    WidgetLayout(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }

    /**
     * Gets the WidgetLayout from a string name.
     */
    public static WidgetLayout fromString(String layoutName) {
        try {
            return valueOf(layoutName.toUpperCase());
        } catch (IllegalArgumentException e) {
            return STANDARD; // Default fallback
        }
    }
}