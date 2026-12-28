package dev.diamond.visuals;

import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;

public final class DiamondButtonWidget extends ButtonWidget {
    private final boolean selected;
    private final boolean enabledLook;

    public DiamondButtonWidget(int x, int y, int width, int height, Text message,
                               boolean selected, boolean enabledLook, PressAction action) {
        super(x, y, width, height, message, action);
        this.selected = selected;
        this.enabledLook = enabledLook;
        setAlpha(1.0F);
    }

    @Override
    public void renderButton(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        int background = hovered || selected ? 0xFF26384B : 0xFF1A2635;
        int edge = enabledLook || selected
                ? (VisualOptions.cyanAccent ? 0xFF38D9F5 : 0xFFB18CFF)
                : 0xFF344458;
        fill(matrices, x, y, x + width, y + height, background);
        fill(matrices, x, y, x + 3, y + height, edge);
        MinecraftDraw.drawButtonText(matrices, getMessage(), x + 12, y + (height - 8) / 2,
                active ? 0xFFF2F7FC : 0xFF7E8DA1);
    }
}
