package net.dungeonsgo.simGrass;

import de.oliver.fancyholograms.api.FancyHologramsPlugin;
import de.oliver.fancyholograms.api.HologramManager;
import de.oliver.fancyholograms.api.hologram.Hologram;
import java.time.Duration;
import java.util.Optional;
import net.dungeonsgo.simGrass.util.NumberFormatUtil;
import net.dungeonsgo.simGrass.util.UpgradeHelper;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.title.TitlePart;
import net.kyori.adventure.title.Title.Times;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.model.user.User;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Interaction;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

public class Upgrade implements Listener {
   private static final MiniMessage miniMessage = MiniMessage.miniMessage();

   public Upgrade() {
   }

   @EventHandler
   public static void interact(PlayerInteractEntityEvent event) {
      if (event.getRightClicked() instanceof Interaction) {
         event.setCancelled(true);
         Player player = event.getPlayer();
         HologramManager manager = FancyHologramsPlugin.get().getHologramManager();
         UpgradeHelper helper = new UpgradeHelper(manager);

         for (String string : event.getRightClicked().getScoreboardTags()) {
            if (string.equalsIgnoreCase("break_cooldown")) {
               helper.handleUpgrade(player, "grass", "break_cooldown", "cooldown_upgrade", "cooldown_cost", "T_break_cooldown_info", 20.0, 2.5, -1.0);
               return;
            }

            if (string.equalsIgnoreCase("grass_value")) {
               double valueAmount = (Double)player.getPersistentDataContainer()
                  .getOrDefault(new NamespacedKey(Main.getInstance(), "grass_value_amount"), PersistentDataType.DOUBLE, 0.0);
               helper.handleUpgrade(player, "grass", "value", "value_upgrade", "value_cost", "T_grass_value_info", 100.0, 1.5, 1.0 + valueAmount);
               return;
            }

            if (string.equalsIgnoreCase("grass_luck")) {
               helper.handleUpgrade(player, "grass", "luck", "luck_upgrade", "luck_cost", "T_grass_luck_info", 50.0, 1.75, 1.0);
               return;
            }

            if (string.equalsIgnoreCase("rebirth")) {
               handleRebirth(player, 1000.0, manager);
               return;
            }

            if (string.equalsIgnoreCase("bonus_multi")) {
               helper.handleUpgrade(player, "rebirth", "bonus_multi", "bonus_multi_upgrade", "bonus_multi_cost", "T_bonus_multi_info", 15.0, 2.4, 1.0);
               return;
            }

            if (string.equalsIgnoreCase("grass_value_amount")) {
               helper.handleUpgrade(
                  player, "rebirth", "grass_value_amount", "grass_value_amount_upgrade", "grass_value_amount_cost", "T_grass_value_amount_info", 10.0, 3.5, 1.0
               );
               return;
            }

            if (string.equalsIgnoreCase("rebirth_multi")) {
               helper.handleUpgrade(player, "rebirth", "rebirth_multi", "rebirth_multi_upgrade", "rebirth_multi_cost", "T_rebirth_multi_info", 10.0, 3.5, 1.0);
               return;
            }

            if (string.equalsIgnoreCase("speed_boost")) {
               PersistentDataContainer pdc = player.getPersistentDataContainer();
               double rebirth = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "rebirth"), PersistentDataType.DOUBLE, 0.0);
               double upgrade = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "speed_boost_upgrade"), PersistentDataType.DOUBLE, 0.0);
               if (upgrade >= 1.0) {
                  player.sendActionBar(MiniMessage.miniMessage().deserialize("<red>You have reached the max upgrade!"));
                  player.playSound(player, Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
                  return;
               }

               if (rebirth >= 10000.0) {
                  player.playSound(player, Sound.BLOCK_NOTE_BLOCK_PLING, 1.0F, 1.0F);
                  player.getAttribute(Attribute.MOVEMENT_SPEED).setBaseValue(0.2);
                  pdc.set(new NamespacedKey(Main.getInstance(), "speed_boost_upgrade"), PersistentDataType.DOUBLE, upgrade + 1.0);
                  updateHolo(manager, "T_speed_boost_info");
                  pdc.set(new NamespacedKey(Main.getInstance(), "rebirth"), PersistentDataType.DOUBLE, rebirth - 10000.0);
                  return;
               }

               player.sendActionBar(MiniMessage.miniMessage().deserialize("<red>You need 10K Rebirths to upgrade!"));
               player.playSound(player, Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
               return;
            }

            if (string.equalsIgnoreCase("portable_grass_clicker")) {
               player.playSound(player, Sound.BLOCK_STONE_BUTTON_CLICK_ON, 1.0F, 2.0F);
               PersistentDataContainer pdcx = player.getPersistentDataContainer();
               NamespacedKey moneyGrassKey = new NamespacedKey(Main.getInstance(), "money_grass");
               NamespacedKey moneyGrassMultiKey = new NamespacedKey(Main.getInstance(), "money_grass_multi");
               double moneyGrassRankMulti = 1.0;
               if (hasPermission(player, "sg.rank.godly")) {
                  moneyGrassRankMulti *= 8.0;
               } else if (hasPermission(player, "sg.rank.mystic")) {
                  moneyGrassRankMulti *= 6.0;
               } else if (hasPermission(player, "sg.rank.legend")) {
                  moneyGrassRankMulti *= 5.0;
               } else if (hasPermission(player, "sg.rank.svp")) {
                  moneyGrassRankMulti *= 4.0;
               } else if (hasPermission(player, "sg.rank.mvp")) {
                  moneyGrassRankMulti *= 3.0;
               } else if (hasPermission(player, "sg.rank.vip")) {
                  moneyGrassRankMulti *= 2.0;
               }

               double moneyGrass = (Double)pdcx.getOrDefault(moneyGrassKey, PersistentDataType.DOUBLE, 0.0);
               double moneyGrassMulti = (Double)pdcx.getOrDefault(moneyGrassMultiKey, PersistentDataType.DOUBLE, 1.0);
               if ((Boolean)pdcx.getOrDefault(new NamespacedKey(Main.getInstance(), "tree_2x_money_grass"), PersistentDataType.BOOLEAN, false)) {
                  moneyGrassMulti *= 2.0;
               }

               if ((Boolean)pdcx.getOrDefault(new NamespacedKey(Main.getInstance(), "tree_3x_money_grass"), PersistentDataType.BOOLEAN, false)) {
                  moneyGrassMulti *= 3.0;
               }

               if ((Boolean)pdcx.getOrDefault(new NamespacedKey(Main.getInstance(), "tree_10x_manual_money_grass"), PersistentDataType.BOOLEAN, false)) {
                  moneyGrassMulti *= 10.0;
               }

               pdcx.set(moneyGrassKey, PersistentDataType.DOUBLE, moneyGrass + (moneyGrassMulti * moneyGrassRankMulti + 1.0));
               updateHolo(manager, "T_portable_grass_clicker_info");
               return;
            }

            if (string.equalsIgnoreCase("money_grass_multi")) {
               helper.handleUpgrade(
                  player,
                  "money_grass",
                  "money_grass_multi",
                  "money_grass_multi_upgrade",
                  "money_grass_multi_cost",
                  "T_grass_money_multi_info",
                  100.0,
                  2.0,
                  1.0
               );
               return;
            }

            if (string.equalsIgnoreCase("portable_grass_multi")) {
               helper.handleUpgrade(
                  player,
                  "money_grass",
                  "portable_grass_multi",
                  "portable_grass_multi_upgrade",
                  "portable_grass_multi_cost",
                  "T_portable_grass_multi_info",
                  100.0,
                  1.5,
                  0.25
               );
               return;
            }

            if (string.equalsIgnoreCase("portable_rebirth_multi")) {
               helper.handleUpgrade(
                  player,
                  "money_grass",
                  "portable_rebirth_multi",
                  "portable_rebirth_multi_upgrade",
                  "portable_rebirth_multi_cost",
                  "T_portable_rebirth_multi_info",
                  100.0,
                  1.5,
                  0.25
               );
               return;
            }

            if (string.equalsIgnoreCase("grass_pointer")) {
               helper.handleUpgrade(
                  player, "money_grass", "grass_pointer", "grass_pointer_upgrade", "grass_pointer_cost", "T_grass_pointer_info", 100.0, 1.5, 1.0
               );
               return;
            }

            if (string.equalsIgnoreCase("grass_granny")) {
               helper.handleUpgrade(player, "money_grass", "grass_granny", "grass_granny_upgrade", "grass_granny_cost", "T_grass_granny_info", 100.0, 1.6, 2.0);
               return;
            }

            if (string.equalsIgnoreCase("grass_factory")) {
               helper.handleUpgrade(
                  player, "money_grass", "grass_factory", "grass_factory_upgrade", "grass_factory_cost", "T_grass_factory_info", 100.0, 1.7, 3.0
               );
               return;
            }

            if (string.equalsIgnoreCase("grass_temple")) {
               helper.handleUpgrade(player, "money_grass", "grass_temple", "grass_temple_upgrade", "grass_temple_cost", "T_grass_temple_info", 100.0, 1.8, 4.0);
               return;
            }

            if (string.equalsIgnoreCase("infinite_grass_multi")) {
               helper.handleUpgrade(
                  player,
                  "rebirth",
                  "infinite_grass_multi",
                  "infinite_grass_multi_upgrade",
                  "infinite_grass_multi_cost",
                  "T_infinite_grass_multi_info",
                  Math.pow(10.0, 308.0),
                  1.1,
                  1.0
               );
               return;
            }

            if (string.equalsIgnoreCase("grass_multi")) {
               helper.handleUpgrade(player, "rebirth", "grass_multi", "grass_multi_upgrade", "grass_multi_cost", "T_grass_multiplier_info", 100.0, 3.0, 1.0);
               return;
            }

            if (string.equalsIgnoreCase("grass_value_2")) {
               double valueAmount = (Double)player.getPersistentDataContainer()
                  .getOrDefault(new NamespacedKey(Main.getInstance(), "grass_value_amount"), PersistentDataType.DOUBLE, 0.0);
               helper.handleUpgrade(player, "rebirth", "value_2", "value_2_upgrade", "value_2_cost", "T_grass_value_info_2", 100.0, 3.0, 1.0 + valueAmount);
               return;
            }

            if (string.equalsIgnoreCase("grass_luck_2")) {
               helper.handleUpgrade(player, "rebirth", "luck", "grass_luck_2_upgrade", "grass_luck_2_cost", "T_grass_luck_info_2", 100.0, 3.0, 1.0);
               return;
            }

            if (string.equalsIgnoreCase("rebirth_2")) {
               handleRebirth(player, 500.0, manager);
               return;
            }

            if (string.equalsIgnoreCase("soul_multi")) {
               helper.handleUpgrade(player, "souls", "soul_multi", "soul_multi_upgrade", "soul_multi_cost", "T_soul_multiplier_info", 100.0, 1.25, 1.0);
               return;
            }

            if (string.equalsIgnoreCase("boss_luck")) {
               helper.handleUpgrade(player, "souls", "boss_luck", "boss_luck_upgrade", "boss_luck_cost", "T_boss_luck_info", 100.0, 1.25, 1.0);
               return;
            }

            if (string.equalsIgnoreCase("soul_rebirth_multi")) {
               helper.handleUpgrade(
                  player, "souls", "soul_rebirth_multi", "soul_rebirth_multi_upgrade", "soul_rebirth_multi_cost", "T_soul_rebirth_multi_info", 100.0, 1.1, 1.0
               );
               return;
            }

            if (string.equalsIgnoreCase("soul_grass_multi")) {
               helper.handleUpgrade(
                  player, "souls", "soul_grass_multi", "soul_grass_multi_upgrade", "soul_grass_multi_cost", "T_soul_grass_multi_info", 100.0, 1.1, 1.0
               );
               return;
            }

            if (string.equalsIgnoreCase("double_drop_chance")) {
               helper.handleUpgrade(
                  player, "souls", "double_drop_chance", "double_drop_chance_upgrade", "double_drop_chance_cost", "T_double_drop_chance_info", 10.0, 3.0, 5.0
               );
               return;
            }

            if (string.equalsIgnoreCase("pristine")) {
               helper.handleUpgrade(player, "souls", "pristine", "pristine_upgrade", "pristine_cost", "T_pristine_info", 10.0, 3.0, 5.0);
               return;
            }

            if (string.equalsIgnoreCase("damage_multi")) {
               helper.handleUpgrade(player, "souls", "damage_multi", "damage_multi_upgrade", "damage_multi_cost", "T_damage_multi_info", 4.0, 10.0, 1.0);
               return;
            }

            if (string.equalsIgnoreCase("2x_sell_price")) {
               helper.handleUpgrade(player, "souls", "2x_sell_price", "2x_sell_price_upgrade", "2x_sell_price_cost", "T_2x_sell_price_info", 1.0, 1.0, 1.0);
               return;
            }

            if (string.equalsIgnoreCase("2x_mob_luck")) {
               helper.handleUpgrade(player, "souls", "2x_mob_luck", "2x_mob_luck_upgrade", "2x_mob_luck_cost", "T_2x_drop_luck_info", 1.0, 1.0, 1.0);
               return;
            }

            if (string.equalsIgnoreCase("lifesteal")) {
               helper.handleUpgrade(player, "souls", "lifesteal", "lifesteal_upgrade", "lifesteal_cost", "T_lifesteal_info", 1.0, 1.0, 1.0);
               return;
            }

            if (string.equalsIgnoreCase("infinite_grass_multi_2")) {
               helper.handleUpgrade(
                  player,
                  "souls",
                  "infinite_grass_multi_2",
                  "infinite_grass_multi_2_upgrade",
                  "infinite_grass_multi_2_cost",
                  "T_infinite_grass_multi_2_info",
                  Math.pow(10.0, 308.0),
                  1.1,
                  1.0
               );
               return;
            }
         }
      }
   }

   private static void updateHolo(HologramManager manager, String holoId) {
      Optional<Hologram> optionalHolo = manager.getHologram(holoId);
      if (optionalHolo.isPresent()) {
         Hologram holo = optionalHolo.get();
         holo.forceUpdate();
         holo.queueUpdate();
      }
   }

   private static void handleRebirth(Player player, double cost, HologramManager manager) {
      PersistentDataContainer pdc = player.getPersistentDataContainer();
      double grass = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "grass"), PersistentDataType.DOUBLE, 0.0);
      double rebirth = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "rebirth"), PersistentDataType.DOUBLE, 0.0);
      double lifetimeRebirth = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "lifetime_rebirth"), PersistentDataType.DOUBLE, 0.0);
      if (grass >= cost) {
         player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0F, 1.0F);
         resetStats(player);
         double rebirthsToBeGained = grass / cost;
         rebirthsToBeGained = Math.floor(rebirthsToBeGained);
         if (hasPermission(player, "sg.rank.godly")) {
            rebirthsToBeGained *= 8.0;
         } else if (hasPermission(player, "sg.rank.mystic")) {
            rebirthsToBeGained *= 6.0;
         } else if (hasPermission(player, "sg.rank.legend")) {
            rebirthsToBeGained *= 5.0;
         } else if (hasPermission(player, "sg.rank.svp")) {
            rebirthsToBeGained *= 4.0;
         } else if (hasPermission(player, "sg.rank.mvp")) {
            rebirthsToBeGained *= 3.0;
         } else if (hasPermission(player, "sg.rank.vip")) {
            rebirthsToBeGained *= 2.0;
         }

         if ((Boolean)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "tree_2x_rebirth_multiplier"), PersistentDataType.BOOLEAN, false)) {
            rebirthsToBeGained *= 2.0;
         }

         if ((Boolean)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "tree_3x_rebirth_multiplier"), PersistentDataType.BOOLEAN, false)) {
            rebirthsToBeGained *= 3.0;
         }

         if ((Boolean)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "tree_5x_rebirth_multiplier"), PersistentDataType.BOOLEAN, false)) {
            rebirthsToBeGained *= 5.0;
         }

         String worldEvent = Main.getInstance().getConfig().getString("event");
         if (worldEvent.equalsIgnoreCase("2x-rebirth")) {
            rebirthsToBeGained *= 2.0;
         }

         boolean tree2xRebirth = (Boolean)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "tree_2x_rebirth"), PersistentDataType.BOOLEAN, false);
         if (tree2xRebirth) {
            rebirthsToBeGained *= 2.0;
         }

         double netherBlacksmithRebirthMulti = (Double)pdc.getOrDefault(
            new NamespacedKey(Main.getInstance(), "nether_blacksmith_rebirth_multi"), PersistentDataType.DOUBLE, 1.0
         );
         rebirthsToBeGained *= netherBlacksmithRebirthMulti;
         double rebirthMulti = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "rebirth_multi"), PersistentDataType.DOUBLE, 1.0);
         double portableRebirthMulti = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "portable_rebirth_multi"), PersistentDataType.DOUBLE, 1.0);
         rebirthsToBeGained = rebirthsToBeGained * rebirthMulti * portableRebirthMulti;
         double blacksmithRebirthMulti = (Double)pdc.getOrDefault(
            new NamespacedKey(Main.getInstance(), "blacksmith_2x_rebirth_multi"), PersistentDataType.DOUBLE, 1.0
         );
         rebirthsToBeGained *= blacksmithRebirthMulti;
         NamespacedKey soulRebirthMultiKey = new NamespacedKey(Main.getInstance(), "soul_rebirth_multi");
         double soulRebirthMulti = (Double)pdc.getOrDefault(soulRebirthMultiKey, PersistentDataType.DOUBLE, 1.0);
         rebirthsToBeGained *= soulRebirthMulti;
         pdc.set(new NamespacedKey(Main.getInstance(), "rebirth"), PersistentDataType.DOUBLE, rebirth + rebirthsToBeGained);
         pdc.set(new NamespacedKey(Main.getInstance(), "lifetime_rebirth"), PersistentDataType.DOUBLE, lifetimeRebirth + rebirthsToBeGained);
         player.sendTitlePart(TitlePart.TIMES, Times.times(Duration.ofMillis(500L), Duration.ofMillis(4000L), Duration.ofMillis(500L)));
         player.sendTitlePart(TitlePart.TITLE, miniMessage.deserialize("<red>+" + NumberFormatUtil.format(rebirthsToBeGained) + " Rebirths!"));
         Multiplier.updateMultiplier(player);
         updateHolo(manager, "T_grass_value_info");
         updateHolo(manager, "T_break_cooldown_info");
         updateHolo(manager, "T_grass_luck_info");
      }
   }

   private static void resetStats(Player player) {
      setStat(player, "value", 1.0);
      setStat(player, "break_cooldown", 20.0);
      setStat(player, "grass", 0.0);
      setStat(player, "is_on_cooldown", false);
      setStat(player, "cooldown_upgrade", 0.0);
      setStat(player, "cooldown_cost", 25.0);
      setStat(player, "value_upgrade", 0.0);
      setStat(player, "value_cost", 1.0);
   }

   private static void setStat(Player player, String key, double value) {
      player.getPersistentDataContainer().set(new NamespacedKey(Main.getInstance(), key), PersistentDataType.DOUBLE, value);
   }

   private static void setStat(Player player, String key, boolean value) {
      player.getPersistentDataContainer().set(new NamespacedKey(Main.getInstance(), key), PersistentDataType.BOOLEAN, value);
   }

   private static boolean hasPermission(Player player, String permission) {
      User user = LuckPermsProvider.get().getUserManager().getUser(player.getUniqueId());
      return user.getCachedData().getPermissionData().checkPermission(permission).asBoolean();
   }
}
