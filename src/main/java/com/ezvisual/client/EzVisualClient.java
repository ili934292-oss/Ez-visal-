package com.ezvisual.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public class EzVisualClient implements ClientModInitializer {

    public static final String MOD_ID = "ezvisual";

    private static KeyMapping openMenu;

    @Override
    public void onInitializeClient() {

        KeyMapping.Category category = new KeyMapping.Category(
                Identifier.fromNamespaceAndPath(MOD_ID, "main")
        );

        openMenu = KeyBindingHelper.registerKeyBinding(
                new KeyMapping(
                        "key.ezvisual.open_menu",
                        GLFW.GLFW_KEY_O,
                        category
                )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenu.consumeClick()) {
                Minecraft.getInstance().setScreen(
                        new EzVisualScreen()
                );
            }
        });
    }
}
