package com.alpoyy.timeglow.common;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * Pure time calculations for Minecraft and real-world clocks.
 *
 * <p>This class intentionally has no Minecraft dependency so it can be unit
 * tested without launching the game.
 */
public final class TimeManager {
	public static final int TICKS_PER_DAY = 24_000;
	public static final int TICKS_PER_HOUR = 1_000;
	public static final int TICKS_PER_MINUTE = TICKS_PER_HOUR / 60;

	private TimeManager() {
	}

	public static int hourOf(long ticks) {
		return Math.floorMod(ticks, TICKS_PER_DAY) / TICKS_PER_HOUR;
	}

	public static int minuteOf(long ticks) {
		int hourTicks = Math.floorMod(ticks, TICKS_PER_HOUR);
		return (int) Math.floor(hourTicks * 60.0F / TICKS_PER_HOUR);
	}

	public static int dayOf(long ticks) {
		return (int) (Math.floorDiv(ticks, TICKS_PER_DAY) + 1);
	}

	public static String format24(long ticks) {
		return String.format(Locale.ROOT, "%02d:%02d", hourOf(ticks), minuteOf(ticks));
	}

	public static String format12(long ticks) {
		int hour = hourOf(ticks);
		int displayHour = hour % 12;
		if (displayHour == 0) displayHour = 12;
		String suffix = hour < 12 ? "AM" : "PM";
		return String.format(Locale.ROOT, "%02d:%02d %s", displayHour, minuteOf(ticks), suffix);
	}

	public static String format(long ticks, boolean use24HourFormat) {
		return use24HourFormat ? format24(ticks) : format12(ticks);
	}

	public static TimePhase phaseOf(long ticks, int morningEnd, int dayEnd, int eveningEnd) {
		return TimePhase.fromHour(hourOf(ticks), morningEnd, dayEnd, eveningEnd);
	}

	public static float phaseProgress(long ticks, TimePhase phase, int morningEnd, int dayEnd, int eveningEnd) {
		if (phase == null) return 0.0F;
		int hour = hourOf(ticks);
		int start = phaseStart(phase, morningEnd, dayEnd, eveningEnd);
		int end = phaseEnd(phase, morningEnd, dayEnd, eveningEnd);
		if (end <= start) return 0.0F;
		int position = hour - start;
		if (position < 0) position += 24;
		return Math.max(0.0F, Math.min(1.0F, position / (float) (end - start)));
	}

	public static int phaseStart(TimePhase phase, int morningEnd, int dayEnd, int eveningEnd) {
		return switch (phase) {
			case MORNING -> 0;
			case DAY -> clamp(morningEnd, 1, 23);
			case EVENING -> clamp(dayEnd, 2, 23);
			case NIGHT -> clamp(eveningEnd, 3, 23);
		};
	}

	public static int phaseEnd(TimePhase phase, int morningEnd, int dayEnd, int eveningEnd) {
		return switch (phase) {
			case MORNING -> clamp(morningEnd, 1, 23);
			case DAY -> clamp(dayEnd, 2, 24);
			case EVENING -> clamp(eveningEnd, 3, 24);
			case NIGHT -> 24;
		};
	}

	public static ZoneId zone(String timezone) {
		if (timezone == null || timezone.isBlank() || timezone.equalsIgnoreCase("local")) {
			return ZoneId.systemDefault();
		}
		try {
			return ZoneId.of(timezone);
		} catch (RuntimeException ignored) {
			return ZoneId.of("UTC");
		}
	}

	public static String realClock(boolean use24HourFormat, String timezone) {
		ZonedDateTime now = ZonedDateTime.now(zone(timezone));
		DateTimeFormatter formatter = use24HourFormat
				? DateTimeFormatter.ofPattern("HH:mm", Locale.ROOT)
				: DateTimeFormatter.ofPattern("hh:mm a", Locale.ROOT);
		return now.format(formatter);
	}

	public static String realDate(String timezone) {
		return ZonedDateTime.now(zone(timezone)).format(DateTimeFormatter.ofPattern("yyyy-MM-dd", Locale.ROOT));
	}

	private static int clamp(int value, int min, int max) {
		return Math.max(min, Math.min(max, value));
	}
}
