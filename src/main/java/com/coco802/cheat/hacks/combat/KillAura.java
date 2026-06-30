package com.coco802.cheat.hacks.combat;

import com.coco802.cheat.hacks.HackBase;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;

import java.util.List;

public class KillAura extends HackBase {

    private float range = 5.0f;
    private int tickCounter = 0;
    private static final int ATTACK_DELAY = 10;

    public KillAura() {
        super("KillAura", "Combat");
    }

    public void tick(Minecraft mc) {
        if (!isEnabled() || mc.player == null || mc.level == null) return;
        tickCounter++;
        if (tickCounter < ATTACK_DELAY) return;
        tickCounter = 0;

        List<LivingEntity> targets = mc.level.getEntitiesOfClass(
                LivingEntity.class,
                mc.player.getBoundingBox().inflate(range)
        );

        for (LivingEntity entity : targets) {
            if (entity == mc.player) continue;
            if (mc.player.distanceTo(entity) <= range) {
                mc.gameMode.attack(mc.player, entity);
                mc.player.swing(InteractionHand.MAIN_HAND);
                break;
            }
        }
    }

    public float getRange() { return range; }
    public void setRange(float r) { this.range = Math.min(10.0f, Math.max(1.0f, r)); }
}
