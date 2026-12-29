package com.ezvisual.client;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class EzVisualScreen extends Screen {

    public EzVisualScreen() {
        super(Text.literal("EZ VISUAL"));
    }

    @Override
    public void render(
        net.minecraft.client.gui.DrawContext context,
        int mouseX,
        int mouseY,
        float delta
    ) {
        this.renderBackground(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);

        context.drawCenteredTextWithShadow(
            this.textRenderer,
            "EZ VISUAL",
            this.width / 2,
            30,
            0xAA66FF
        );

        context.drawCenteredTextWithShadow(
            this.textRenderer,
            "VISUAL ONLY MODE: ON",
            this.width / 2,
            55,
            0x55FF55
        );
    }
}
