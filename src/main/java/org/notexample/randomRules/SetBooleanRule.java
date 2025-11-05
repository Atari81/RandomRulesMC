package org.notexample.randomRules;

import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.GameRule;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;

public class SetBooleanRule implements CommandExecutor {
    public boolean onCommand(CommandSender s, Command c, String l, String[] args) {
        GameRule rule = GameRule.getByName(args[0]);
        return true;
    }
}
