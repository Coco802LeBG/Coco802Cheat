package com.coco802.cheat.hacks.movement;

import com.coco802.cheat.hacks.HackBase;
import net.minecraft.client.Minecraft;

/**
 * JumpReset — automatically jumps the instant you land after knockback,
 * cancelling residual horizontal velocity. Essential for W-tapping in Bedwars.
 */
public class JumpReset extends HackBase {

    private boolean wasInAir = false;

    public JumpReset() {
        super("JumpReset", "Movement");
    }

    public void tick(Minecraft mc) {
        if (!isEnabled() || mc.player == null) return;

        boolean onGround = mc.player.onGround();

        if (wasInAir && onGround) {
            mc.player.jumpFromGround();
        }

        wasInAir = !onGround;
    }
}
