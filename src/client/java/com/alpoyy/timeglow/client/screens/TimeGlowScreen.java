package com.alpoyy.timeglow.client.screens;

import com.alpoyy.timeglow.common.ConfigManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** Shared look and helpers for all TimeGlow HUD screens. */
public abstract class TimeGlowScreen extends Screen {
	protected final ConfigManager config = ConfigManager.get();
	protected final Screen parent;

	protected TimeGlowScreen(String title, Screen parent) {
		super(Component.literal(title));
		this.parent = parent;
	}

	@Override
	public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
		graphics.fill(0, 0, this.width, this.height, 0xF0101018);
	}

	@Override
	public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
		this.renderBackground(graphics, mouseX, mouseY, delta);
		graphics.drawCenteredString(this.font, this.title, this.width / 2, 18, 0xFFFFB347);
		graphics.fill(this.width / 2 - 140, 36, this.width / 2 + 140, 38, 0xFF7B68EE);
		super.render(graphics, mouseX, mouseY, delta);
	}

	protected Button button(int y, String label, Runnable action) {
		return Button.builder(Component.literal(label), button -> action.run())
				.bounds(this.width / 2 - 110, y, 220, 22)
				.build();
	}

	protected void addButton(int y, String label, Runnable action) {
		this.addRenderableWidget(button(y, label, action));
	}

	protected void open(Screen screen) {
		Minecraft.getInstance().setScreen(screen);
	}

	@Override
	public void onClose() {
		open(parent);
	}
}
