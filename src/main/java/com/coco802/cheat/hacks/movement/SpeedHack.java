package com.coco802.cheat.hacks.movement;

import com.coco802.cheat.hacks.HackBase;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class SpeedHack extends HackBase {

    private float speedMultiplier = 3.0f;
    private static final float BASE_SPEED = 0.1f;

    public SpeedHack() {
        super("Speed", "Movement");
    }

    public void tick(Minecraft mc) {
        if (mc.player == null) return;
        var attr = mc.player.getAttribute(Attributes.MOVEMENT_SPEED);
        if (attr == null) return;

        if (isEnabled()) {
            attr.setBaseValue(BASE_SPEED * speedMultiplier);
        } else if (attr.getBaseValue() != BASE_SPEED) {
            attr.setBaseValue(BASE_SPEED);
        }
    }

    @Override
    protected void onDisable() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;
        var attr = mc.player.getAttribute(Attributes.MOVEMENT_SPEED);
        if (attr != null) attr.setBaseValue(BASE_SPEED);
    }

    public float getSpeedMultiplier() { return speedMultiplier; }
    public void setSpeedMultiplier(float m) { this.speedMultiplier = Math.min(10.0f, Math.max(1.0f, m)); }
}
