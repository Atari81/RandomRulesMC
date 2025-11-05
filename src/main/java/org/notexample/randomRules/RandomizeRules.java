package org.notexample.randomRules;

import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.GameRule;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;

import java.util.Arrays;
import java.util.Random;

public class RandomizeRules implements CommandExecutor {
    public boolean onCommand(CommandSender s, Command c, String l, String[] args) {
        Player p; // Initialize Player Object
        if (s instanceof Player) {
            p = (Player) s; // Fetch sender if run by player
        } else if (args[0] != null) {
            p = Bukkit.getPlayer(args[0]); // Fetch player if argument is filled
        } else {
            s.sendMessage(ChatColor.RED + "Can only be run by player or with online player argument"); // Error Message
            return true;
        }

        World world = p.getWorld(); // Declare World Object

        // for Boolean Rules
        for (int i = 0; i < RandomRules.booleanRules.length; i ++) {
            world.setGameRule(RandomRules.booleanRules[i].getRule(), Math.random() < RandomRules.booleanRules[i].getProbability());
        }

        // for Range Rules
        for (int i = 0; i < RandomRules.rangeRules.length; i ++) {
            int x = RandomRules.rangeRules[i].getMax();
            int n = RandomRules.rangeRules[i].getMin();
            world.setGameRule(RandomRules.rangeRules[i].getRule(), (x - n) * Math.random() + n);
        }

        return true;
    }
}
