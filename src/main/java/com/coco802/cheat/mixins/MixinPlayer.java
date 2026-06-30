package com.coco802.cheat.mixins;

import com.coco802.cheat.hacks.HackManager;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class MixinPlayer {

    /**
     * DelayRemover — always report full attack strength (1.0) so every
     * swing deals maximum damage regardless of the 1.9 cooldown timer.
     */
    @Inject(method = "getAttackStrengthScale", at = @At("HEAD"), cancellable = true)
    private void noAttackDelay(float tickDelta, CallbackInfoReturnable<Float> cir) {
        if (HackManager.getInstance().delayRemover != null
                && HackManager.getInstance().delayRemover.isEnabled()) {
            cir.setReturnValue(1.0f);
        }
    }
}
