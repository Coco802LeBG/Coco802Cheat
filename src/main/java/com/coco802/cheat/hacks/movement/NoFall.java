package com.coco802.cheat.hacks.movement;

import com.coco802.cheat.hacks.HackBase;
import net.minecraft.client.Minecraft;

/**
 * NoFall — resets fall distance every tick so the server
 * never registers enough fall to deal damage.
 */
public class NoFall extends HackBase {

    public NoFall() {
        super("NoFall", "Movement");
    }

    public void tick(Minecraft mc) {
        if (!isEnabled() || mc.player == null) return;
        mc.player.fallDistance = 0.0f;
    }
}
