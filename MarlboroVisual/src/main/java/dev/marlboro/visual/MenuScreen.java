package dev.marlboro.visual;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class MenuScreen extends Screen {
    public MenuScreen() {
        super(Component.literal("Marlboro Visual"));
    }

    private static Component label(Module m) {
        return Component.literal(m.name + ": " + (m.enabled ? "ON" : "OFF"));
    }

    @Override
    protected void init() {
        int y = 50;
        for (Module m : Modules.ALL) {
            addRenderableWidget(
                Button.builder(label(m), b -> {
                    m.toggle();
                    b.setMessage(label(m));
                }).bounds(this.width / 2 - 70, y, 140, 20).build()
            );
            y += 24;
        }
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        super.render(g, mouseX, mouseY, delta);
        g.drawCenteredString(this.font, "Marlboro Visual", this.width / 2, 28, 0xFFB57BFF);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
