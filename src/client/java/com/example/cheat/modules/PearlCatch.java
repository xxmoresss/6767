package com.example.cheat.modules;

import com.example.cheat.Module;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

public class PearlCatch extends Module {
    private int delay = -1;
    public int delayTicks = 1; // 1-3 testen

    public PearlCatch(int k) {
        super("PearlCatch", k);
        UseItemCallback.EVENT.register((p, w, h) -> {
            if (enabled && w.isClientSide() && p.getItemInHand(h).is(Items.ENDER_PEARL)) delay = delayTicks;
            return InteractionResult.PASS;
        });
    }

    @Override public void onTick() {
        if (delay < 0 || delay-- != 0) return;
        int slot = Util.findHotbar(Items.WIND_CHARGE);
        var pearls = mc.level.getEntitiesOfClass(ThrownEnderpearl.class,
            mc.player.getBoundingBox().inflate(8), e -> e.getOwner() == mc.player);
        if (slot == -1 || pearls.isEmpty()) return;
        Vec3 d = pearls.get(0).position().subtract(mc.player.getEyePosition());
        mc.player.setYRot((float) Math.toDegrees(Math.atan2(-d.x, d.z)));
        mc.player.setXRot((float) -Math.toDegrees(Math.atan2(d.y, Math.hypot(d.x, d.z))));
        int old = mc.player.getInventory().getSelectedSlot();
        mc.player.getInventory().setSelectedSlot(slot);
        mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
        mc.player.getInventory().setSelectedSlot(old);
    }
}
