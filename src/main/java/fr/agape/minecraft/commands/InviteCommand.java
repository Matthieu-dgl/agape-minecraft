package fr.agape.minecraft.commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.regex.Pattern;

public class InviteCommand implements CommandExecutor {

    private static final Pattern PSEUDO = Pattern.compile("^[A-Za-z0-9_]{3,16}$");

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String [] args) {
        if (sender instanceof Player) {
            if (args.length != 1) {
                sender.sendMessage(ChatColor.RED + "Utilisation : /invite <pseudo>");
                return true;
            }
            String pseudo = args[0];
            if (!PSEUDO.matcher(pseudo).matches()) {
                sender.sendMessage(ChatColor.RED + "Invalid pseudo (3 to 16 caracters : letters, numbers, _).");
                return true;
            }


            for (OfflinePlayer p : Bukkit.getWhitelistedPlayers()) {
                if (pseudo.equalsIgnoreCase(p.getName())) {
                    sender.sendMessage(ChatColor.YELLOW + pseudo + " is already in the whitelist.");
                    return true;
                }
            }

            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "whitelist add " + pseudo);

            sender.sendMessage(ChatColor.GREEN + pseudo + " wad added into the whitelist !");
            Bukkit.broadcastMessage(ChatColor.GRAY + sender.getName() + " invited " + pseudo + ".");
        }
        return true;

    }
}
