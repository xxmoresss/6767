package com.example.cheat.modules;

import net.minecraft.client.Minecraft;
import net.minecraft.world.item.Item;

public class Util {
    public static int findHotbar(Item item) {
        var p = Minecraft.getInstance().player;
        for (int i = 0; i < 9; i++) if (p.getInventory().getItem(i).is(item)) return i;
        return -1;
    }
}
