package dev.siliqon.trashPlugin;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;

public class TrashCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
        if (commandSender instanceof Player) {
            Player player = (Player) commandSender;

            if (!player.hasPermission("trashplugin.use")) {
                player.sendMessage(ChatColor.translateAlternateColorCodes('&', "No permissions!"));
                return true;
            }

            Inventory trash = Bukkit.createInventory(null, 27, ChatColor.translateAlternateColorCodes('&', "&c&lTRASH BIN"));
            player.openInventory(trash);
            return true;
        } else {
            commandSender.sendMessage("Only players can use this command!");
        }
        return false;
    }
}
