package com.coco802.cheat.hacks.automation;

import com.coco802.cheat.hacks.HackBase;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class Scaffold extends HackBase {

    public Scaffold() {
        super("Scaffold", "Automation");
    }

    public void tick(Minecraft mc) {
        if (!isEnabled() || mc.player == null || mc.level == null || mc.gameMode == null) return;

        BlockPos below = mc.player.blockPosition().below();
        if (!mc.level.getBlockState(below).isAir()) return;

        InteractionHand hand = findBlockHand(mc);
        if (hand == null) return;

        BlockPos support = below.below();
        if (mc.level.getBlockState(support).isAir()) return;

        Vec3 hitVec = Vec3.atCenterOf(support).add(0, 0.5, 0);
        mc.gameMode.useItemOn(mc.player, hand, new BlockHitResult(hitVec, Direction.UP, support, false));
    }

    private InteractionHand findBlockHand(Minecraft mc) {
        if (mc.player.getMainHandItem().getItem() instanceof BlockItem) return InteractionHand.MAIN_HAND;
        if (mc.player.getOffhandItem().getItem() instanceof BlockItem)  return InteractionHand.OFF_HAND;
        return null;
    }
}
