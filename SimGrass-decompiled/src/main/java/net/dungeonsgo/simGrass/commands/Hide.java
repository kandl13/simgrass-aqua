package net.dungeonsgo.simGrass.commands;

import net.dungeonsgo.simGrass.Main;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.scheduler.BukkitRunnable;

public class Hide implements CommandExecutor, Listener {
   private final MiniMessage miniMessage = MiniMessage.miniMessage();

   public Hide() {
   }

   public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
      if (!(sender instanceof Player player)) {
         sender.sendMessage(MiniMessage.miniMessage().deserialize("<red>You must be a player to use this command!"));
         return true;
      } else {
         boolean isHidingPlayers = (Boolean)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "hiding_players"), PersistentDataType.BOOLEAN, false);
         if (isHidingPlayers) {
            player.getPersistentDataContainer().set(new NamespacedKey(Main.getInstance(), "hiding_players"), PersistentDataType.BOOLEAN, false);
            player.sendActionBar(this.miniMessage.deserialize("<red>You are no longer hiding players!"));

            for (Player p : Bukkit.getOnlinePlayers()) {
               player.showPlayer(Main.getInstance(), p);
            }
         } else {
            player.getPersistentDataContainer().set(new NamespacedKey(Main.getInstance(), "hiding_players"), PersistentDataType.BOOLEAN, true);
            player.sendActionBar(this.miniMessage.deserialize("<green>You are now hiding players!"));

            for (Player p : Bukkit.getOnlinePlayers()) {
               player.hidePlayer(Main.getInstance(), p);
            }
         }

         return true;
      }
   }

   @EventHandler
   public void onJoin(PlayerJoinEvent event) {
      final Player joiningPlayer = event.getPlayer();
      final NamespacedKey hidingPlayersKey = new NamespacedKey(Main.getInstance(), "hiding_players");
      (new BukkitRunnable() {
            public void run() {
               boolean joiningPlayerIsHiding = (Boolean)joiningPlayer.getPersistentDataContainer()
                  .getOrDefault(hidingPlayersKey, PersistentDataType.BOOLEAN, false);

               for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
                  if (!onlinePlayer.equals(joiningPlayer)) {
                     boolean isHiding = (Boolean)onlinePlayer.getPersistentDataContainer().getOrDefault(hidingPlayersKey, PersistentDataType.BOOLEAN, false);
                     if (isHiding) {
                        onlinePlayer.hidePlayer(Main.getInstance(), joiningPlayer);
                     }

                     if (joiningPlayerIsHiding) {
                        joiningPlayer.hidePlayer(Main.getInstance(), onlinePlayer);
                     }
                  }
               }
            }
         })
         .runTaskLater(Main.getInstance(), 1L);
   }
}
