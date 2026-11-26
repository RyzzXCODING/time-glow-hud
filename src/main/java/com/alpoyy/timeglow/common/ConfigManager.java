package com.alpoyy.timeglow.common;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/** Loads, saves, and holds the active TimeGlow HUD configuration. */
public final class ConfigManager {
	private static final Logger LOGGER = LoggerFactory.getLogger("timeglow/config");
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static ConfigManager instance;

	private final Path path;
	private ConfigData data;

	public ConfigManager(Path path) {
		this.path = path;
		this.data = new ConfigData();
		load();
	}

	public static ConfigManager get() {
		if (instance == null) {
			Path configDir = FabricLoader.getInstance().getConfigDir().resolve("timeglow");
			instance = new ConfigManager(configDir.resolve("config.json"));
		}
		return instance;
	}

	public ConfigData data() {
		return data;
	}

	public Path path() {
		return path;
	}

	public void load() {
		if (!Files.exists(path)) {
			data = new ConfigData().sanitized();
			save();
			return;
		}

		try {
			String json = Files.readString(path);
			ConfigData loaded = GSON.fromJson(json, ConfigData.class);
			if (loaded == null) throw new IOException("empty config");
			data = loaded.sanitized();
			LOGGER.info("Loaded TimeGlow HUD config from {}", path);
		} catch (Exception exception) {
			LOGGER.warn("Could not read TimeGlow HUD config ({}); resetting to defaults", exception.getMessage());
			data = new ConfigData().sanitized();
			save();
		}
	}

	public void save() {
		data = data.sanitized();
		try {
			Path parent = path.getParent();
			if (parent != null) Files.createDirectories(parent);
			Path temp = path.resolveSibling(path.getFileName() + ".tmp");
			Files.writeString(temp, GSON.toJson(data));
			Files.move(temp, path, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
		} catch (IOException exception) {
			LOGGER.warn("Could not save TimeGlow HUD config: {}", exception.getMessage());
		}
	}

	public void resetToDefaults() {
		data = new ConfigData().sanitized();
		save();
	}

	public void update(java.util.function.Consumer<ConfigData> updater) {
		updater.accept(data);
		save();
	}
}
