package ch.wyss.winterSpark.commands;

import ch.wyss.winterSpark.WinterSpark;
import ch.wyss.winterSpark.utils.Lang;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public class SparkCommand implements CommandExecutor {

    List<String> materialListComplete = new ArrayList<>();
    private final String SPARKABLEBLOCK = "sparkleBlocks";

    public SparkCommand() {
        for (Material material : Material.values()) {
            materialListComplete.add(material.name());
        }
    }

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
        if (!commandSender.isOp()) {
            commandSender.sendMessage(Lang.NO_PERMISSION.getTranslation((Player) commandSender));
            return false;
        }

        if (strings.length > 0) {
            if (strings[0].equals("cost")) {
                if (strings.length > 1) {
                    return changeLightableCost(strings[1], commandSender);
                } else {
                    commandSender.sendMessage(Lang.NO_COST_PROVIDED.getTranslation((Player) commandSender));
                    return false;
                }
            }
            // check if material is validf
            if (!materialListComplete.contains(strings[1])) {
                commandSender.sendMessage(Lang.INVALID_BLOCK.getTranslation((Player) commandSender));
                return false;
            }
            switch (strings[0]) {
                case "add":
                    addBlockToConfig(strings[1], commandSender);
                    break;
                case "remove":
                    removeBlockFromConfig(strings[1], commandSender);
                    break;
                case "type":
                    changeLightableBlockConsume(strings[1], commandSender);
                    break;
                default:
                    commandSender.sendMessage(Lang.NO_VALID_ACTION.getTranslation((Player) commandSender) + " (add/remove)");
                    return false;
            }
            return true;
        } else {
            commandSender.sendMessage(Lang.NO_BLOCK_PROVIDED.getTranslation((Player) commandSender));
            return false;
        }
    }

    private void addBlockToConfig(String block, CommandSender commandSender) {
        // load entire list from config
        List<String> lightableBlocks = WinterSpark.getInstance().getConfig().getStringList(SPARKABLEBLOCK);
        // add new block to list
        //check if block is already in list
        if (lightableBlocks.contains(block)) {
            commandSender.sendMessage(Lang.BLOCK_ALREADY_IN_LIST.getTranslation((Player) commandSender) + ChatColor.RED + block);
            return;
        }
        lightableBlocks.add(block);

        WinterSpark.getSparkRemoveListener().addLightableBlock(Material.getMaterial(block.toUpperCase()));
        WinterSpark.getSparkListener().addLightableBlock(Material.getMaterial(block.toUpperCase()));

        // save list to config
        WinterSpark.getInstance().getConfig().set(SPARKABLEBLOCK, lightableBlocks);
        WinterSpark.getInstance().saveConfig();
        commandSender.sendMessage(Lang.BLOCK_ADDED_TO_LIST.getTranslation((Player) commandSender) + ChatColor.GREEN + block);
    }

    private void removeBlockFromConfig(String block, CommandSender commandSender) {
        List<String> lightableBlocks = WinterSpark.getInstance().getConfig().getStringList(SPARKABLEBLOCK);
        if (lightableBlocks.stream().noneMatch(block::equalsIgnoreCase)) {
            commandSender.sendMessage(Lang.BLOCK_NOT_IN_LIST.getTranslation((Player) commandSender) + ChatColor.RED + block);
            return;
        }
        lightableBlocks.removeIf(block::equalsIgnoreCase);

        WinterSpark.getSparkRemoveListener().removeLightableBlock(Material.getMaterial(block.toUpperCase()));
        WinterSpark.getSparkListener().removeLightableBlock(Material.getMaterial(block.toUpperCase()));

        WinterSpark.getInstance().getConfig().set(SPARKABLEBLOCK, lightableBlocks);
        WinterSpark.getInstance().saveConfig();
        commandSender.sendMessage(Lang.BLOCK_REMOVED_FROM_LIST.getTranslation((Player) commandSender) + ChatColor.GREEN + block);
    }

    private void changeLightableBlockConsume(String block, CommandSender commandSender) {
        WinterSpark.getInstance().getConfig().set("sparkleBlockConsume", block);
        WinterSpark.getInstance().saveConfig();
        WinterSpark.getSparkListener().updateConsumableBlock(block);
        commandSender.sendMessage(Lang.ADDED_CONSUME_MATERIAL.getTranslation((Player) commandSender) + ChatColor.GREEN + block);
    }

    private boolean changeLightableCost(String amount, CommandSender commandSender) {
        //check if amount is a number
        try {
            Integer.parseInt(amount);
        } catch (NumberFormatException e) {
            commandSender.sendMessage(Lang.NO_VALID_NUMBER.getTranslation((Player) commandSender));
            return false;
        }
        WinterSpark.getInstance().getConfig().set("sparkleCost", amount);
        WinterSpark.getInstance().saveConfig();
        commandSender.sendMessage(Lang.CHANGED_COST_AMOUNT.getTranslation((Player) commandSender) + ChatColor.GREEN + amount);
        return true;
    }
}
