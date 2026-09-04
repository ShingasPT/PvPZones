package me.shingas.pvpZones.listeners;

import me.shingas.pvpZones.managers.PVPZoneManager;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.plugin.java.JavaPlugin;
import me.shingas.pvpZones.utils.MM;
import me.shingas.pvpZones.utils.Placeholders;

import java.util.Set;

/**
 * Blocks GriefPrevention claim tools/commands while a player is standing
 * inside a PvP zone. Only checks command names/items — it does not require
 * GriefPrevention to be present on the classpath to compile or run.
 */
public class ClaimBlockListener implements Listener {

    private static final Set<String> BLOCKED_CLAIM_COMMANDS = Set.of(
            "/claim",
            "/abandonclaim",
            "/abandonallclaims",
            "/subdivideclaims",
            "/claimexplosions",
            "/trust",
            "/untrust",
            "/accesstrust",
            "/containertrust",
            "/permissiontrust",
            "/trustlist",
            "/deleteclaim",
            "/deleteallclaims",
            "/expandclaim",
            "/contractclaim",
            "/transferclaim",
            "/claimslist"
    );

    private final JavaPlugin plugin;
    private final PVPZoneManager manager;

    public ClaimBlockListener(JavaPlugin plugin, PVPZoneManager manager) {
        this.plugin = plugin;
        this.manager = manager;
    }

    private boolean isNotInPvpZone(Player player) {
        return !manager.isInZone(player.getLocation());
    }

    private void sendNotAllowed(Player player) {
        String prefix = plugin.getConfig().getString("Prefix", "");
        String message = plugin.getConfig().getString("messages.not-allowed", "<prefix> <red>You cannot claim here.</red>");

        player.sendMessage(MM.mm(message, Placeholders.p("prefix", prefix)));
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onGoldenShovelUse(PlayerInteractEvent event) {
        Player player = event.getPlayer();

        if (isNotInPvpZone(player)) {
            return;
        }

        if (event.getItem() == null || event.getItem().getType() != Material.GOLDEN_SHOVEL) {
            return;
        }

        Action action = event.getAction();
        if (action != Action.RIGHT_CLICK_BLOCK && action != Action.LEFT_CLICK_BLOCK) {
            return;
        }

        event.setCancelled(true);
        sendNotAllowed(player);
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onClaimCommand(PlayerCommandPreprocessEvent event) {
        Player player = event.getPlayer();

        if (isNotInPvpZone(player)) {
            return;
        }

        String message = event.getMessage().toLowerCase();
        String baseCommand = message.split(" ")[0];

        if (!BLOCKED_CLAIM_COMMANDS.contains(baseCommand)) {
            return;
        }

        event.setCancelled(true);
        sendNotAllowed(player);
    }
}
