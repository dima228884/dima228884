package com.astra.render;

import com.astra.client.AstraClient;
import com.astra.module.Module;
import com.astra.module.impl.Keystrokes;
import com.astra.module.impl.TargetHud;
import com.astra.module.impl.Watermark;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class HudRenderer {
    public static void render(DrawContext ctx, MinecraftClient mc) {
        if (AstraClient.modules == null) return;

        for (Module m : AstraClient.modules.getModules()) {
            if (m instanceof Watermark w) w.render(ctx, mc);
            else if (m instanceof TargetHud t) t.render(ctx, mc);
            else if (m instanceof Keystrokes k) k.render(ctx, mc);
        }
    }
}
