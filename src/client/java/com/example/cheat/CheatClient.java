package com.example.cheat;

import com.example.cheat.modules.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.lwjgl.glfw.GLFW;
import java.util.List;

public class CheatClient implements ClientModInitializer {
    public static List<Module> modules;

    @Override
    public void onInitializeClient() {
        modules = List.of(
            new PearlCatch(GLFW.GLFW_KEY_J),
            new AxeMace(GLFW.GLFW_KEY_K),
            new AutoTotem(GLFW.GLFW_KEY_L),
            new ESP(GLFW.GLFW_KEY_O),
            new Freecam(GLFW.GLFW_KEY_P)
        );
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            for (Module m : modules) {
                while (m.key.consumeClick()) m.toggle();
                if (m.enabled && client.player != null && client.level != null) m.onTick();
            }
        });
    }
}
