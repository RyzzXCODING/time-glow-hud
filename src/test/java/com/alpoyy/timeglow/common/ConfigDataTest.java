package com.alpoyy.timeglow.common;

import com.google.gson.Gson;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ConfigDataTest {
	private static final Gson GSON = new Gson();

	@Test
	void defaultsAreComplete() {
		ConfigData data = new ConfigData().sanitized();
		assertTrue(data.hudEnabled);
		assertTrue(data.showMinecraftClock);
		assertTrue(data.showIcon);
		assertTrue(data.showDayCounter);
		assertFalse(data.showRealLifeClock);
		assertTrue(data.automaticTheme);
		assertTrue(data.time24HourFormat);
		assertEquals("UTC", data.timezone);
		assertEquals(6, data.morningEndHour);
		assertEquals(18, data.dayEndHour);
		assertEquals(21, data.eveningEndHour);
		assertEquals("O", data.openMenuKey);
		assertEquals("H", data.toggleHudKey);
		assertEquals("J", data.openEditorKey);
	}

	@Test
	void sanitizeClampsValuesAndKeepsWidgetOnScreen() {
		ConfigData data = new ConfigData();
		data.widgetScale = 99.0F;
		data.backgroundAlpha = -4.0F;
		data.widgetX = 0.95F;
		data.widgetY = 0.95F;
		data.widgetWidth = 0.5F;
		data.widgetHeight = 0.5F;
		data.morningEndHour = 99;
		data.dayEndHour = 99;
		data.eveningEndHour = 99;
		ConfigData clean = data.sanitized();

		assertEquals(2.0F, clean.widgetScale);
		assertEquals(0.0F, clean.backgroundAlpha);
		assertEquals(0.5F, clean.widgetWidth);
		assertEquals(1.0F, clean.widgetX + clean.widgetWidth, 0.001F);
		assertEquals(1.0F, clean.widgetY + clean.widgetHeight, 0.001F);
		assertEquals(21, clean.morningEndHour);
		assertEquals(22, clean.dayEndHour);
		assertEquals(23, clean.eveningEndHour);
	}

	@Test
	void jsonRoundTripPreservesCustomValues() {
		ConfigData custom = new ConfigData().sanitized();
		custom.hudEnabled = false;
		custom.time24HourFormat = false;
		custom.timezone = "Asia/Jakarta";
		custom.automaticTheme = false;
		custom.manualPreset = ThemeManager.ThemePreset.NIGHT;
		custom.useCustomColors = true;
		custom.customPrimaryColor = 0xFF123456;
		custom.customAccentColor = 0xFFABCDEF;
		custom.widgetX = 0.12F;
		custom.widgetY = 0.24F;
		custom.showRealLifeClock = true;
		custom.showRealLifeDate = true;

		String json = GSON.toJson(custom);
		ConfigData loaded = GSON.fromJson(json, ConfigData.class).sanitized();

		assertFalse(loaded.hudEnabled);
		assertFalse(loaded.time24HourFormat);
		assertEquals("Asia/Jakarta", loaded.timezone);
		assertEquals(ThemeManager.ThemePreset.NIGHT, loaded.manualPreset);
		assertTrue(loaded.useCustomColors);
		assertEquals(0xFF123456, loaded.customPrimaryColor);
		assertEquals(0xFFABCDEF, loaded.customAccentColor);
		assertEquals(0.12F, loaded.widgetX, 0.001F);
		assertEquals(0.24F, loaded.widgetY, 0.001F);
		assertTrue(loaded.showRealLifeClock);
		assertTrue(loaded.showRealLifeDate);
	}
}
