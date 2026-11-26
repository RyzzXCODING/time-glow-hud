package com.alpoyy.timeglow.client.screens;

import net.minecraft.client.gui.screens.Screen;

/** Controls time format, real-world clock, timezone, and phase boundaries. */
public final class TimeSettingsScreen extends TimeGlowScreen {
	private static final String[] TIMEZONES = {
			"UTC", "local", "America/New_York", "Europe/London", "Asia/Jakarta", "Asia/Tokyo", "Australia/Sydney"
	};

	public TimeSettingsScreen(Screen parent) {
		super("Time Settings", parent);
	}

	@Override
	protected void init() {
		int y = 58;
		addButton(y, "Format: " + (config.data().time24HourFormat ? "24 HOUR" : "12 HOUR"), () -> {
			config.update(data -> data.time24HourFormat = !data.time24HourFormat);
			reopen();
		});
		addButton(y + 28, "Real clock: " + onOff(config.data().showRealLifeClock), () -> {
			config.update(data -> data.showRealLifeClock = !data.showRealLifeClock);
			reopen();
		});
		addButton(y + 56, "Real date: " + onOff(config.data().showRealLifeDate), () -> {
			config.update(data -> data.showRealLifeDate = !data.showRealLifeDate);
			reopen();
		});
		addButton(y + 84, "Timezone: " + config.data().timezone, () -> {
			config.update(data -> {
				int index = 0;
				for (int i = 0; i < TIMEZONES.length; i++) {
					if (TIMEZONES[i].equalsIgnoreCase(data.timezone)) index = i;
				}
				data.timezone = TIMEZONES[(index + 1) % TIMEZONES.length];
			});
			reopen();
		});
		addButton(y + 112, "Morning ends: " + config.data().morningEndHour + ":00  [-]", () -> {
			config.update(data -> data.morningEndHour = Math.max(1, data.morningEndHour - 1));
			reopen();
		});
		addButton(y + 140, "Morning ends: " + config.data().morningEndHour + ":00  [+]", () -> {
			config.update(data -> data.morningEndHour = Math.min(data.dayEndHour - 1, data.morningEndHour + 1));
			reopen();
		});
		addButton(y + 168, "Day ends: " + config.data().dayEndHour + ":00  [-]", () -> {
			config.update(data -> data.dayEndHour = Math.max(data.morningEndHour + 1, data.dayEndHour - 1));
			reopen();
		});
		addButton(y + 196, "Day ends: " + config.data().dayEndHour + ":00  [+]", () -> {
			config.update(data -> data.dayEndHour = Math.min(data.eveningEndHour - 1, data.dayEndHour + 1));
			reopen();
		});
		addButton(y + 224, "Evening ends: " + config.data().eveningEndHour + ":00  [-]", () -> {
			config.update(data -> data.eveningEndHour = Math.max(data.dayEndHour + 1, data.eveningEndHour - 1));
			reopen();
		});
		addButton(y + 252, "Evening ends: " + config.data().eveningEndHour + ":00  [+]", () -> {
			config.update(data -> data.eveningEndHour = Math.min(23, data.eveningEndHour + 1));
			reopen();
		});
		addButton(y + 280, "Animations: " + onOff(config.data().animationsEnabled), () -> {
			config.update(data -> data.animationsEnabled = !data.animationsEnabled);
			reopen();
		});
		addButton(y + 308, "Back", () -> open(parent));
	}

	private void reopen() {
		open(new TimeSettingsScreen(parent));
	}

	private static String onOff(boolean value) {
		return value ? "ON" : "OFF";
	}
}
