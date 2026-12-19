package net.dungeonsgo.simGrass.commands;

import net.dungeonsgo.simGrass.Main;
import net.dungeonsgo.simGrass.util.ColorUtils;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.model.user.User;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class BoosterCommand implements CommandExecutor {
   private static final MiniMessage miniMessage = MiniMessage.miniMessage();

   public BoosterCommand() {
   }

   public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
      Player player = sender instanceof Player ? (Player)sender : null;
      if (player == null) {
         return false;
      } else {
         LuckPerms luckPerms = LuckPermsProvider.get();
         User user = luckPerms.getUserManager().getUser(player.getUniqueId());

         for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            onlinePlayer.playSound(onlinePlayer, Sound.BLOCK_BEACON_ACTIVATE, 1.0F, 1.0F);
            onlinePlayer.sendMessage(miniMessage.deserialize(""));
            onlinePlayer.sendMessage(
               miniMessage.deserialize(
                  " <dark_gray>| "
                     + ColorUtils.legacyToMiniMessage(user.getCachedData().getMetaData().getPrefix())
                     + player.getName()
                     + "<gray>activated a <green>2x Grass Global Booster <gray>for <white>1 Day<gray>!"
               )
            );
            onlinePlayer.sendMessage(miniMessage.deserialize(""));
         }

         Main.getInstance().getConfig().getInt("grass-booster-value");
         return true;
      }
   }
}
