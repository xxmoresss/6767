package com.example.cheat.modules;

import com.example.cheat.Module;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public class ESP extends Module {
    public ESP(int k) { super("ESP", k); }

    // Client-seitiges Glow-Flag: Spieler leuchten durch Waende
    @Override public void onTick() {
        for (Entity e : mc.level.entitiesForRendering())
            if (e instanceof Player && e != mc.player) e.setGlowingTag(true);
    }

    @Override public void onDisable() {
        if (mc.level == null) return;
        for (Entity e : mc.level.entitiesForRendering())
            if (e instanceof Player && e != mc.player) e.setGlowingTag(false);
    }
}
