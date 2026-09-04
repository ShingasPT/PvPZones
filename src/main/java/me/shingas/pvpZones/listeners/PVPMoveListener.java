package me.shingas.pvpZones.listeners;

import me.shingas.pvpZones.managers.PVPZoneManager;
import net.kyori.adventure.title.Title;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import me.shingas.pvpZones.data.PVPSettings;
import me.shingas.pvpZones.data.PVPZone;
import me.shingas.pvpZones.utils.MM;

public class PVPMoveListener implements Listener {

    private final PVPZoneManager manager;

    public PVPMoveListener(PVPZoneManager manager) {
        this.manager = manager;
    }

    @EventHandler
    public void onMove(PlayerMoveEvent event) {
        Location from = event.getFrom();
        Location to = event.getTo();

        if (from.getWorld() != null && from.getWorld().equals(to.getWorld())
                && from.getBlockX() == to.getBlockX()
                && from.getBlockY() == to.getBlockY()
                && from.getBlockZ() == to.getBlockZ()) {
            return;
        }

        Player player = event.getPlayer();

        PVPZone oldZone = manager.getZoneAt(from);
        PVPZone newZone = manager.getZoneAt(to);

        if (oldZone == null && newZone == null) return;
        if (newZone != null && oldZone == newZone) return;

        PVPSettings settings = manager.getSettings();

        if (oldZone == null) { handleEnter(player, settings, newZone);}

        if (newZone == null) { handleLeave(player, settings, oldZone);}
    }

    private void runConfiguredCommand(String commandTemplate, Player player) {
        if (commandTemplate == null || commandTemplate.trim().isEmpty()) {
            return;
        }

        String command = commandTemplate.replace("<player>", player.getName()).trim();
        if (command.startsWith("/")) {
            command = command.substring(1);
        }

        ConsoleCommandSender console = Bukkit.getServer().getConsoleSender();
        Bukkit.dispatchCommand(console, command);
    }

    private void handleEnter(Player player, PVPSettings settings, PVPZone zone) {
        for (String cmd : settings.getEnterCommands()) {
            runConfiguredCommand(cmd, player);
        }
        String zoneId = zone.getId();

        player.showTitle(Title.title(
                MM.mm(settings.getEnterTitle().replace("<zone>", zoneId)),
                MM.mm(settings.getEnterSubtitle().replace("<zone>", zoneId))
        ));
    }

    private void handleLeave(Player player, PVPSettings settings, PVPZone zone) {
        for (String cmd : settings.getLeaveCommands()) {
            runConfiguredCommand(cmd, player);
        }
        String zoneId = zone.getId();

        player.showTitle(Title.title(
                MM.mm(settings.getLeaveTitle().replace("<zone>", zoneId)),
                MM.mm(settings.getLeaveSubtitle().replace("<zone>", zoneId))
        ));
    }
}
