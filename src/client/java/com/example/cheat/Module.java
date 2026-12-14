package com.example.cheat;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public abstract class Module {
    public static final KeyMapping.Category CATEGORY =
        KeyMapping.Category.register(Identifier.fromNamespaceAndPath("cheatclient", "main"));

    public final String name;
    public boolean enabled;
    public final KeyMapping key;
    protected final Minecraft mc = Minecraft.getInstance();

    public Module(String name, int keyCode) {
        this.name = name;
        this.key = KeyMappingHelper.registerKeyMapping(
            new KeyMapping("key.cheatclient." + name.toLowerCase(), InputConstants.Type.KEYSYM, keyCode, CATEGORY));
    }

    public void toggle() {
        enabled = !enabled;
        if (enabled) onEnable(); else onDisable();
        if (mc.player != null)
            mc.player.displayClientMessage(Component.literal(name + ": " + (enabled ? "AN" : "AUS")), true);
    }

    public void onEnable() {}
    public void onDisable() {}
    public void onTick() {}
}
