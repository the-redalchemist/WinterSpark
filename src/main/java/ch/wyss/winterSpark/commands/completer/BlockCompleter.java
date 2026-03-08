package ch.wyss.winterSpark.commands.completer;

import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

import java.util.ArrayList;
import java.util.List;

public class BlockCompleter implements TabCompleter {

    List<String> materialListComplete = new ArrayList<>();

    public BlockCompleter() {
        for (Material material : Material.values()) {
            materialListComplete.add(material.name());
        }
    }

    @Override
    public List<String> onTabComplete(CommandSender commandSender, Command command, String s, String[] strings) {
        if (strings.length == 1) {
            List<String> returnList = new ArrayList<>();
            returnList.add("add");
            returnList.add("remove");
            returnList.add("type");
            returnList.add("cost");
            return returnList;
        }
        if (!strings[0].equals("cost")) {
            List<String> returnList = new ArrayList<>();
            for (String material : materialListComplete) {
                if (material.contains(strings[1].toUpperCase())) {
                    returnList.add(material);
                }
            }
            if (returnList.isEmpty()) {
                returnList.add("No block found");
            }
            return returnList;
        }
        return new ArrayList<>();
    }
}
