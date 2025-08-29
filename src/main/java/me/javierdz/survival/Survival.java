package me.javierdz.survival;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;

public final class Survival extends JavaPlugin {
    public static String prefix = "&l&8[&d&lSurvival&8&l] &r";
    @Override
    public void onEnable() {
        Bukkit.getServer().getConsoleSender().sendMessage( prefix + "Plugin enabled!");
        registerCommands();
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
    public void registerCommands() {

    }
}
