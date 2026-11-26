package com.alpoyy.timeglow.client.screens;

import com.alpoyy.timeglow.client.HUDRenderer;
import com.alpoyy.timeglow.common.ConfigData;
import com.alpoyy.timeglow.common.Widget;
import com.alpoyy.timeglow.common.WidgetManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

/** Interactive HUD editor: drag the panel to move it, drag its bottom-right corner to resize. */
public final class HUDEditorScreen extends TimeGlowScreen {
	private boolean dragging;
	private boolean resizing;
	private double lastX;
	private double lastY;

	public HUDEditorScreen(Screen parent) {
		super("HUD Editor", parent);
	}

	@Override
	protected void init() {
		int y = this.height - 62;
		addButton(y, "Center Widget", () -> {
			Widget widget = WidgetManager.from(config.data());
			WidgetManager.center(widget);
			config.update(data -> WidgetManager.apply(data, widget));
			open(new HUDEditorScreen(parent));
		});
		addButton(y + 26, "Reset Size", () -> {
			config.update(data -> {
				data.widgetWidth = 0.22F;
				data.widgetHeight = 0.13F;
				data.widgetScale = 1.0F;
			});
			open(new HUDEditorScreen(parent));
		});
		addButton(y + 52, "Position Lock: " + (config.data().positionLocked ? "ON" : "OFF"), () -> {
			config.update(data -> data.positionLocked = !data.positionLocked);
			open(new HUDEditorScreen(parent));
		});
	}

	@Override
	public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
		super.render(graphics, mouseX, mouseY, delta);

		ConfigData preview = new ConfigData(config.data());
		preview.hudEnabled = true;
		HUDRenderer.render(graphics, Minecraft.getInstance(), preview);

		int[] bounds = HUDRenderer.bounds(preview, this.width, this.height);
		int x = bounds[0];
		int y = bounds[1];
		int w = bounds[2];
		int h = bounds[3];
		int outline = 0xFFFFB347;
		graphics.fill(x - 1, y - 1, x + w + 1, y, outline);
		graphics.fill(x - 1, y + h, x + w + 1, y + h + 1, outline);
		graphics.fill(x - 1, y - 1, x, y + h + 1, outline);
		graphics.fill(x + w, y - 1, x + w + 1, y + h + 1, outline);
		graphics.fill(x + w - 5, y + h - 5, x + w, y + h, 0xFFFFFFFF);

		graphics.drawCenteredString(this.font, Component.literal("Drag to move - drag bottom-right corner to resize"),
				this.width / 2, 46, 0xFFA0E7FF);
	}

	@Override
	public boolean mouseClicked(MouseButtonEvent event, boolean doubledClick) {
		if (super.mouseClicked(event, doubledClick)) return true;
		if (event.button() != 0 || config.data().positionLocked) return false;

		Widget widget = WidgetManager.from(config.data());
		float nx = (float) event.x() / Math.max(1, this.width);
		float ny = (float) event.y() / Math.max(1, this.height);
		if (widget.nearRightEdge(nx, 0.035F) && widget.nearBottomEdge(ny, 0.06F)) {
			resizing = true;
		} else if (widget.contains(nx, ny)) {
			dragging = true;
		}
		lastX = event.x();
		lastY = event.y();
		return dragging || resizing;
	}

	@Override
	public boolean mouseDragged(MouseButtonEvent event, double deltaX, double deltaY) {
		if (super.mouseDragged(event, deltaX, deltaY)) return true;
		if (!dragging && !resizing) return false;

		float dx = (float) (event.x() - lastX) / Math.max(1, this.width);
		float dy = (float) (event.y() - lastY) / Math.max(1, this.height);
		Widget widget = WidgetManager.from(config.data());
		if (dragging) {
			WidgetManager.moveBy(widget, dx, dy);
		} else {
			WidgetManager.resizeBy(widget, dx, dy);
		}
		WidgetManager.apply(config.data(), widget);
		lastX = event.x();
		lastY = event.y();
		return true;
	}

	@Override
	public boolean mouseReleased(MouseButtonEvent event) {
		boolean handled = super.mouseReleased(event);
		if (dragging || resizing) {
			config.save();
			dragging = false;
			resizing = false;
			return true;
		}
		return handled;
	}

	@Override
	public void onClose() {
		config.save();
		open(parent);
	}
}
