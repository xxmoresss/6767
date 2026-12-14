package com.example.cheat.modules;

import com.example.cheat.Module;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Items;

public class AutoTotem extends Module {
    public AutoTotem(int k) { super("AutoTotem", k); }

    @Override public void onTick() {
        if (mc.screen != null || mc.player.getOffhandItem().is(Items.TOTEM_OF_UNDYING)) return;
        for (int i = 0; i < 36; i++) {
            if (mc.player.getInventory().getItem(i).is(Items.TOTEM_OF_UNDYING)) {
                int slot = i < 9 ? 36 + i : i; // Inventar-Index -> Menue-Slot
                mc.gameMode.handleInventoryMouseClick(mc.player.inventoryMenu.containerId,
                    slot, 40, ContainerInput.SWAP, mc.player); // 40 = Offhand
                return;
            }
        }
    }
}
