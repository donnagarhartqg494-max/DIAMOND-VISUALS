package dev.diamond.visuals;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;

final class MinecraftDraw {
    private MinecraftDraw() {}

    static void drawButtonText(MatrixStack matrices, Text text, int x, int y, int color) {
        MinecraftClient.getInstance().textRenderer.draw(matrices, text, (float) x, (float) y, color);
    }
}
