package com.astra.module;

import com.astra.module.impl.Keystrokes;
import com.astra.module.impl.TargetHud;
import com.astra.module.impl.Watermark;
import net.minecraft.client.MinecraftClient;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    public ModuleManager() {
        modules.add(new Watermark());
        modules.add(new TargetHud());
        modules.add(new Keystrokes());
    }

    public List<Module> getModules() {
        return modules;
    }

    public void tick(MinecraftClient client) {
        for (Module m : modules) {
            if (m.enabled) m.onTick(client);
        }
    }
}
