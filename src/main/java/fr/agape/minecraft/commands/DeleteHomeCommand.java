package fr.agape.minecraft.commands;

import fr.agape.minecraft.core.home.HomeStore;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Locale;

public class DeleteHomeCommand implements CommandExecutor {
    private final HomeStore store;

    public DeleteHomeCommand(HomeStore store) {
        this.store = store;
    }
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String [] args) {
        if(sender instanceof Player) {
        }
            Player p = ((Player) sender).getPlayer();
            if (args.length == 0) {
                p.sendMessage(ChatColor.RED + "Utilisation : /delhome <nom>");
                return true;
            }
            String name = args[0].toLowerCase(Locale.ROOT);
            if (store.remove(p.getUniqueId(), name)) {
                p.sendMessage(ChatColor.GREEN + "Home « " + name + " » supprimé.");
            } else {
                p.sendMessage(ChatColor.RED + "Aucun home nommé « " + name + " ».");
            }
            return true;

    }
}
