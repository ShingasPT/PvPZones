package me.shingas.pvpZones;

import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import me.shingas.pvpZones.commands.PVPZoneCommand;
import me.shingas.pvpZones.listeners.ClaimBlockListener;
import me.shingas.pvpZones.listeners.PVPCommandListener;
import me.shingas.pvpZones.listeners.PVPMoveListener;
import me.shingas.pvpZones.managers.PVPZoneManager;
import me.shingas.pvpZones.tasks.PVPParticleTask;
import org.bukkit.plugin.java.JavaPlugin;

public final class PvPZones extends JavaPlugin {

    private PVPZoneManager manager;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        getLogger().info("Loading PVP Zone Manager and functions...");
        manager = new PVPZoneManager(this);
        manager.load();

        getServer().getPluginManager().registerEvents(new PVPMoveListener(manager), this);
        getServer().getPluginManager().registerEvents(new PVPCommandListener(this, manager), this);
        getServer().getPluginManager().registerEvents(new ClaimBlockListener(this, manager), this);

        new PVPParticleTask(manager).runTaskTimer(this, 0, 20);

        getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> {
            event.registrar().register("pvpzone", new PVPZoneCommand(this, manager));
        });

        getLogger().info("PvPZones has started.");
    }

    @Override
    public void onDisable() {
        if (manager != null) {
            manager.save();
        }
        getLogger().info("PvPZones is offline.");
    }
}
