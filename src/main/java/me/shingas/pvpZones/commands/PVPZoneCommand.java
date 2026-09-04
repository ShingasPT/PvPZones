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

    @Override
    public void execute(CommandSourceStack source, String[] args) {
        if (!(source.getSender() instanceof Player player)) {
            source.getSender().sendMessage(MM.mm("<red>Only players can use this command."));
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
            List<String> usages = plugin.getConfig().getStringList("messages.zone-usage");
            player.sendMessage(MM.mm(usages.getFirst()));
            return;
        }

        String id = args[1].toLowerCase(Locale.ROOT);

        if (manager.hasZone(id)) {
            player.sendMessage(MM.mm(plugin.getConfig().getString("messages.zone-exists")));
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
            player.sendMessage(MM.mm("<red>X and Z values must be valid integers."));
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
        "<green>Created PvP zone <yellow>" + id +
             "<green> in world <yellow>" + world.getName() +
             "<green> from <yellow>(" + x1 + ", " + z1 + ")" +
             "<green> to <yellow>(" + x2 + ", " + z2 + ")"
        ));
    }

    private void handleDelete(Player player, String[] args) {
        if (args.length != 2) {
            List<String> usages = plugin.getConfig().getStringList("messages.zone-usage");
            player.sendMessage(MM.mm(usages.get(1)));
            return;
        }

        String id = args[1].toLowerCase(Locale.ROOT);

        if (!manager.hasZone(id)) {
            String msg = plugin.getConfig().getString("messages.zone-unknown");
            player.sendMessage(MM.mm(msg, Placeholder.parsed("id", id)));
            return;
        }

        manager.removeZone(id);
        String msg = plugin.getConfig().getString("messages.zone-removed");
        player.sendMessage(MM.mm(msg, Placeholder.parsed("id", id)));
    }

    private void handleList(Player player) {
        if (manager.getZones().isEmpty()) {
            player.sendMessage(MM.mm(plugin.getConfig().getString("messages.no-zones")));
            return;
        }

        player.sendMessage(MM.mm("<gold>PvP Zones:"));
        manager.getZones().forEach((id, zone) -> {
            player.sendMessage(MM.mm(
                    "<yellow>- " + id +
                            " <gray>[" + zone.getWorld() + "] " +
                            "<white>X: " + zone.getMinX() + " -> " + zone.getMaxX() +
                            " <white>Z: " + zone.getMinZ() + " -> " + zone.getMaxZ()
            ));
        });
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
