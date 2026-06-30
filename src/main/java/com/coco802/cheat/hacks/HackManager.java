package com.coco802.cheat.hacks;

import com.coco802.cheat.hacks.automation.AutoMine;
import com.coco802.cheat.hacks.automation.FastPlace;
import com.coco802.cheat.hacks.automation.Scaffold;
import com.coco802.cheat.hacks.combat.AntiKnockback;
import com.coco802.cheat.hacks.combat.AutoClicker;
import com.coco802.cheat.hacks.combat.DelayRemover;
import com.coco802.cheat.hacks.combat.KillAura;
import com.coco802.cheat.hacks.combat.Reach;
import com.coco802.cheat.hacks.movement.FlyHack;
import com.coco802.cheat.hacks.movement.JumpReset;
import com.coco802.cheat.hacks.movement.NoFall;
import com.coco802.cheat.hacks.movement.Safewalk;
import com.coco802.cheat.hacks.movement.SpeedHack;
import com.coco802.cheat.hacks.world.ESP;
import com.coco802.cheat.hacks.world.XRay;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

import java.util.ArrayList;
import java.util.List;

public class HackManager {

    private static final HackManager INSTANCE = new HackManager();

    private final List<HackBase> hacks = new ArrayList<>();

    // Combat
    public AutoClicker   autoClicker;
    public KillAura      killAura;
    public Reach         reach;
    public DelayRemover  delayRemover;
    public AntiKnockback antiKnockback;

    // Movement
    public SpeedHack speedHack;
    public FlyHack   flyHack;
    public NoFall    noFall;
    public JumpReset jumpReset;
    public Safewalk  safewalk;

    // World
    public XRay xRay;
    public ESP  esp;

    // Automation
    public AutoMine  autoMine;
    public Scaffold  scaffold;
    public FastPlace fastPlace;

    private HackManager() {}

    public static HackManager getInstance() {
        return INSTANCE;
    }

    public void init() {
        // Combat
        autoClicker   = register(new AutoClicker());
        killAura      = register(new KillAura());
        reach         = register(new Reach());
        delayRemover  = register(new DelayRemover());
        antiKnockback = register(new AntiKnockback());

        // Movement
        speedHack = register(new SpeedHack());
        flyHack   = register(new FlyHack());
        noFall    = register(new NoFall());
        jumpReset = register(new JumpReset());
        safewalk  = register(new Safewalk());

        // World
        xRay = register(new XRay());
        esp  = register(new ESP());

        // Automation
        autoMine  = register(new AutoMine());
        scaffold  = register(new Scaffold());
        fastPlace = register(new FastPlace());

        esp.registerEvents();
        registerTickEvents();
    }

    private void registerTickEvents() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || client.level == null) return;
            autoClicker.tick(client);
            killAura.tick(client);
            speedHack.tick(client);
            flyHack.tick(client);
            noFall.tick(client);
            jumpReset.tick(client);
            autoMine.tick(client);
            scaffold.tick(client);
        });
    }

    private <T extends HackBase> T register(T hack) {
        hacks.add(hack);
        return hack;
    }

    public List<HackBase> getHacks() {
        return hacks;
    }

    public List<HackBase> getHacksByCategory(String category) {
        return hacks.stream().filter(h -> h.getCategory().equals(category)).toList();
    }
}
