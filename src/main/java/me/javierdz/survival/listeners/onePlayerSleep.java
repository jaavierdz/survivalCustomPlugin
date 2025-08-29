/*
    onePlayerSleep.java
    survivalCustomPlugin

    Avanza la noche aunque solo haya una persona durmiendo

    Created by Javier Rodriguez on 30/08/2025 - 1:32AM
 */
package me.javierdz.survival.listeners;

import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerBedEnterEvent;
import org.bukkit.plugin.Plugin;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class onePlayerSleep implements Listener {

    private final Plugin plugin;
    private final Set<String> processingWorlds = ConcurrentHashMap.newKeySet();

    public onePlayerSleep(Plugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerBedEnter(PlayerBedEnterEvent event) {
        if (event.getBedEnterResult() != PlayerBedEnterEvent.BedEnterResult.OK) return;

        Player player = event.getPlayer();
        World world = player.getWorld();

        // Only trigger at night or during storms (when beds are normally usable)
        boolean isNight = world.getTime() >= 12541 && world.getTime() <= 23458;
        boolean isStorming = world.hasStorm() || world.isThundering();
        if (!isNight && !isStorming) return;

        // Ensure we only process once per world at a time
        if (!processingWorlds.add(world.getName())) return;

        Bukkit.getScheduler().runTaskLater(plugin, () -> {
            // Set to day and clear weather
            world.setTime(0);
            world.setStorm(false);
            world.setThundering(false);

            // Optional: wake up players in that world (in case they remain in bed)
            world.getPlayers().forEach(p -> {
                if (p.isSleeping()) {
                    p.wakeup(true);
                }
                p.sendMessage("Buenos dias! Se ha saltado la noche.");
            });

            processingWorlds.remove(world.getName());
        }, 100L); // ~5 seconds
    }
}
