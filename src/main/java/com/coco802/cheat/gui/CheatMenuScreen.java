package com.coco802.cheat.gui;

import com.coco802.cheat.hacks.HackBase;
import com.coco802.cheat.hacks.HackManager;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.Arrays;
import java.util.List;

public class CheatMenuScreen extends Screen {

    private static final int BG_COLOR      = 0xCC0A0A0A;
    private static final int HEADER_COLOR  = 0xFF1A1A2E;
    private static final int CAT_COLOR     = 0xFF16213E;
    private static final int HACK_ON       = 0xFF00FF88;
    private static final int HACK_OFF      = 0xFFFF3333;
    private static final int HOVER_COLOR   = 0xFF2A2A4A;
    private static final int TITLE_COLOR   = 0xFF00FFFF;
    private static final int TEXT_COLOR    = 0xFFDDDDDD;
    private static final int BORDER_COLOR  = 0xFF00AAFF;

    private static final List<String> CATEGORIES = Arrays.asList(
            "Combat", "Movement", "World", "Automation");

    private static final int PANEL_W  = 162;
    private static final int CAT_H    = 20;
    private static final int HACK_H   = 16;

    public CheatMenuScreen() {
        super(Component.literal("Coco802 Cheat"));
    }

    @Override
    public boolean isPauseScreen() { return false; }

    @Override
    public void render(GuiGraphics g, int mx, int my, float partial) {
        HackManager hm = HackManager.getInstance();
        int totalH = computeHeight(hm);
        int sx = 10, sy = 10;

        g.fill(sx - 2, sy - 2, sx + PANEL_W + 2, sy + totalH + 2, BORDER_COLOR);
        g.fill(sx, sy, sx + PANEL_W, sy + totalH, BG_COLOR);
        g.fill(sx, sy, sx + PANEL_W, sy + 22, HEADER_COLOR);
        g.drawCenteredString(font, "§b§lCoco802 §3§lCheat", sx + PANEL_W / 2, sy + 7, TITLE_COLOR);

        int y = sy + 24;
        for (String cat : CATEGORIES) {
            List<HackBase> hacks = hm.getHacksByCategory(cat);
            if (hacks.isEmpty()) continue;

            g.fill(sx, y, sx + PANEL_W, y + CAT_H, CAT_COLOR);
            g.drawString(font, "§e" + cat, sx + 8, y + 6, 0xFFFFAA00);
            y += CAT_H;

            for (HackBase hack : hacks) {
                boolean hovered = mx >= sx && mx <= sx + PANEL_W && my >= y && my <= y + HACK_H;
                g.fill(sx, y, sx + PANEL_W, y + HACK_H, hovered ? HOVER_COLOR : 0xFF111111);
                g.drawString(font, "  " + hack.getName(), sx + 2, y + 4, TEXT_COLOR);
                String status = hack.isEnabled() ? "§a[ON]" : "§c[OFF]";
                int statusColor = hack.isEnabled() ? HACK_ON : HACK_OFF;
                g.drawString(font, status, sx + PANEL_W - 30, y + 4, statusColor);
                y += HACK_H;
            }
            y += 2;
        }

        g.fill(sx, y, sx + PANEL_W, y + 12, HEADER_COLOR);
        g.drawCenteredString(font, "§7Press §bM§7 to close", sx + PANEL_W / 2, y + 2, 0x88FFFFFF);

        super.render(g, mx, my, partial);
    }

    @Override
    public boolean mouseClicked(double mx, double my, int button) {
        if (button != 0) return super.mouseClicked(mx, my, button);

        HackManager hm = HackManager.getInstance();
        int sx = 10, y = 10 + 24;

        for (String cat : CATEGORIES) {
            List<HackBase> hacks = hm.getHacksByCategory(cat);
            if (hacks.isEmpty()) continue;
            y += CAT_H;
            for (HackBase hack : hacks) {
                if (mx >= sx && mx <= sx + PANEL_W && my >= y && my <= y + HACK_H) {
                    hack.toggle();
                    return true;
                }
                y += HACK_H;
            }
            y += 2;
        }
        return super.mouseClicked(mx, my, button);
    }

    private int computeHeight(HackManager hm) {
        int h = 26;
        for (String cat : CATEGORIES) {
            List<HackBase> hacks = hm.getHacksByCategory(cat);
            if (hacks.isEmpty()) continue;
            h += CAT_H + hacks.size() * HACK_H + 2;
        }
        return h + 14;
    }
}
