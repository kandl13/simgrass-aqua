package net.dungeonsgo.simGrass.commands;

import net.dungeonsgo.simGrass.Main;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.NamespacedKey;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataType;

public class AutoMineCommand implements CommandExecutor {
   public AutoMineCommand() {
   }

   public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
      if (sender instanceof Player player) {
         NamespacedKey autoMiningKey = new NamespacedKey(Main.getInstance(), "auto_mine");
         boolean isAutoMining = (Boolean)player.getPersistentDataContainer().getOrDefault(autoMiningKey, PersistentDataType.BOOLEAN, false);
         player.getPersistentDataContainer().set(autoMiningKey, PersistentDataType.BOOLEAN, !isAutoMining);
         if (!isAutoMining) {
            player.sendMessage(MiniMessage.miniMessage().deserialize("<green>Auto mining enabled!"));
         } else {
            player.sendMessage(MiniMessage.miniMessage().deserialize("<red>Auto mining disabled!"));
         }

         return true;
      } else {
         return true;
      }
   }
}
