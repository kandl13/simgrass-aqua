package net.dungeonsgo.simGrass.commands;

import java.util.ArrayList;
import java.util.List;
import net.dungeonsgo.simGrass.Main;
import net.dungeonsgo.simGrass.util.NumberFormatUtil;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.jetbrains.annotations.Nullable;

public class StatCommand implements CommandExecutor, TabCompleter {
   private static final List<String> DOUBLE_KEYS = List.of(
      "value",
      "break_cooldown",
      "luck",
      "rebirth",
      "grass",
      "multi",
      "cooldown_upgrade",
      "cooldown_cost",
      "value_upgrade",
      "value_cost",
      "bonus_multi",
      "bonus_multi_upgrade",
      "bonus_multi_cost",
      "grass_value_amount",
      "grass_value_amount_upgrade",
      "grass_value_amount_cost",
      "rebirth_multi",
      "rebirth_multi_upgrade",
      "rebirth_multi_cost",
      "xp",
      "xp_required",
      "level",
      "wood",
      "stone",
      "iron",
      "gold",
      "blacksmith_material_multi",
      "blacksmith_xp_multi",
      "blacksmith_luck_multi",
      "lifetime_grass",
      "lifetime_rebirth",
      "luck_upgrade",
      "luck_cost",
      "speed_boost_upgrade",
      "money_grass",
      "money_grass_multi",
      "money_grass_multi_cost",
      "money_grass_multi_upgrade",
      "portable_grass_multi",
      "portable_grass_multi_upgrade",
      "portable_grass_multi_cost",
      "portable_rebirth_multi",
      "portable_rebirth_multi_upgrade",
      "portable_rebirth_multi_cost",
      "credit",
      "grass_broken",
      "grass_broken_milestone",
      "grass_broken_required",
      "hours_played_milestone",
      "hours_played_required",
      "level_milestone",
      "level_required",
      "level_credits_given",
      "grass_pointer",
      "grass_pointer_upgrade",
      "grass_pointer_cost",
      "grass_granny",
      "grass_granny_upgrade",
      "grass_granny_cost",
      "grass_factory",
      "grass_factory_upgrade",
      "grass_factory_cost",
      "grass_temple",
      "grass_temple_upgrade",
      "grass_temple_cost",
      "infinite_grass_multi",
      "infinite_grass_multi_cost",
      "infinite_grass_multi_upgrade",
      "best_pet",
      "prestige",
      "grass_multi",
      "grass_multi_upgrade",
      "grass_multi_cost",
      "value_2_upgrade",
      "value_2_cost",
      "grass_luck_2_upgrade",
      "grass_luck_2_cost",
      "common_pets",
      "uncommon_pets",
      "rare_pets",
      "epic_pets",
      "legendary_pets",
      "mythic_pets",
      "divine_pets",
      "special_pets",
      "secret_pets",
      "souls",
      "soul_multi",
      "soul_multi_upgrade",
      "soul_multi_cost",
      "boss_luck",
      "boss_luck_upgrade",
      "boss_luck_cost",
      "common_loot_tokens",
      "uncommon_loot_tokens",
      "rare_loot_tokens",
      "epic_loot_tokens",
      "legendary_loot_tokens",
      "mythic_loot_tokens",
      "divine_loot_tokens",
      "special_loot_tokens",
      "secret_loot_tokens",
      "loot_box_grass_multi",
      "soul_rebirth_multi",
      "soul_rebirth_multi_upgrade",
      "soul_rebirth_multi_cost",
      "soul_grass_multi",
      "soul_grass_multi_upgrade",
      "soul_grass_multi_cost",
      "double_drop_chance",
      "double_drop_chance_upgrade",
      "double_drop_chance_cost",
      "pristine",
      "pristine_upgrade",
      "pristine_cost",
      "crimson_wood",
      "netherrack",
      "quartz",
      "netherite",
      "nether_blacksmith_souls_multi",
      "nether_blacksmith_luck_multi",
      "nether_blacksmith_material_multi",
      "nether_blacksmith_grass_multi",
      "nether_blacksmith_rebirth_multi",
      "best_weapon",
      "best_helmet",
      "best_chestplate",
      "best_leggings",
      "best_boots",
      "damage_multi",
      "damage_multi_upgrade",
      "damage_multi_cost",
      "2x_sell_price",
      "2x_sell_price_upgrade",
      "2x_sell_price_cost",
      "2x_mob_luck",
      "2x_mob_luck_upgrade",
      "2x_mob_luck_cost",
      "lifesteal",
      "lifesteal_upgrade",
      "lifesteal_cost",
      "infinite_grass_multi_2",
      "infinite_grass_multi_2_upgrade",
      "infinite_grass_multi_2_cost",
      "stick",
      "brick",
      "logs",
      "pebble",
      "rocks",
      "bolt",
      "hay",
      "cement",
      "factory_luck_multi",
      "factory_grass_multi",
      "factory_xp_multi",
      "factory_material_multi",
      "factory_luck_multi_upgrade",
      "factory_grass_multi_upgrade",
      "factory_xp_multi_upgrade",
      "factory_material_multi_upgrade"
   );
   private static final List<String> BOOLEAN_KEYS = List.of(
      "is_on_cooldown",
      "blacksmith_material_multi_1",
      "blacksmith_material_multi_2",
      "blacksmith_material_multi_3",
      "blacksmith_material_multi_4",
      "blacksmith_material_multi_5",
      "blacksmith_xp_multi_1",
      "blacksmith_xp_multi_2",
      "blacksmith_xp_multi_3",
      "blacksmith_luck_multi_1",
      "blacksmith_luck_multi_2",
      "blacksmith_luck_multi_3",
      "blacksmith_luck_multi_4",
      "blacksmith_buy_max",
      "blacksmith_2x_grass_multi_1",
      "blacksmith_2x_grass_rebirth_1",
      "double_souls_pass",
      "boss_luck_pass",
      "mob_luck_pass",
      "pet_strength_pass",
      "pet_luck_pass",
      "tree_2x_money_grass",
      "tree_2x_auto_money_grass",
      "tree_1_percent_grass_per_min",
      "tree_3x_money_grass",
      "tree_10x_manual_money_grass",
      "tree_3x_auto_money_grass",
      "tree_2x_rebirth_multiplier",
      "tree_2x_rebirth_effect",
      "tree_2x_xp_2",
      "tree_2x_xp_1",
      "tree_5x_level_effect",
      "tree_3x_rebirth_multiplier",
      "tree_5x_rebirth_multiplier",
      "tree_10x_luck",
      "tree_prestige",
      "tree_2x_souls_1",
      "tree_2x_boss_luck",
      "tree_2x_grass_multi_1",
      "tree_2x_rebirth",
      "tree_2x_grass_multi_2",
      "tree_1.25x_xp",
      "tree_2x_souls_2",
      "tree_prestige_2",
      "nether_blacksmith_rebirth_multi_1",
      "nether_blacksmith_rebirth_multi_2",
      "nether_blacksmith_grass_multi_1",
      "nether_blacksmith_grass_multi_2",
      "nether_blacksmith_material_multi_1",
      "nether_blacksmith_material_multi_2",
      "nether_blacksmith_material_multi_3",
      "nether_blacksmith_material_multi_4",
      "nether_blacksmith_material_multi_5",
      "nether_blacksmith_luck_multi_1",
      "nether_blacksmith_luck_multi_2",
      "nether_blacksmith_luck_multi_3",
      "nether_blacksmith_luck_multi_4",
      "nether_blacksmith_luck_multi_5",
      "nether_blacksmith_souls_multi_1",
      "nether_blacksmith_souls_multi_2",
      "nether_blacksmith_souls_multi_3",
      "nether_blacksmith_souls_multi_4",
      "nether_blacksmith_souls_multi_5"
   );
   private static final List<String> STRING_KEYS = List.of(
      "tree_10x_luck_display",
      "tree_prestige_display",
      "tree_2x_money_grass_display",
      "tree_2x_auto_money_grass_display",
      "tree_1_percent_grass_per_min_display",
      "tree_3x_money_grass_display",
      "tree_10x_manual_money_grass_display",
      "tree_3x_auto_money_grass_display",
      "tree_2x_rebirth_multiplier_display",
      "tree_2x_rebirth_effect_display",
      "tree_2x_xp_2_display",
      "tree_2x_xp_1_display",
      "tree_5x_level_effect_display",
      "tree_3x_rebirth_multiplier_display",
      "tree_5x_rebirth_multiplier_display",
      "tree_2x_souls_1_display",
      "tree_2x_boss_luck_display",
      "tree_2x_grass_multi_1_display",
      "tree_2x_rebirth_display",
      "tree_2x_grass_multi_2_display",
      "tree_1.25x_xp_display",
      "tree_2x_souls_2_display",
      "tree_prestige_2_display"
   );

