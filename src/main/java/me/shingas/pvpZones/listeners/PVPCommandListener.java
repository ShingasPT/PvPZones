package me.shingas.pvpZones.listeners;

import me.shingas.pvpZones.data.PVPSettings;
import me.shingas.pvpZones.managers.PVPZoneManager;
import me.shingas.pvpZones.utils.MM;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Locale;

public class PVPCommandListener implements Listener {

    private final JavaPlugin plugin;
    private final PVPZoneManager manager;

    public PVPCommandListener(JavaPlugin plugin, PVPZoneManager manager) {
        this.plugin = plugin;
        this.manager = manager;
    }

    @EventHandler(ignoreCancelled = true)
    public void onCommand(PlayerCommandPreprocessEvent event) {
        if (!manager.isInZone(event.getPlayer().getLocation())) {
            return;
        }

        PVPSettings settings = manager.getSettings();
        if (!settings.isBlockCommands()) {
            return;
        }

        String input = event.getMessage().toLowerCase(Locale.ROOT).trim();
        if (input.startsWith("/")) {
            input = input.substring(1);
        }

        for (String blocked : plugin.getConfig().getStringList("PVPBlockCommands")) {
            String normalized = blocked.toLowerCase(Locale.ROOT).trim();

            if (input.equals(normalized) || input.startsWith(normalized + " ")) {
                event.setCancelled(true);
                event.getPlayer().sendMessage(MM.mm(settings.getBlockedCommandMessage()));
                return;
            }
        }
    }
}
