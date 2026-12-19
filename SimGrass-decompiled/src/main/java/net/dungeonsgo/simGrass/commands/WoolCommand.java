package net.dungeonsgo.simGrass.commands;

import me.clip.placeholderapi.PlaceholderAPI;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class WoolCommand implements CommandExecutor {
   public WoolCommand() {
   }

   public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
      if (sender instanceof Player player) {
         String woolCollected = PlaceholderAPI.setPlaceholders(player, "%zenfairy_souls_found_wool%");
         String maxWool = PlaceholderAPI.setPlaceholders(player, "%zenfairy_souls_total_wool%");
         MiniMessage miniMessage = MiniMessage.miniMessage();
         player.sendMessage(
            miniMessage.deserialize(
               "<dark_purple><bold>WOOL! <reset><gray>You collected <white>"
                  + woolCollected
                  + " <gray>of <white>"
                  + maxWool
                  + " <gray>and have a <white>"
                  + (Double.parseDouble(woolCollected) / 20.0 + 1.0)
                  + "x Multiplier Boost<gray>!"
            )
         );
         return true;
      } else {
         return true;
      }
   }
}
