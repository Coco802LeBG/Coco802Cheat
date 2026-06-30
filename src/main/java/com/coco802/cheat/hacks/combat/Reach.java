package com.coco802.cheat.hacks.combat;

import com.coco802.cheat.hacks.HackBase;

/**
 * Reach — extends attack/interaction range.
 * Applied via MixinGameRenderer which calls Reach.getReachDistance().
 */
public class Reach extends HackBase {

    private double reachDistance = 6.0;

    public Reach() {
        super("Reach", "Combat");
    }

    public double getReachDistance() { return reachDistance; }
    public void setReachDistance(double d) { this.reachDistance = Math.min(15.0, Math.max(3.0, d)); }
}
