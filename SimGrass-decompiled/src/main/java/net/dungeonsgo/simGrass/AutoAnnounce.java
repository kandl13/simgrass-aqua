package net.dungeonsgo.simGrass;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class AutoAnnounce {
   private static final MiniMessage miniMessage = MiniMessage.miniMessage();

   public AutoAnnounce() {
   }

   public static void init() {
      (new BukkitRunnable() {
            public void run() {
               Bukkit.broadcast(AutoAnnounce.miniMessage.deserialize(""));
               Bukkit.broadcast(
                  AutoAnnounce.miniMessage
                     .deserialize(
                        "<dark_gray><bold>| <reset><yellow><bold><click:open_url:https://discord.gg/qrHMnQ5qK2>CLICK HERE</yellow> <gray>to join our <blue><bold>DISCORD</bold><gray> for <green><bold>UPDATES</bold><gray>!"
                     )
               );
               Bukkit.broadcast(AutoAnnounce.miniMessage.deserialize(""));

               for (Player player : Bukkit.getOnlinePlayers()) {
                  player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BANJO, 1.0F, 1.0F);
               }
            }
         })
         .runTaskTimer(Main.getInstance(), 6000L, 6000L);
   }
}
