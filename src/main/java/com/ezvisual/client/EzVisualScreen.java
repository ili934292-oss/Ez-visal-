package com.ezvisual.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class EzVisualScreen extends Screen {

    public EzVisualScreen() {
        super(Component.literal("EZ VISUAL"));
    }

    @Override
    protected void init() {

        int centerX = this.width / 2;
        int centerY = this.height / 2;

        addRenderableWidget(
                Button.builder(
                        getVisualModeText(),
                        button -> {
                            FeatureRegistry.toggleVisualOnlyMode();
                            button.setMessage(getVisualModeText());
                        }
                ).bounds(centerX - 100, centerY - 35, 200, 20).build()
        );

        addRenderableWidget(
                Button.builder(
                        getStatusPanelText(),
                        button -> {
                            FeatureRegistry.toggleStatusPanel();
                            button.setMessage(getStatusPanelText());
                        }
                ).bounds(centerX - 100, centerY - 5, 200, 20).build()
        );

        addRenderableWidget(
                Button.builder(
                        Component.literal("Закрыть"),
                        button -> this.onClose()
                ).bounds(centerX - 100, centerY + 35, 200, 20).build()
        );
    }

    private Component getVisualModeText() {
        return Component.literal(
                "Visual Only: " +
                (FeatureRegistry.isVisualOnlyMode() ? "ON" : "OFF")
        );
    }

    private Component getStatusPanelText() {
        return Component.literal(
                "Status Panel: " +
                (FeatureRegistry.isStatusPanelEnabled() ? "ON" : "OFF")
        );
    }

    @Override
    public void render(
            GuiGraphics graphics,
            int mouseX,
            int mouseY,
            float partialTick
    ) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);

        graphics.drawCenteredString(
                this.font,
                "EZ VISUAL",
                this.width / 2,
                this.height / 2 - 75,
                0xFFFF55FF
        );

        graphics.drawCenteredString(
                this.font,
                "Minecraft 1.21.11",
                this.width / 2,
                this.height / 2 - 58,
                0xFFFFFFFF
        );

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
