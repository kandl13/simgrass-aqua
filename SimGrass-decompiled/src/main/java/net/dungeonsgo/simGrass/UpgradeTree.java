package net.dungeonsgo.simGrass;

import de.oliver.fancyholograms.api.FancyHologramsPlugin;
import de.oliver.fancyholograms.api.HologramManager;
import de.oliver.fancyholograms.api.hologram.Hologram;
import java.util.Optional;
import net.dungeonsgo.simGrass.util.NumberFormatUtil;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.entity.Interaction;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.persistence.PersistentDataType;

public class UpgradeTree implements Listener {
   private static final MiniMessage miniMessage = MiniMessage.miniMessage();
   private static final HologramManager manager = FancyHologramsPlugin.get().getHologramManager();

   public UpgradeTree() {
   }

   @EventHandler
   public static void interact(PlayerInteractEntityEvent event) {
      if (event.getRightClicked() instanceof Interaction) {
         event.setCancelled(true);
         Player player = event.getPlayer();

         for (String string : event.getRightClicked().getScoreboardTags()) {
            if (string.equalsIgnoreCase("tree_2x_money_grass")) {
               handleTreeUpgrade(player, "tree_2x_money_grass", "2x Money Grass", "1K", "1M", "25B", null, "T_tree_2x_money_grass");
               return;
            }

            if (string.equalsIgnoreCase("tree_2x_auto_money_grass")) {
               handleTreeUpgrade(
                  player, "tree_2x_auto_money_grass", "2x Auto Money Grass", "5K", "10M", "250B", "tree_2x_money_grass", "T_tree_2x_auto_money_grass"
               );
               return;
            }

            if (string.equalsIgnoreCase("tree_1_percent_grass_per_min")) {
               handleTreeUpgrade(
                  player, "tree_1_percent_grass_per_min", "+1% Grass/Min", "5K", "10M", "250B", "tree_2x_money_grass", "T_tree_1%_grass_per_minute"
               );
               return;
            }

            if (string.equalsIgnoreCase("tree_3x_money_grass")) {
               handleTreeUpgrade(player, "tree_3x_money_grass", "3x Money Grass", "10K", "100M", "1T", "tree_2x_auto_money_grass", "T_tree_3x_money_grass");
               return;
            }

            if (string.equalsIgnoreCase("tree_10x_manual_money_grass")) {
               handleTreeUpgrade(
                  player,
                  "tree_10x_manual_money_grass",
                  "10x Manual Money Grass",
                  "50K",
                  "500M",
                  "10T",
                  "tree_2x_auto_money_grass",
                  "T_tree_10x_manual_money_grass"
               );
               return;
            }

            if (string.equalsIgnoreCase("tree_3x_auto_money_grass")) {
               handleTreeUpgrade(
                  player, "tree_3x_auto_money_grass", "3x Auto Money Grass", "1M", "1B", "10T", "tree_2x_auto_money_grass", "T_tree_3x_auto_money_grass"
               );
               return;
            }

            if (string.equalsIgnoreCase("tree_2x_rebirth_multiplier")) {
               handleTreeUpgrade(
                  player, "tree_2x_rebirth_multiplier", "2x Rebirth Multiplier", "2M", "2.5B", "50T", "tree_1_percent_grass_per_min", "T_tree_2x_rebirth_multi"
               );
               return;
            }

            if (string.equalsIgnoreCase("tree_2x_rebirth_effect")) {
               handleTreeUpgrade(
                  player, "tree_2x_rebirth_effect", "2x Rebirth Effect", "5M", "10B", "500T", "tree_2x_rebirth_multiplier", "T_tree_2x_rebirth_effectiveness"
               );
               return;
            }

            if (string.equalsIgnoreCase("tree_2x_xp_2")) {
               handleTreeUpgrade(player, "tree_2x_xp_2", "2x XP 2", "10M", "10B", "100T", "tree_2x_rebirth_multiplier", "T_tree_2x_xp_2");
               return;
            }

            if (string.equalsIgnoreCase("tree_2x_xp_1")) {
               handleTreeUpgrade(player, "tree_2x_xp_1", "2x XP 1", "10M", "10B", "100T", "tree_2x_rebirth_multiplier", "T_tree_2x_xp_1");
               return;
            }

            if (string.equalsIgnoreCase("tree_5x_level_effect")) {
               handleTreeUpgrade(player, "tree_5x_level_effect", "5x Level Effect", "1M", "100B", "1T", "tree_3x_money_grass", "T_tree_5x_level_effectiveness");
               return;
            }

            if (string.equalsIgnoreCase("tree_3x_rebirth_multiplier")) {
               handleTreeUpgrade(
                  player, "tree_3x_rebirth_multiplier", "3x Rebirth Multiplier", "10M", "2.5T", "5Qa", "tree_2x_xp_2", "T_tree_3x_rebirths_multi"
               );
               return;
            }

            if (string.equalsIgnoreCase("tree_5x_rebirth_multiplier")) {
               handleTreeUpgrade(player, "tree_5x_rebirth_multiplier", "5x Rebirth Multiplier", "25M", "5T", "10Qa", "tree_2x_xp_2", "T_tree_5x_rebirths_multi");
               return;
            }

            if (string.equalsIgnoreCase("tree_10x_luck")) {
               handleTreeUpgrade(player, "tree_10x_luck", "10x Luck", "100M", "10T", "100Qa", "tree_2x_xp_1", "T_tree_10x_luck");
               return;
            }

            if (string.equalsIgnoreCase("tree_prestige")) {
               handleTreeUpgrade(player, "tree_prestige", "Prestige", "1B", "1Qa", "500Qa", "tree_10x_luck", "T_tree_prestige");
               return;
            }

            if (string.equalsIgnoreCase("tree_2x_souls_1")) {
               handleTreeUpgrade(player, "tree_2x_souls_1", "2x Souls #1", "250K", null, "T_tree_2x_souls_1");
               return;
            }

            if (string.equalsIgnoreCase("tree_2x_boss_luck")) {
               handleTreeUpgrade(player, "tree_2x_boss_luck", "2x Boss Luck", "1M", "tree_2x_souls_1", "T_tree_2x_boss_luck");
               return;
            }

            if (string.equalsIgnoreCase("tree_2x_grass_multi_1")) {
               handleTreeUpgrade(player, "tree_2x_grass_multi_1", "2x Grass Multi", "1M", "tree_2x_souls_1", "T_tree_2x_grass_multi");
               return;
            }

            if (string.equalsIgnoreCase("tree_2x_rebirth")) {
               handleTreeUpgrade(player, "tree_2x_rebirth", "2x Rebirth", "2.5M", "tree_2x_grass_multi_1", "T_tree_2x_rebirth");
               return;
            }

            if (string.equalsIgnoreCase("tree_1.25x_xp")) {
               handleTreeUpgrade(player, "tree_1.25x_xp", "1.25x XP", "50M", "tree_2x_grass_multi_1", "T_tree_25_percent_xp");
               return;
            }

            if (string.equalsIgnoreCase("tree_2x_grass_multi_2")) {
               handleTreeUpgrade(player, "tree_2x_grass_multi_2", "2x Grass Multi", "75M", "tree_1.25x_xp", "T_tree_2x_grass_2");
               return;
            }

            if (string.equalsIgnoreCase("tree_2x_souls_2")) {
               handleTreeUpgrade(player, "tree_2x_souls_2", "2x Souls #2", "5M", "tree_2x_boss_luck", "T_tree_2x_souls_2");
               return;
            }

            if (string.equalsIgnoreCase("tree_prestige_2")) {
               handleTreeUpgrade(player, "tree_prestige_2", "Prestige 2", "25M", "tree_2x_boss_luck", "T_tree_prestige_2");
               return;
            }
         }
      }
   }

