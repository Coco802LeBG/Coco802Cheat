package com.coco802.cheat.hacks.combat;

import com.coco802.cheat.hacks.HackBase;

/**
 * DelayRemover — bypasses the 1.9 attack cooldown so every swing
 * deals full damage. Applied via MixinPlayer which overrides
 * getAttackStrengthScale() to always return 1.0.
 */
public class DelayRemover extends HackBase {

    public DelayRemover() {
        super("DelayRemover", "Combat");
    }
}
