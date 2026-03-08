package ch.wyss.winterSpark;

import ch.wyss.winterSpark.commands.SparkCommand;
import ch.wyss.winterSpark.commands.completer.BlockCompleter;
//import ch.wyss.winterSpark.listeners.CustomMerchantShulker;
import ch.wyss.winterSpark.listeners.SparkListener;
import ch.wyss.winterSpark.listeners.SparkRemoveListener;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Objects;

public final class WinterSpark extends JavaPlugin {

    private static WinterSpark plugin;
    private static FileConfiguration config;
    private static SparkRemoveListener sparkRemoveListener;
    private static SparkListener sparkListener;

    @Override
    public void onEnable() {
        // Plugin startup logic
        plugin = this;
        saveDefaultConfig(); // creates a config.yml file if it does not exist
        config = getConfig(); // loads the config.yml file

        sparkListener = new SparkListener();
        getServer().getPluginManager().registerEvents(sparkListener, this);
//        getServer().getPluginManager().registerEvents(new CustomMerchantShulker(), this);

        sparkRemoveListener = new SparkRemoveListener();
        getServer().getPluginManager().registerEvents(sparkRemoveListener, this);

        Objects.requireNonNull(getCommand("winterspark")).setExecutor(new SparkCommand());
        Objects.requireNonNull(getCommand("winterspark")).setTabCompleter(new BlockCompleter());

        getLogger().info("WinterSpark enabled");

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    public static WinterSpark getInstance() {
        return plugin;
    }

    public static SparkRemoveListener getSparkRemoveListener() {
        return sparkRemoveListener;
    }

    public static SparkListener getSparkListener() {
        return sparkListener;
    }
}
