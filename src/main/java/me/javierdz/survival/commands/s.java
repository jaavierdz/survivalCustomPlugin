/*
    s.java
    survivalCustomPlugin
    Comando que teletransporta a todos los jugadores al commandExecutor

    Created by Javier Rodriguez 30/08/2025 - 1:26
 */

package me.javierdz.survival.commands;

import me.javierdz.survival.handlers.chatHandler;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class s implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        if (!(commandSender instanceof Player)){
            // Mira a ver si el ejecutor es la consola
            commandSender.sendMessage(chatHandler.getColor("&cSolo los jugadores pueden ejecutar este comando."));
            return true;
        }

        Player executor = (Player) commandSender; // invocamos una nueva instancia del jugador para llamarlo executor
        Location target = executor.getLocation();

        int teleported = 0;
        for (Player p : Bukkit.getOnlinePlayers()) { // para todos los jugadores
            if (!p.equals(executor)) { // donde p no es el commandExecutor
                p.teleport(target); // me da pereza poner mas comentarios
                p.sendMessage(chatHandler.getColor("&aHas sido teletransportado a &e" + executor.getName()));
                teleported++;
            }
        }

        if (teleported == 0) {
            executor.sendMessage(chatHandler.getColor("&eNo hay otros jugadores conectados para teletransportar."));
        } else {
            executor.sendMessage(chatHandler.getColor("&aHas teletransportado &e" + teleported + " &ajugador(es) hacia ti."));
        }
        return true;
        // ... existing code ...
    }
}
