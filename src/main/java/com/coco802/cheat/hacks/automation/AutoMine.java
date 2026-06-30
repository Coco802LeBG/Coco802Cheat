package com.coco802.cheat.hacks.automation;

import com.coco802.cheat.hacks.HackBase;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

public class AutoMine extends HackBase {

    public AutoMine() {
        super("AutoMine", "Automation");
    }

    public void tick(Minecraft mc) {
        if (!isEnabled() || mc.player == null || mc.level == null || mc.gameMode == null) return;

        HitResult hit = mc.hitResult;
        if (hit == null || hit.getType() != HitResult.Type.BLOCK) return;

        BlockHitResult blockHit = (BlockHitResult) hit;
        BlockPos pos = blockHit.getBlockPos();
        if (mc.level.getBlockState(pos).isAir()) return;

        mc.gameMode.startDestroyBlock(pos, Direction.UP);
        mc.gameMode.continueDestroyBlock(pos, Direction.UP);
    }
}
