package com.alpoyy.timeglow.common;

public enum TimePhase {
    MORNING("Morning", 0, 6),
    DAY("Day", 6, 18),
    EVENING("Evening", 18, 21),
    NIGHT("Night", 21, 24);

    private final String displayName;
    private final int startHour;
    private final int endHour;

    TimePhase(String displayName, int startHour, int endHour) {
        this.displayName = displayName;
        this.startHour = startHour;
        this.endHour = endHour;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getStartHour() {
        return startHour;
    }

    public int getEndHour() {
        return endHour;
    }

    /**
     * Gets the TimePhase from a specific hour (0-23).
     */
    public static TimePhase fromHour(int hour) {
        if (hour >= 0 && hour < 6) {
            return MORNING;
        } else if (hour >= 6 && hour < 18) {
            return DAY;
        } else if (hour >= 18 && hour < 21) {
            return EVENING;
        } else {
            return NIGHT;
        }
    }

    /**
     * Gets the interpolated color between two theme colors based on phase progress.
     *
     * @param progress Value from 0.0 to 1.0 representing progress within the phase
     * @param fromColor The starting color of the phase
     * @param toColor The ending color of the phase
     * @return Interpolated color
     */
    public static int lerpColor(float progress, int fromColor, int toColor) {
        int r1 = (fromColor >> 16) & 255;
        int g1 = (fromColor >> 8) & 255;
        int b1 = fromColor & 255;

        int r2 = (toColor >> 16) & 255;
        int g2 = (toColor >> 8) & 255;
        int b2 = toColor & 255;

        int r = (int) (r1 + (r2 - r1) * progress);
        int g = (int) (g1 + (g2 - g1) * progress);
        int b = (int) (b1 + (b2 - b1) * progress);

        return (r << 16) | (g << 8) | b;
    }

    /**
     * Gets the base color for this phase (without interpolation).
     */
    public int getBaseColor() {
        return switch (this) {
            case MORNING -> 0x9FA8DA; // Lavender/cyan-ish morning
            case DAY -> 0xA0E7FF; // Bright blue daytime
            case EVENING -> 0xFF8C42; // Sunset orange
            case NIGHT -> 0x7B68EE; // Purple neon night
        };
    }
}