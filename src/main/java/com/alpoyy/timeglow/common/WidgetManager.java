package com.alpoyy.timeglow.common;

/** Stateless helpers for moving and resizing normalized HUD widgets. */
public final class WidgetManager {
	public static final float MIN_WIDTH = 0.10F;
	public static final float MIN_HEIGHT = 0.06F;

	private WidgetManager() {
	}

	public static Widget from(ConfigData data) {
		return new Widget(data.widgetX, data.widgetY, data.widgetWidth, data.widgetHeight);
	}

	public static void apply(ConfigData data, Widget widget) {
		data.widgetX = widget.x;
		data.widgetY = widget.y;
		data.widgetWidth = widget.width;
		data.widgetHeight = widget.height;
	}

	public static void moveTo(Widget widget, float nx, float ny) {
		widget.x = clamp(nx - widget.width / 2.0F, 0.0F, 1.0F - widget.width);
		widget.y = clamp(ny - widget.height / 2.0F, 0.0F, 1.0F - widget.height);
	}

	public static void moveBy(Widget widget, float dx, float dy) {
		widget.x = clamp(widget.x + dx, 0.0F, 1.0F - widget.width);
		widget.y = clamp(widget.y + dy, 0.0F, 1.0F - widget.height);
	}

	public static void resizeBy(Widget widget, float dw, float dh) {
		widget.width = clamp(widget.width + dw, MIN_WIDTH, 1.0F - widget.x);
		widget.height = clamp(widget.height + dh, MIN_HEIGHT, 1.0F - widget.y);
	}

	public static void center(Widget widget) {
		widget.x = (1.0F - widget.width) / 2.0F;
		widget.y = 0.06F;
	}

	private static float clamp(float value, float min, float max) {
		if (max < min) max = min;
		return Math.max(min, Math.min(max, value));
	}
}
