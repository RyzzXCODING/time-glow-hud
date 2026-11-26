package com.alpoyy.timeglow.client.screens;

import net.minecraft.client.gui.Screen;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;

public class AboutScreen extends Screen {
    private final Screen parent;
    private final MinecraftClient client;

    public AboutScreen(Screen parent) {
        super(new Text("About"));
        this.parent = parent;
        this.client = MinecraftClient.getInstance();
    }

    @Override
    protected void init() {
        super.init();
        int centerX = this.width / 2;
        int startY = 50;

        // Add back button
        int backY = addButton(centerX, startY, "Back", () -> {
            client.setScreen(parent);
        });
    }

    private int addButton(int centerX, int y, String text, Runnable onClick) {
        int buttonX = centerX - 100;
        Button button = new Button(
            buttonX, y, 200, 20,
            Text.literal(text),
            onClick
        ) {
            @Override
            public void render(GraphicsContext graphics, int mouseX, int mouseY, float delta) {
                int alpha = 200;
                int hoveredColor = new Color(40, 40, 80, alpha).getRGB();
                int defaultColor = new Color(30, 30, 60, alpha).getRGB();

                if (isHovering(mouseX, mouseY)) {
                    graphics.fill(button.x, button.y, button.x + button.width, button.y + button.height, hoveredColor);
                } else {
                    graphics.fill(button.x, button.y, button.x + button.width, button.y + button.height, defaultColor);
                }

                int textX = button.x + (button.width - getTextWidth()) / 2;
                int textY = button.y + (button.height - 8) / 2 + 1;
                graphics.drawText(getMinecraft().getTextRenderer(), getMessage(), textX, textY, -1);
            }
        };
        this.addDrawableChild(button);
        return button.y + 30;
    }

    @Override
    public void render(int mouseX, int mouseY, float delta) {
        // Render background
        int guiWidth = this.width;
        int guiHeight = this.height;
        int alpha = 200;
        int backgroundColor = new Color(17, 17, 35, alpha).getRGB();
        this.fill(0, 0, guiWidth, guiHeight, backgroundColor);

        // Title
        String title = "About TimeGlow HUD";
        int titleX = (guiWidth - getTextWidth(title)) / 2;
        int titleY = 20;
        this.drawCenteredTextWithShadow(this.textRenderer, title, titleX, titleY, -1);

        // Mod info
        String modName = "TimeGlow HUD";
        String modId = "timeglow";
        String version = "0.1.0";
        String author = "Alpoyy";

        int infoY = 50;
        this.drawCenteredTextWithShadow(this.textRenderer, modName, (guiWidth / 2), infoY, -1);
        infoY += 15;
        this.drawCenteredTextWithShadow(this.textRenderer, "Mod ID: " + modId, (guiWidth / 2), infoY, 8453920);
        infoY += 15;
        this.drawCenteredTextWithShadow(this.textRenderer, "Version: " + version, (guiWidth / 2), infoY, 8453920);
        infoY += 15;
        this.drawCenteredTextWithShadow(this.textRenderer, "Author: " + author, (guiWidth / 2), infoY, 8453920);

        // Description
        String description = "Minecraft digital clock widget dengan otomatis berubah ikon, warna, dan glow berdasarkan waktu Minecraft";
        int descX = (guiWidth - getTextWidth(description)) / 2;
        int descY = guiHeight - 50;
        this.drawCenteredTextWithShadow(this.textRenderer, description, descX, descY, 8453920);

        super.render(mouseX, mouseY, delta);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
            client.setScreen(parent);
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }
}