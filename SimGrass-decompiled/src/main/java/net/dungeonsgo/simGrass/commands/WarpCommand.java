package net.dungeonsgo.simGrass.commands;

import net.dungeonsgo.simGrass.Areas;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class WarpCommand implements CommandExecutor {
   MiniMessage miniMessage = MiniMessage.miniMessage();

   public WarpCommand() {
   }

   public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
      if (sender instanceof Player player) {
         Areas.openGui(player);
         return true;
      } else {
         return true;
      }
   }
}
