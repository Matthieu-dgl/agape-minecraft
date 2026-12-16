package fr.agape.minecraft;

import org.bukkit.plugin.java.JavaPlugin;

public final class AgapePlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("Agape activé !");
    }

    @Override
    public void onDisable() {
        getLogger().info("Agape désactivé.");
    }
}
