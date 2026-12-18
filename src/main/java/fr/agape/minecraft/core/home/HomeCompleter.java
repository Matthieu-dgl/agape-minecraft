package fr.agape.minecraft.core.home;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class HomeCompleter implements TabCompleter {

    private final HomeStore store;

    public HomeCompleter(HomeStore store) {
        this.store = store;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> out = new ArrayList<>();
        if (sender instanceof Player player && args.length == 1) {
            String debut = args[0].toLowerCase(Locale.ROOT);
            for (String name : store.get(player.getUniqueId()).keySet()) {
                if (name.startsWith(debut)) out.add(name);
            }
        }
        return out;
    }
}
