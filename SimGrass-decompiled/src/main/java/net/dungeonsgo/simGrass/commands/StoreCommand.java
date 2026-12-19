package net.dungeonsgo.simGrass.commands;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class StoreCommand implements CommandExecutor {
   private static final MiniMessage miniMessage = MiniMessage.miniMessage();

   public StoreCommand() {
   }

   public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
      sender.sendMessage(miniMessage.deserialize(""));
      sender.sendMessage(
         miniMessage.deserialize(
            "<dark_gray><bold>| <reset><yellow><bold><click:open_url:https://simgrass-store.tebex.io>CLICK HERE</click></yellow> <gray>to view our <yellow><bold>STORE</bold><gray> for <white>Credits<gray>!"
         )
      );
      sender.sendMessage(miniMessage.deserialize(""));
      if (sender instanceof Player player) {
         player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BANJO, 1.0F, 1.0F);
      }

      return true;
   }
}
