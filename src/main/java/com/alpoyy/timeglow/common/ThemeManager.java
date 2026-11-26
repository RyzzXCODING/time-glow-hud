package com.alpoyy.timeglow.common;

/**
 * Theme presets and color helpers. Colors are packed 0xAARRGGBB integers.
 */
public final class ThemeManager {
	private ThemeManager() {
	}

	public enum ThemePreset {
		MORNING("Morning", 0xAA9FA8DA, 0xFFFFB347, 0xFF8BC34A, 0xFFFFD700, 0x99111723),
		DAY("Daylight", 0xFFA0E7FF, 0xFFFFFFFF, 0xFF1976D2, 0xFFD0E7FF, 0x9908141F),
		EVENING("Sunset", 0xFFFF8C42, 0xFFFF6B6B, 0xFFFB8C00, 0xFFFFA726, 0x99201116),
		NIGHT("Night", 0xFF7B68EE, 0xFF9B59B6, 0xFF5D4157, 0xFF6C5CE7, 0x99110B1F),
		CUSTOM("Custom", 0xFF7B68EE, 0xFFFFB347, 0xFF1976D2, 0xFFFFD700, 0x99111723);

		private final String displayName;
		public final int baseColor;
		public final int accentColor;
		public final int borderColor;
		public final int glowColor;
		public final int secondaryColor;
		public final int backgroundColor;

		ThemePreset(String displayName, int baseColor, int accentColor, int borderColor, int secondaryColor, int backgroundColor) {
			this.displayName = displayName;
			this.baseColor = baseColor;
			this.accentColor = accentColor;
			this.borderColor = borderColor;
			this.glowColor = brighten(accentColor, 40);
			this.secondaryColor = secondaryColor;
			this.backgroundColor = backgroundColor;
		}

		public String getDisplayName() {
			return displayName;
		}
	}

	public static ThemePreset forPhase(TimePhase phase) {
		if (phase == null) return ThemePreset.NIGHT;
		return switch (phase) {
			case MORNING -> ThemePreset.MORNING;
			case DAY -> ThemePreset.DAY;
			case EVENING -> ThemePreset.EVENING;
			case NIGHT -> ThemePreset.NIGHT;
		};
	}

	public static ThemePreset presetByName(String name) {
		if (name == null) return ThemePreset.MORNING;
		for (ThemePreset preset : ThemePreset.values()) {
			if (preset.name().equalsIgnoreCase(name)) return preset;
		}
		return ThemePreset.MORNING;
	}

	public static int withAlpha(int color, float alpha) {
		int a = Math.max(0, Math.min(255, Math.round(alpha * 255.0F)));
		return (color & 0x00FFFFFF) | (a << 24);
	}

	public static int brighten(int color, int amount) {
		int r = Math.min(255, ((color >>> 16) & 0xFF) + amount);
		int g = Math.min(255, ((color >>> 8) & 0xFF) + amount);
		int b = Math.min(255, (color & 0xFF) + amount);
		return (color & 0xFF000000) | (r << 16) | (g << 8) | b;
	}

	public static int rgb(int red, int green, int blue) {
		return 0xFF000000
				| ((Math.max(0, Math.min(255, red)) & 0xFF) << 16)
				| ((Math.max(0, Math.min(255, green)) & 0xFF) << 8)
				| (Math.max(0, Math.min(255, blue)) & 0xFF);
	}
}