   public StatCommand() {
   }

   public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
      if (args.length < 2) {
         return false;
      } else {
         Player player = Bukkit.getPlayer(args[0]);
         if (player != null && player.isOnline()) {
            String action = args[1].toLowerCase();
            if (action.equals("reset")) {
               for (String key : DOUBLE_KEYS) {
                  player.getPersistentDataContainer().remove(new NamespacedKey(Main.getInstance(), key));
               }

               for (String key : BOOLEAN_KEYS) {
                  player.getPersistentDataContainer().remove(new NamespacedKey(Main.getInstance(), key));
               }

               for (String key : STRING_KEYS) {
                  player.getPersistentDataContainer().remove(new NamespacedKey(Main.getInstance(), key));
               }

               player.kick(MiniMessage.miniMessage().deserialize("<red>You have been wiped! Rejoin."));
               return true;
            } else if (action.equals("get")) {
               if (args.length != 3) {
                  sender.sendMessage(MiniMessage.miniMessage().deserialize("<red>Usage: /stat <player> get <key>"));
                  return true;
               } else {
                  String keyName = args[2];
                  NamespacedKey key = new NamespacedKey(Main.getInstance(), keyName);
                  PersistentDataContainer pdc = player.getPersistentDataContainer();
                  if (DOUBLE_KEYS.contains(keyName)) {
                     double val = (Double)pdc.getOrDefault(key, PersistentDataType.DOUBLE, 0.0);
                     sender.sendMessage(
                        MiniMessage.miniMessage().deserialize("<green>" + keyName + " for " + player.getName() + ": " + NumberFormatUtil.format(val))
                     );
                  } else if (BOOLEAN_KEYS.contains(keyName)) {
                     boolean val = (Boolean)pdc.getOrDefault(key, PersistentDataType.BOOLEAN, false);
                     sender.sendMessage(MiniMessage.miniMessage().deserialize("<green>" + keyName + " for " + player.getName() + ": " + val));
                  } else if (STRING_KEYS.contains(keyName)) {
                     String val = (String)pdc.getOrDefault(key, PersistentDataType.STRING, "N/A");
                     sender.sendMessage(MiniMessage.miniMessage().deserialize("<green>" + keyName + " for " + player.getName() + ": " + val));
                  } else {
                     sender.sendMessage(MiniMessage.miniMessage().deserialize("<red>Unknown key."));
                  }

                  return true;
               }
            } else if (args.length != 4) {
               return false;
            } else {
               String keyName = args[2];
               String valueArg = args[3];
               NamespacedKey key = new NamespacedKey(Main.getInstance(), keyName);
               if (DOUBLE_KEYS.contains(keyName)) {
                  double current = (Double)player.getPersistentDataContainer().getOrDefault(key, PersistentDataType.DOUBLE, 0.0);
                  double amount = NumberFormatUtil.parse(valueArg);
                  if (action.equals("add")) {
                     double newVal = current + amount;
                     player.getPersistentDataContainer().set(key, PersistentDataType.DOUBLE, newVal);
                     sender.sendMessage(
                        MiniMessage.miniMessage()
                           .deserialize("<green>Added " + NumberFormatUtil.format(amount) + " to " + keyName + ". New: " + NumberFormatUtil.format(newVal))
                     );
                     return true;
                  }

                  if (action.equals("remove")) {
                     double newVal = current - amount;
                     player.getPersistentDataContainer().set(key, PersistentDataType.DOUBLE, newVal);
                     sender.sendMessage(
                        MiniMessage.miniMessage()
                           .deserialize("<green>Removed " + NumberFormatUtil.format(amount) + " from " + keyName + ". New: " + NumberFormatUtil.format(newVal))
                     );
                     return true;
                  }

                  if (action.equals("set")) {
                     player.getPersistentDataContainer().set(key, PersistentDataType.DOUBLE, amount);
                     sender.sendMessage(MiniMessage.miniMessage().deserialize("<green>Set " + keyName + " to " + NumberFormatUtil.format(amount)));
                     return true;
                  }
               }

               if (BOOLEAN_KEYS.contains(keyName)) {
                  if (action.equals("set")) {
                     boolean boolVal = Boolean.parseBoolean(valueArg);
                     player.getPersistentDataContainer().set(key, PersistentDataType.BOOLEAN, boolVal);
                     sender.sendMessage(MiniMessage.miniMessage().deserialize("<green>Set " + keyName + " to " + boolVal));
                     return true;
                  }

                  if (action.equals("add")) {
                     player.getPersistentDataContainer().set(key, PersistentDataType.BOOLEAN, true);
                     sender.sendMessage(MiniMessage.miniMessage().deserialize("<green>Enabled " + keyName));
                     return true;
                  }

                  if (action.equals("remove")) {
                     player.getPersistentDataContainer().set(key, PersistentDataType.BOOLEAN, false);
                     sender.sendMessage(MiniMessage.miniMessage().deserialize("<green>Disabled " + keyName));
                     return true;
                  }
               }

               if (!STRING_KEYS.contains(keyName)) {
                  sender.sendMessage(MiniMessage.miniMessage().deserialize("<red>Unknown key type."));
                  return true;
               } else if (action.equals("set")) {
                  player.getPersistentDataContainer().set(key, PersistentDataType.STRING, valueArg);
                  sender.sendMessage(MiniMessage.miniMessage().deserialize("<green>Set " + keyName + " to '" + valueArg + "'"));
                  return true;
               } else {
                  sender.sendMessage(MiniMessage.miniMessage().deserialize("<red>Use SET for text values."));
                  return true;
               }
            }
         } else {
            sender.sendMessage(MiniMessage.miniMessage().deserialize("<red>Player not found."));
            return true;
         }
      }
   }

   @Nullable
   public List<String> onTabComplete(CommandSender commandSender, Command command, String s, String[] strings) {
      if (strings.length == 1) {
         return null;
      } else if (strings.length == 2) {
         return List.of("reset", "set", "get", "add", "remove");
      } else {
         List<String> allKeys = new ArrayList<>();
         allKeys.addAll(DOUBLE_KEYS);
         allKeys.addAll(BOOLEAN_KEYS);
         allKeys.addAll(STRING_KEYS);
         return strings.length == 3 ? allKeys : List.of();
      }
   }
}
