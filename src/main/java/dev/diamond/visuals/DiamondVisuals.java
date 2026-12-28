package dev.diamond.visuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.options.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public final class DiamondVisuals implements ClientModInitializer {
    public static final String MOD_NAME = "DIAMOND VISUALS";
    private static KeyBinding openMenuKey;

    @Override
    public void onInitializeClient() {
        VisualOptions.load();
        HudOverlay.register();

        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.diamond_visuals.open_menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.diamond_visuals"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                if (client.currentScreen instanceof DiamondMenuScreen) {
                    client.openScreen(null);
                } else {
                    client.openScreen(new DiamondMenuScreen());
                }
            }
        });
    }
}
