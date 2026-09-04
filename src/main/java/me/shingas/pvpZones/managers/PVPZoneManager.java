package me.shingas.pvpZones.managers;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.bukkit.Location;
import org.bukkit.plugin.java.JavaPlugin;
import me.shingas.pvpZones.data.PVPSettings;
import me.shingas.pvpZones.data.PVPZone;
import me.shingas.pvpZones.data.PVPZonesFile;

import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

public class PVPZoneManager {

    private final JavaPlugin plugin;
    private final Gson gson;
    private Path filePath;
    private PVPZonesFile data;

    public PVPZoneManager(JavaPlugin plugin) {
        this.plugin = plugin;
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    public void load() {
        try {
            Path dataFolder = plugin.getDataFolder().toPath().resolve("data");
            Files.createDirectories(dataFolder);

            filePath = dataFolder.resolve("pvpzones.json");

            if (!Files.exists(filePath)) {
                data = new PVPZonesFile();
                data.setSettings(new PVPSettings());
                data.setPvpZones(new LinkedHashMap<>());
                save();
                return;
            }

            try (Reader reader = Files.newBufferedReader(filePath)) {
                data = gson.fromJson(reader, PVPZonesFile.class);
            }

            if (data == null) data = new PVPZonesFile();
            if (data.getPvpZones() == null) data.setPvpZones(new LinkedHashMap<>());

            PVPSettings loaded = data.getSettings();
            PVPSettings defaults = new PVPSettings();

            if (loaded == null) {
                data.setSettings(defaults);
            } else {
                if (loaded.getBlockedCommands() == null) {
                    loaded.setBlockedCommands(defaults.getBlockedCommands());
                }
                if (loaded.getEnterCommands().isEmpty()) {
                    loaded.setEnterCommands(defaults.getEnterCommands());
                }
                if (loaded.getLeaveCommands().isEmpty()) {
                    loaded.setLeaveCommands(defaults.getLeaveCommands());
                }
                if (loaded.getEnterTitle() == null || loaded.getEnterTitle().isBlank()) {
                    loaded.setEnterTitle(defaults.getEnterTitle());
                }
                if (loaded.getEnterSubtitle() == null || loaded.getEnterSubtitle().isBlank()) {
                    loaded.setEnterSubtitle(defaults.getEnterSubtitle());
                }
                if (loaded.getLeaveTitle() == null || loaded.getLeaveTitle().isBlank()) {
                    loaded.setLeaveTitle(defaults.getLeaveTitle());
                }
                if (loaded.getLeaveSubtitle() == null || loaded.getLeaveSubtitle().isBlank()) {
                    loaded.setLeaveSubtitle(defaults.getLeaveSubtitle());
                }
                if (loaded.getParticleHeight() <= 0) {
                    loaded.setParticleHeight(defaults.getParticleHeight());
                }
                if (loaded.getParticlesPerBlock() <= 0) {
                    loaded.setParticlesPerBlock(defaults.getParticlesPerBlock());
                }
            }

            save();
        } catch (Exception e) {
            plugin.getLogger().severe("Failed to load pvpzones.json");
            plugin.getLogger().severe(e.getMessage());
            data = new PVPZonesFile();
            data.setSettings(new PVPSettings());
            data.setPvpZones(new LinkedHashMap<>());
        }
    }

    public void save() {
        try (Writer writer = Files.newBufferedWriter(filePath)) {
            gson.toJson(data, writer);
        } catch (Exception e) {
            plugin.getLogger().severe("Failed to save pvpzones.json");
            plugin.getLogger().severe(e.getMessage());
        }
    }

    public PVPSettings getSettings() {
        return data.getSettings();
    }

    public Map<String, PVPZone> getZones() {
        return data.getPvpZones();
    }

    public boolean hasZone(String id) {
        return data.getPvpZones().containsKey(id.toLowerCase());
    }

    public void addZone(String id, PVPZone zone) {
        data.getPvpZones().put(id.toLowerCase(), zone);
        save();
    }

    public void removeZone(String id) {
        data.getPvpZones().remove(id.toLowerCase());
        save();
    }

    public PVPZone getZone(String id) {
        return data.getPvpZones().get(id.toLowerCase());
    }

    public String getZoneIdAt(Location location) {
        for (Map.Entry<String, PVPZone> entry : data.getPvpZones().entrySet()) {
            if (entry.getValue().contains(location)) {
                return entry.getKey();
            }
        }
        return null;
    }

    public PVPZone getZoneAt(Location location) {
        for (PVPZone zone : data.getPvpZones().values()) {
            if (zone.contains(location)) {
                return zone;
            }
        }
        return null;
    }

    public boolean isInZone(Location location) {
        return getZoneAt(location) != null;
    }

}
