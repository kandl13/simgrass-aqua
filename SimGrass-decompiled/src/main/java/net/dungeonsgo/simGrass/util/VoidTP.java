package net.dungeonsgo.simGrass.util;

import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

public class VoidTP implements Listener {
   public VoidTP() {
   }

   @EventHandler
   public void onMoveEvent(PlayerMoveEvent event) {
      if (event.getPlayer().getGameMode() == GameMode.SURVIVAL) {
         Location spawn = new Location(event.getPlayer().getWorld(), 0.5, 0.0, 0.5, 0.0F, 0.0F);
         if (event.getTo().getY() < -32.0) {
            event.getPlayer().teleport(spawn);
         }
      }
   }
}
