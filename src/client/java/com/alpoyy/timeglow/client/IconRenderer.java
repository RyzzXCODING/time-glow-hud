package com.alpoyy.timeglow.client;

import com.alpoyy.timeglow.common.TimePhase;
import net.minecraft.client.gui.GuiGraphics;

/** Draws the small phase icon to the left of the clock. */
public final class IconRenderer {
	private IconRenderer() {
	}

	public static void render(GuiGraphics graphics, TimePhase phase, int centerX, int centerY, int size, int color) {
		int radius = Math.max(3, size / 2);
		switch (phase) {
			case MORNING -> drawHorizon(graphics, centerX, centerY, radius, color, false);
			case DAY -> drawDisc(graphics, centerX, centerY, radius, color);
			case EVENING -> drawHorizon(graphics, centerX, centerY, radius, color, true);
			case NIGHT -> drawMoon(graphics, centerX, centerY, radius, color);
		}
	}

	private static void drawDisc(GuiGraphics graphics, int cx, int cy, int radius, int color) {
		for (int dy = -radius; dy <= radius; dy++) {
			int half = (int) Math.sqrt(Math.max(0, radius * radius - dy * dy));
			graphics.fill(cx - half, cy + dy, cx + half + 1, cy + dy + 1, color);
		}
	}

	private static void drawMoon(GuiGraphics graphics, int cx, int cy, int radius, int color) {
		for (int dy = -radius; dy <= radius; dy++) {
			int half = (int) Math.sqrt(Math.max(0, radius * radius - dy * dy));
			int cut = (int) (radius * 0.55F);
			graphics.fill(cx - half + cut, cy + dy, cx + half + 1, cy + dy + 1, color);
		}
	}

	private static void drawHorizon(GuiGraphics graphics, int cx, int cy, int radius, int color, boolean sunset) {
		int dyStart = sunset ? 0 : -radius / 2;
		for (int dy = dyStart; dy <= radius / 2; dy++) {
			int half = (int) Math.sqrt(Math.max(0, radius * radius - dy * dy));
			graphics.fill(cx - half, cy + dy, cx + half + 1, cy + dy + 1, color);
		}
		graphics.fill(cx - radius - 2, cy + radius / 2 + 2, cx + radius + 3, cy + radius / 2 + 3, color);
	}
}
