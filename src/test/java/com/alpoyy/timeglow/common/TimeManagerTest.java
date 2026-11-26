package com.alpoyy.timeglow.common;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TimeManagerTest {
	@Test
	void minecraftTimeAndDayCounter() {
		assertEquals(0, TimeManager.hourOf(0));
		assertEquals(5, TimeManager.hourOf(5_999));
		assertEquals(23, TimeManager.hourOf(23_999));
		assertEquals(0, TimeManager.hourOf(24_000));
		assertEquals(23, TimeManager.hourOf(-1));
		assertEquals(1, TimeManager.dayOf(0));
		assertEquals(1, TimeManager.dayOf(23_999));
		assertEquals(2, TimeManager.dayOf(24_000));
		assertEquals(0, TimeManager.dayOf(-1));
	}

	@Test
	void minuteAndFormats() {
		assertEquals(0, TimeManager.minuteOf(0));
		assertEquals(59, TimeManager.minuteOf(984));
		assertEquals("00:00", TimeManager.format24(0));
		assertEquals("13:30", TimeManager.format24(13_500));
		assertEquals("12:00 AM", TimeManager.format12(0));
		assertEquals("12:00 PM", TimeManager.format12(12_000));
		assertEquals("01:30 PM", TimeManager.format12(13_500));
		assertEquals("11:59 PM", TimeManager.format12(23_999));
		assertEquals("01:30 PM", TimeManager.format(13_500, false));
	}

	@Test
	void phaseBoundaries() {
		assertEquals(TimePhase.MORNING, TimeManager.phaseOf(5_999, 6, 18, 21));
		assertEquals(TimePhase.DAY, TimeManager.phaseOf(6_000, 6, 18, 21));
		assertEquals(TimePhase.DAY, TimeManager.phaseOf(17_999, 6, 18, 21));
		assertEquals(TimePhase.EVENING, TimeManager.phaseOf(18_000, 6, 18, 21));
		assertEquals(TimePhase.EVENING, TimeManager.phaseOf(20_999, 6, 18, 21));
		assertEquals(TimePhase.NIGHT, TimeManager.phaseOf(21_000, 6, 18, 21));
		assertEquals(TimePhase.NIGHT, TimeManager.phaseOf(-1, 6, 18, 21));
	}

	@Test
	void configurableBoundariesAndProgress() {
		assertEquals(TimePhase.DAY, TimeManager.phaseOf(5_000, 5, 17, 20));
		assertEquals(TimePhase.EVENING, TimeManager.phaseOf(17_000, 5, 17, 20));
		assertEquals(TimePhase.NIGHT, TimeManager.phaseOf(20_000, 5, 17, 20));
		assertTrue(Math.abs(TimeManager.phaseProgress(3_000, TimePhase.MORNING, 6, 18, 21) - 0.5F) < 0.01F);
		assertTrue(Math.abs(TimeManager.phaseProgress(12_000, TimePhase.DAY, 6, 18, 21) - 0.5F) < 0.01F);
	}

	@Test
	void realWorldClockUsesConfiguredZoneAndFormat() {
		assertEquals("UTC", TimeManager.zone("UTC").getId());
		assertEquals("UTC", TimeManager.zone("not/a/zone").getId());
		assertTrue(TimeManager.realClock(true, "UTC").matches("\\d{2}:\\d{2}"));
		assertTrue(TimeManager.realClock(false, "UTC").matches("\\d{2}:\\d{2} (AM|PM)"));
		assertTrue(TimeManager.realDate("UTC").matches("\\d{4}-\\d{2}-\\d{2}"));
	}
}
