package me.javierdz.survival.commands;

import me.javierdz.survival.handlers.chatHandler;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class ayuda implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        if (!(commandSender instanceof Player)) {
            commandSender.sendMessage(chatHandler.getColor("&cTienes que ser un jugador para ejecutar este comando"));
            return true;
        }
        commandSender.sendMessage(chatHandler.getColor("&aAyuda"));
        commandSender.sendMessage(chatHandler.getColor("&aNo hay ayuda disponible."));
        return true;
    }
}
