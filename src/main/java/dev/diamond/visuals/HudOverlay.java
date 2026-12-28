package dev.diamond.visuals;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawableHelper;
import net.minecraft.client.util.math.MatrixStack;

import java.text.SimpleDateFormat;
import java.util.Date;

public final class HudOverlay {
    private static final int CYAN = 0xFF38D9F5;
    private static final int WHITE = 0xFFF2F7FC;
    private static final int MUTED = 0xFF9BAABD;

    private HudOverlay() {}

    public static void register() {
        HudRenderCallback.EVENT.register(HudOverlay::render);
    }

    private static void render(MatrixStack matrices, float tickDelta) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null || client.options.hudHidden) return;

        int x = 10;
        int y = 10;

        if (VisualOptions.fps) {
            String debug = client.fpsDebugString == null ? "0" : client.fpsDebugString;
            String value = debug.split(" ")[0] + " FPS";
            drawChip(matrices, client, value, x, y);
            y += 22;
        }

        if (VisualOptions.coordinates) {
            String value = String.format("X %.1f  Y %.1f  Z %.1f",
                    client.player.getX(), client.player.getY(), client.player.getZ());
            drawChip(matrices, client, value, x, y);
            y += 22;
        }

        if (VisualOptions.clock) {
            drawChip(matrices, client, new SimpleDateFormat("HH:mm").format(new Date()), x, y);
        }

        if (VisualOptions.armor) {
            String value = "ARMOR  " + client.player.getArmor();
            int right = client.getWindow().getScaledWidth() - client.textRenderer.getWidth(value) - 20;
            drawChip(matrices, client, value, Math.max(10, right), 10);
        }

        if (VisualOptions.keystrokes) {
            drawKeys(matrices, client);
        }
    }

    private static void drawChip(MatrixStack matrices, MinecraftClient client, String text, int x, int y) {
        int width = client.textRenderer.getWidth(text);
        DrawableHelper.fill(matrices, x, y, x + width + 14, y + 18, 0xB8141D2A);
        DrawableHelper.fill(matrices, x, y, x + 2, y + 18, CYAN);
        client.textRenderer.draw(matrices, text, x + 7, y + 5, WHITE);
    }

    private static void drawKeys(MatrixStack matrices, MinecraftClient client) {
        int baseX = 12;
        int baseY = client.getWindow().getScaledHeight() - 62;
        drawKey(matrices, client, "W", baseX + 22, baseY, client.options.keyForward.isPressed());
        drawKey(matrices, client, "A", baseX, baseY + 22, client.options.keyLeft.isPressed());
        drawKey(matrices, client, "S", baseX + 22, baseY + 22, client.options.keyBack.isPressed());
        drawKey(matrices, client, "D", baseX + 44, baseY + 22, client.options.keyRight.isPressed());
        drawKey(matrices, client, "JUMP", baseX + 70, baseY + 22, client.options.keyJump.isPressed());
    }

    private static void drawKey(MatrixStack matrices, MinecraftClient client,
                                String key, int x, int y, boolean pressed) {
        int background = pressed ? 0xFF164253 : 0xB8141D2A;
        DrawableHelper.fill(matrices, x, y, x + 20 + (key.length() > 1 ? 18 : 0), y + 18, background);
        DrawableHelper.fill(matrices, x, y, x + 2, y + 18, pressed ? CYAN : 0xFF46566A);
        client.textRenderer.draw(matrices, key, x + 5, y + 5, pressed ? CYAN : MUTED);
    }
}
