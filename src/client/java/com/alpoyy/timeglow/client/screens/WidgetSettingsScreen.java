package com.alpoyy.timeglow.client.screens;

import net.minecraft.client.gui.screens.Screen;

/** Controls widget visibility, layout, scale, and transparency. */
public final class WidgetSettingsScreen extends TimeGlowScreen {
	public WidgetSettingsScreen(Screen parent) {
		super("Widget Settings", parent);
	}

	@Override
	protected void init() {
		int y = 58;
		addButton(y, "Layout: " + config.data().layout.getDisplayName(), () -> {
			config.update(data -> data.layout = data.layout.next());
			reopen();
		});
		addButton(y + 28, "Minecraft clock: " + onOff(config.data().showMinecraftClock), () -> {
			config.update(data -> data.showMinecraftClock = !data.showMinecraftClock);
			reopen();
		});
		addButton(y + 56, "Icon: " + onOff(config.data().showIcon), () -> {
			config.update(data -> data.showIcon = !data.showIcon);
			reopen();
		});
		addButton(y + 84, "Day counter: " + onOff(config.data().showDayCounter), () -> {
			config.update(data -> data.showDayCounter = !data.showDayCounter);
			reopen();
		});
		addButton(y + 112, "Particles: " + onOff(config.data().showDecorativeParticles), () -> {
			config.update(data -> data.showDecorativeParticles = !data.showDecorativeParticles);
			reopen();
		});
		addButton(y + 140, "Widget scale: " + percent(config.data().widgetScale) + "  [-]", () -> {
			config.update(data -> data.widgetScale = Math.max(0.5F, data.widgetScale - 0.1F));
			reopen();
		});
		addButton(y + 168, "Widget scale: " + percent(config.data().widgetScale) + "  [+]", () -> {
			config.update(data -> data.widgetScale = Math.min(2.0F, data.widgetScale + 0.1F));
			reopen();
		});
		addButton(y + 196, "Background alpha: " + percent(config.data().backgroundAlpha) + "  [-]", () -> {
			config.update(data -> data.backgroundAlpha = Math.max(0.0F, data.backgroundAlpha - 0.1F));
			reopen();
		});
		addButton(y + 224, "Background alpha: " + percent(config.data().backgroundAlpha) + "  [+]", () -> {
			config.update(data -> data.backgroundAlpha = Math.min(1.0F, data.backgroundAlpha + 0.1F));
			reopen();
		});
		addButton(y + 252, "Position lock: " + onOff(config.data().positionLocked), () -> {
			config.update(data -> data.positionLocked = !data.positionLocked);
			reopen();
		});
		addButton(y + 280, "Back", () -> open(parent));
	}

	private void reopen() {
		open(new WidgetSettingsScreen(parent));
	}

	private static String percent(float value) {
		return Math.round(value * 100) + "%";
	}

	private static String onOff(boolean value) {
		return value ? "ON" : "OFF";
	}
}
