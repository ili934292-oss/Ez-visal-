package com.ezvisual.client;

public class FeatureRegistry {

    private static boolean visualOnlyMode = true;
    private static boolean statusPanel = true;

    public static boolean isVisualOnlyMode() {
        return visualOnlyMode;
    }

    public static void setVisualOnlyMode(boolean enabled) {
        visualOnlyMode = enabled;
    }

    public static boolean isStatusPanelEnabled() {
        return statusPanel;
    }

    public static void setStatusPanelEnabled(boolean enabled) {
        statusPanel = enabled;
    }

    public static void toggleVisualOnlyMode() {
        visualOnlyMode = !visualOnlyMode;
    }

    public static void toggleStatusPanel() {
        statusPanel = !statusPanel;
    }
}
