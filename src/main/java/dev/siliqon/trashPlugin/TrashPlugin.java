package dev.siliqon.trashPlugin;

import org.bukkit.plugin.java.JavaPlugin;

public final class TrashPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic
        getLogger().info("Plugin started up.");
        getCommand("trash").setExecutor(new TrashCommand());
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        getLogger().info("Plugin shut down.");
    }
}
