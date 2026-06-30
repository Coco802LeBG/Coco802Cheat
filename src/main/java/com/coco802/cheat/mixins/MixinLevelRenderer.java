package com.coco802.cheat.mixins;

import com.coco802.cheat.hacks.HackManager;
import com.coco802.cheat.hacks.world.XRay;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LevelRenderer.class)
public abstract class MixinLevelRenderer {

    /**
     * X-Ray — blocks not in the whitelist return 0 light,
     * so they get culled before chunk geometry is built.
     */
    @Inject(
            method = "getLightColor(Lnet/minecraft/world/level/BlockAndTintGetter;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;)I",
            at = @At("HEAD"),
            cancellable = true
    )
    private static void xrayFilter(BlockAndTintGetter level, BlockState state,
                                   BlockPos pos, CallbackInfoReturnable<Integer> cir) {
        XRay xray = HackManager.getInstance().xRay;
        if (xray != null && xray.isEnabled() && !XRay.shouldRender(state.getBlock())) {
            cir.setReturnValue(0);
        }
    }
}
