package com.alpoyy.timeglow.client;

import com.alpoyy.timeglow.TimeGlowHUD;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

/** Registers and exposes the three TimeGlow HUD keybinds. */
public final class KeybindManager {
	public static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
			Identifier.fromNamespaceAndPath(TimeGlowHUD.MOD_ID, "hud")
	);

	public static final KeyMapping OPEN_MENU = register("key.timeglow.open_menu", GLFW.GLFW_KEY_O);
	public static final KeyMapping TOGGLE_HUD = register("key.timeglow.toggle_hud", GLFW.GLFW_KEY_H);
	public static final KeyMapping OPEN_EDITOR = register("key.timeglow.open_editor", GLFW.GLFW_KEY_J);

	private KeybindManager() {
	}

	private static KeyMapping register(String translationKey, int defaultKey) {
		return KeyBindingHelper.registerKeyBinding(new KeyMapping(
				translationKey,
				InputConstants.Type.KEYSYM,
				defaultKey,
				CATEGORY
		));
	}

	public static boolean openMenuPressed() {
		return OPEN_MENU.consumeClick();
	}

	public static boolean toggleHudPressed() {
		return TOGGLE_HUD.consumeClick();
	}

	public static boolean openEditorPressed() {
		return OPEN_EDITOR.consumeClick();
	}
}
