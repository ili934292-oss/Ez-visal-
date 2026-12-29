package com.ezvisual.client;

import net.fabricmc.api.ClientModInitializer;

public class EzVisualClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        System.out.println("EZ VISUAL loaded!");
    }
}
