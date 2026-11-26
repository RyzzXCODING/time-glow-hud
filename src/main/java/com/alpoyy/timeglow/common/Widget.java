package com.alpoyy.timeglow.common;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Drawable;
import net.minecraft.client.gui.GraphicsContext;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public abstract class Widget implements Drawable {
    private static final int DEFAULT_WIDTH = 200;
    private static final int DEFAULT_HEIGHT = 50;

    // Position (normalized screen coordinates 0.0 to 1.0)
    protected float x;
    protected float y;
    protected float width;
    protected float height;

    // Widget state
    protected boolean enabled;
    protected boolean visible;

    // Layout properties
    protected WidgetLayout layout;
    protected WidgetTheme theme;

    // State
    protected boolean positionLocked;

    public Widget() {
        this.x = 0.5f;
        this.y = 0.5f;
        this.width = DEFAULT_WIDTH / 1920.0f; // Normalized to 1920p reference
        this.height = DEFAULT_HEIGHT / 1080.0f; // Normalized to 1080p reference
        this.enabled = true;
        this.visible = true;
        this.layout = WidgetLayout.STANDARD;
        this.theme = WidgetTheme.DEFAULT;
        this.positionLocked = false;
    }

    public Widget(float x, float y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.enabled = true;
        this.visible = true;
        this.layout = WidgetLayout.STANDARD;
        this.theme = WidgetTheme.DEFAULT;
        this.positionLocked = false;
    }

    /**
     * Gets the X position (normalized 0.0-1.0).
     */
    public float getX() {
        return x;
    }

    /**
     * Sets the X position (normalized 0.0-1.0).
     */
    public void setX(float x) {
        if (!positionLocked) {
            this.x = x;
        }
    }

    /**
     * Gets the Y position (normalized 0.0-1.0).
     */
    public float getY() {
        return y;
    }

    /**
     * Sets the Y position (normalized 0.0-1.0).
     */
    public void setY(float y) {
        if (!positionLocked) {
            this.y = y;
        }
    }

    /**
     * Gets the width (normalized).
     */
    public float getWidth() {
        return width;
    }

    /**
     * Sets the width (normalized).
     */
    public void setWidth(float width) {
        this.width = Math.max(0.1f, width);
    }

    /**
     * Gets the height (normalized).
     */
    public float getHeight() {
        return height;
    }

    /**
     * Sets the height (normalized).
     */
    public void setHeight(float height) {
        this.height = Math.max(0.1f, height);
    }

    /**
     * Checks if the widget is enabled.
     */
    public boolean isEnabled() {
        return enabled;
    }

    /**
     * Sets the enabled state.
     */
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    /**
     * Checks if the widget is visible.
     */
    public boolean isVisible() {
        return visible;
    }

    /**
     * Sets the visible state.
     */
    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    /**
     * Gets the layout mode.
     */
    public WidgetLayout getLayout() {
        return layout;
    }

    /**
     * Sets the layout mode.
     */
    public void setLayout(WidgetLayout layout) {
        this.layout = layout;
    }

    /**
     * Checks if position is locked.
     */
    public boolean isPositionLocked() {
        return positionLocked;
    }

    /**
     * Sets the position lock state.
     * When locked, widget can only be moved in HUD Editor mode.
     */
    public void setPositionLocked(boolean locked) {
        this.positionLocked = locked;
    }

    /**
     * Resets the widget to its default position.
     */
    public void resetPosition() {
        this.x = 0.5f;
        this.y = 0.5f;
    }

    /**
     * Resets the widget to default size.
     */
    public void resetSize() {
        this.width = DEFAULT_WIDTH / 1920.0f;
        this.height = DEFAULT_HEIGHT / 1080.0f;
    }

    /**
     * Centers the widget on screen.
     */
    public void centerOnScreen() {
        this.x = 0.5f;
        this.y = 0.5f;
    }

    /**
     * Gets the widget width in pixels (based on current Minecraft resolution).
     */
    public int getPixelWidth(MinecraftClient client) {
        int resolutionX = client.getWindow().getScaledWidth();
        return (int) (width * resolutionX);
    }

    /**
     * Gets the widget height in pixels (based on current Minecraft resolution).
     */
    public int getPixelHeight(MinecraftClient client) {
        int resolutionY = client.getWindow().getScaledHeight();
        return (int) (height * resolutionY);
    }

    /**
     * Gets the widget X position in pixels.
     */
    public int getPixelX(MinecraftClient client) {
        int resolutionX = client.getWindow().getScaledWidth();
        return (int) (x * resolutionX);
    }

    /**
     * Gets the widget Y position in pixels.
     */
    public int getPixelY(MinecraftClient client) {
        int resolutionY = client.getWindow().getScaledHeight();
        return (int) (y * resolutionY);
    }

    /**
     * Renders the widget background.
     */
    public void renderBackground(GraphicsContext graphics, MinecraftClient client, int mouseX, int mouseY) {
        if (!visible || !enabled) return;

        int pixelX = getPixelX(client);
        int pixelY = getPixelY(client);
        int pixelWidth = getPixelWidth(client);
        int pixelHeight = getPixelHeight(client);

        // Render dark glass background with gradient
        renderDarkGlass(graphics, pixelX, pixelY, pixelWidth, pixelHeight);
    }

    /**
     * Renders the dark glass UI background with subtle gradient.
     */
    private void renderDarkGlass(GraphicsContext graphics, int x, int y, int width, int height) {
        // This will be implemented with actual color from ThemeManager
        // For now, draw a semi-transparent dark purple panel
        int alpha = 200; // 78% opacity
        int backgroundColor = new Color(17, 17, 35, alpha).getRGB();

        // Draw the background rectangle
        graphics.fill(x, y, x + width, y + height, backgroundColor);

        // Draw subtle inner shadow/gradient effect
        int shadowAlpha = 50;
        graphics.fill(x + 2, y + 2, x + width - 2, y + 10, new Color(0, 0, 0, shadowAlpha).getRGB());
    }

    /**
     * Renders the neon outline border.
     */
    public void renderNeonBorder(GraphicsContext graphics, MinecraftClient client, int mouseX, int mouseY) {
        if (!visible || !enabled) return;

        int pixelX = getPixelX(client);
        int pixelY = getPixelY(client);
        int pixelWidth = getPixelWidth(client);
        int pixelHeight = getPixelHeight(client);

        // Get theme color
        Color borderColor = getBorderColor(client);

        // Draw 2-pixel neon border with smooth corners
        // Top border
        graphics.fill(pixelX, pixelY, pixelX + pixelWidth, pixelY + 2, borderColor.getRGB());
        // Bottom border
        graphics.fill(pixelX, pixelY + pixelHeight - 2, pixelX + pixelWidth, pixelY + pixelHeight, borderColor.getRGB());
        // Left border
        graphics.fill(pixelX, pixelY, pixelX + 2, pixelY + pixelHeight, borderColor.getRGB());
        // Right border
        graphics.fill(pixelX + pixelWidth - 2, pixelY, pixelX + pixelWidth, pixelY + pixelHeight, borderColor.getRGB());

        // Draw corner accent (4 small rectangles for the "angular futuristic" look)
        int cornerSize = 12;
        // Top-left corner accent
        graphics.fill(pixelX, pixelY, pixelX + cornerSize, pixelY + 2, borderColor.getRGB());
        graphics.fill(pixelX, pixelY, pixelX + 2, pixelY + cornerSize, borderColor.getRGB());
        // Top-right corner accent
        graphics.fill(pixelX + pixelWidth - cornerSize, pixelY, pixelX + pixelWidth, pixelY + 2, borderColor.getRGB());
        graphics.fill(pixelX + pixelWidth - 2, pixelY, pixelX + pixelWidth, pixelY + cornerSize, borderColor.getRGB());
        // Bottom-left corner accent
        graphics.fill(pixelX, pixelY + pixelHeight - cornerSize, pixelX + cornerSize, pixelY + pixelHeight, borderColor.getRGB());
        graphics.fill(pixelX, pixelY + pixelHeight - 2, pixelX + 2, pixelY + pixelHeight, borderColor.getRGB());
        // Bottom-right corner accent
        graphics.fill(pixelX + pixelWidth - cornerSize, pixelY + pixelHeight - 2, pixelX + pixelWidth, pixelY + pixelHeight, borderColor.getRGB());
        // Top-right corner accent (alternative)
        graphics.fill(pixelX + pixelWidth - cornerSize, pixelY, pixelX + pixelWidth, pixelY + 2, borderColor.getRGB());
        graphics.fill(pixelX + pixelWidth - 2, pixelY, pixelX + pixelWidth, pixelY + cornerSize, borderColor.getRGB());
    }

    /**
     * Renders the neon glow effect around the widget.
     */
    public void renderGlow(GraphicsContext graphics, MinecraftClient client, int mouseX, int mouseY) {
        if (!visible || !enabled) return;

        int pixelX = getPixelX(client);
        int pixelY = getPixelY(client);
        int pixelWidth = getPixelWidth(client);
        int pixelHeight = getPixelHeight(client);

        // Get glow color from theme
        Color glowColor = getGlowColor(client);

        // Draw outer glow - multiple layered rectangles for neon effect
        int glowRadius = 8;
        for (int i = 0; i <= glowRadius; i++) {
            int alpha = (int) (200 - (i * 30)); // Fade out
            if (alpha <= 0) break;
            int alphaVal = Math.max(alpha, 50);
            int r = glowColor.getRed();
            int g = glowColor.getGreen();
            int b = glowColor.getBlue();
            graphics.fill(pixelX - i, pixelY - i, pixelX + pixelWidth + i, pixelY - i + 1, new Color(r, g, b, alphaVal).getRGB());
            graphics.fill(pixelX - i, pixelY + pixelHeight, pixelX + pixelWidth + i, pixelY + pixelHeight + i - 1, new Color(r, g, b, alphaVal).getRGB());
            graphics.fill(pixelX - i, pixelY - i, pixelX - i + 1, pixelY + pixelHeight + i, new Color(r, g, b, alphaVal).getRGB());
            graphics.fill(pixelX + pixelWidth, pixelY - i, pixelX + pixelWidth + i, pixelY + pixelHeight + i - 1, new Color(r, g, b, alphaVal).getRGB());
        }
    }

    /**
     * Renders the clock text with large digital font styling.
     */
    public abstract void renderClock(GraphicsContext graphics, MinecraftClient client, int mouseX, int mouseY,
                                     String timeText, ThemeManager.ThemePreset preset);

    /**
     * Renders the icon on the left side of the clock.
     */
    public abstract void renderIcon(GraphicsContext graphics, MinecraftClient client, int mouseX, int mouseY,
                                    String iconState, ThemeManager.ThemePreset preset);

    /**
     * Renders the day counter underneath the clock.
     */
    public abstract void renderDayCounter(GraphicsContext graphics, MinecraftClient client, int mouseX, int mouseY,
                                          String dayText, ThemeManager.ThemePreset preset);

    /**
     * Renders the real-life clock (small).
     */
    public abstract void renderRealLifeClock(GraphicsContext graphics, MinecraftClient client, int mouseX, int mouseY,
                                             String rlTimeText, ThemeManager.ThemePreset preset);

    /**
     * Renders decorative elements (stars, particles).
     */
    public abstract void renderDecorative(GraphicsContext graphics, MinecraftClient client, int mouseX, int mouseY,
                                          ThemeManager.ThemePreset preset);

    /**
     * Gets the Identifier for the widget icon based on time phase.
     */
    public abstract Identifier getIconIdentifier(ThemeManager.ThemePreset preset);

    /**
     * Gets the display text for the widget.
     */
    public abstract String getDisplayText(ThemeManager timeManager, net.minecraft.world.World world);

    /**
     * Checks if this widget type should be rendered.
     */
    public boolean shouldRender() {
        return visible && enabled;
    }

    /**
     * Updates the widget state each tick.
     */
    public abstract void update();

    /**
     * Handles mouse click interaction.
     */
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        return false;
    }

    /**
     * Handles mouse release interaction.
     */
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        return false;
    }

    /**
     * Handles mouse movement over the widget.
     */
    public boolean mouseMoved(double mouseX, double mouseY) {
        return false;
    }

    /**
     * Renders the widget.
     * This is the main render method called by the HUD renderer.
     */
    public void render(GraphicsContext graphics, MinecraftClient client, int mouseX, int mouseY) {
        if (!shouldRender()) return;

        // Render background
        renderBackground(graphics, client, mouseX, mouseY);

        // Render neon border
        renderNeonBorder(graphics, client, mouseX, mouseY);

        // Render glow effect
        renderGlow(graphics, client, mouseX, mouseY);

        // Render clock and other elements (abstract - implemented by subclasses)
        renderContent(graphics, client, mouseX, mouseY);
    }

    /**
     * Renders the main content of the widget.
     */
    protected abstract void renderContent(GraphicsContext graphics, MinecraftClient client, int mouseX, int mouseY);
}