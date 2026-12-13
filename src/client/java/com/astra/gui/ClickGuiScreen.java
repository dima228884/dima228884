package com.astra.gui;

import com.astra.module.Module;
import com.astra.module.ModuleManager;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class ClickGuiScreen extends Screen {
    private final ModuleManager manager;

    public ClickGuiScreen(ModuleManager manager) {
        super(Text.literal("Astra ClickGUI"));
        this.manager = manager;
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fill(0, 0, this.width, this.height, 0xC0101014);
        ctx.drawText(this.textRenderer, "Astra ClickGUI", 20, 16, 0xFF7C3AED, true);

        int y = 40;
        for (Module m : manager.getModules()) {
            boolean hovered = mouseX >= 20 && mouseX <= 220 && mouseY >= y && mouseY < y + 20;
            if (hovered) {
                ctx.fill(20, y, 220, y + 20, 0x407C3AED);
            }
            ctx.drawStrokedRectangle(20, y, 200, 20, 0xFF2A2633);
            String label = m.name + (m.enabled ? "  [ON]" : "  [OFF]");
            ctx.drawText(this.textRenderer, label, 28, y + 6, m.enabled ? 0xFF7C3AED : 0xFFAAAAAA, true);
            y += 24;
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            int y = 40;
            for (Module m : manager.getModules()) {
                if (mouseX >= 20 && mouseX <= 220 && mouseY >= y && mouseY < y + 20) {
                    m.toggle();
                }
                y += 24;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }
}
