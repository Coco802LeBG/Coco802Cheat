package com.coco802.cheat.hacks.automation;

import com.coco802.cheat.hacks.HackBase;

/**
 * FastPlace — removes the inter-block placement delay so blocks can be
 * placed as fast as the game ticks. Critical for fast-bridging in Bedwars.
 * Applied via MixinLocalPlayer which zeroes rightItemUseCooldown every tick.
 */
public class FastPlace extends HackBase {

    public FastPlace() {
        super("FastPlace", "Automation");
    }
}
