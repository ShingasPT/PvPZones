package me.shingas.pvpZones.data;

import java.util.LinkedHashMap;
import java.util.Map;

public class PVPZonesFile {

    private PVPSettings settings = new PVPSettings();
    private Map<String, PVPZone> pvpZones = new LinkedHashMap<>();

    public PVPSettings getSettings() {
        return settings;
    }

    public void setSettings(PVPSettings settings) {
        this.settings = settings;
    }

    public Map<String, PVPZone> getPvpZones() {
        return pvpZones;
    }

    public void setPvpZones(Map<String, PVPZone> pvpZones) {
        this.pvpZones = pvpZones;
    }
}
