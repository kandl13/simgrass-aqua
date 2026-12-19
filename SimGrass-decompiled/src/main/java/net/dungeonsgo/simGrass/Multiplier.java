package net.dungeonsgo.simGrass;

import me.clip.placeholderapi.PlaceholderAPI;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.model.user.User;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

public class Multiplier {
   public Multiplier() {
   }

   public static void updatePlayerMultiplier(Player player) {
      updateMultiplier(player);
   }

   public static void updateMultiplier(Player player) {
      PersistentDataContainer pdc = player.getPersistentDataContainer();
      double rebirth = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "rebirth"), PersistentDataType.DOUBLE, 0.0);
      double bonusMulti = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "bonus_multi"), PersistentDataType.DOUBLE, 0.0);
      double level = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "level"), PersistentDataType.DOUBLE, 1.0);
      double portableGrassMulti = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "portable_grass_multi"), PersistentDataType.DOUBLE, 1.0);
      double infiniteGrassMulti = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "infinite_grass_multi"), PersistentDataType.DOUBLE, 1.0);
      double infiniteGrassMulti2 = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "infinite_grass_multi_2"), PersistentDataType.DOUBLE, 1.0);
      double factoryGrassMulti = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "factory_grass_multi"), PersistentDataType.DOUBLE, 1.0);
      double rankMulti = 1.0;
      if (hasPermission(player, "sg.rank.vip")) {
         rankMulti = 2.0;
      }

      if (hasPermission(player, "sg.rank.mvp")) {
         rankMulti = 3.0;
      }

      if (hasPermission(player, "sg.rank.svp")) {
         rankMulti = 4.0;
      }

      if (hasPermission(player, "sg.rank.legend")) {
         rankMulti = 5.0;
      }

      if (hasPermission(player, "sg.rank.mystic")) {
         rankMulti = 6.0;
      }

      if (hasPermission(player, "sg.rank.godly")) {
         rankMulti = 8.0;
      }

      double bestPet = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "best_pet"), PersistentDataType.DOUBLE, 0.0);
      NamespacedKey grassMultiKey = new NamespacedKey(Main.getInstance(), "grass_multi");
      double grassMulti = (Double)pdc.getOrDefault(grassMultiKey, PersistentDataType.DOUBLE, 1.0);
      double petMulti = 1.0;
      if (bestPet == 1.0) {
         petMulti = 2.0;
      } else if (bestPet == 2.0) {
         petMulti = 4.0;
      } else if (bestPet == 3.0) {
         petMulti = 8.0;
      } else if (bestPet == 4.0) {
         petMulti = 16.0;
      } else if (bestPet == 5.0) {
         petMulti = 32.0;
      } else if (bestPet == 6.0) {
         petMulti = 64.0;
      } else if (bestPet == 7.0) {
         petMulti = 128.0;
      } else if (bestPet == 8.0) {
         petMulti = 256.0;
      } else if (bestPet == 9.0) {
         petMulti = 512.0;
      } else if (bestPet == 10.0) {
         petMulti = 1024.0;
      } else if (bestPet == 11.0) {
         petMulti = 2048.0;
      } else if (bestPet == 12.0) {
         petMulti = 4096.0;
      } else if (bestPet == 13.0) {
         petMulti = 8192.0;
      } else if (bestPet == 14.0) {
         petMulti = 16384.0;
      } else if (bestPet == 15.0) {
         petMulti = 32768.0;
      } else if (bestPet == 16.0) {
         petMulti = 65536.0;
      } else if (bestPet == 17.0 || bestPet == 18.0) {
         petMulti = 131072.0;
      } else if (bestPet >= 19.0) {
         petMulti = 1000000.0;
      }

      NamespacedKey lootBoxGrassMultiKey = new NamespacedKey(Main.getInstance(), "loot_box_grass_multi");
      double lootBoxGrassMulti = (Double)pdc.getOrDefault(lootBoxGrassMultiKey, PersistentDataType.DOUBLE, 1.0);
      boolean petStrengthPass = (Boolean)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "pet_strength_pass"), PersistentDataType.BOOLEAN, false);
      NamespacedKey soulGrassMultiKey = new NamespacedKey(Main.getInstance(), "soul_grass_multi");
      double soulGrassMulti = (Double)pdc.getOrDefault(soulGrassMultiKey, PersistentDataType.DOUBLE, 1.0);
      String woolCollected = PlaceholderAPI.setPlaceholders(player, "%zenfairy_souls_found_wool%");
      double woolCollectedDouble = Double.parseDouble(woolCollected);
      double woolMulti = woolCollectedDouble / 20.0;
      woolMulti++;
      if (petStrengthPass) {
         petMulti *= 2.0;
      }

      double rebirthMulti = Math.pow(2.0, Math.log10(rebirth));
      double levelMulti = Math.pow(2.0, Math.log10(level)) + 1.0;
      double baseMulti = 1.0;
      if ((Boolean)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "tree_2x_rebirth_effect"), PersistentDataType.BOOLEAN, false)) {
         rebirthMulti *= 2.0;
      }

      if ((Boolean)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "tree_5x_level_effect"), PersistentDataType.BOOLEAN, false)) {
         levelMulti *= 2.0;
      }

      double blacksmithMulti = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "blacksmith_2x_grass_multi"), PersistentDataType.DOUBLE, 1.0);
      String event = Main.getInstance().getConfig().getString("event");
      double eventMulti = 1.0;
      if (event.equalsIgnoreCase("2x-grass")) {
         eventMulti = 2.0;
      }

      double tree2GrassMulti = 1.0;
      boolean tree2xGrassMulti1 = (Boolean)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "tree_2x_grass_multi_1"), PersistentDataType.BOOLEAN, false);
      boolean tree2xGrassMulti2 = (Boolean)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "tree_2x_grass_multi_2"), PersistentDataType.BOOLEAN, false);
      if (tree2xGrassMulti1) {
         tree2GrassMulti *= 2.0;
      }

      if (tree2xGrassMulti2) {
         tree2GrassMulti *= 2.0;
      }

      double netherBlacksmithGrassMulti = (Double)pdc.getOrDefault(
         new NamespacedKey(Main.getInstance(), "nether_blacksmith_grass_multi"), PersistentDataType.DOUBLE, 1.0
      );
      double multi = (rebirthMulti + baseMulti)
         * bonusMulti
         * levelMulti
         * rankMulti
         * portableGrassMulti
         * infiniteGrassMulti
         * infiniteGrassMulti2
         * blacksmithMulti
         * petMulti
         * grassMulti
         * lootBoxGrassMulti
         * soulGrassMulti
         * woolMulti
         * eventMulti
         * tree2GrassMulti
         * netherBlacksmithGrassMulti
         * factoryGrassMulti;
      pdc.set(new NamespacedKey(Main.getInstance(), "multi"), PersistentDataType.DOUBLE, multi);
   }

   private static boolean hasPermission(Player player, String permission) {
      User user = LuckPermsProvider.get().getUserManager().getUser(player.getUniqueId());
      return user.getCachedData().getPermissionData().checkPermission(permission).asBoolean();
   }
}
