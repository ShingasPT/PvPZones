package me.shingas.pvpZones.commands;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import me.shingas.pvpZones.data.PVPZone;
import me.shingas.pvpZones.managers.PVPZoneManager;
import me.shingas.pvpZones.utils.MM;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;

public class PVPZoneCommand implements BasicCommand {

    private final JavaPlugin plugin;
    private final PVPZoneManager manager;

    public PVPZoneCommand(JavaPlugin plugin, PVPZoneManager manager) {
        this.plugin = plugin;
        this.manager = manager;
    }

    private String msg(String key, String fallback) {
        return plugin.getConfig().getString("messages." + key, fallback);
    }

    @Override
    public void execute(CommandSourceStack source, String[] args) {
        if (!(source.getSender() instanceof Player player)) {
            source.getSender().sendMessage(MM.mm(msg("players-only", "<prefix> <red>Only players can use this command.")));
            return;
        }

        if (args.length == 0) {
            sendUsage(player);
            return;
        }

        String sub = args[0].toLowerCase(Locale.ROOT);

        switch (sub) {
            case "create" -> handleCreate(player, args);
            case "delete" -> handleDelete(player, args);
            case "list" -> handleList(player);
            default -> sendUsage(player);
        }
    }

    private void handleCreate(Player player, String[] args) {
        if (args.length != 6) {
            player.sendMessage(MM.mm(msg("zone-invalid-args", "<prefix> <red>Usage: <gold>/pvpzone create <id> <x1> <z1> <x2> <z2>")));
            return;
        }

        String id = args[1].toLowerCase(Locale.ROOT);

        if (manager.hasZone(id)) {
            player.sendMessage(MM.mm(msg("zone-exists", "<prefix> <red>A PvP zone with that id already exists.")));
            return;
        }

        int x1;
        int z1;
        int x2;
        int z2;

        try {
            x1 = Integer.parseInt(args[2]);
            z1 = Integer.parseInt(args[3]);
            x2 = Integer.parseInt(args[4]);
            z2 = Integer.parseInt(args[5]);
        } catch (NumberFormatException ex) {
            player.sendMessage(MM.mm(msg("zone-invalid-numbers", "<prefix> <red>X and Z values must be valid integers.")));
            return;
        }

        var world = player.getWorld();
        int minY = world.getMinHeight();
        int maxY = world.getMaxHeight() - 1;

        PVPZone zone = new PVPZone(
                id,
                world.getName(),
                x1, x2,
                minY, maxY,
                z1, z2
        );

        manager.addZone(id, zone);

        player.sendMessage(MM.mm(
                msg("zone-created", "<prefix> <green>Created PvP zone <yellow><id>"),
                Placeholder.parsed("id", id),
                Placeholder.parsed("world", world.getName()),
                Placeholder.parsed("x1", String.valueOf(zone.getMinX())),
                Placeholder.parsed("z1", String.valueOf(zone.getMinZ())),
                Placeholder.parsed("x2", String.valueOf(zone.getMaxX())),
                Placeholder.parsed("z2", String.valueOf(zone.getMaxZ()))
        ));
    }

    private void handleDelete(Player player, String[] args) {
        if (args.length != 2) {
            sendUsage(player);
            return;
        }

        String id = args[1].toLowerCase(Locale.ROOT);

        if (!manager.hasZone(id)) {
            player.sendMessage(MM.mm(
                    msg("zone-unknown", "<prefix> <red>That PvP zone does not exist."),
                    Placeholder.parsed("id", id)
            ));
            return;
        }

        manager.removeZone(id);
        player.sendMessage(MM.mm(
                msg("zone-removed", "<prefix> <green>Deleted PvP zone <yellow><id>"),
                Placeholder.parsed("id", id)
        ));
    }

    private void handleList(Player player) {
        if (manager.getZones().isEmpty()) {
            player.sendMessage(MM.mm(msg("no-zones", "<prefix> <red>No PvP zones have been created.")));
            return;
        }

        player.sendMessage(MM.mm(msg("zone-list-header", "<prefix> <gold>PvP Zones:")));
        manager.getZones().forEach((id, zone) ->
                player.sendMessage(MM.mm(
                        msg("zone-list-entry", "<prefix><yellow><id> <gray>[<world>] <white>X: <minX> -> <maxX> <white>Z: <minZ> -> <maxZ>"),
                        Placeholder.parsed("id", id),
                        Placeholder.parsed("world", zone.getWorld()),
                        Placeholder.parsed("minX", String.valueOf(zone.getMinX())),
                        Placeholder.parsed("maxX", String.valueOf(zone.getMaxX())),
                        Placeholder.parsed("minZ", String.valueOf(zone.getMinZ())),
                        Placeholder.parsed("maxZ", String.valueOf(zone.getMaxZ()))
                ))
        );
    }

    private void sendUsage(Player player) {
        List<String> usages = plugin.getConfig().getStringList("messages.zone-usage");
        for (String usage : usages) {
            player.sendMessage(MM.mm(usage));
        }
    }

    @Override
    public Collection<String> suggest(CommandSourceStack source, String[] args) {
        List<String> suggestions = new ArrayList<>();

        if (args.length <= 1) {
            suggestions.add("create");
            suggestions.add("delete");
            suggestions.add("list");
            return suggestions;
        }

        if (args.length == 2 && args[0].equalsIgnoreCase("delete")) {
            suggestions.addAll(manager.getZones().keySet());
        }

        return suggestions;
    }

    @Override
    public String permission() {
        return "viewersmp.pvpzone.create";
    }
}
