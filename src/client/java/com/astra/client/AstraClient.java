package com.astra.client;

import com.astra.gui.ClickGuiScreen;
import com.astra.module.ModuleManager;
import com.astra.render.HudRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.VanillaHudElements;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class AstraClient implements ClientModInitializer {
    public static ModuleManager modules;

    @Override
    public void onInitializeClient() {
        modules = new ModuleManager();

        HudElementRegistry.attachElementAfter(VanillaHudElements.CHAT, Identifier.of("astra", "hud"), (ctx, tickCounter) -> HudRenderer.render(ctx, MinecraftClient.getInstance()));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            modules.tick(client);

            if (client.currentScreen == null && InputUtil.isKeyPressed(client.getWindow(), GLFW.GLFW_KEY_RIGHT_SHIFT)) {
                client.setScreen(new ClickGuiScreen(modules));
            }
        });
    }
}
