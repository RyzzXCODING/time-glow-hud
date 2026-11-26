package com.alpoyy.timeglow.client.screens;

import com.alpoyy.timeglow.common.ThemeManager;
import net.minecraft.client.gui.screens.Screen;

/** Controls themes, custom colors, and visual effects. */
public final class AppearanceScreen extends TimeGlowScreen {
	private static final int[] COLOR_PALETTE = {
			0xFF7B68EE, 0xFFFFB347, 0xFFA0E7FF, 0xFFFF8C42, 0xFF9FA8DA, 0xFF8BC34A, 0xFFFFFFFF
	};

	public AppearanceScreen(Screen parent) {
		super("Appearance", parent);
	}

	@Override
	protected void init() {
		int y = 58;
		addButton(y, "Theme: " + (config.data().automaticTheme ? "AUTOMATIC" : "MANUAL"), () -> {
			config.update(data -> data.automaticTheme = !data.automaticTheme);
			reopen();
		});
		addButton(y + 28, "Preset: " + config.data().manualPreset.getDisplayName(), () -> {
			config.update(data -> {
				ThemeManager.ThemePreset[] values = ThemeManager.ThemePreset.values();
				data.manualPreset = values[(data.manualPreset.ordinal() + 1) % values.length];
				data.automaticTheme = false;
			});
			reopen();
		});
		addButton(y + 56, "Custom colors: " + onOff(config.data().useCustomColors), () -> {
			config.update(data -> data.useCustomColors = !data.useCustomColors);
			reopen();
		});
		addButton(y + 84, "Primary: " + hex(config.data().customPrimaryColor), () -> {
			config.update(data -> data.customPrimaryColor = nextColor(data.customPrimaryColor));
			reopen();
		});
		addButton(y + 112, "Accent: " + hex(config.data().customAccentColor), () -> {
			config.update(data -> data.customAccentColor = nextColor(data.customAccentColor));
			reopen();
		});
		addButton(y + 140, "Background: " + onOff(config.data().showBackground), () -> {
			config.update(data -> data.showBackground = !data.showBackground);
			reopen();
		});
		addButton(y + 168, "Border: " + onOff(config.data().showBorder), () -> {
			config.update(data -> data.showBorder = !data.showBorder);
			reopen();
		});
		addButton(y + 196, "Glow: " + onOff(config.data().showGlow), () -> {
			config.update(data -> data.showGlow = !data.showGlow);
			reopen();
		});
		addButton(y + 224, "Back", () -> open(parent));
	}

	private void reopen() {
		open(new AppearanceScreen(parent));
	}

	private static int nextColor(int current) {
		for (int i = 0; i < COLOR_PALETTE.length; i++) {
			if (COLOR_PALETTE[i] == current) return COLOR_PALETTE[(i + 1) % COLOR_PALETTE.length];
		}
		return COLOR_PALETTE[0];
	}

	private static String hex(int color) {
		return String.format("#%06X", color & 0xFFFFFF);
	}

	private static String onOff(boolean value) {
		return value ? "ON" : "OFF";
	}
}
