package me.shingas.pvpZones.utils;

import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

public final class Placeholders {
    private Placeholders() {}

    public static TagResolver p(String key, String value) {
        return Placeholder.parsed(key, value == null ? "" : value);
    }
}
