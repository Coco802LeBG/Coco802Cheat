package com.coco802.cheat.hacks;

/**
 * Base class for all hacks.
 * In Fabric, events are registered once at startup and check isEnabled() internally.
 */
public abstract class HackBase {

    private final String name;
    private final String category;
    private boolean enabled;

    public HackBase(String name, String category) {
        this.name = name;
        this.category = category;
        this.enabled = false;
    }

    public void setEnabled(boolean enabled) {
        if (this.enabled == enabled) return;
        this.enabled = enabled;
        if (enabled) onEnable(); else onDisable();
    }

    public void toggle() {
        setEnabled(!enabled);
    }

    public boolean isEnabled() {
        return enabled;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    protected void onEnable() {}
    protected void onDisable() {}
}
