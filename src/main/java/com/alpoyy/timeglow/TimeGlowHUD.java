package com.alpoyy.timeglow;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Common entrypoint for TimeGlow HUD.
 *
 * <p>The mod is client-only in practice; all gameplay-facing code lives in the
 * {@code client} source set and is registered from {@code TimeGlowClient}.
 */
public final class TimeGlowHUD implements ModInitializer {
	public static final String MOD_ID = "timeglow";
	public static final String MOD_NAME = "TimeGlow HUD";
	public static final String MOD_VERSION = "0.1.0";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("{} v{} common initializer loaded", MOD_NAME, MOD_VERSION);
	}
}
