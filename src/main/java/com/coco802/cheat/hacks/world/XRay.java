package com.coco802.cheat.hacks.world;

import com.coco802.cheat.hacks.HackBase;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Set;

/**
 * X-Ray — only renders ores/chests/spawners; everything else is hidden.
 * Block visibility is checked by MixinLevelRenderer.
 * Chunk reload is triggered on enable/disable so changes apply immediately.
 */
public class XRay extends HackBase {

    public static final Set<Block> VISIBLE_BLOCKS = Set.of(
            Blocks.DIAMOND_ORE,       Blocks.DEEPSLATE_DIAMOND_ORE,
            Blocks.IRON_ORE,          Blocks.DEEPSLATE_IRON_ORE,
            Blocks.GOLD_ORE,          Blocks.DEEPSLATE_GOLD_ORE,
            Blocks.EMERALD_ORE,       Blocks.DEEPSLATE_EMERALD_ORE,
            Blocks.ANCIENT_DEBRIS,
            Blocks.COAL_ORE,          Blocks.DEEPSLATE_COAL_ORE,
            Blocks.LAPIS_ORE,         Blocks.DEEPSLATE_LAPIS_ORE,
            Blocks.REDSTONE_ORE,      Blocks.DEEPSLATE_REDSTONE_ORE,
            Blocks.COPPER_ORE,        Blocks.DEEPSLATE_COPPER_ORE,
            Blocks.NETHER_GOLD_ORE,   Blocks.NETHER_QUARTZ_ORE,
            Blocks.CHEST,             Blocks.TRAPPED_CHEST,
            Blocks.SPAWNER,           Blocks.BEDROCK,
            Blocks.OBSIDIAN,
            Blocks.AIR,               Blocks.CAVE_AIR,
            Blocks.VOID_AIR,          Blocks.WATER,
            Blocks.LAVA
    );

    public XRay() {
        super("X-Ray", "World");
    }

    public static boolean shouldRender(Block block) {
        return VISIBLE_BLOCKS.contains(block);
    }

    @Override
    protected void onEnable()  { reloadChunks(); }

    @Override
    protected void onDisable() { reloadChunks(); }

    private void reloadChunks() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.levelRenderer != null) mc.levelRenderer.allChanged();
    }
}
