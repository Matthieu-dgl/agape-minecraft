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
import java.util.regex.Pattern;

public class SetHomeCommand implements CommandExecutor {

    private static final Pattern HomeName = Pattern.compile("^[a-z0-9_-]{1,16}$");

    private final HomeStore store;
    private final int maxHomes;

    public SetHomeCommand(HomeStore store, int maxHomes) {
        this.store = store;
        this.maxHomes = maxHomes;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Command for player only");
            return true;
        }
        String name = (args.length > 0 ? args[0] : "home").toLowerCase(Locale.ROOT);
        if (!HomeName.matcher(name).matches()) {
            player.sendMessage(ChatColor.RED + "Invalid name : 1 to 16 caracters (letters, numbers, _ or -).");
            return true;
        }

        Map<String, Location> homes = store.get(player.getUniqueId());
        boolean exist = homes.containsKey(name);
        if (!exist && homes.size() >= maxHomes) {
            player.sendMessage(ChatColor.RED + "You already have " + maxHomes
                    + " homes. You need to delete one home with /delhome <homename>.");
            return true;
        }

        store.set(player.getUniqueId(), name, player.getLocation());
        player.sendMessage(ChatColor.GREEN + "Home « " + name + " » " + (exist ? "deplaced here." : "saved."));
        return true;
    }
}
