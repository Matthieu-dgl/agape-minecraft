package fr.agape.minecraft.listeners;

import fr.agape.minecraft.AgapePlugin;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import net.kyori.adventure.key.Key;
import net.kyori.adventure.sound.Sound;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.kyori.adventure.title.Title;
import org.bukkit.Bukkit;


import java.time.Duration;

public class JoinListener implements Listener {

    private static final MiniMessage MM = MiniMessage.miniMessage();
    private static final String AGAPE = "<gradient:#00c8f3:#1e6fd9>";

    private final AgapePlugin main;

    public JoinListener(AgapePlugin main) {
        this.main = main;
    }

    @EventHandler
    public void joiningCustomMessage(PlayerJoinEvent e) {
        Player p = e.getPlayer();
        TagResolver joueur = Placeholder.unparsed("joueur", p.getName());

        String format;
        if (p.hasPlayedBefore()) {
            format = "<dark_gray>[" + AGAPE + "✚</gradient>]</dark_gray> <gray>Bienvenue "
                    + "<hover:show_text:'<aqua>Clique pour lui écrire'>"
                    + "<click:suggest_command:'/msg " + p.getName() + " '>"
                    + AGAPE + "<bold><joueur></bold></gradient></click></hover>"
                    + " <gray>sur le serveur d'" + AGAPE + "Agapé Campus Lyon</gradient> <red>❤";
        } else {
            format = AGAPE + "✦ ✦ ✦</gradient> <white><bold>Nouveau membre !</bold></white> "
                    + AGAPE + "<bold><joueur></bold></gradient> <gray>rejoint l'aventure d'"
                    + AGAPE + "Agapé Campus Lyon</gradient> <gradient:#1e6fd9:#00c8f3>✦ ✦ ✦</gradient>";
        }
        e.joinMessage(MM.deserialize(format, joueur));

        Bukkit.getScheduler().runTaskLater(main, () -> {
            if (!p.isOnline()) return;
            p.showTitle(Title.title(
                    MM.deserialize(AGAPE + "<bold>Agapé Campus Lyon</bold></gradient>"),
                    MM.deserialize("<gray>Bon jeu, <white><joueur></white> ! <red>❤", joueur),
                    Title.Times.times(Duration.ofMillis(500), Duration.ofSeconds(3), Duration.ofMillis(800))));
            p.playSound(Sound.sound(Key.key("entity.player.levelup"), Sound.Source.MASTER, 1f, 1.2f));
        }, 20L);
    }
}
