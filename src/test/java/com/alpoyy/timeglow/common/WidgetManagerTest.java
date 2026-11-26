package com.alpoyy.timeglow.common;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WidgetManagerTest {
	@Test
	void moveToCentersWidgetAndClampsToScreen() {
		Widget widget = new Widget(0.0F, 0.0F, 0.2F, 0.1F);
		WidgetManager.moveTo(widget, 0.5F, 0.5F);
		assertEquals(0.4F, widget.x, 0.001F);
		assertEquals(0.45F, widget.y, 0.001F);

		WidgetManager.moveTo(widget, -1.0F, 2.0F);
		assertEquals(0.0F, widget.x, 0.001F);
		assertEquals(0.9F, widget.y, 0.001F);
	}

	@Test
	void moveByRespectsBounds() {
		Widget widget = new Widget(0.4F, 0.45F, 0.2F, 0.1F);
		WidgetManager.moveBy(widget, 10.0F, -10.0F);
		assertEquals(0.8F, widget.x, 0.001F);
		assertEquals(0.0F, widget.y, 0.001F);
	}

	@Test
	void resizeHasMinimumAndMaximum() {
		Widget widget = new Widget(0.3F, 0.3F, 0.2F, 0.1F);
		WidgetManager.resizeBy(widget, -10.0F, -10.0F);
		assertEquals(WidgetManager.MIN_WIDTH, widget.width, 0.001F);
		assertEquals(WidgetManager.MIN_HEIGHT, widget.height, 0.001F);

		WidgetManager.resizeBy(widget, 10.0F, 10.0F);
		assertEquals(0.7F, widget.width, 0.001F);
		assertEquals(0.7F, widget.height, 0.001F);
	}

	@Test
	void hitTestingAndConfigRoundTrip() {
		Widget widget = new Widget(0.25F, 0.25F, 0.2F, 0.1F);
		assertTrue(widget.contains(0.3F, 0.3F));
		assertFalse(widget.contains(0.9F, 0.9F));
		assertTrue(widget.nearRightEdge(0.45F, 0.01F));
		assertTrue(widget.nearBottomEdge(0.35F, 0.01F));

		ConfigData data = new ConfigData();
		WidgetManager.apply(data, widget);
		Widget restored = WidgetManager.from(data);
		assertEquals(widget.x, restored.x, 0.001F);
		assertEquals(widget.y, restored.y, 0.001F);
		assertEquals(widget.width, restored.width, 0.001F);
		assertEquals(widget.height, restored.height, 0.001F);
	}
}
