package com.alpoyy.timeglow.render;

import com.alpoyy.timeglow.common.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.GraphicsContext;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.client.render.GameRenderer;

import java.awt.*;

public class HUDRenderer {
    private final WidgetManager widgetManager;
    private final IconRenderer iconRenderer;

    public HUDRenderer(WidgetManager widgetManager) {
        this.widgetManager = widgetManager;
        this.iconRenderer = new IconRenderer();
    }

    /**
     * Renders the TimeGlow HUD widget.
     * This is the main entry point for HUD rendering.
     */
    public void render(MinecraftClient client, int mouseX, int mouseY) {
        if (client.world == null) {
            return;
        }

        Widget widget = widgetManager.getWidget();
        if (!widget.shouldRender()) {
            return;
        }

        // Get current theme based on Minecraft world time
        ThemeManager.ThemePreset preset = widgetManager.getCurrentPreset(client.world);

        // Save the original blend function state
        client.getRenderBuffers().glFramebuffer.setShaderTexture(GameRenderer::getGuiShader);

        // Render the widget background and border
        widget.render(client, mouseX, mouseY);

        // Render the clock content
        renderClockContent(client, widget, preset);

        // Render decorative elements
        renderDecorative(client, widget, preset);

        // Restore blend state
        client.getRenderBuffers().glFramebuffer.setShaderTexture(null);
    }

    /**
     * Renders the clock content including time, icon, day counter, and real-life clock.
     */
    private void renderClockContent(MinecraftClient client, Widget widget, ThemeManager.ThemePreset preset) {
        int pixelX = widget.getPixelX(client);
        int pixelY = widget.getPixelY(client);
        int pixelWidth = widget.getPixelWidth(client);
        int pixelHeight = widget.getPixelHeight(client);

        // Get Minecraft time
        String minecraftTime = widgetManager.getFormattedTime(client.world);
        String iconState = widgetManager.getIconName(client.world);
        String dayCounter = getDayCounterText(client.world);
        String realLifeTime = getRealLifeTime(client);

        // Calculate layout based on widget layout mode
        switch (widget.getLayout()) {
            case STANDARD:
                renderStandardLayout(client, pixelX, pixelY, pixelWidth, pixelHeight, minecraftTime, iconState, dayCounter, realLifeTime, preset);
                break;
            case COMPACT:
                renderCompactLayout(client, pixelX, pixelY, pixelWidth, pixelHeight, minecraftTime, iconState, dayCounter, realLifeTime, preset);
                break;
            case HORIZONTAL:
                renderHorizontalLayout(client, pixelX, pixelY, pixelWidth, pixelHeight, minecraftTime, iconState, dayCounter, realLifeTime, preset);
                break;
            case VERTICAL:
                renderVerticalLayout(client, pixelX, pixelY, pixelWidth, pixelHeight, minecraftTime, iconState, dayCounter, realLifeTime, preset);
                break;
            case CLOCK_ONLY:
                renderClockOnlyLayout(client, pixelX, pixelY, pixelWidth, pixelHeight, minecraftTime, iconState, preset);
                break;
        }
    }

    /**
     * Renders the standard layout (default TimeGlow HUD layout).
     * Large Minecraft clock with icon on left, day counter underneath.
     */
    private void renderStandardLayout(MinecraftClient client, int x, int y, int width, int height,
                                      String minecraftTime, String iconState, String dayCounter, String realLifeTime,
                                      ThemeManager.ThemePreset preset) {
        int clockSize = Math.min(width, height) * 3 / 4; // Clock takes most of the widget height
        int iconSize = clockSize / 4;
        int textYOffset = clockSize + 8;
        int dayCounterFontSize = Math.max(12, clockSize / 5);
        int rlClockSize = Math.min(width, height) / 5;

        // Render icon on the left
        renderIcon(client, x + 4, y + 4, iconSize, iconState, preset);

        // Render large Minecraft digital clock in the center
        renderLargeClock(client, x + 4 + iconSize + 8, y + 4, clockSize, minecraftTime, preset);

        // Render day counter underneath the clock
        if (dayCounter != null && !dayCounter.isEmpty()) {
            int dayX = x + 4 + iconSize + 8;
            int dayY = y + textYOffset;
            renderDayCounterText(client, dayX, dayY, dayCounter, dayCounterFontSize, preset);
        }

        // Render optional real-life clock at the bottom right
        if (realLifeTime != null && !realLifeTime.isEmpty()) {
            int rlX = x + width - rlClockSize - 4;
            int rlY = y + height - rlClockSize - 4;
            renderRealLifeClock(client, rlX, rlY, rlClockSize, realLifeTime, preset);
        }
    }

