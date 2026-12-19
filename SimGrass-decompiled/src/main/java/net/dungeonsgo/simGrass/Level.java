package net.dungeonsgo.simGrass;

import java.text.DecimalFormat;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

public class Level {
   private static final DecimalFormat decimalFormat = new DecimalFormat("0");

   public Level() {
   }

   public static void updatePlayerLevel(Player player) {
      update(player);
   }

   public static void update(Player player) {
      NamespacedKey xpKey = new NamespacedKey(Main.getInstance(), "xp");
      NamespacedKey xpRequiredKey = new NamespacedKey(Main.getInstance(), "xp_required");
      NamespacedKey levelKey = new NamespacedKey(Main.getInstance(), "level");
      NamespacedKey levelColorKey = new NamespacedKey(Main.getInstance(), "level_color");
      PersistentDataContainer pdc = player.getPersistentDataContainer();
      double xp = (Double)pdc.getOrDefault(xpKey, PersistentDataType.DOUBLE, 0.0);
      double xpRequired = (Double)pdc.getOrDefault(xpRequiredKey, PersistentDataType.DOUBLE, 10.0);
      double level = (Double)pdc.getOrDefault(levelKey, PersistentDataType.DOUBLE, 1.0);

      while (xp >= xpRequired) {
         level++;
         xp -= xpRequired;
         xpRequired = level * 10.0;
         pdc.set(xpRequiredKey, PersistentDataType.DOUBLE, xpRequired);
         player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 0.7F, 2.0F);
         player.sendMessage(
            MiniMessage.miniMessage().deserialize("<light_purple><bold>LEVEL UP!</bold> <gray>You are now <light_purple>Level " + (int)level + "<gray>!")
         );
      }

      String levelColor;
      String levelSuffix;
      if (level >= 10000.0) {
         levelColor = "<yellow><obfuscated>|<reset><yellow><bold><underlined>";
         levelSuffix = "<yellow><obfuscated>|<reset>";
      } else if (level >= 9000.0) {
         levelColor = "<dark_red><bold>";
         levelSuffix = "";
      } else if (level >= 8000.0) {
         levelColor = "<red><bold>";
         levelSuffix = "";
      } else if (level >= 7000.0) {
         levelColor = "<aqua><bold>";
         levelSuffix = "";
      } else if (level >= 6000.0) {
         levelColor = "<light_purple><bold>";
         levelSuffix = "";
      } else if (level >= 5000.0) {
         levelColor = "<gold><bold>";
         levelSuffix = "";
      } else if (level >= 4000.0) {
         levelColor = "<dark_purple><bold>";
         levelSuffix = "";
      } else if (level >= 3000.0) {
         levelColor = "<blue><bold>";
         levelSuffix = "";
      } else if (level >= 2000.0) {
         levelColor = "<green><bold>";
         levelSuffix = "";
      } else if (level >= 1000.0) {
         levelColor = "<white><bold>";
         levelSuffix = "";
      } else if (level >= 900.0) {
         levelColor = "<dark_red>";
         levelSuffix = "";
      } else if (level >= 800.0) {
         levelColor = "<red>";
         levelSuffix = "";
      } else if (level >= 700.0) {
         levelColor = "<aqua>";
         levelSuffix = "";
      } else if (level >= 600.0) {
         levelColor = "<light_purple>";
         levelSuffix = "";
      } else if (level >= 500.0) {
         levelColor = "<gold>";
         levelSuffix = "";
      } else if (level >= 400.0) {
         levelColor = "<dark_purple>";
         levelSuffix = "";
      } else if (level >= 300.0) {
         levelColor = "<blue>";
         levelSuffix = "";
      } else if (level >= 200.0) {
         levelColor = "<green>";
         levelSuffix = "";
      } else if (level >= 100.0) {
         levelColor = "<white>";
         levelSuffix = "";
      } else {
         levelColor = "<gray>";
         levelSuffix = "";
      }

      pdc.set(levelKey, PersistentDataType.DOUBLE, level);
      pdc.set(xpKey, PersistentDataType.DOUBLE, xp);
      pdc.set(xpRequiredKey, PersistentDataType.DOUBLE, xpRequired);
      pdc.set(levelColorKey, PersistentDataType.STRING, levelColor);
      String levelString = levelColor + decimalFormat.format(level) + levelSuffix;
      pdc.set(new NamespacedKey(Main.getInstance(), "level_display"), PersistentDataType.STRING, levelString);
      player.setLevel((int)level);
      player.setExp((float)((float)xp / xpRequired));
   }
}
