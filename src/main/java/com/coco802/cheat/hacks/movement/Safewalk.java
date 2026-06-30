package com.coco802.cheat.hacks.movement;

import com.coco802.cheat.hacks.HackBase;

/**
 * Safewalk — prevents the player from walking off block edges,
 * mimicking vanilla sneak movement without visually crouching.
 * Applied via MixinLocalPlayer which forces isShiftKeyDown()
 * during movement calculation when this hack is enabled.
 */
public class Safewalk extends HackBase {

    public Safewalk() {
        super("Safewalk", "Movement");
    }
}
