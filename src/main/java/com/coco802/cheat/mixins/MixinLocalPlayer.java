package com.coco802.cheat.mixins;

import com.coco802.cheat.hacks.HackManager;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
public abstract class MixinLocalPlayer {

    @Shadow private int rightItemUseCooldown;

    /**
     * Runs at the HEAD of aiStep so all movement modifications apply this tick.
     *
     * - NoFall      : zero fall distance before the server packet is built.
     * - FastPlace   : zero rightItemUseCooldown so blocks can be placed every tick.
     * - Safewalk    : force shift-key down so the engine clips movement to block edges.
     */
    @Inject(method = "aiStep", at = @At("HEAD"))
    private void onAiStepHead(CallbackInfo ci) {
        LocalPlayer self = (LocalPlayer) (Object) this;
        HackManager hm = HackManager.getInstance();

        if (hm.noFall != null && hm.noFall.isEnabled()) {
            self.fallDistance = 0.0f;
        }

        if (hm.fastPlace != null && hm.fastPlace.isEnabled()) {
            this.rightItemUseCooldown = 0;
        }

        if (hm.safewalk != null && hm.safewalk.isEnabled() && self.onGround()) {
            self.setShiftKeyDown(true);
        }
    }
}
