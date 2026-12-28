package dev.diamond.visuals;

import net.minecraft.client.gui.DrawableHelper;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.LiteralText;

public final class DiamondMenuScreen extends Screen {
    private static final int PANEL = 0xF0111722;
    private static final int HEADER = 0xFF192333;
    private static final int CYAN = 0xFF38D9F5;
    private static final int MUTED = 0xFF91A2B8;
    private static final int WHITE = 0xFFF2F7FC;

    private String selected = "Home";
    private int panelX, panelY, panelW, panelH;

    public DiamondMenuScreen() {
        super(new LiteralText("DIAMOND VISUALS"));
    }

    @Override
    protected void init() {
        panelW = Math.min(700, width - 32);
        panelH = Math.min(410, height - 32);
        panelX = (width - panelW) / 2;
        panelY = (height - panelH) / 2;
        rebuildButtons();
    }

    private int accent() {
        return VisualOptions.cyanAccent ? CYAN : 0xFFB18CFF;
    }

    private void rebuildButtons() {
        buttons.clear();
        children.clear();

        int sideX = panelX + 18;
        int contentX = panelX + 180;
        int top = panelY + 92;

        String[] pages = {"Home", "Visuals", "HUD", "Interface", "Profiles"};
        for (int i = 0; i < pages.length; i++) {
            final String page = pages[i];
            addDiamondButton(new DiamondButtonWidget(
                    sideX, top + i * 40, 142, 31,
                    new LiteralText(page), selected.equals(page), false,
                    b -> {
                        selected = page;
                        rebuildButtons();
                    }));
        }

        if ("HUD".equals(selected)) {
            addToggle(contentX, top + 88, "FPS Counter", VisualOptions.fps);
            addToggle(contentX, top + 130, "Coordinates", VisualOptions.coordinates);
            addToggle(contentX, top + 172, "Clock", VisualOptions.clock);
            addToggle(contentX, top + 214, "Keystrokes", VisualOptions.keystrokes);
            addToggle(contentX, top + 256, "Armor Status", VisualOptions.armor);
        } else if ("Interface".equals(selected)) {
            addToggle(contentX, top + 88, "Cyan Accent", VisualOptions.cyanAccent);
        } else if ("Profiles".equals(selected)) {
            addDiamondButton(new DiamondButtonWidget(
                    contentX, top + 88, 270, 34,
                    new LiteralText("Reset settings to defaults"), false, false,
                    b -> {
                        VisualOptions.reset();
                        VisualOptions.save();
                        rebuildButtons();
                    }));
        }
    }

    private void addToggle(int x, int y, String label, boolean value) {
        addDiamondButton(new DiamondButtonWidget(
                x, y, 270, 34,
                new LiteralText(label + "     " + (value ? "ON" : "OFF")),
                false, value,
                b -> {
                    toggle(label);
                    VisualOptions.save();
                    rebuildButtons();
                }));
    }

    private void toggle(String label) {
        switch (label) {
            case "FPS Counter": VisualOptions.fps = !VisualOptions.fps; break;
            case "Coordinates": VisualOptions.coordinates = !VisualOptions.coordinates; break;
            case "Clock": VisualOptions.clock = !VisualOptions.clock; break;
            case "Keystrokes": VisualOptions.keystrokes = !VisualOptions.keystrokes; break;
            case "Armor Status": VisualOptions.armor = !VisualOptions.armor; break;
            case "Cyan Accent": VisualOptions.cyanAccent = !VisualOptions.cyanAccent; break;
        }
    }

    private void addDiamondButton(DiamondButtonWidget button) {
        super.addButton(button);
    }

    @Override
    public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        renderBackground(matrices);
        int accent = accent();

        DrawableHelper.fill(matrices, panelX, panelY, panelX + panelW, panelY + panelH, PANEL);
        DrawableHelper.fill(matrices, panelX, panelY, panelX + 3, panelY + panelH, accent);
        DrawableHelper.fill(matrices, panelX + 1, panelY + 1, panelX + panelW - 1, panelY + 64, HEADER);
        DrawableHelper.fill(matrices, panelX + 165, panelY + 78, panelX + 166, panelY + panelH - 22, 0x5538495B);
        DrawableHelper.fill(matrices, panelX + 18, panelY + 64, panelX + panelW - 18, panelY + 65, 0x5538495B);

        textRenderer.draw(matrices, "DIAMOND", panelX + 20, panelY + 17, WHITE);
        textRenderer.draw(matrices, "VISUALS", panelX + 91, panelY + 17, accent);
        textRenderer.draw(matrices, "FABRIC CLIENT  /  1.16.5", panelX + 20, panelY + 40, MUTED);
        textRenderer.draw(matrices, "LOCAL CUSTOMIZATION", panelX + panelW - 156, panelY + 25, MUTED);

        textRenderer.draw(matrices, selected.toUpperCase(), panelX + 188, panelY + 88, accent);
        if ("Home".equals(selected)) {
            textRenderer.draw(matrices, "A cleaner view of your Minecraft world.", panelX + 188, panelY + 130, WHITE);
            textRenderer.draw(matrices, "Personalize your HUD without changing gameplay.", panelX + 188, panelY + 154, MUTED);
            textRenderer.draw(matrices, "No combat tools, entity highlights or automation.", panelX + 188, panelY + 178, MUTED);
            DrawableHelper.fill(matrices, panelX + 188, panelY + 220, panelX + panelW - 28, panelY + 282, 0xAA192333);
            textRenderer.draw(matrices, "READY TO PERSONALIZE", panelX + 204, panelY + 236, accent);
            textRenderer.draw(matrices, "Press Right Shift at any time to open this menu.", panelX + 204, panelY + 258, MUTED);
        } else if ("Visuals".equals(selected)) {
            textRenderer.draw(matrices, "A lightweight, cosmetic-only client.", panelX + 188, panelY + 130, WHITE);
            textRenderer.draw(matrices, "This page intentionally contains no gameplay", panelX + 188, panelY + 154, MUTED);
            textRenderer.draw(matrices, "modifiers, player tracking or anti-cheat bypasses.", panelX + 188, panelY + 174, MUTED);
        } else if ("HUD".equals(selected)) {
            textRenderer.draw(matrices, "Choose which local information appears on screen.", panelX + 188, panelY + 113, MUTED);
        } else if ("Interface".equals(selected)) {
            textRenderer.draw(matrices, "Customize the accent color used by this menu.", panelX + 188, panelY + 113, MUTED);
        } else if ("Profiles".equals(selected)) {
            textRenderer.draw(matrices, "Your preferences are stored locally.", panelX + 188, panelY + 113, MUTED);
            textRenderer.draw(matrices, "Reset returns every option to its default value.", panelX + 188, panelY + 135, MUTED);
        }

        super.render(matrices, mouseX, mouseY, delta);
        textRenderer.draw(matrices, "DIAMOND VISUALS  /  COSMETIC BUILD", panelX + 18, panelY + panelH - 17, MUTED);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void onClose() {
        if (client != null) client.openScreen(null);
    }
}
