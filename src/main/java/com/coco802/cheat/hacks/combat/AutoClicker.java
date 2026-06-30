package com.coco802.cheat.hacks.combat;

import com.coco802.cheat.hacks.HackBase;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.HitResult;

public class AutoClicker extends HackBase {

    private int tickDelay = 2;
    private int tickCounter = 0;

    public AutoClicker() {
        super("AutoClicker", "Combat");
    }

    public void tick(Minecraft mc) {
        if (!isEnabled() || mc.player == null) return;
        tickCounter++;
        if (tickCounter < tickDelay) return;
        tickCounter = 0;

        if (mc.hitResult != null && mc.hitResult.getType() != HitResult.Type.MISS) {
            mc.gameMode.attack(mc.player, mc.player);
            mc.player.swing(InteractionHand.MAIN_HAND);
        }
    }

    public int getTickDelay() { return tickDelay; }
    public void setTickDelay(int d) { this.tickDelay = Math.max(1, d); }
}
