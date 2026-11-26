package com.alpoyy.timeglow.client.screens;

import net.minecraft.client.gui.screens.Screen;

/** Central menu opened with the TimeGlow HUD keybind (default: O). */
public final class MainMenuScreen extends TimeGlowScreen {
	public MainMenuScreen(Screen parent) {
		super("TimeGlow HUD", parent);
	}

	@Override
	protected void init() {
		int y = 58;
		addButton(y, "HUD Editor  [J]", () -> open(new HUDEditorScreen(this)));
		addButton(y + 30, "Appearance", () -> open(new AppearanceScreen(this)));
		addButton(y + 60, "Time Settings", () -> open(new TimeSettingsScreen(this)));
		addButton(y + 90, "Widget Settings", () -> open(new WidgetSettingsScreen(this)));
		addButton(y + 120, "About", () -> open(new AboutScreen(this)));
		addButton(y + 150, config.data().hudEnabled ? "HUD: ON (click to toggle)" : "HUD: OFF (click to toggle)", () -> {
			config.update(data -> data.hudEnabled = !data.hudEnabled);
			open(new MainMenuScreen(parent));
		});
		addButton(y + 180, "Reset to Defaults", () -> {
			config.resetToDefaults();
			open(new MainMenuScreen(parent));
		});
		addButton(y + 210, "Close", () -> open(parent));
	}
}
