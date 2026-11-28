package dev.marlboro.visual;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;

public final class Hud {
    private static final int BG = 0x90000000;
    private static final int WHITE = 0xFFFFFFFF;

    private Hud() {}

    private static int color(int offset) {
        if (!Modules.RAINBOW.enabled) {
            return 0xFFB57BFF;
        }
        float hue = ((System.currentTimeMillis() / 20L + offset) % 360L) / 360f;
        return Color.HSBtoRGB(hue, 0.65f, 1f) | 0xFF000000;
    }

    public static void render(GuiGraphics g) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.options.hideGui) {
            return;
        }
        Font font = mc.font;

        if (Modules.WATERMARK.enabled) {
            String text = "Marlboro Visual";
            int w = font.width(text) + 10;
            g.fill(4, 4, 4 + w, 18, BG);
            g.fill(4, 4, 4 + w, 5, color(0));
            g.drawString(font, text, 9, 8, color(0), true);
        }

        int y = 24;
        if (Modules.FPS.enabled) {
            String t = mc.getFps() + " FPS";
            g.fill(4, y - 2, 4 + font.width(t) + 8, y + 10, BG);
            g.drawString(font, t, 8, y, WHITE, true);
            y += 14;
        }
        if (Modules.COORDS.enabled) {
            String t = String.format("XYZ: %.1f %.1f %.1f", mc.player.getX(), mc.player.getY(), mc.player.getZ());
            g.fill(4, y - 2, 4 + font.width(t) + 8, y + 10, BG);
            g.drawString(font, t, 8, y, WHITE, true);
        }

        if (Modules.ARRAYLIST.enabled) {
            List<Module> active = new ArrayList<>();
            for (Module m : Modules.ALL) {
                if (m.enabled) {
                    active.add(m);
                }
            }
            active.sort((a, b) -> font.width(b.name) - font.width(a.name));
            int sw = mc.getWindow().getGuiScaledWidth();
            int ry = 4;
            int i = 0;
            for (Module m : active) {
                int w = font.width(m.name);
                int x = sw - w - 8;
                g.fill(x - 2, ry - 1, sw - 2, ry + 10, BG);
                g.fill(sw - 3, ry - 1, sw - 2, ry + 10, color(i * 30));
                g.drawString(font, m.name, x, ry + 1, color(i * 30), true);
                ry += 11;
                i++;
            }
        }
    }
}
