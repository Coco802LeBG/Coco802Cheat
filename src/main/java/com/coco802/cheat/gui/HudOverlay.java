package com.coco802.cheat.gui;

import com.coco802.cheat.hacks.HackBase;
import com.coco802.cheat.hacks.HackManager;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.Minecraft;

import java.util.List;

/**
 * Renders active hacks as a list in the top-right corner of the screen.
 */
public class HudOverlay {

    public static void register() {
        HudRenderCallback.EVENT.register((drawContext, tickDelta) -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.screen != null) return;

            List<HackBase> active = HackManager.getInstance().getHacks()
                    .stream().filter(HackBase::isEnabled).toList();
            if (active.isEmpty()) return;

            int screenW = mc.getWindow().getGuiScaledWidth();
            int y = 4;

            for (HackBase hack : active) {
                String label = hack.getName();
                int textW = mc.font.width(label);
                int x = screenW - textW - 6;
                drawContext.fill(x - 2, y - 1, x + textW + 2, y + 9, 0x88000000);
                drawContext.drawString(mc.font, "§a" + label, x, y, 0xFFFFFFFF);
                y += 11;
            }
        });
    }
}
