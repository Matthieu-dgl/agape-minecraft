package fr.agape.minecraft.commands;

import fr.agape.minecraft.core.home.HomeStore;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Locale;
import java.util.Map;


public class HomeCommand implements CommandExecutor {

    private final HomeStore store;
    private final int maxHomes;

    public HomeCommand(HomeStore store, int maxHomes) {
        this.store = store;
        this.maxHomes = maxHomes;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Command for player only");
            return true;
        }
        if (args.length == 0) {
            lister(player);
        } else {
            teleporter(player, args[0].toLowerCase(Locale.ROOT));
        }
        return true;
    }

    private void lister(Player player) {
        Map<String, Location> homes = store.get(player.getUniqueId());
        if (homes.isEmpty()) {
            player.sendMessage(ChatColor.YELLOW + "You haven't any homes. You need to create your first home with  /sethome <homename>.");
            return;
        }
        player.sendMessage(ChatColor.AQUA + "Your homes: (" + homes.size() + "/" + maxHomes + ") : "
                + ChatColor.WHITE + String.join(", ", homes.keySet()));
        player.sendMessage(ChatColor.GRAY + "Teleportation : /home <nom>");
    }

    private void teleporter(Player player, String name) {
        Location loc = store.get(player.getUniqueId()).get(name);
        if (loc == null) {
            player.sendMessage(ChatColor.RED + "No home named « " + name + " ». Send /home to see your homelist.");
            return;
        }
        if (loc.getWorld() == null) {
            player.sendMessage(ChatColor.RED + "The world of your home isn't loaded.");
            return;
        }
        player.teleportAsync(loc).thenAccept(ok -> {
            if (ok) player.sendMessage(ChatColor.GREEN + "Welcome to « " + name + " ».");
            else player.sendMessage(ChatColor.RED + "Impossible to Teleport.");
        });
    }
}