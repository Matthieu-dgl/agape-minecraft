package fr.agape.minecraft;

import fr.agape.minecraft.commands.DeleteHomeCommand;
import fr.agape.minecraft.commands.HomeCommand;
import fr.agape.minecraft.commands.InviteCommand;
import fr.agape.minecraft.commands.SetHomeCommand;
import fr.agape.minecraft.core.home.HomeCompleter;
import fr.agape.minecraft.core.home.HomeStore;
import fr.agape.minecraft.listeners.JoinListener;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;

public final class AgapePlugin extends JavaPlugin {

    private HomeStore store;

    @Override
    public void onLoad() {
        getLogger().info("Agapé is loading...");
        store = new HomeStore(new File(getDataFolder(), "homes"), getLogger());

        registerCommands();
    }

    @Override
    public void onEnable() {
        saveDefaultConfig();
        registerListener();
        registerCommands();
        getLogger().info("Agapé is running...");
    }

    @Override
    public void onDisable() {
        getLogger().info("Agapé stopped.");
    }

    public void registerListener() {
        getServer().getPluginManager().registerEvents(new JoinListener(this), this);
    }

    public void registerCommands() {
        int maxHomes = getConfig().getInt("max-homes", 3);
        HomeCompleter completer = new HomeCompleter(store);
        register("sethome", new SetHomeCommand(store, maxHomes), null);
        register("home", new HomeCommand(store, maxHomes), completer);
        register("delhome", new DeleteHomeCommand(store), completer);
        getCommand("invite").setExecutor(new InviteCommand());
    }

    private void register(String name, org.bukkit.command.CommandExecutor executor,
                          org.bukkit.command.TabCompleter completer) {
        PluginCommand cmd = getCommand(name);
        if (cmd == null) {
            getLogger().severe("Command /" + name + " is missing in plugin.yml");
            return;
        }
        cmd.setExecutor(executor);
        if (completer != null) cmd.setTabCompleter(completer);
    }
}