package ru.themixray.puton.command;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class LeggingsCommand implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String alias, String[] args) {
        if (sender instanceof Player player) {
            ItemStack a = player.getInventory().getItemInMainHand();
            ItemStack b = player.getInventory().getLeggings();

            player.getInventory().setLeggings(a);
            player.getInventory().setItemInMainHand(b);
        }

        return true;
    }
}
