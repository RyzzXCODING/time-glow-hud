package com.alpoyy.timeglow.common;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ThemeManagerTest {
	@Test
	void phaseMapsToExpectedPreset() {
		assertEquals(ThemeManager.ThemePreset.MORNING, ThemeManager.forPhase(TimePhase.MORNING));
		assertEquals(ThemeManager.ThemePreset.DAY, ThemeManager.forPhase(TimePhase.DAY));
		assertEquals(ThemeManager.ThemePreset.EVENING, ThemeManager.forPhase(TimePhase.EVENING));
		assertEquals(ThemeManager.ThemePreset.NIGHT, ThemeManager.forPhase(TimePhase.NIGHT));
	}

	@Test
	void presetLookupAndCustomColors() {
		assertEquals(ThemeManager.ThemePreset.NIGHT, ThemeManager.presetByName("night"));
		assertEquals(ThemeManager.ThemePreset.MORNING, ThemeManager.presetByName("unknown"));
		assertEquals(0xFF123456, ThemeManager.rgb(0x12, 0x34, 0x56));
		assertEquals(0xFFFFFFFF, ThemeManager.rgb(999, 999, 999));
		assertEquals(0x80123456, ThemeManager.withAlpha(0xFF123456, 0.5F));
		assertEquals(0xFF7B68EE, ThemeManager.brighten(0xFF7B68EE, 0));
	}
}
