package com.alpoyy.timeglow.client;

import com.alpoyy.timeglow.common.ConfigData;
import com.alpoyy.timeglow.common.ThemeManager;
import com.alpoyy.timeglow.common.TimeManager;
import com.alpoyy.timeglow.common.TimePhase;
import com.alpoyy.timeglow.common.WidgetLayout;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

/** Renders the TimeGlow HUD panel in-world and in the editor preview. */
public final class HUDRenderer {
	private HUDRenderer() {
	}

	public static void render(GuiGraphics graphics, Minecraft client, ConfigData data) {
		if (!data.hudEnabled) return;

		int screenWidth = client.getWindow().getGuiScaledWidth();
		int screenHeight = client.getWindow().getGuiScaledHeight();
		int[] bounds = bounds(data, screenWidth, screenHeight);
		int x = bounds[0];
		int y = bounds[1];
		int width = bounds[2];
		int height = bounds[3];

		long ticks = client.level != null ? client.level.getDayTime() : 6_000L;
		TimePhase phase = TimeManager.phaseOf(ticks, data.morningEndHour, data.dayEndHour, data.eveningEndHour);
		ThemeManager.ThemePreset preset = data.automaticTheme
				? ThemeManager.forPhase(phase)
				: data.manualPreset;
		int primary = data.useCustomColors ? data.customPrimaryColor : preset.baseColor;
		int accent = data.useCustomColors ? data.customAccentColor : preset.accentColor;
		int border = preset.borderColor;

		if (data.showGlow) drawGlow(graphics, x, y, width, height, accent, data.glowAlpha);
		if (data.showBackground) {
			graphics.fill(x, y, x + width, y + height, ThemeManager.withAlpha(primary, data.backgroundAlpha));
		}
		if (data.showBorder) {
			int thickness = 2;
			graphics.fill(x, y, x + width, y + thickness, ThemeManager.withAlpha(border, data.borderAlpha));
			graphics.fill(x, y + height - thickness, x + width, y + height, ThemeManager.withAlpha(border, data.borderAlpha));
			graphics.fill(x, y, x + thickness, y + height, ThemeManager.withAlpha(border, data.borderAlpha));
			graphics.fill(x + width - thickness, y, x + width, y + height, ThemeManager.withAlpha(border, data.borderAlpha));
		}

		int contentY = y + 10;
		if (data.showIcon) {
			int iconSize = Math.max(8, (int) (18 * data.iconSize));
			IconRenderer.render(graphics, phase, x + 12 + iconSize / 2, contentY + iconSize / 2, iconSize, accent);
		}

		int textX = x + (data.showIcon ? 32 : 12) + (int) (10 * (data.iconSize - 1.0F));
		String timeText = TimeManager.format(ticks, data.time24HourFormat);
		int timeColor = preset.secondaryColor;
		graphics.drawString(client.font, Component.literal(timeText), textX, contentY, timeColor);

		int lineY = contentY + 14;
		if (data.showDayCounter) {
			String dayText = "Day " + TimeManager.dayOf(ticks) + "  " + phase.getDisplayName();
			graphics.drawString(client.font, Component.literal(dayText), textX, lineY, accent);
			lineY += 12;
		}

		if (data.showRealLifeClock) {
			String realClock = TimeManager.realClock(data.time24HourFormat, data.timezone);
			if (data.showRealLifeDate) realClock += "  " + TimeManager.realDate(data.timezone);
			graphics.drawString(client.font, Component.literal(realClock), textX, lineY, preset.secondaryColor);
			lineY += 12;
		}

		if (data.layout == WidgetLayout.WIDE && data.showDayCounter) {
			int separatorX = x + width - 4;
			graphics.fill(separatorX - 2, y + 8, separatorX, y + height - 8, accent);
		}

		if (data.showDecorativeParticles) {
			drawParticles(graphics, x, y, width, height, phase, accent, ticks);
		}
	}

	public static int[] bounds(ConfigData data, int screenWidth, int screenHeight) {
		float scale = data.widgetScale;
		int width = Math.max(90, (int) (screenWidth * data.widgetWidth * scale));
		int height = Math.max(48, (int) (screenHeight * data.widgetHeight * scale));
		int x = (int) (screenWidth * data.widgetX);
		int y = (int) (screenHeight * data.widgetY);
		x = Math.max(0, Math.min(screenWidth - width, x));
		y = Math.max(0, Math.min(screenHeight - height, y));
		return new int[]{x, y, width, height};
	}

	private static void drawGlow(GuiGraphics graphics, int x, int y, int width, int height, int color, float alpha) {
		for (int radius = 4; radius >= 1; radius--) {
			int glowColor = ThemeManager.withAlpha(color, alpha * (1.0F - radius / 5.0F));
			graphics.fill(x - radius, y - radius, x + width + radius, y - radius + 1, glowColor);
			graphics.fill(x - radius, y + height + radius - 1, x + width + radius, y + height + radius, glowColor);
			graphics.fill(x - radius, y - radius, x - radius + 1, y + height + radius, glowColor);
			graphics.fill(x + width + radius - 1, y - radius, x + width + radius, y + height + radius, glowColor);
		}
	}

	private static void drawParticles(GuiGraphics graphics, int x, int y, int width, int height, TimePhase phase, int color, long ticks) {
		int count = phase == TimePhase.NIGHT ? 7 : 4;
		for (int i = 0; i < count; i++) {
			int px = x + 12 + ((i * 37 + (int) (ticks / 40)) % Math.max(1, width - 24));
			int py = y + 8 + ((i * 19 + (int) (ticks / 60)) % Math.max(1, height - 16));
			graphics.fill(px, py, px + 2, py + 2, ThemeManager.withAlpha(color, 0.45F));
		}
	}
}
