package me.shingas.pvpZones.utils;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Bukkit;

public final class MM {
    private static final MiniMessage MM = MiniMessage.miniMessage();

    public static final String PREFIX = "<dark_gray>[</dark_gray><yellow>PvPZones<dark_gray>]</dark_gray>";

    private MM() {}

    public static Component mm(String raw) {
        return MM.deserialize(raw == null ? "" : raw, withPrefix());
    }

    public static Component mm(String raw, TagResolver... resolvers) {
        return MM.deserialize(raw == null ? "" : raw, withPrefix(resolvers));
    }

    private static TagResolver withPrefix(TagResolver... resolvers) {
        return TagResolver.builder()
                .resolver(Placeholder.parsed("prefix", PREFIX))
                .resolvers(resolvers)
                .build();
    }

    public static String raw(Component msg) { return MM.serialize(msg); }

    public static void broadcast(String raw) { Bukkit.broadcast(mm(raw)); }

    public static void broadcast(String raw, TagResolver... resolvers) { Bukkit.broadcast(mm(raw, resolvers)); }

    public static String convertLegacy(String legacy) {
        return MiniMessage.miniMessage().serialize(
                LegacyComponentSerializer.legacyAmpersand().deserialize(legacy)
        );
    }
}
