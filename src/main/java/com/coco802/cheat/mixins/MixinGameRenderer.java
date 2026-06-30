package com.coco802.cheat.mixins;

import com.coco802.cheat.hacks.HackManager;
import com.coco802.cheat.hacks.combat.Reach;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(GameRenderer.class)
public abstract class MixinGameRenderer {

    /**
     * Extend the entity ray-cast distance used by the pick() method,
     * which controls both attack reach and interaction reach.
     */
    @ModifyArg(
            method = "pick",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/projectile/ProjectileUtil;getEntityHitResult(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;D)Lnet/minecraft/world/phys/EntityHitResult;",
                    ordinal = 0
            ),
            index = 5
    )
    private double modifyReach(double original) {
        Reach reach = HackManager.getInstance().reach;
        if (reach != null && reach.isEnabled()) {
            return reach.getReachDistance();
        }
        return original;
    }
}
