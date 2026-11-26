package com.alpoyy.timeglow.client;

import com.alpoyy.timeglow.TimeGlowHUD;
import com.alpoyy.timeglow.client.screens.HUDEditorScreen;
import com.alpoyy.timeglow.client.screens.MainMenuScreen;
import com.alpoyy.timeglow.common.ConfigManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.Minecraft;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Client entrypoint: registers keybinds, the HUD overlay, and tick handling. */
public final class TimeGlowClient implements ClientModInitializer {
	public static final Logger LOGGER = LoggerFactory.getLogger("timeglow-client");

	@Override
	public void onInitializeClient() {
		LOGGER.info("{} v{} client initializer loaded", TimeGlowHUD.MOD_NAME, TimeGlowHUD.MOD_VERSION);

		ConfigManager config = ConfigManager.get();
		LOGGER.info("TimeGlow HUD config: {}", config.path());

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			if (KeybindManager.openMenuPressed()) {
				client.setScreen(new MainMenuScreen(client.screen));
			}
			if (KeybindManager.toggleHudPressed()) {
				config.update(data -> data.hudEnabled = !data.hudEnabled);
			}
			if (KeybindManager.openEditorPressed()) {
				client.setScreen(new HUDEditorScreen(client.screen));
			}
		});

		HudRenderCallback.EVENT.register((graphics, deltaTracker) -> {
			Minecraft client = Minecraft.getInstance();
			if (client.screen == null && client.level != null) {
				HUDRenderer.render(graphics, client, config.data());
			}
		});

		LOGGER.info("TimeGlow HUD ready. Keybinds: O menu, H toggle, J editor.");
	}
}
