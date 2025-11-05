package org.notexample.randomRules;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.ChatColor;

public class TemporaryHardcore implements CommandExecutor {
    public boolean onCommand(CommandSender s, Command c, String l, String[] args) {
        if (args[0] != null) {
            return false;
        } else if (args[0].equals("true")) {
            RandomRules.hardcore = true;
        } else if (args[0].equals("false")) {
            RandomRules.hardcore = false;
        } else {
            s.sendMessage(ChatColor.RED + "Error found at: " + args[0]);
        }

        return true;
    }
}
