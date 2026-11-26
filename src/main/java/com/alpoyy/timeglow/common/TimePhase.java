package com.alpoyy.timeglow.common;

/**
 * The four visual phases used by TimeGlow HUD.
 */
public enum TimePhase {
	MORNING("Morning", 0),
	DAY("Day", 1),
	EVENING("Evening", 2),
	NIGHT("Night", 3);

	private final String displayName;
	private final int baseColor;

	TimePhase(String displayName, int baseColor) {
		this.displayName = displayName;
		this.baseColor = baseColor;
	}

	public String getDisplayName() {
		return displayName;
	}

	public int getBaseColor() {
		return baseColor;
	}

	/** Resolves a phase using the built-in 6/18/21 boundaries. */
	public static TimePhase fromHour(int hour) {
		return fromHour(hour, 6, 18, 21);
	}

	/** Resolves a phase using configurable boundaries (in Minecraft hours). */
	public static TimePhase fromHour(int hour, int morningEnd, int dayEnd, int eveningEnd) {
		int normalized = Math.floorMod(hour, 24);
		int morning = clampBoundary(morningEnd, 1, dayEnd - 1);
		int day = clampBoundary(dayEnd, morning + 1, eveningEnd - 1);
		int evening = clampBoundary(eveningEnd, day + 1, 23);

		if (normalized < morning) return MORNING;
		if (normalized < day) return DAY;
		if (normalized < evening) return EVENING;
		return NIGHT;
	}

	/** Interpolates two packed 0xRRGGBB colors (alpha is preserved from {@code fromColor}). */
	public static int lerpColor(float progress, int fromColor, int toColor) {
		float t = Math.max(0.0F, Math.min(1.0F, progress));
		int a1 = (fromColor >>> 24) & 0xFF;
		int r1 = (fromColor >>> 16) & 0xFF;
		int g1 = (fromColor >>> 8) & 0xFF;
		int b1 = fromColor & 0xFF;
		int a2 = (toColor >>> 24) & 0xFF;
		int r2 = (toColor >>> 16) & 0xFF;
		int g2 = (toColor >>> 8) & 0xFF;
		int b2 = toColor & 0xFF;
		int a = (int) (a1 + (a2 - a1) * t);
		int r = (int) (r1 + (r2 - r1) * t);
		int g = (int) (g1 + (g2 - g1) * t);
		int b = (int) (b1 + (b2 - b1) * t);
		return (a << 24) | (r << 16) | (g << 8) | b;
	}

	private static int clampBoundary(int value, int min, int max) {
		if (max < min) max = min;
		return Math.max(min, Math.min(max, value));
	}
}
