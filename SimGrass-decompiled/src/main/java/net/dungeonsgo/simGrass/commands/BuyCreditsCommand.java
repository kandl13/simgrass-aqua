package net.dungeonsgo.simGrass.commands;

import java.text.DecimalFormat;
import net.dungeonsgo.simGrass.Main;
import net.dungeonsgo.simGrass.util.ColorUtils;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.model.user.User;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataType;

public class BuyCreditsCommand implements CommandExecutor {
   private static final LuckPerms luckPerms = LuckPermsProvider.get();
   private static final MiniMessage miniMessage = MiniMessage.miniMessage();

   public BuyCreditsCommand() {
   }

   public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
      if (args.length < 2) {
         return false;
      } else {
         Player player = Bukkit.getPlayer(args[0]);
         double amount = Double.parseDouble(args[1]);
         if (player == null) {
            return false;
         } else {
            NamespacedKey creditKey = new NamespacedKey(Main.getInstance(), "credit");
            double credit = (Double)player.getPersistentDataContainer().getOrDefault(creditKey, PersistentDataType.DOUBLE, 0.0);
            player.getPersistentDataContainer().set(creditKey, PersistentDataType.DOUBLE, credit + amount);
            LuckPerms luckPerms = LuckPermsProvider.get();
            User user = luckPerms.getUserManager().getUser(player.getUniqueId());
            DecimalFormat df = new DecimalFormat("0");

            for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
               onlinePlayer.playSound(onlinePlayer, Sound.ENTITY_ENDER_DRAGON_GROWL, 1.0F, 1.0F);
               onlinePlayer.sendMessage(miniMessage.deserialize(""));
               onlinePlayer.sendMessage(
                  miniMessage.deserialize(
                     " <dark_gray>| "
                        + ColorUtils.legacyToMiniMessage(user.getCachedData().getMetaData().getPrefix())
                        + player.getName()
                        + " <gray>bought <white>"
                        + df.format(amount)
                        + " Credits<gray>!"
                  )
               );
               onlinePlayer.sendMessage(miniMessage.deserialize(""));
            }

            return true;
         }
      }
   }
}
