package me.javierdz.survival.handlers;

import org.bukkit.ChatColor;

public class chatHandler {
    public static String getColor(String message) {
        return ChatColor.translateAlternateColorCodes('&', message);
    }
}
