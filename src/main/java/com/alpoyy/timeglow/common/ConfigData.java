package com.alpoyy.timeglow.common;

import com.alpoyy.timeglow.TimeGlowHUD;

import java.util.Objects;

/**
 * Serializable configuration model. All positions and sizes are normalized
 * (0.0 - 1.0) so they survive GUI scale and resolution changes.
 */
public final class ConfigData {
	public boolean hudEnabled = true;
	public boolean showMinecraftClock = true;
	public boolean showIcon = true;
	public boolean showDayCounter = true;
	public boolean showRealLifeClock = false;
	public boolean showRealLifeDate = false;
	public boolean showBackground = true;
	public boolean showBorder = true;
	public boolean showGlow = true;
	public boolean showDecorativeParticles = true;

	public float widgetScale = 1.0F;
	public float clockFontSize = 1.0F;
	public float iconSize = 1.0F;
	public float dayCounterSize = 1.0F;
	public float realLifeClockSize = 0.6F;

	public WidgetLayout layout = WidgetLayout.STANDARD;

	public float backgroundAlpha = 0.78F;
	public float borderAlpha = 0.95F;
	public float glowAlpha = 0.70F;

	public boolean automaticTheme = true;
	public ThemeManager.ThemePreset manualPreset = ThemeManager.ThemePreset.MORNING;
	public boolean useCustomColors = false;
	public int customPrimaryColor = 0xFF7B68EE;
	public int customAccentColor = 0xFFFFB347;

	public boolean time24HourFormat = true;
	public String timezone = "UTC";

	public int morningEndHour = 6;
	public int dayEndHour = 18;
	public int eveningEndHour = 21;

	public boolean animationsEnabled = true;
	public int transitionDurationMs = 2000;

	public float widgetX = 0.39F;
	public float widgetY = 0.03F;
	public float widgetWidth = 0.22F;
	public float widgetHeight = 0.13F;
	public boolean positionLocked = false;

	public String openMenuKey = "O";
	public String toggleHudKey = "H";
	public String openEditorKey = "J";

	public String version = TimeGlowHUD.MOD_VERSION;

	public ConfigData() {
	}

	public ConfigData(ConfigData source) {
		Objects.requireNonNull(source, "source");
		this.hudEnabled = source.hudEnabled;
		this.showMinecraftClock = source.showMinecraftClock;
		this.showIcon = source.showIcon;
		this.showDayCounter = source.showDayCounter;
		this.showRealLifeClock = source.showRealLifeClock;
		this.showRealLifeDate = source.showRealLifeDate;
		this.showBackground = source.showBackground;
		this.showBorder = source.showBorder;
		this.showGlow = source.showGlow;
		this.showDecorativeParticles = source.showDecorativeParticles;
		this.widgetScale = source.widgetScale;
		this.clockFontSize = source.clockFontSize;
		this.iconSize = source.iconSize;
		this.dayCounterSize = source.dayCounterSize;
		this.realLifeClockSize = source.realLifeClockSize;
		this.layout = source.layout;
		this.backgroundAlpha = source.backgroundAlpha;
		this.borderAlpha = source.borderAlpha;
		this.glowAlpha = source.glowAlpha;
		this.automaticTheme = source.automaticTheme;
		this.manualPreset = source.manualPreset;
		this.useCustomColors = source.useCustomColors;
		this.customPrimaryColor = source.customPrimaryColor;
		this.customAccentColor = source.customAccentColor;
		this.time24HourFormat = source.time24HourFormat;
		this.timezone = source.timezone;
		this.morningEndHour = source.morningEndHour;
		this.dayEndHour = source.dayEndHour;
		this.eveningEndHour = source.eveningEndHour;
		this.animationsEnabled = source.animationsEnabled;
		this.transitionDurationMs = source.transitionDurationMs;
		this.widgetX = source.widgetX;
		this.widgetY = source.widgetY;
		this.widgetWidth = source.widgetWidth;
		this.widgetHeight = source.widgetHeight;
		this.positionLocked = source.positionLocked;
		this.openMenuKey = source.openMenuKey;
		this.toggleHudKey = source.toggleHudKey;
		this.openEditorKey = source.openEditorKey;
		this.version = source.version;
	}

	/** Clamps every user-editable value into a safe range. */
	public ConfigData sanitized() {
		ConfigData copy = new ConfigData(this);
		copy.widgetScale = clamp(copy.widgetScale, 0.5F, 2.0F);
		copy.clockFontSize = clamp(copy.clockFontSize, 0.5F, 2.0F);
		copy.iconSize = clamp(copy.iconSize, 0.5F, 2.0F);
		copy.dayCounterSize = clamp(copy.dayCounterSize, 0.5F, 2.0F);
		copy.realLifeClockSize = clamp(copy.realLifeClockSize, 0.4F, 1.5F);
		copy.backgroundAlpha = clamp(copy.backgroundAlpha, 0.0F, 1.0F);
		copy.borderAlpha = clamp(copy.borderAlpha, 0.0F, 1.0F);
		copy.glowAlpha = clamp(copy.glowAlpha, 0.0F, 1.0F);
		copy.transitionDurationMs = clamp(copy.transitionDurationMs, 0, 10_000);

		copy.morningEndHour = clamp(copy.morningEndHour, 1, 21);
		copy.dayEndHour = clamp(copy.dayEndHour, copy.morningEndHour + 1, 22);
		copy.eveningEndHour = clamp(copy.eveningEndHour, copy.dayEndHour + 1, 23);

		copy.widgetX = clamp(copy.widgetX, 0.0F, 1.0F);
		copy.widgetY = clamp(copy.widgetY, 0.0F, 1.0F);
		copy.widgetWidth = clamp(copy.widgetWidth, 0.10F, 0.90F);
		copy.widgetHeight = clamp(copy.widgetHeight, 0.06F, 0.60F);
		if (copy.widgetX + copy.widgetWidth > 1.0F) copy.widgetX = 1.0F - copy.widgetWidth;
		if (copy.widgetY + copy.widgetHeight > 1.0F) copy.widgetY = 1.0F - copy.widgetHeight;

		if (copy.layout == null) copy.layout = WidgetLayout.STANDARD;
		if (copy.manualPreset == null) copy.manualPreset = ThemeManager.ThemePreset.MORNING;
		if (copy.timezone == null || copy.timezone.isBlank()) copy.timezone = "UTC";
		if (copy.openMenuKey == null) copy.openMenuKey = "O";
		if (copy.toggleHudKey == null) copy.toggleHudKey = "H";
		if (copy.openEditorKey == null) copy.openEditorKey = "J";
		copy.version = TimeGlowHUD.MOD_VERSION;
		return copy;
	}

	private static float clamp(float value, float min, float max) {
		return Math.max(min, Math.min(max, value));
	}

	private static int clamp(int value, int min, int max) {
		return Math.max(min, Math.min(max, value));
	}
}
