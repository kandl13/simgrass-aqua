package net.dungeonsgo.simGrass;

import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.model.user.User;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

public class AutoMoneyGrass {
   public AutoMoneyGrass() {
   }

   public static void giveMoneyGrass(Player player) {
      PersistentDataContainer pdc = player.getPersistentDataContainer();
      NamespacedKey moneyGrassKey = new NamespacedKey(Main.getInstance(), "money_grass");
      NamespacedKey moneyGrassMultiKey = new NamespacedKey(Main.getInstance(), "money_grass_multi");
      NamespacedKey grassPointerKey = new NamespacedKey(Main.getInstance(), "grass_pointer");
      NamespacedKey grassGrannyKey = new NamespacedKey(Main.getInstance(), "grass_granny");
      NamespacedKey grassFactorKey = new NamespacedKey(Main.getInstance(), "grass_factory");
      NamespacedKey grassTempleKey = new NamespacedKey(Main.getInstance(), "grass_temple");
      double moneyGrass = (Double)pdc.getOrDefault(moneyGrassKey, PersistentDataType.DOUBLE, 0.0);
      double moneyGrassMulti = (Double)pdc.getOrDefault(moneyGrassMultiKey, PersistentDataType.DOUBLE, 1.0);
      double grassPointer = (Double)pdc.getOrDefault(grassPointerKey, PersistentDataType.DOUBLE, 0.0);
      double grassGranny = (Double)pdc.getOrDefault(grassGrannyKey, PersistentDataType.DOUBLE, 0.0);
      double grassFactor = (Double)pdc.getOrDefault(grassFactorKey, PersistentDataType.DOUBLE, 0.0);
      double grassTemple = (Double)pdc.getOrDefault(grassTempleKey, PersistentDataType.DOUBLE, 0.0);
      double moneyGrassToBeAdded = 0.0;
      moneyGrassToBeAdded += grassPointer;
      moneyGrassToBeAdded += grassGranny;
      moneyGrassToBeAdded += grassFactor;
      moneyGrassToBeAdded += grassTemple;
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

      moneyGrassToBeAdded *= moneyGrassMulti;
      moneyGrassToBeAdded *= moneyGrassRankMulti;
      if ((Boolean)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "tree_2x_money_grass"), PersistentDataType.BOOLEAN, false)) {
         moneyGrassToBeAdded *= 2.0;
      }

      if ((Boolean)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "tree_3x_money_grass"), PersistentDataType.BOOLEAN, false)) {
         moneyGrassToBeAdded *= 3.0;
      }

      if ((Boolean)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "tree_2x_auto_money_grass"), PersistentDataType.BOOLEAN, false)) {
         moneyGrassToBeAdded *= 2.0;
      }

      if ((Boolean)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "tree_3x_auto_money_grass"), PersistentDataType.BOOLEAN, false)) {
         moneyGrassToBeAdded *= 3.0;
      }

      pdc.set(moneyGrassKey, PersistentDataType.DOUBLE, moneyGrass + moneyGrassToBeAdded);
   }

   private static boolean hasPermission(Player player, String permission) {
      User user = LuckPermsProvider.get().getUserManager().getUser(player.getUniqueId());
      return user.getCachedData().getPermissionData().checkPermission(permission).asBoolean();
   }
}
