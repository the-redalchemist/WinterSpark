package ch.wyss.winterSpark.listeners;

import ch.wyss.winterSpark.WinterSpark;
import ch.wyss.winterSpark.utils.Lang;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

import java.util.EnumSet;
import java.util.List;
import java.util.Objects;

public class SparkListener implements Listener {
    private String consumableBlock;
    EnumSet<Material> lightableBlocks = EnumSet.noneOf(Material.class);

    public SparkListener() {
        consumableBlock = Objects.requireNonNull(WinterSpark.getInstance().getConfig().get("sparkleBlockConsume")).toString();
        List<String> lightableBlockNames = WinterSpark.getInstance().getConfig().getStringList("sparkleBlocks");
        for (String blockName : lightableBlockNames) {
            Material material = Material.getMaterial(blockName.toUpperCase());
            if (material != null) {
                lightableBlocks.add(material);
            }
        }
    }

    /**
     * Event handler for when a player right clicks on a block with glowstone dust
     *
     * @param event The event that is triggered
     */
    @EventHandler
    public void onGlowStoneDustClick(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        Block clickedBlock = event.getClickedBlock();
        ItemStack handItem = event.getItem();
        if (clickedBlock == null || handItem == null) return;

        if (isAllowedConsumableBlock(handItem.getType()) && isLightableBlock(clickedBlock)) {
            Player p = event.getPlayer();
            if (hasEnoughConsumableBlock(p)) {
                boolean isSuccessful = false;
                Location[] adjacentLocations = {
                        clickedBlock.getLocation().add(0, 1, 0),
                        clickedBlock.getLocation().add(1, 0, 0),
                        clickedBlock.getLocation().add(0, 0, 1),
                        clickedBlock.getLocation().add(-1, 0, 0),
                        clickedBlock.getLocation().add(0, 0, -1),
                        clickedBlock.getLocation().add(0, -1, 0)
                };
                for (Location loc : adjacentLocations) {
                    if (loc.getBlock().getType() == Material.AIR) {
                        loc.getBlock().setType(Material.LIGHT);
                        isSuccessful = true;
                    }
                }
                if (isSuccessful) {
                    consumeBlocks(p);
                }
            } else {
                String message = Lang.NOT_ENOUGH_ITEMS.getTranslation(p);
                message = message.replace("%item%", p.getInventory().getItemInMainHand().getType().getTranslationKey());
                message = message.replace("%amount%", Objects.requireNonNull(WinterSpark.getInstance().getConfig().get("sparkleCost")).toString());
                p.sendMessage(message);
            }
        }
    }

    private boolean isLightableBlock(Block block) {
        return lightableBlocks.contains(block.getType());
    }

    /**
     * Consume the blocks from the player's inventory
     *
     * @param player The player that is consuming the blocks
     */
    private void consumeBlocks(Player player) {
        String consumable = Objects.requireNonNull(WinterSpark.getInstance().getConfig().get("sparkleBlockConsume")).toString();
        int cost = Integer.parseInt(Objects.requireNonNull(WinterSpark.getInstance().getConfig().get("sparkleCost")).toString());

        for (int i = 0; i < player.getInventory().getSize(); i++) {
            if (player.getInventory().getItem(i) != null
                    && Objects.requireNonNull(player.getInventory().getItem(i)).getType().toString().equalsIgnoreCase(consumable)) {
                int amount = Objects.requireNonNull(player.getInventory().getItem(i)).getAmount();
                if (amount > cost - 1) {
                    Objects.requireNonNull(player.getInventory().getItem(i)).setAmount(amount - cost);
                    break;
                } else {
                    Objects.requireNonNull(player.getInventory().getItem(i)).setAmount(0);
                }
            }
        }
    }

    /**
     * Check if the material is allowed to be consumed
     *
     * @param material The material to check
     * @return true if the material is allowed to be consumed, false otherwise
     */
    private boolean isAllowedConsumableBlock(Material material) {
        return material.toString().equalsIgnoreCase(consumableBlock);
    }

    /**
     * Check if the player has enough consumable blocks
     *
     * @param p The player to check
     * @return true if the player has enough consumable blocks, false otherwise
     */
    private boolean hasEnoughConsumableBlock(Player p) {
        int total = 0;
        int sparkleCost = Integer.parseInt(Objects.requireNonNull(WinterSpark.getInstance().getConfig().get("sparkleCost")).toString());
        for (ItemStack item : p.getInventory().getContents()) {
            if (item != null && item.getType().equals(Material.getMaterial(consumableBlock))) {
                total += item.getAmount();
            }
        }
        return total >= sparkleCost;
    }

    /**
     * Update the consumable block
     *
     * @param consumableBlock The new consumable block
     */
    public void updateConsumableBlock(String consumableBlock) {
        this.consumableBlock = consumableBlock;
    }

    /**
     * Add a lightable block
     *
     * @param material The material to add
     */
    public void addLightableBlock(Material material) {
        lightableBlocks.add(material);
    }

    /**
     * Remove a lightable block
     *
     * @param material The material to remove
     */
    public void removeLightableBlock(Material material) {
        lightableBlocks.remove(material);
    }
}
