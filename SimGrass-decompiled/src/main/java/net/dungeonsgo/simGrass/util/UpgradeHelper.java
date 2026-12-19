package net.dungeonsgo.simGrass.util;

import de.oliver.fancyholograms.api.HologramManager;
import de.oliver.fancyholograms.api.hologram.Hologram;
import java.util.Optional;
import net.dungeonsgo.simGrass.Main;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

public class UpgradeHelper {
   private final HologramManager manager;

   public UpgradeHelper(HologramManager manager) {
      this.manager = manager;
   }

   public void handleUpgrade(
      Player player,
      String currencyType,
      String statKey,
      String upgradeKey,
      String costKey,
      String hologramId,
      double maxUpgrade,
      double costMultiplier,
      double increment
   ) {
      PersistentDataContainer pdc = player.getPersistentDataContainer();
      double stat = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), statKey), PersistentDataType.DOUBLE, 0.0);
      double upgrade = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), upgradeKey), PersistentDataType.DOUBLE, 0.0);
      double cost = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), costKey), PersistentDataType.DOUBLE, 0.0);
      double currency = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), currencyType), PersistentDataType.DOUBLE, 0.0);

      String currencyDisplayName = switch (currencyType) {
         case "grass" -> "<green>Grass";
         case "rebirth" -> "<red>Rebirths";
         case "money_grass" -> "<green>Money Grass";
         case "souls" -> "<dark_gray>Souls";
         default -> "<red>Unknown Currency";
      };
      boolean canBuyMax = (Boolean)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "blacksmith_buy_max"), PersistentDataType.BOOLEAN, false);
      if (player.isSneaking() && canBuyMax) {
         if (upgrade >= maxUpgrade) {
            player.sendActionBar(MiniMessage.miniMessage().deserialize("<red>You have reached the max upgrade!"));
            player.playSound(player, Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
            return;
         }

         if (currency < cost) {
            player.sendActionBar(
               MiniMessage.miniMessage().deserialize("<red>You need " + NumberFormatUtil.format(cost) + " " + currencyDisplayName + " <red>to upgrade!")
            );
            player.playSound(player, Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
            return;
         }

         int count;
         for (count = 0; currency >= cost && upgrade < maxUpgrade; count++) {
            currency -= cost;
            stat += increment;
            upgrade++;
            cost *= costMultiplier;
         }

         pdc.set(new NamespacedKey(Main.getInstance(), statKey), PersistentDataType.DOUBLE, stat);
         pdc.set(new NamespacedKey(Main.getInstance(), upgradeKey), PersistentDataType.DOUBLE, upgrade);
         pdc.set(new NamespacedKey(Main.getInstance(), costKey), PersistentDataType.DOUBLE, cost);
         pdc.set(new NamespacedKey(Main.getInstance(), currencyType), PersistentDataType.DOUBLE, currency);
         player.sendActionBar(MiniMessage.miniMessage().deserialize("<green>Bought " + count + " upgrades!"));
         Optional<Hologram> optionalHolo = this.manager.getHologram(hologramId);
         if (optionalHolo.isPresent()) {
            Hologram holo = optionalHolo.get();
            holo.forceUpdate();
            holo.queueUpdate();
         }
      } else {
         if (currency < cost) {
            player.sendActionBar(
               MiniMessage.miniMessage().deserialize("<red>You need " + NumberFormatUtil.format(cost) + " " + currencyDisplayName + " <red>to upgrade!")
            );
            player.playSound(player, Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
            return;
         }

         if (upgrade >= maxUpgrade) {
            player.sendActionBar(MiniMessage.miniMessage().deserialize("<red>You have reached the max upgrade!"));
            player.playSound(player, Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
            return;
         }

         pdc.set(new NamespacedKey(Main.getInstance(), statKey), PersistentDataType.DOUBLE, stat + increment);
         pdc.set(new NamespacedKey(Main.getInstance(), upgradeKey), PersistentDataType.DOUBLE, upgrade + 1.0);
         pdc.set(new NamespacedKey(Main.getInstance(), costKey), PersistentDataType.DOUBLE, cost * costMultiplier);
         pdc.set(new NamespacedKey(Main.getInstance(), currencyType), PersistentDataType.DOUBLE, currency - cost);
         Optional<Hologram> optionalHolo = this.manager.getHologram(hologramId);
         if (optionalHolo.isPresent()) {
            Hologram holo = optionalHolo.get();
            holo.forceUpdate();
            holo.queueUpdate();
         }
      }

      player.playSound(player, Sound.BLOCK_NOTE_BLOCK_PLING, 1.0F, 1.0F);
   }
}
