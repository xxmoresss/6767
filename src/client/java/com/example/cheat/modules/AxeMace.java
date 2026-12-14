package com.example.cheat.modules;

import com.example.cheat.Module;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;

public class AxeMace extends Module {
    private int delay = -1;
    private Player target;

    public AxeMace(int k) {
        super("AxeMace", k);
        AttackEntityCallback.EVENT.register((p, w, h, e, hit) -> {
            if (enabled && w.isClientSide() && p.getMainHandItem().is(ItemTags.AXES)
                && e instanceof Player t && t.isBlocking()) { target = t; delay = 1; }
            return InteractionResult.PASS;
        });
    }

    @Override public void onTick() {
        if (delay < 0 || delay-- != 0 || target == null) return;
        int slot = Util.findHotbar(Items.MACE);
        if (slot == -1) return;
        int old = mc.player.getInventory().getSelectedSlot();
        mc.player.getInventory().setSelectedSlot(slot);
        mc.gameMode.attack(mc.player, target);
        mc.player.swing(InteractionHand.MAIN_HAND);
        mc.player.getInventory().setSelectedSlot(old);
    }
}