    /**
     * Renders the compact layout.
     * Smaller widget with minimal spacing.
     */
    private void renderCompactLayout(MinecraftClient client, int x, int y, int width, int height,
                                     String minecraftTime, String iconState, String dayCounter, String realLifeTime,
                                     ThemeManager.ThemePreset preset) {
        int clockSize = Math.min(width, height) * 2 / 3;
        int iconSize = clockSize / 5;
        int textYOffset = clockSize + 4;
        int dayCounterFontSize = Math.max(10, clockSize / 6);
        int rlClockSize = Math.min(width, height) / 6;

        // Render compact icon
        renderIcon(client, x + 2, y + 2, iconSize, iconState, preset);

        // Render compact large clock
        renderLargeClock(client, x + 2 + iconSize + 4, y + 2, clockSize, minecraftTime, preset);

        // Render day counter if visible
        if (dayCounter != null && !dayCounter.isEmpty()) {
            int dayX = x + 2 + iconSize + 4;
            int dayY = y + clockSize + 4;
            renderDayCounterText(client, dayX, dayY, dayCounter, dayCounterFontSize, preset);
        }

        // Render compact real-life clock
        if (realLifeTime != null && !realLifeTime.isEmpty()) {
            int rlX = x + width - rlClockSize - 2;
            int rlY = y + height - rlClockSize - 2;
            renderRealLifeClock(client, rlX, rlY, rlClockSize, realLifeTime, preset);
        }
    }

    /**
     * Renders the horizontal layout.
     * Clock and elements arranged horizontally.
     */
    private void renderHorizontalLayout(MinecraftClient client, int x, int y, int width, int height,
                                        String minecraftTime, String iconState, String dayCounter, String realLifeTime,
                                        ThemeManager.ThemePreset preset) {
        int clockHeight = Math.min(height, width / 2);
        int clockWidth = clockHeight;
        int iconSize = clockHeight / 4;
        int textYOffset = clockHeight + 8;

        // Render row of elements horizontally
        // Icon
        renderIcon(client, x + 4, y + 4, iconSize, iconState, preset);

        // Large clock
        renderLargeClock(client, x + 4 + iconSize + 8, y + 4, clockWidth, minecraftTime, preset);

        // Day counter below or next to
        if (dayCounter != null && !dayCounter.isEmpty()) {
            int dayX = x + 4 + iconSize + 8 + clockWidth + 8;
            int dayY = y + textYOffset;
            renderDayCounterText(client, dayX, dayY, dayCounter, Math.max(10, clockHeight / 5), preset);
        }

        // Real-life clock
        if (realLifeTime != null && !realLifeTime.isEmpty()) {
            int rlX = x + width - rlClockSize - 4;
            int rlY = y + height - rlClockSize - 4;
            renderRealLifeClock(client, rlX, rlY, rlClockSize, realLifeTime, preset);
        }
    }

    /**
     * Renders the vertical layout.
     * Clock and elements arranged vertically.
     */
    private void renderVerticalLayout(MinecraftClient client, int x, int y, int width, int height,
                                      String minecraftTime, String iconState, String dayCounter, String realLifeTime,
                                      ThemeManager.ThemePreset preset) {
        int clockWidth = width * 3 / 4;
        int clockHeight = Math.max(50, height * 2 / 3);
        int iconSize = clockHeight / 4;
        int textYOffset = clockHeight + 8;

        // Render icon at top
        renderIcon(client, x + 4, y + 4, iconSize, iconState, preset);

        // Render large clock
        renderLargeClock(client, x + 4 + iconSize + 8, y + 4, clockWidth, clockHeight, minecraftTime, preset);

        // Day counter
        if (dayCounter != null && !dayCounter.isEmpty()) {
            int dayX = x + 4 + iconSize + 8;
            int dayY = y + clockHeight + 4;
            renderDayCounterText(client, dayX, dayY, dayCounter, Math.max(12, clockHeight / 6), preset);
        }

        // Real-life clock at bottom
        if (realLifeTime != null && !realLifeTime.isEmpty()) {
            int rlX = x + 4;
            int rlY = y + height - rlClockSize - 4;
            int rlClock = Math.min(rlClockSize, clockHeight / 2);
            renderRealLifeClock(client, rlX, rlY, rlClock, realLifeTime, preset);
        }
    }

    /**
     * Renders the clock-only layout.
     * Minimal widget showing only the large Minecraft time.
     */
    private void renderClockOnlyLayout(MinecraftClient client, int x, int y, int width, int height,
                                       String minecraftTime, String iconState, ThemeManager.ThemePreset preset) {
        int clockSize = Math.min(width, height) * 3 / 4;
        int iconSize = clockSize / 4;

        // Render icon
        renderIcon(client, x + 4, y + 4, iconSize, iconState, preset);

        // Render large clock
        renderLargeClock(client, x + 4 + iconSize + 8, y + 4, clockSize, minecraftTime, preset);
    }

