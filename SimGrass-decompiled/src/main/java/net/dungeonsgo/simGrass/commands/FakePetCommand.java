package net.dungeonsgo.simGrass.commands;

import net.dungeonsgo.simGrass.util.ColorUtils;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.model.user.User;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class FakePetCommand implements CommandExecutor {
   private static final MiniMessage miniMessage = MiniMessage.miniMessage();

   public FakePetCommand() {
   }

   public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
      if (args.length < 2) {
         return false;
      } else {
         Player target = Bukkit.getPlayer(args[0]);
         if (target == null) {
            return false;
         } else {
            String rarity = args[1].toLowerCase();
            User user = LuckPermsProvider.get().getUserManager().getUser(target.getUniqueId());
            String prefix = ColorUtils.legacyToMiniMessage(user.getCachedData().getMetaData().getPrefix());
            switch (rarity) {
               case "legendary":
                  broadcastPet(target, prefix, "Legendary", "<gold>", "1/1m");
                  break;
               case "mythic":
                  broadcastPet(target, prefix, "Mythic", "<light_purple>", "1/2.5m");
                  break;
               case "divine":
                  broadcastPet(target, prefix, "Divine", "<aqua>", "1/5m");
                  break;
               case "special":
                  broadcastPet(target, prefix, "Special", "<red>", "1/10m");
                  break;
               case "secret":
                  broadcastPet(target, prefix, "Secret", "<black><bold>", "1/1b");
                  break;
               default:
                  return false;
            }

            return true;
         }
      }
   }

   private static void broadcastPet(Player player, String prefix, String rarityName, String colorTag, String chanceText) {
      for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
         onlinePlayer.sendMessage(
            miniMessage.deserialize(
               "<dark_purple><bold>PET DROP!<reset> "
                  + prefix
                  + player.getName()
                  + " <gray>got a "
                  + colorTag
                  + rarityName
                  + " Pet<reset><gray>! <dark_gray>(<gray>"
                  + chanceText
                  + "<dark_gray>)"
            )
         );
         Sound sound = Sound.ENTITY_DRAGON_FIREBALL_EXPLODE;
         float volume = 0.5F;
         if (rarityName.equalsIgnoreCase("Secret")) {
            sound = Sound.BLOCK_BEACON_ACTIVATE;
            volume = 1.0F;
         }

         onlinePlayer.playSound(onlinePlayer, sound, volume, 1.0F);
      }
   }
}
