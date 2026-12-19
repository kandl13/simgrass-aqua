package net.dungeonsgo.simGrass;

import java.text.DecimalFormat;
import me.clip.placeholderapi.PlaceholderAPI;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import net.dungeonsgo.simGrass.util.NumberFormatUtil;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataType;
import org.jetbrains.annotations.NotNull;

public class PapiExpansion extends PlaceholderExpansion {
   public PapiExpansion() {
   }

   @NotNull
   public String getAuthor() {
      return "AquaTB";
   }

   @NotNull
   public String getIdentifier() {
      return "sg";
   }

   @NotNull
   public String getVersion() {
      return "1.0.0";
   }

   public String onRequest(OfflinePlayer player, @NotNull String params) {
      if (params.equalsIgnoreCase("grass")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "grass"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("grass_number")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "grass"), PersistentDataType.DOUBLE);
         return value.toString();
      } else if (params.equalsIgnoreCase("luck")) {
         double rankMulti = getRankMulti(player);
         double luck = (Double)player.getPersistentDataContainer().getOrDefault(new NamespacedKey(Main.getInstance(), "luck"), PersistentDataType.DOUBLE, 1.0);
         double value = luck
            * (Double)player.getPersistentDataContainer()
               .getOrDefault(new NamespacedKey(Main.getInstance(), "blacksmith_luck_multi"), PersistentDataType.DOUBLE, 1.0)
            * (Double)player.getPersistentDataContainer()
               .getOrDefault(new NamespacedKey(Main.getInstance(), "nether_blacksmith_luck_multi"), PersistentDataType.DOUBLE, 1.0)
            * (
               player.getPersistentDataContainer().getOrDefault(new NamespacedKey(Main.getInstance(), "tree_10x_luck"), PersistentDataType.BOOLEAN, false)
                  ? 10
                  : 1
            )
            * (Double)player.getPersistentDataContainer()
               .getOrDefault(new NamespacedKey(Main.getInstance(), "factory_luck_multi"), PersistentDataType.DOUBLE, 1.0)
            * rankMulti;
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("luck_upgrade")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "luck_upgrade"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("luck_cost")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "luck_cost"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("rebirth")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "rebirth"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("rebirth_number")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "rebirth"), PersistentDataType.DOUBLE);
         return value.toString();
      } else if (params.equalsIgnoreCase("multi")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "multi"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("cooldown_upgrade")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "cooldown_upgrade"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("cooldown")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "break_cooldown"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value * 50.0 / 1000.0);
      } else if (params.equalsIgnoreCase("cooldown_cost")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "cooldown_cost"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("value_upgrade")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "value_upgrade"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("value")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "value"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("value_cost")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "value_cost"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("bonus_multi")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "bonus_multi"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("bonus_multi_upgrade")) {
         Double value = (Double)player.getPersistentDataContainer()
            .get(new NamespacedKey(Main.getInstance(), "bonus_multi_upgrade"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("bonus_multi_cost")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "bonus_multi_cost"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("rebirth_multi")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "rebirth_multi"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("rebirth_multi_upgrade")) {
         Double value = (Double)player.getPersistentDataContainer()
            .get(new NamespacedKey(Main.getInstance(), "rebirth_multi_upgrade"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("rebirth_multi_cost")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "rebirth_multi_cost"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("grass_value_amount")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "grass_value_amount"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("grass_value_amount_upgrade")) {
         Double value = (Double)player.getPersistentDataContainer()
            .get(new NamespacedKey(Main.getInstance(), "grass_value_amount_upgrade"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("grass_value_amount_cost")) {
         Double value = (Double)player.getPersistentDataContainer()
            .get(new NamespacedKey(Main.getInstance(), "grass_value_amount_cost"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("level")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "level"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("level_number")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "level"), PersistentDataType.DOUBLE);
         return value.toString();
      } else if (params.equalsIgnoreCase("xp")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "xp"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("xp_required")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "xp_required"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("wood")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "wood"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("stone")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "stone"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("iron")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "iron"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("gold")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "gold"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("crimson_wood")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "crimson_wood"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("netherrack")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "netherrack"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("quartz")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "quartz"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("netherite")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "netherite"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("lifetime_grass")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "lifetime_grass"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("lifetime_grass_number")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "lifetime_grass"), PersistentDataType.DOUBLE);
         value = value + 1.0;
         return Math.log10(value) + "";
      } else if (params.equalsIgnoreCase("lifetime_rebirth")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "lifetime_rebirth"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("lifetime_rebirth_number")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "lifetime_rebirth"), PersistentDataType.DOUBLE);
         value = value + 1.0;
         return Math.log10(value) + "";
      } else if (params.equalsIgnoreCase("speed_boost_upgrade")) {
         Double value = (Double)player.getPersistentDataContainer()
            .get(new NamespacedKey(Main.getInstance(), "speed_boost_upgrade"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("level_color")) {
         return (String)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "level_color"), PersistentDataType.STRING);
      } else if (params.equalsIgnoreCase("level_color_legacy")) {
         String value = (String)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "level_color"), PersistentDataType.STRING);
         value = value.replace("<black>", "&0");
         value = value.replace("<dark_blue>", "&1");
         value = value.replace("<dark_green>", "&2");
         value = value.replace("<dark_aqua>", "&3");
         value = value.replace("<dark_red>", "&4");
         value = value.replace("<dark_purple>", "&5");
         value = value.replace("<gold>", "&6");
         value = value.replace("<gray>", "&7");
         value = value.replace("<dark_gray>", "&8");
         value = value.replace("<blue>", "&9");
         value = value.replace("<green>", "&a");
         value = value.replace("<aqua>", "&b");
         value = value.replace("<red>", "&c");
         value = value.replace("<light_purple>", "&d");
         value = value.replace("<yellow>", "&e");
         value = value.replace("<white>", "&f");
         value = value.replace("<reset>", "&r");
         value = value.replace("<obfuscated>", "&k");
         value = value.replace("<bold>", "&l");
         value = value.replace("<strikethrough>", "&m");
         value = value.replace("<underlined>", "&n");
         return value.replace("<italic>", "&o");
      } else if (params.equalsIgnoreCase("money_grass")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "money_grass"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("money_grass_multi")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "money_grass_multi"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("money_grass_multi_upgrade")) {
         Double value = (Double)player.getPersistentDataContainer()
            .get(new NamespacedKey(Main.getInstance(), "money_grass_multi_upgrade"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("money_grass_multi_cost")) {
         Double value = (Double)player.getPersistentDataContainer()
            .get(new NamespacedKey(Main.getInstance(), "money_grass_multi_cost"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("money_grass_gained")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "money_grass_multi"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("portable_grass_multi")) {
         Double value = (Double)player.getPersistentDataContainer()
            .get(new NamespacedKey(Main.getInstance(), "portable_grass_multi"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("portable_grass_multi_upgrade")) {
         Double value = (Double)player.getPersistentDataContainer()
            .get(new NamespacedKey(Main.getInstance(), "portable_grass_multi_upgrade"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("portable_grass_multi_cost")) {
         Double value = (Double)player.getPersistentDataContainer()
            .get(new NamespacedKey(Main.getInstance(), "portable_grass_multi_cost"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("portable_rebirth_multi")) {
         Double value = (Double)player.getPersistentDataContainer()
            .get(new NamespacedKey(Main.getInstance(), "portable_rebirth_multi"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("portable_rebirth_multi_upgrade")) {
         Double value = (Double)player.getPersistentDataContainer()
            .get(new NamespacedKey(Main.getInstance(), "portable_rebirth_multi_upgrade"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("portable_rebirth_multi_cost")) {
         Double value = (Double)player.getPersistentDataContainer()
            .get(new NamespacedKey(Main.getInstance(), "portable_rebirth_multi_cost"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("credit")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "credit"), PersistentDataType.DOUBLE);
         DecimalFormat df = new DecimalFormat("0");
         return df.format(value);
      } else if (params.equalsIgnoreCase("grass_pointer")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "grass_pointer"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("grass_pointer_upgrade")) {
         Double value = (Double)player.getPersistentDataContainer()
            .get(new NamespacedKey(Main.getInstance(), "grass_pointer_upgrade"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("grass_pointer_cost")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "grass_pointer_cost"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("grass_granny")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "grass_granny"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("grass_granny_upgrade")) {
         Double value = (Double)player.getPersistentDataContainer()
            .get(new NamespacedKey(Main.getInstance(), "grass_granny_upgrade"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("grass_granny_cost")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "grass_granny_cost"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("grass_factory")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "grass_factory"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("grass_factory_upgrade")) {
         Double value = (Double)player.getPersistentDataContainer()
            .get(new NamespacedKey(Main.getInstance(), "grass_factory_upgrade"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("grass_factory_cost")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "grass_factory_cost"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("grass_temple")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "grass_temple"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("grass_temple_upgrade")) {
         Double value = (Double)player.getPersistentDataContainer()
            .get(new NamespacedKey(Main.getInstance(), "grass_temple_upgrade"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("grass_temple_cost")) {
         Double value = (Double)player.getPersistentDataContainer().get(new NamespacedKey(Main.getInstance(), "grass_temple_cost"), PersistentDataType.DOUBLE);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("tree_2x_money_grass_display")) {
         return (String)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "tree_2x_money_grass_display"), PersistentDataType.STRING, "&cNot Purchased");
      } else if (params.equalsIgnoreCase("tree_2x_auto_money_grass_display")) {
         return (String)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "tree_2x_auto_money_grass_display"), PersistentDataType.STRING, "&cNot Purchased");
      } else if (params.equalsIgnoreCase("tree_1_percent_grass_per_min_display")) {
         return (String)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "tree_1_percent_grass_per_min_display"), PersistentDataType.STRING, "&cNot Purchased");
      } else if (params.equalsIgnoreCase("tree_3x_money_grass_display")) {
         return (String)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "tree_3x_money_grass_display"), PersistentDataType.STRING, "&cNot Purchased");
      } else if (params.equalsIgnoreCase("tree_10x_manual_money_grass_display")) {
         return (String)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "tree_10x_manual_money_grass_display"), PersistentDataType.STRING, "&cNot Purchased");
      } else if (params.equalsIgnoreCase("tree_3x_auto_money_grass_display")) {
         return (String)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "tree_3x_auto_money_grass_display"), PersistentDataType.STRING, "&cNot Purchased");
      } else if (params.equalsIgnoreCase("tree_2x_rebirth_multiplier_display")) {
         return (String)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "tree_2x_rebirth_multiplier_display"), PersistentDataType.STRING, "&cNot Purchased");
      } else if (params.equalsIgnoreCase("tree_2x_rebirth_effect_display")) {
         return (String)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "tree_2x_rebirth_effect_display"), PersistentDataType.STRING, "&cNot Purchased");
      } else if (params.equalsIgnoreCase("tree_2x_xp_2_display")) {
         return (String)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "tree_2x_xp_2_display"), PersistentDataType.STRING, "&cNot Purchased");
      } else if (params.equalsIgnoreCase("tree_2x_xp_1_display")) {
         return (String)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "tree_2x_xp_1_display"), PersistentDataType.STRING, "&cNot Purchased");
      } else if (params.equalsIgnoreCase("tree_5x_level_effect_display")) {
         return (String)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "tree_5x_level_effect_display"), PersistentDataType.STRING, "&cNot Purchased");
      } else if (params.equalsIgnoreCase("tree_3x_rebirth_multiplier_display")) {
         return (String)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "tree_3x_rebirth_multiplier_display"), PersistentDataType.STRING, "&cNot Purchased");
      } else if (params.equalsIgnoreCase("tree_5x_rebirth_multiplier_display")) {
         return (String)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "tree_5x_rebirth_multiplier_display"), PersistentDataType.STRING, "&cNot Purchased");
      } else if (params.equalsIgnoreCase("tree_10x_luck_display")) {
         return (String)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "tree_10x_luck_display"), PersistentDataType.STRING, "&cNot Purchased");
      } else if (params.equalsIgnoreCase("tree_prestige_display")) {
         return (String)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "tree_prestige_display"), PersistentDataType.STRING, "&cNot Purchased");
      } else if (params.equalsIgnoreCase("level_display")) {
         return (String)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "level_display"), PersistentDataType.STRING, "<dark_gray>[<gray>-<dark_gray>]");
      } else if (params.equalsIgnoreCase("legacy_level_display")) {
         String value = (String)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "level_display"), PersistentDataType.STRING, "<dark_gray>[<gray>-<dark_gray>]");
         value = value.replace("<black>", "&0");
         value = value.replace("<dark_blue>", "&1");
         value = value.replace("<dark_green>", "&2");
         value = value.replace("<dark_aqua>", "&3");
         value = value.replace("<dark_red>", "&4");
         value = value.replace("<dark_purple>", "&5");
         value = value.replace("<gold>", "&6");
         value = value.replace("<gray>", "&7");
         value = value.replace("<dark_gray>", "&8");
         value = value.replace("<blue>", "&9");
         value = value.replace("<green>", "&a");
         value = value.replace("<aqua>", "&b");
         value = value.replace("<red>", "&c");
         value = value.replace("<light_purple>", "&d");
         value = value.replace("<yellow>", "&e");
         value = value.replace("<white>", "&f");
         value = value.replace("<reset>", "&r");
         value = value.replace("<obfuscated>", "&k");
         value = value.replace("<bold>", "&l");
         value = value.replace("<strikethrough>", "&m");
         value = value.replace("<underlined>", "&n");
         return value.replace("<italic>", "&o");
      } else if (params.equalsIgnoreCase("infinite_grass_multi")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "infinite_grass_multi"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("infinite_grass_multi_upgrade")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "infinite_grass_multi_upgrade"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("infinite_grass_multi_cost")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "infinite_grass_multi_cost"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("peak_players")) {
         Main.getInstance().reloadConfig();
         return Main.getInstance().getConfig().getString("peak_players");
      } else if (params.equalsIgnoreCase("prestige_display_legacy")) {
         double prestige = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "prestige"), PersistentDataType.DOUBLE, 0.0);
         String value;
         if (prestige == 0.0) {
            value = "";
         } else if (prestige == 1.0) {
            value = "&f&lI&7-";
         } else if (prestige == 2.0) {
            value = "&f&lII&7-";
         } else if (prestige == 3.0) {
            value = "&f&lIII&7-";
         } else if (prestige == 4.0) {
            value = "&f&lIV&7-";
         } else if (prestige == 5.0) {
            value = "&f&lV&7-";
         } else if (prestige == 6.0) {
            value = "&f&lVI&7-";
         } else if (prestige == 7.0) {
            value = "&f&lVII&7-";
         } else if (prestige == 8.0) {
            value = "&f&lVIII&7-";
         } else if (prestige == 9.0) {
            value = "&f&lIX&7-";
         } else if (prestige == 10.0) {
            value = "&f&lX&7-";
         } else {
            value = "&cERROR";
         }

         return value;
      } else if (params.equalsIgnoreCase("prestige_display_no_color")) {
         double prestige = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "prestige"), PersistentDataType.DOUBLE, 0.0);
         String value;
         if (prestige == 0.0) {
            value = "";
         } else if (prestige == 1.0) {
            value = "I-";
         } else if (prestige == 2.0) {
            value = "II-";
         } else if (prestige == 3.0) {
            value = "III-";
         } else if (prestige == 4.0) {
            value = "IV-";
         } else if (prestige == 5.0) {
            value = "V-";
         } else if (prestige == 6.0) {
            value = "VI-";
         } else if (prestige == 7.0) {
            value = "VII-";
         } else if (prestige == 8.0) {
            value = "VIII-";
         } else if (prestige == 9.0) {
            value = "IX-";
         } else if (prestige == 10.0) {
            value = "X-";
         } else {
            value = "&cERROR";
         }

         return value;
      } else if (params.equalsIgnoreCase("prestige_number")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "prestige"), PersistentDataType.DOUBLE, 0.0);
         return String.valueOf(value);
      } else if (params.equalsIgnoreCase("grass_multi")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "grass_multi"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("grass_multi_upgrade")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "grass_multi_upgrade"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("grass_multi_cost")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "grass_multi_cost"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("grass_value_2_upgrade")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "value_2_upgrade"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("grass_value_2_cost")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "value_2_cost"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("grass_luck_2_upgrade")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "grass_luck_2_upgrade"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("grass_luck_2_cost")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "grass_luck_2_cost"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("value_2")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "value_2"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("souls")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "souls"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("soul_multi")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "soul_multi"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("soul_multi_upgrade")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "soul_multi_upgrade"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("soul_multi_cost")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "soul_multi_cost"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("common_loot_tokens")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "common_loot_tokens"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("uncommon_loot_tokens")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "uncommon_loot_tokens"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("rare_loot_tokens")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "rare_loot_tokens"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("epic_loot_tokens")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "epic_loot_tokens"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("legendary_loot_tokens")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "legendary_loot_tokens"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("mythic_loot_tokens")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "mythic_loot_tokens"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("divine_loot_tokens")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "divine_loot_tokens"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("special_loot_tokens")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "special_loot_tokens"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("secret_loot_tokens")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "secret_loot_tokens"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("boss_luck")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "boss_luck"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("boss_luck_upgrade")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "boss_luck_upgrade"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("boss_luck_cost")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "boss_luck_cost"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("lb_grass_multi")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "loot_box_grass_multi"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("soul_grass_multi")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "soul_grass_multi"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("soul_grass_multi_upgrade")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "soul_grass_multi_upgrade"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("soul_grass_multi_cost")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "soul_grass_multi_cost"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("soul_rebirth_multi")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "soul_rebirth_multi"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("soul_rebirth_multi_upgrade")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "soul_rebirth_multi_upgrade"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("soul_rebirth_multi_cost")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "soul_rebirth_multi_cost"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.matches("lb_rebirth_[1-9]|lb_rebirth_10")) {
         String place = params.split("_")[2];
         String ajlRawValue = "%ajlb_lb_sg_lifetime_rebirth_number_" + place + "_alltime_name%";
         String rawValue = PlaceholderAPI.setPlaceholders(player, ajlRawValue);
         OfflinePlayer player1 = Bukkit.getOfflinePlayer(rawValue);
         double value = (Double)player1.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "lifetime_rebirth"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.matches("lb_grass_[1-9]|lb_grass_10")) {
         String place = params.split("_")[2];
         String ajlRawValue = "%ajlb_lb_sg_lifetime_grass_number_" + place + "_alltime_name%";
         String rawValue = PlaceholderAPI.setPlaceholders(player, ajlRawValue);
         OfflinePlayer player1 = Bukkit.getOfflinePlayer(rawValue);
         double value = (Double)player1.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "lifetime_grass"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("double_drop_chance")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "double_drop_chance"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("double_drop_chance_upgrade")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "double_drop_chance_upgrade"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("double_drop_chance_cost")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "double_drop_chance_cost"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("pristine")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "pristine"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("pristine_upgrade")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "pristine_upgrade"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("pristine_cost")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "pristine_cost"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("tree_2x_souls_1_display")) {
         return (String)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "tree_2x_souls_1_display"), PersistentDataType.STRING, "&cNot Purchased");
      } else if (params.equalsIgnoreCase("tree_2x_souls_2_display")) {
         return (String)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "tree_2x_souls_2_display"), PersistentDataType.STRING, "&cNot Purchased");
      } else if (params.equalsIgnoreCase("tree_2x_boss_luck_display")) {
         return (String)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "tree_2x_boss_luck_display"), PersistentDataType.STRING, "&cNot Purchased");
      } else if (params.equalsIgnoreCase("tree_2x_grass_multi_1_display")) {
         return (String)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "tree_2x_grass_multi_1_display"), PersistentDataType.STRING, "&cNot Purchased");
      } else if (params.equalsIgnoreCase("tree_2x_grass_multi_2_display")) {
         return (String)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "tree_2x_grass_multi_2_display"), PersistentDataType.STRING, "&cNot Purchased");
      } else if (params.equalsIgnoreCase("tree_1.25x_xp_display")) {
         return (String)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "tree_1.25x_xp_display"), PersistentDataType.STRING, "&cNot Purchased");
      } else if (params.equalsIgnoreCase("tree_prestige_2_display")) {
         return (String)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "tree_prestige_2_display"), PersistentDataType.STRING, "&cNot Purchased");
      } else if (params.equalsIgnoreCase("tree_2x_rebirth_display")) {
         return (String)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "tree_2x_rebirth_display"), PersistentDataType.STRING, "&cNot Purchased");
      } else if (params.equalsIgnoreCase("group_name_caps")) {
         return PlaceholderAPI.setPlaceholders(player, "%luckperms_primary_group_name%").toUpperCase();
      } else if (params.equalsIgnoreCase("damage_multi")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "damage_multi"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("damage_multi_upgrade")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "damage_multi_upgrade"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("damage_multi_cost")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "damage_multi_cost"), PersistentDataType.DOUBLE, NumberFormatUtil.parse("10M"));
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("2x_sell_price")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "2x_sell_price"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("2x_sell_price_upgrade")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "2x_sell_price_upgrade"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("2x_sell_price_cost")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "2x_sell_price_cost"), PersistentDataType.DOUBLE, NumberFormatUtil.parse("5B"));
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("2x_mob_luck")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "2x_mob_luck"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("2x_mob_luck_upgrade")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "2x_mob_luck_upgrade"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("2x_mob_luck_cost")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "2x_mob_luck_cost"), PersistentDataType.DOUBLE, NumberFormatUtil.parse("10B"));
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("lifesteal")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "lifesteal"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("lifesteal_upgrade")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "lifesteal_upgrade"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("lifesteal_cost")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "lifesteal_cost"), PersistentDataType.DOUBLE, NumberFormatUtil.parse("5B"));
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("infinite_grass_multi_2")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "infinite_grass_multi_2"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("infinite_grass_multi_2_upgrade")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "infinite_grass_multi_2_upgrade"), PersistentDataType.DOUBLE, 0.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("infinite_grass_multi_2_cost")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "infinite_grass_multi_2_cost"), PersistentDataType.DOUBLE, NumberFormatUtil.parse("5B"));
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("stick")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "stick"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("brick")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "brick"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("logs")) {
         double value = (Double)player.getPersistentDataContainer().getOrDefault(new NamespacedKey(Main.getInstance(), "logs"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("pebble")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "pebble"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("rocks")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "rocks"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("bolt")) {
         double value = (Double)player.getPersistentDataContainer().getOrDefault(new NamespacedKey(Main.getInstance(), "bolt"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("hay")) {
         double value = (Double)player.getPersistentDataContainer().getOrDefault(new NamespacedKey(Main.getInstance(), "hay"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else if (params.equalsIgnoreCase("cement")) {
         double value = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "cement"), PersistentDataType.DOUBLE, 1.0);
         return NumberFormatUtil.format(value);
      } else {
         return "SimGrass - Value not set!";
      }
   }

   private static double getRankMulti(OfflinePlayer player) {
      double rankMulti = 1.0;
      if (player.isOnline()) {
         Player onlinePlayer = (Player)player;
         if (onlinePlayer.hasPermission("sg.rank.vip")) {
            rankMulti = 2.0;
         }

         if (onlinePlayer.hasPermission("sg.rank.mvp")) {
            rankMulti = 3.0;
         }

         if (onlinePlayer.hasPermission("sg.rank.svp")) {
            rankMulti = 4.0;
         }

         if (onlinePlayer.hasPermission("sg.rank.legend")) {
            rankMulti = 5.0;
         }

         if (onlinePlayer.hasPermission("sg.rank.mystic")) {
            rankMulti = 6.0;
         }

         if (onlinePlayer.hasPermission("sg.rank.godly")) {
            rankMulti = 8.0;
         }
      }

      return rankMulti;
   }
}
