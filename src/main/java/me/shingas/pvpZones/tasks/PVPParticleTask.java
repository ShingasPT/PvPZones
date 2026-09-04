package me.shingas.pvpZones.tasks;

import me.shingas.pvpZones.data.PVPSettings;
import me.shingas.pvpZones.data.PVPZone;
import me.shingas.pvpZones.managers.PVPZoneManager;
import org.bukkit.*;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.Particle;
import org.bukkit.Particle.DustOptions;

public class PVPParticleTask extends BukkitRunnable {

        private final PVPZoneManager manager;
        private final PVPSettings settings;

    public PVPParticleTask(PVPZoneManager manager) {
        this.manager = manager;
        this.settings = manager.getSettings();
    }

    @Override
    public void run() {
        for (PVPZone zone : manager.getZones().values()) {
            World world = Bukkit.getWorld(zone.getWorld() );
            if (world == null) continue;

            for (Player player : world.getPlayers()) {
                if (!isNearZone(player.getLocation(), zone, settings.getParticleViewDistance())) continue;

                int baseY = player.getLocation().getBlockY();
                int minY = Math.max(world.getMinHeight(), baseY);
                int maxY = Math.min(world.getMaxHeight() - 1, baseY + settings.getParticleHeight() - 1);

                for (int y = minY; y <= maxY; y++) {
                    for (int x = zone.getMinX(); x <= zone.getMaxX(); x++) {
                        spawnPerBlock(player, world, x, y, zone.getMinZ(), settings.getParticlesPerBlock());
                        spawnPerBlock(player, world, x, y, zone.getMaxZ() + 1, settings.getParticlesPerBlock());
                    }

                    for (int z = zone.getMinZ(); z <= zone.getMaxZ(); z++) {
                        spawnPerBlock(player, world, zone.getMinX(), y, z, settings.getParticlesPerBlock());
                        spawnPerBlock(player, world, zone.getMaxX() + 1, y, z, settings.getParticlesPerBlock());
                    }
                }
            }
        }
    }

    private boolean isNearZone(Location loc, PVPZone zone, double range) {
        double minX = zone.getMinX() - range;
        double maxX = zone.getMaxX() + 1 + range;
        double minZ = zone.getMinZ() - range;
        double maxZ = zone.getMaxZ() + 1 + range;

        return loc.getX() >= minX && loc.getX() <= maxX
                && loc.getZ() >= minZ && loc.getZ() <= maxZ;
    }

    private void spawnPerBlock(Player player, World world, int blockX, int blockY, int blockZ, int particlesPerBlock) {
        for (int i = 0; i < particlesPerBlock; i++) {
            double offset = particlesPerBlock == 1 ? 0.5 : ((i + 1.0) / (particlesPerBlock + 1.0));
            Location location = new Location(world, blockX + offset, blockY + 0.15, blockZ + offset);
            int viewDistance = settings.getParticleViewDistance();

            if (player.getLocation().distanceSquared(location) <= viewDistance * viewDistance) {
                DustOptions red = new DustOptions(Color.fromRGB(255, 0, 0), 1.5F);
                player.spawnParticle(Particle.DUST, location, 1, 0, 0, 0, 0, red);
            }
        }
    }

}
