package com.coco802.cheat.mixins;

import com.coco802.cheat.hacks.HackManager;
import com.coco802.cheat.hacks.combat.AntiKnockback;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class MixinLivingEntity {

    /**
     * AntiKnockback — scale down (or cancel) the knockback velocity that
     * gets applied to the local player when they are hit.
     */
    @ModifyArg(
            method = "knockback",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;setDeltaMovement(Lnet/minecraft/world/phys/Vec3;)V"
            )
    )
    private net.minecraft.world.phys.Vec3 reduceKnockback(net.minecraft.world.phys.Vec3 delta) {
        AntiKnockback hack = HackManager.getInstance().antiKnockback;
        if (hack == null || !hack.isEnabled()) return delta;

        LivingEntity self = (LivingEntity) (Object) this;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || !self.equals(mc.player)) return delta;

        double s = hack.getStrength();
        return new net.minecraft.world.phys.Vec3(
                delta.x * s,
                delta.y,
                delta.z * s
        );
    }
}