   private static void handleTreeUpgrade(
      Player player, String id, String name, String moneyGrassCostStr, String rebirthCostStr, String grassCostStr, String prerequisiteId, String hologramId
   ) {
      double moneyGrassCost = NumberFormatUtil.parse(moneyGrassCostStr);
      double rebirthCost = NumberFormatUtil.parse(rebirthCostStr);
      double grassCost = NumberFormatUtil.parse(grassCostStr);
      NamespacedKey upgradeKey = new NamespacedKey(Main.getInstance(), id);
      NamespacedKey displayKey = new NamespacedKey(Main.getInstance(), id + "_display");
      boolean alreadyOwned = (Boolean)player.getPersistentDataContainer().getOrDefault(upgradeKey, PersistentDataType.BOOLEAN, false);
      if (alreadyOwned) {
         player.sendActionBar(miniMessage.deserialize("<red>You already own this upgrade!"));
         player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
      } else {
         if (prerequisiteId != null) {
            boolean hasPrereq = (Boolean)player.getPersistentDataContainer()
               .getOrDefault(new NamespacedKey(Main.getInstance(), prerequisiteId), PersistentDataType.BOOLEAN, false);
            if (!hasPrereq) {
               player.sendActionBar(miniMessage.deserialize("<red>You need to purchase the previous upgrade(s) first!"));
               player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
               return;
            }
         }

         NamespacedKey mgKey = new NamespacedKey(Main.getInstance(), "money_grass");
         NamespacedKey rbKey = new NamespacedKey(Main.getInstance(), "rebirth");
         NamespacedKey gKey = new NamespacedKey(Main.getInstance(), "grass");
         double mg = (Double)player.getPersistentDataContainer().getOrDefault(mgKey, PersistentDataType.DOUBLE, 0.0);
         double rb = (Double)player.getPersistentDataContainer().getOrDefault(rbKey, PersistentDataType.DOUBLE, 0.0);
         double g = (Double)player.getPersistentDataContainer().getOrDefault(gKey, PersistentDataType.DOUBLE, 0.0);
         if (!(mg < moneyGrassCost) && !(rb < rebirthCost) && !(g < grassCost)) {
            player.getPersistentDataContainer().set(mgKey, PersistentDataType.DOUBLE, mg - moneyGrassCost);
            player.getPersistentDataContainer().set(rbKey, PersistentDataType.DOUBLE, rb - rebirthCost);
            player.getPersistentDataContainer().set(gKey, PersistentDataType.DOUBLE, g - grassCost);
            player.getPersistentDataContainer().set(upgradeKey, PersistentDataType.BOOLEAN, true);
            player.getPersistentDataContainer().set(displayKey, PersistentDataType.STRING, "&aPurchased");
            player.sendActionBar(miniMessage.deserialize("<green>You have unlocked the " + name + " upgrade!"));
            player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_PLING, 1.0F, 1.0F);
            Optional<Hologram> optionalHolo = manager.getHologram(hologramId);
            if (optionalHolo.isPresent()) {
               Hologram holo = optionalHolo.get();
               holo.forceUpdate();
               holo.queueUpdate();
            }
         } else {
            player.sendActionBar(miniMessage.deserialize("<red>You don't have enough resources!"));
            player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
         }
      }
   }

   private static void handleTreeUpgrade(Player player, String id, String name, String soulCostStr, String prerequisiteId, String hologramId) {
      double soulCost = NumberFormatUtil.parse(soulCostStr);
      NamespacedKey upgradeKey = new NamespacedKey(Main.getInstance(), id);
      NamespacedKey displayKey = new NamespacedKey(Main.getInstance(), id + "_display");
      boolean alreadyOwned = (Boolean)player.getPersistentDataContainer().getOrDefault(upgradeKey, PersistentDataType.BOOLEAN, false);
      if (alreadyOwned) {
         player.sendActionBar(miniMessage.deserialize("<red>You already own this upgrade!"));
         player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
      } else {
         if (prerequisiteId != null) {
            boolean hasPrereq = (Boolean)player.getPersistentDataContainer()
               .getOrDefault(new NamespacedKey(Main.getInstance(), prerequisiteId), PersistentDataType.BOOLEAN, false);
            if (!hasPrereq) {
               player.sendActionBar(miniMessage.deserialize("<red>You need to purchase the previous upgrade(s) first!"));
               player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
               return;
            }
         }

         NamespacedKey soulsKey = new NamespacedKey(Main.getInstance(), "souls");
         double souls = (Double)player.getPersistentDataContainer().getOrDefault(soulsKey, PersistentDataType.DOUBLE, 0.0);
         if (souls < soulCost) {
            player.sendActionBar(miniMessage.deserialize("<red>You don't have enough souls!"));
            player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
         } else {
            player.getPersistentDataContainer().set(soulsKey, PersistentDataType.DOUBLE, souls - soulCost);
            player.getPersistentDataContainer().set(upgradeKey, PersistentDataType.BOOLEAN, true);
            player.getPersistentDataContainer().set(displayKey, PersistentDataType.STRING, "&aPurchased");
            player.sendActionBar(miniMessage.deserialize("<green>You have unlocked the " + name + " upgrade!"));
            player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_PLING, 1.0F, 1.0F);
            Optional<Hologram> optionalHolo = manager.getHologram(hologramId);
            if (optionalHolo.isPresent()) {
               Hologram holo = optionalHolo.get();
               holo.forceUpdate();
               holo.queueUpdate();
            }
         }
      }
   }
}
