package com.example.cheat.modules;

import com.example.cheat.Module;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.world.phys.Vec3;

public class Freecam extends Module {
    private RemotePlayer cam;
    public double speed = 0.8;

    public Freecam(int k) { super("Freecam", k); }

    @Override public void onEnable() {
        if (mc.player == null) { enabled = false; return; }
        cam = new RemotePlayer(mc.level, mc.player.getGameProfile());
        cam.copyPosition(mc.player);
        cam.noPhysics = true;
        mc.setCameraEntity(cam);
    }

    @Override public void onTick() {
        cam.setYRot(mc.player.getYRot());
        cam.setXRot(mc.player.getXRot());
        Vec3 look = Vec3.directionFromRotation(cam.getXRot(), cam.getYRot());
        Vec3 side = Vec3.directionFromRotation(0, cam.getYRot() + 90);
        Vec3 v = Vec3.ZERO;
        if (mc.options.keyUp.isDown()) v = v.add(look);
        if (mc.options.keyDown.isDown()) v = v.subtract(look);
        if (mc.options.keyRight.isDown()) v = v.add(side);
        if (mc.options.keyLeft.isDown()) v = v.subtract(side);
        if (mc.options.keyJump.isDown()) v = v.add(0, 1, 0);
        if (mc.options.keyShift.isDown()) v = v.add(0, -1, 0);
        cam.setPos(cam.position().add(v.scale(speed)));
        // Hinweis: Dein echter Spieler bewegt sich noch mit -> per Mixin Eingabe sperren
    }

    @Override public void onDisable() { mc.setCameraEntity(mc.player); }
}
