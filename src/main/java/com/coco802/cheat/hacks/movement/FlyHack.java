package com.coco802.cheat.hacks.movement;

import com.coco802.cheat.hacks.HackBase;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Abilities;

public class FlyHack extends HackBase {

    private float flySpeed = 0.1f;

    public FlyHack() {
        super("Fly", "Movement");
    }

    public void tick(Minecraft mc) {
        if (mc.player == null) return;
        Abilities abilities = mc.player.getAbilities();

        if (isEnabled()) {
            abilities.mayfly = true;
            abilities.flying = true;
            abilities.flyingSpeed = flySpeed;
            mc.player.onUpdateAbilities();
        }
    }

    @Override
    protected void onDisable() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;
        Abilities abilities = mc.player.getAbilities();
        if (!mc.player.isCreative() && !mc.player.isSpectator()) {
            abilities.mayfly = false;
            abilities.flying = false;
            mc.player.onUpdateAbilities();
        }
    }

    public float getFlySpeed() { return flySpeed; }
    public void setFlySpeed(float s) { this.flySpeed = Math.min(1.0f, Math.max(0.05f, s)); }
}
