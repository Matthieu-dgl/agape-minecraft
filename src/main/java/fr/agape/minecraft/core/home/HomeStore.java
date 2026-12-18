package fr.agape.minecraft.core.home;

import org.bukkit.Location;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.logging.Logger;

public final class HomeStore {

    private final File folder;
    private final Logger logger;
    private final Map<UUID, Map<String, Location>> cache = new HashMap<>();

    public HomeStore(File folder, Logger logger) {
        this.folder = folder;
        this.logger = logger;
        if (!folder.exists() && !folder.mkdirs()) {
            logger.warning("Impossible to create " + folder);
        }
    }

    public Map<String, Location> get(UUID player) {
        return cache.computeIfAbsent(player, this::load);
    }

    public void set(UUID player, String name, Location location) {
        get(player).put(name, location.clone());
        save(player);
    }

    public boolean remove(UUID player, String name) {
        boolean removed = get(player).remove(name) != null;
        if (removed) save(player);
        return removed;
    }

    void unload(UUID player) {
        cache.remove(player);
    }

    private File file(UUID player) {
        return new File(folder, player + ".yml");
    }

    private Map<String, Location> load(UUID player) {
        Map<String, Location> homes = new TreeMap<>();
        File f = file(player);
        if (!f.exists()) return homes;
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(f);
        ConfigurationSection section = yaml.getConfigurationSection("homes");
        if (section == null) return homes;
        for (String name : section.getKeys(false)) {
            try {
                Location loc = section.getLocation(name);
                if (loc != null) homes.put(name, loc);
            } catch (IllegalArgumentException e) {
                logger.warning("Home « " + name + " » of " + player + " ignored : " + e.getMessage());
            }
        }
        return homes;
    }

    private void save(UUID player) {
        YamlConfiguration yaml = new YamlConfiguration();
        get(player).forEach((name, loc) -> yaml.set("homes." + name, loc));
        try {
            yaml.save(file(player));
        } catch (IOException e) {
            logger.severe("save of " + player + " impossible : " + e.getMessage());
        }
    }
}
