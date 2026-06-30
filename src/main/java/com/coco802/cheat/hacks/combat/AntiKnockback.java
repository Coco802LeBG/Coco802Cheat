package com.coco802.cheat.hacks.combat;

import com.coco802.cheat.hacks.HackBase;

/**
 * AntiKnockback — reduces the velocity applied when the player is hit.
 * Strength is a multiplier: 0.0 = full cancel, 1.0 = vanilla.
 * Applied via MixinLivingEntity injecting into knockback().
 */
public class AntiKnockback extends HackBase {

    private double strength = 0.0;

    public AntiKnockback() {
        super("AntiKnockback", "Combat");
    }

    public double getStrength() { return strength; }
    public void setStrength(double s) { this.strength = Math.max(0.0, Math.min(1.0, s)); }
}
