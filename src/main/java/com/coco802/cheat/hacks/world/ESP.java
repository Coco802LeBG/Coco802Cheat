package com.coco802.cheat.hacks.world;

import com.coco802.cheat.hacks.HackBase;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import org.joml.Matrix4f;

public class ESP extends HackBase {

    public ESP() {
        super("ESP", "World");
    }

    /** Called once at startup from HackManager. */
    public void registerEvents() {
        WorldRenderEvents.AFTER_ENTITIES.register(this::onRenderWorld);
    }

    private void onRenderWorld(WorldRenderContext ctx) {
        if (!isEnabled()) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;

        PoseStack poseStack = ctx.matrixStack();
        if (poseStack == null) return;

        double cx = ctx.camera().getPosition().x;
        double cy = ctx.camera().getPosition().y;
        double cz = ctx.camera().getPosition().z;

        MultiBufferSource.BufferSource bufferSource = mc.renderBuffers().bufferSource();

        for (LivingEntity entity : mc.level.getEntitiesOfClass(LivingEntity.class,
                mc.player.getBoundingBox().inflate(128))) {
            if (entity == mc.player) continue;

            boolean isPlayer = entity instanceof Player;
            float r = isPlayer ? 1.0f : 1.0f;
            float g = isPlayer ? 0.0f : 0.5f;
            float b = isPlayer ? 0.0f : 1.0f;

            AABB bb = entity.getBoundingBox();
            double x = (bb.minX + bb.maxX) / 2.0 - cx;
            double y = bb.minY - cy;
            double z = (bb.minZ + bb.maxZ) / 2.0 - cz;
            double hw = (bb.maxX - bb.minX) / 2.0 + 0.05;
            double h  = (bb.maxY - bb.minY) + 0.1;

            poseStack.pushPose();
            poseStack.translate(x, y, z);

            VertexConsumer consumer = bufferSource.getBuffer(RenderType.lines());
            Matrix4f matrix = poseStack.last().pose();
            drawBox(matrix, consumer, (float) -hw, 0f, (float) -hw,
                    (float) hw, (float) h, (float) hw, r, g, b, 1.0f);

            poseStack.popPose();
        }

        bufferSource.endBatch(RenderType.lines());
    }

    private void drawBox(Matrix4f m, VertexConsumer c,
                         float x1, float y1, float z1,
                         float x2, float y2, float z2,
                         float r, float g, float b, float a) {
        line(m, c, x1,y1,z1, x2,y1,z1, r,g,b,a); line(m,c, x2,y1,z1, x2,y1,z2, r,g,b,a);
        line(m, c, x2,y1,z2, x1,y1,z2, r,g,b,a); line(m,c, x1,y1,z2, x1,y1,z1, r,g,b,a);
        line(m, c, x1,y2,z1, x2,y2,z1, r,g,b,a); line(m,c, x2,y2,z1, x2,y2,z2, r,g,b,a);
        line(m, c, x2,y2,z2, x1,y2,z2, r,g,b,a); line(m,c, x1,y2,z2, x1,y2,z1, r,g,b,a);
        line(m, c, x1,y1,z1, x1,y2,z1, r,g,b,a); line(m,c, x2,y1,z1, x2,y2,z1, r,g,b,a);
        line(m, c, x2,y1,z2, x2,y2,z2, r,g,b,a); line(m,c, x1,y1,z2, x1,y2,z2, r,g,b,a);
    }

    private void line(Matrix4f m, VertexConsumer c,
                      float x1, float y1, float z1,
                      float x2, float y2, float z2,
                      float r, float g, float b, float a) {
        c.addVertex(m, x1, y1, z1).setColor(r, g, b, a).setNormal(0, 1, 0);
        c.addVertex(m, x2, y2, z2).setColor(r, g, b, a).setNormal(0, 1, 0);
    }
}
