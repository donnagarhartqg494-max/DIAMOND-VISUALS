package dev.diamond.visuals;

import net.minecraft.client.gui.DrawableHelper;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.LiteralText;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;

public final class DiamondMenuScreen extends Screen {
    private static final int PANEL = 0xF0111722;
    private static final int PANEL_LIGHT = 0xFF192333;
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
        panelW = Math.min(650, width - 32);
        panelH = Math.min(390, height - 32);
        panelX = (width - panelW) / 2;
        panelY = (height - panelH) / 2;
        rebuildButtons();
    }

    private void rebuildButtons() {
        clearChildren();
        int sideX = panelX + 18;
        int contentX = panelX + 166;
        int top = panelY + 82;

        String[] pages = {"Home", "Visuals", "HUD", "Interface", "Profiles"};
        for (int i = 0; i < pages.length; i++) {
            final String page = pages[i];
            addButton(new ButtonWidget(sideX, top + i * 39, 130, 30,
                    new LiteralText((selected.equals(page) ? "◆  " : "   ") + page),
                    b -> {
                        selected = page;
                        rebuildButtons();
                    }));
        }

        if ("HUD".equals(selected)) {
            addToggle(contentX, top + 92, "FPS Counter", VisualOptions.fps);
            addToggle(contentX, top + 134, "Coordinates", VisualOptions.coordinates);
            addToggle(contentX, top + 176, "Clock", VisualOptions.clock);
            addToggle(contentX, top + 218, "Keystrokes", VisualOptions.keystrokes);
            addToggle(contentX, top + 260, "Armor Status", VisualOptions.armor);
        } else if ("Visuals".equals(selected)) {
            addToggle(contentX, top + 92, "Cosmetic particles", VisualOptions.particles);
            addToggle(contentX, top + 134, "Smooth screen effects", VisualOptions.smoothEffects);
            addToggle(contentX, top + 176, "Compact status display", VisualOptions.compactStatus);
        } else if ("Interface".equals(selected)) {
            addToggle(contentX, top + 92, "Cyan accent", VisualOptions.cyanAccent);
            addToggle(contentX, top + 134, "Reduced menu motion", VisualOptions.reducedMotion);
        } else if ("Profiles".equals(selected)) {
            addToggle(contentX, top + 92, "Use default profile", VisualOptions.defaultProfile);
        }
    }

    private void addToggle(int x, int y, String label, boolean value) {
        addButton(new ButtonWidget(x, y, 250, 30,
                new LiteralText(label + "     " + (value ? "ON" : "OFF")),
                b -> {
                    toggle(label);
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
            case "Cosmetic particles": VisualOptions.particles = !VisualOptions.particles; break;
            case "Smooth screen effects": VisualOptions.smoothEffects = !VisualOptions.smoothEffects; break;
            case "Compact status display": VisualOptions.compactStatus = !VisualOptions.compactStatus; break;
            case "Cyan accent": VisualOptions.cyanAccent = !VisualOptions.cyanAccent; break;
            case "Reduced menu motion": VisualOptions.reducedMotion = !VisualOptions.reducedMotion; break;
            case "Use default profile": VisualOptions.defaultProfile = !VisualOptions.defaultProfile; break;
        }
    }

    private void addButton(ButtonWidget button) {
        button.setAlpha(0.96F);
        addDrawableChild(button);
    }

    @Override
    public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        renderBackground(matrices);
        DrawableHelper.fill(matrices, panelX, panelY, panelX + panelW, panelY + panelH, PANEL);
        DrawableHelper.fill(matrices, panelX, panelY, panelX + 3, panelY + panelH, CYAN);
        DrawableHelper.fill(matrices, panelX + 1, panelY + 1, panelX + panelW - 1, panelY + 62, PANEL_LIGHT);
        DrawableHelper.fill(matrices, panelX + 150, panelY + 70, panelX + 151, panelY + panelH - 18, 0x5538495B);

        textRenderer.draw(matrices, "DIAMOND", panelX + 20, panelY + 17, WHITE);
        textRenderer.draw(matrices, "VISUALS", panelX + 91, panelY + 17, CYAN);
        textRenderer.draw(matrices, "FABRIC  •  1.16.5", panelX + 20, panelY + 39, MUTED);
        textRenderer.draw(matrices, "CLIENT CUSTOMIZATION", panelX + panelW - 152, panelY + 24, MUTED);

        textRenderer.draw(matrices, selected.toUpperCase(), panelX + 174, panelY + 78, CYAN);
        if ("Home".equals(selected)) {
            textRenderer.draw(matrices, "Welcome back.", panelX + 174, panelY + 122, WHITE);
            textRenderer.draw(matrices, "A calmer, cleaner Minecraft interface.", panelX + 174, panelY + 145, MUTED);
            textRenderer.draw(matrices, "Only local cosmetics and HUD options.", panelX + 174, panelY + 176, MUTED);
            textRenderer.draw(matrices, "Right Shift  •  Open / close menu", panelX + 174, panelY + 220, CYAN);
        } else {
            textRenderer.draw(matrices, "Personalize your client experience.", panelX + 174, panelY + 101, MUTED);
        }

        super.render(matrices, mouseX, mouseY, delta);
        textRenderer.draw(matrices, "DIAMOND VISUALS  /  COSMETIC BUILD", panelX + 18, panelY + panelH - 16, MUTED);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void close() {
        if (client != null) client.openScreen(null);
    }
}
