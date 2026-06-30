package com.coco802.cheat.mixins;

import com.coco802.cheat.hacks.HackManager;
import net.minecraft.client.player.AbstractClientPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * ESP — forces every other player to always be rendered,
 * bypassing the normal distance / frustum-cull check.
 */
@Mixin(AbstractClientPlayer.class)
public abstract class MixinAbstractClientPlayer {

    @Inject(method = "shouldRenderAtSqrDistance", at = @At("HEAD"), cancellable = true)
    private void espForceRender(double distSq, CallbackInfoReturnable<Boolean> cir) {
        if (HackManager.getInstance().esp != null
                && HackManager.getInstance().esp.isEnabled()) {
            cir.setReturnValue(true);
        }
    }
}
