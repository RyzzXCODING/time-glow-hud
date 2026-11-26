package com.alpoyy.timeglow.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.*;
import net.fabricmc.fabric.api.client.keybind.v1.KeybindingHelper;
import net.fabricmc.fabric.api.client.model.loading.v1.event.BeforeMapLoadEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TimeGlowClient implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("timeglow-client");

    @Override
    public void onInitializeClient() {
        LOGGER.info("TimeGlow HUD client initializing...");

        // Register render entities, models, etc.
        // Initialize time-based systems
        ClientTickEvents.END_CLIENT_TICK.register(onEndClientTick);

        // Register keybinds for client
        registerClientKeybinds();

        LOGGER.info("TimeGlow HUD client initialized!");
    }

    private void registerClientKeybinds() {
        // Keybinds are registered in the main mod class
    }

    private final ClientTickEvents.End onEndClientTick = () -> {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world != null) {
            // Update time-based systems
        }
    };
}