package ch.wyss.winterSpark.listeners;

import ch.wyss.winterSpark.WinterSpark;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;

import java.util.EnumSet;
import java.util.List;

public class SparkRemoveListener implements Listener {

    EnumSet<Material> lightableBlocks = EnumSet.noneOf(Material.class);

    public SparkRemoveListener() {
        List<String> lightableBlockNames = WinterSpark.getInstance().getConfig().getStringList("sparkleBlocks");
        for (String blockName : lightableBlockNames) {
            Material material = Material.getMaterial(blockName.toUpperCase());
            if (material != null) {
                lightableBlocks.add(material);
            }
        }
    }

    @EventHandler
    public void onSparkBlockRemove(BlockBreakEvent event) {
        Block block = event.getBlock();
        if (lightableBlocks.contains(block.getType())) {
            removeLightBlocksArount(block);
        }
    }

    private void removeLightBlocksArount(Block block) {
        Location baseLocation = block.getLocation();

        int[][] offsets = {
                {0, 1, 0}, {1, 0, 0}, {0, 0, 1},
                {-1, 0, 0}, {0, 0, -1}, {0, -1, 0}
        };

        for (int[] offset : offsets) {
            Location adjacentLocation = baseLocation.clone().add(offset[0], offset[1], offset[2]);
            Block adjacentBlock = adjacentLocation.getBlock();
            if (adjacentBlock.getType() == Material.LIGHT) {
                adjacentBlock.setType(Material.AIR);
            }
        }
    }

    public void addLightableBlock(Material material) {
        lightableBlocks.add(material);
    }

    public void removeLightableBlock(Material material) {
        lightableBlocks.remove(material);
    }
}
