package net.dungeonsgo.simGrass.commands;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class SpawnCommand implements CommandExecutor {
   public SpawnCommand() {
   }

   public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
      if (sender instanceof Player player) {
         player.teleport(new Location(Bukkit.getWorld("world"), 0.5, 0.0, 0.5, 0.0F, 0.0F));
         player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BANJO, 1.0F, 1.0F);
      }

      return true;
   }
}
