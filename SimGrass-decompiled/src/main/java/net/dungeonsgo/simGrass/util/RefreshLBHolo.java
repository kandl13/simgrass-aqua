package net.dungeonsgo.simGrass.util;

import de.oliver.fancyholograms.api.FancyHologramsPlugin;
import de.oliver.fancyholograms.api.HologramManager;
import de.oliver.fancyholograms.api.hologram.Hologram;
import java.util.Optional;
import net.dungeonsgo.simGrass.Main;
import org.bukkit.scheduler.BukkitRunnable;

public class RefreshLBHolo {
   public RefreshLBHolo() {
   }

   public static void refreshHolo() {
      (new BukkitRunnable() {
         public void run() {
            HologramManager manager = FancyHologramsPlugin.get().getHologramManager();
            RefreshLBHolo.updateHolo(manager, "T_grass_lb");
            RefreshLBHolo.updateHolo(manager, "T_playtime_lb");
            RefreshLBHolo.updateHolo(manager, "T_lifetime_grass_lb");
            RefreshLBHolo.updateHolo(manager, "T_lifetime_rebirth_lb");
            RefreshLBHolo.updateHolo(manager, "T_level_lb");
         }
      }).runTaskTimer(Main.getInstance(), 0L, 1200L);
   }

   private static void updateHolo(HologramManager manager, String holoId) {
      Optional<Hologram> optionalHolo = manager.getHologram(holoId);
      if (optionalHolo.isPresent()) {
         Hologram holo = optionalHolo.get();
         holo.forceUpdate();
         holo.queueUpdate();
      }
   }
}