    /**
     * Renders the large digital Minecraft clock.
     */
    private void renderLargeClock(MinecraftClient client, int x, int y, int size,
                                  String timeText, ThemeManager.ThemePreset preset) {
        // Get the text
        Text timeTextObj = Text.literal(timeText);

        // Calculate font size - should be large and proportional to widget size
        int fontSize = Math.max(20, size / 3);

        // Render the time text with neon glow effect
        // We'll use a simple approach - render with the accent color and a shadow
        int color = preset.accentColor != null ? preset.accentColor.getRGB() : Color.WHITE.getRGB();

        // Render text with shadow/outline for neon effect
        client.getTextRenderer().draw(
            timeTextObj,
            x + size / 8,
            y + size / 4,
            color // Will be modified with glow effect
        );

        // Draw neon outline effect by rendering the text multiple times offset
        // This creates the neon glow look
        for (int dx = -2; dx <= 2; dx++) {
            for (int dy = -2; dy <= 2; dy++) {
                if (dx != 0 || dy != 0) {
                    client.getTextRenderer().draw(
                        timeTextObj,
                        x + size / 8 + dx,
                        y + size / 4 + dy,
                        new Color(color.getRed(), color.getGreen(), color.getBlue(), 150).getRGB() // Semi-transparent for glow
                    );
                }
            }
        }

        // Render the main text on top
        client.getTextRenderer().draw(
            timeTextObj,
            x + size / 8,
            y + size / 4,
            color
        );
    }

    /**
     * Renders the icon on the left side of the clock.
     * Icon changes based on time phase.
     */
    private void renderIcon(MinecraftClient client, int x, int y, int size, String iconState, ThemeManager.ThemePreset preset) {
        // Get the appropriate icon identifier based on time phase
        Identifier iconId = iconRenderer.getIconIdentifier(iconState, preset);

        // Calculate icon text/glyph - we'll render a text-based icon
        // In a full implementation, this would use actual icon textures
        String iconChar = getIconCharacter(iconState);

        // Render the icon character with theme color
        int iconColor = preset.accentColor != null ? preset.accentColor.getRGB() : Color.WHITE.getRGB();

        // Render with glow effect
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx != 0 || dy != 0) {
                    client.getTextRenderer().draw(
                        Text.literal(iconChar),
                        x + dx,
                        y + dy,
                        new Color(iconColor.getRed(), iconColor.getGreen(), iconColor.getBlue(), 100).getRGB()
                    );
                }
            }
        }

        // Render main icon on top
        client.getTextRenderer().draw(
            Text.literal(iconChar),
            x,
            y,
            iconColor
        );
    }

    /**
     * Returns the character representation for each icon state.
     */
    private String getIconCharacter(String iconState) {
        return switch (iconState.toLowerCase()) {
            case "sunrise" -> "☀";
            case "sun" -> "☼";
            case "sunset" -> "☾";
            case "moon" -> "☽";
            default -> "⏰";
        };
    }

    /**
     * Renders the day counter text underneath the clock.
     */
    private void renderDayCounterText(MinecraftClient client, int x, int y, String dayText,
                                      int fontSize, ThemeManager.ThemePreset preset) {
        if (dayText == null || dayText.isEmpty()) return;

        int color = preset.secondaryAccent != null ? preset.secondaryAccent.getRGB() : Color.WHITE.getRGB();

        // Render with shadow
        client.getTextRenderer().draw(
            Text.literal(dayText),
            x + 1,
            y + 1,
            new Color(color.getRed(), color.getGreen(), color.getBlue(), 200).getRGB()
        );

        // Render main text
        client.getTextRenderer().draw(
            Text.literal(dayText),
            x,
            y,
            color
        );
    }

    /**
     * Renders the real-life clock (small) at the corner.
     */
    private void renderRealLifeClock(MinecraftClient client, int x, int y, int size,
                                     String rlTimeText, ThemeManager.ThemePreset preset) {
        if (rlTimeText == null || rlTimeText.isEmpty()) return;

        int fontSize = Math.max(10, size / 3);

        int color = preset.secondaryAccent != null ? preset.secondaryAccent.getRGB() : Color.WHITE.getRGB();

        // Render with small glow
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx != 0 || dy != 0) {
                    client.getTextRenderer().draw(
                        Text.literal(rlTimeText),
                        x + dx,
                        y + dy,
                        new Color(color.getRed(), color.getGreen(), color.getBlue(), 80).getRGB()
                    );
                }
            }
        }

        // Render main text on top
        client.getTextRenderer().draw(
            Text.literal(rlTimeText),
            x,
            y,
            color
        );
    }

    /**
     * Gets the day counter text based on Minecraft world data.
     */
    private String getDayCounterText(net.minecraft.world.World world) {
        if (world == null) return null;

        long dayTime = widgetManager.getTimeManager().getMinecraftDay(world);
        return "Hari ke-" + dayTime;
    }

    /**
     * Gets the real-life time text.
     */
    private String getRealLifeTime(MinecraftClient client) {
        if (client == null || client.world == null) return null;

        long systemTime = System.currentTimeMillis();
        long hours = systemTime / 3600000L;
        long minutes = (systemTime % 3600000L) / 60000L;

        // Get timezone display name
        String timezone = java.util.Locale.getDefault().toString();

        // Format: "HH:MM TZ" or based on settings
        return String.format("%02d:%02d", hours % 24, minutes) + " " + timezone;
    }
}