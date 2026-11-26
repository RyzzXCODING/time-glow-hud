package com.alpoyy.timeglow.client.screens;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** Information about the mod, its controls, and its author. */
public final class AboutScreen extends TimeGlowScreen {
	private static final String[] LINES = {
			"TimeGlow HUD v0.1.0",
			"Minecraft 1.21.11 - Fabric",
			"Author: Alpoyy",
			"",
			"Default keybinds:",
			"O - Open Main Menu",
			"H - Toggle HUD",
			"J - Open HUD Editor",
			"",
			"Colors, icon and glow follow Minecraft time.",
			"Optional real-world clock and day counter."
	};

	public AboutScreen(Screen parent) {
		super("About", parent);
	}

	@Override
	protected void init() {
		addButton(this.height - 34, "Back", () -> open(parent));
	}

	@Override
	public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
		super.render(graphics, mouseX, mouseY, delta);
		int y = 62;
		for (String line : LINES) {
			graphics.drawCenteredString(this.font, Component.literal(line), this.width / 2, y, 0xFFD0E7FF);
			y += 16;
		}
	}
}
