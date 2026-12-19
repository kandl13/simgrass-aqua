package net.dungeonsgo.simGrass;

import java.util.HashMap;
import net.dungeonsgo.simGrass.util.ColorUtils;
import net.dungeonsgo.simGrass.util.NumberFormatUtil;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.model.user.User;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.Statistic;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;

public class JoinLeave implements Listener {
   private static final HashMap<Player, ItemDisplay> petsMap = new HashMap<>();

   public JoinLeave() {
   }

   @EventHandler
   public void playerJoinEvent(PlayerJoinEvent event) {
      Player player = event.getPlayer();
      if (player.hasPlayedBefore()) {
         event.joinMessage(generateJoinLeaveMessage(player, "<dark_gray>[<green>+<dark_gray>] "));
      } else {
         event.joinMessage(generateJoinLeaveMessage(player, "<dark_gray>[<gold>+<dark_gray>] "));
         Location spawn = new Location(Main.getInstance().getServer().getWorld("world"), 0.5, 0.0, 0.5, 0.0F, 0.0F);
         player.teleport(spawn);
      }

      player.getAttribute(Attribute.ATTACK_SPEED).setBaseValue(100.0);
      setStatsOnJoin(player);
      double speed = (Double)event.getPlayer()
         .getPersistentDataContainer()
         .getOrDefault(new NamespacedKey(Main.getInstance(), "speed_boost_upgrade"), PersistentDataType.DOUBLE, 0.0);
      if (speed == 1.0) {
         player.getAttribute(Attribute.MOVEMENT_SPEED).setBaseValue(0.2);
      }

      AutoMoneyGrass.giveMoneyGrass(player);
      if (Main.getInstance().getConfig().getInt("peak_players") < Bukkit.getOnlinePlayers().size()) {
         Main.getInstance().getConfig().set("peak_players", Bukkit.getOnlinePlayers().size());
         Main.getInstance().saveConfig();
      }

      player.getPersistentDataContainer().set(new NamespacedKey(Main.getInstance(), "is_in_combat"), PersistentDataType.BOOLEAN, false);
      ItemDisplay pet = (ItemDisplay)player.getWorld().spawn(player.getLocation(), ItemDisplay.class);
      petsMap.put(player, pet);
   }

   @EventHandler
   public void onPlayerQuit(PlayerQuitEvent event) {
      Player player = event.getPlayer();
      event.quitMessage(generateJoinLeaveMessage(player, "<dark_gray>[<red>-<dark_gray>] "));
      NamespacedKey isOnCooldownKey = new NamespacedKey(Main.getInstance(), "is_on_cooldown");
      player.getPersistentDataContainer().set(isOnCooldownKey, PersistentDataType.BOOLEAN, false);
      if (Main.getInstance().getConfig().getInt("peak_players") < Bukkit.getOnlinePlayers().size()) {
         Main.getInstance().getConfig().set("peak_players", Bukkit.getOnlinePlayers().size());
         Main.getInstance().saveConfig();
      }

      if (petsMap.containsKey(player)) {
         petsMap.remove(player).remove();
      }
   }

   public static void spawnAllPets() {
      for (Player player : Bukkit.getOnlinePlayers()) {
         ItemDisplay pet = (ItemDisplay)player.getWorld().spawn(player.getLocation(), ItemDisplay.class);
         pet.addScoreboardTag("pet");
         petsMap.put(player, pet);
      }
   }

   public static ItemDisplay getPet(Player player) {
      return petsMap.get(player);
   }

   public static void setPetItem(Player player, ItemStack itemStack) {
      ItemDisplay pet = getPet(player);
      pet.setItemStack(itemStack);
   }

   public static void killAllPets() {
      for (Player player : new HashMap<>(petsMap).keySet()) {
         getPet(player).remove();
         petsMap.remove(player);
      }
   }

   public static HashMap<Player, ItemDisplay> getPetMap() {
      return petsMap;
   }

   private static Component generateJoinLeaveMessage(Player player, String msgPrefix) {
      MiniMessage miniMessage = MiniMessage.miniMessage();
      User user = LuckPermsProvider.get().getUserManager().getUser(player.getUniqueId());

      assert user != null;

      String prefix = ColorUtils.legacyToMiniMessage(user.getCachedData().getMetaData().getPrefix());
      return miniMessage.deserialize(msgPrefix + prefix + player.getName());
   }

   public static void setStatsOnJoin(Player player) {
      joinStatsHelper(player, "grass", 0.0);
      joinStatsHelper(player, "lifetime_grass", 0.0);
      joinStatsHelper(player, "multi", 1.0);
      joinStatsHelper(player, "value", 1.0);
      joinStatsHelper(player, "value_upgrade", 0.0);
      joinStatsHelper(player, "value_cost", 1.0);
      joinStatsHelper(player, "break_cooldown", 20.0);
      joinStatsHelper(player, "cooldown_upgrade", 0.0);
      joinStatsHelper(player, "cooldown_cost", 25.0);
      joinStatsHelper(player, "luck", 1.0);
      joinStatsHelper(player, "luck_upgrade", 0.0);
      joinStatsHelper(player, "luck_cost", 10.0);
      joinStatsHelper(player, "rebirth", 0.0);
      joinStatsHelper(player, "lifetime_rebirth", 0.0);
      joinStatsHelper(player, "is_on_cooldown", false);
      joinStatsHelper(player, "bonus_multi", 1.0);
      joinStatsHelper(player, "bonus_multi_upgrade", 0.0);
      joinStatsHelper(player, "bonus_multi_cost", 1.0);
      joinStatsHelper(player, "grass_value_amount", 0.0);
      joinStatsHelper(player, "grass_value_amount_upgrade", 0.0);
      joinStatsHelper(player, "grass_value_amount_cost", 2.0);
      joinStatsHelper(player, "rebirth_multi", 1.0);
      joinStatsHelper(player, "rebirth_multi_upgrade", 0.0);
      joinStatsHelper(player, "rebirth_multi_cost", 3.0);
      joinStatsHelper(player, "xp", 0.0);
      joinStatsHelper(player, "xp_required", 10.0);
      joinStatsHelper(player, "level", 1.0);
      joinStatsHelper(player, "wood", 0.0);
      joinStatsHelper(player, "stone", 0.0);
      joinStatsHelper(player, "iron", 0.0);
      joinStatsHelper(player, "gold", 0.0);
      joinStatsHelper(player, "blacksmith_material_multi_1", false);
      joinStatsHelper(player, "blacksmith_material_multi_2", false);
      joinStatsHelper(player, "blacksmith_material_multi_3", false);
      joinStatsHelper(player, "blacksmith_material_multi_4", false);
      joinStatsHelper(player, "blacksmith_material_multi_5", false);
      joinStatsHelper(player, "blacksmith_xp_multi_1", false);
      joinStatsHelper(player, "blacksmith_xp_multi_2", false);
      joinStatsHelper(player, "blacksmith_xp_multi_3", false);
      joinStatsHelper(player, "blacksmith_luck_multi_1", false);
      joinStatsHelper(player, "blacksmith_luck_multi_2", false);
      joinStatsHelper(player, "blacksmith_luck_multi_3", false);
      joinStatsHelper(player, "blacksmith_luck_multi_4", false);
      joinStatsHelper(player, "blacksmith_buy_max", false);
      joinStatsHelper(player, "blacksmith_material_multi", 1.0);
      joinStatsHelper(player, "blacksmith_xp_multi", 1.0);
      joinStatsHelper(player, "blacksmith_luck_multi", 1.0);
      joinStatsHelper(player, "speed_boost_upgrade", 0.0);
      joinStatsHelper(player, "level_color", "<gray>");
      joinStatsHelper(player, "money_grass", 0.0);
      joinStatsHelper(player, "money_grass_multi", 1.0);
      joinStatsHelper(player, "money_grass_multi_upgrade", 0.0);
      joinStatsHelper(player, "money_grass_multi_cost", 10.0);
      joinStatsHelper(player, "portable_grass_multi", 1.0);
      joinStatsHelper(player, "portable_grass_multi_upgrade", 0.0);
      joinStatsHelper(player, "portable_grass_multi_cost", 10.0);
      joinStatsHelper(player, "portable_rebirth_multi", 1.0);
      joinStatsHelper(player, "portable_rebirth_multi_upgrade", 0.0);
      joinStatsHelper(player, "portable_rebirth_multi_cost", 10.0);
      joinStatsHelper(player, "credit", 0.0);
      joinStatsHelper(player, "grass_broken", 0.0);
      joinStatsHelper(player, "grass_broken_milestone", 0.0);
      joinStatsHelper(player, "grass_broken_required", 10000.0);
      double hours = player.getStatistic(Statistic.PLAY_ONE_MINUTE) / 72000.0;
      joinStatsHelper(player, "hours_played", hours);
      joinStatsHelper(player, "hours_played_milestone", 0.0);
      joinStatsHelper(player, "hours_played_required", 1.0);
      joinStatsHelper(player, "level_milestone", 0.0);
      joinStatsHelper(player, "level_required", 100.0);
      joinStatsHelper(player, "level_credits_given", 10.0);
      joinStatsHelper(player, "grass_pointer", 0.0);
      joinStatsHelper(player, "grass_pointer_upgrade", 0.0);
      joinStatsHelper(player, "grass_pointer_cost", 10.0);
      joinStatsHelper(player, "grass_granny", 0.0);
      joinStatsHelper(player, "grass_granny_upgrade", 0.0);
      joinStatsHelper(player, "grass_granny_cost", 20.0);
      joinStatsHelper(player, "grass_factory", 0.0);
      joinStatsHelper(player, "grass_factory_upgrade", 0.0);
      joinStatsHelper(player, "grass_factory_cost", 30.0);
      joinStatsHelper(player, "grass_temple", 0.0);
      joinStatsHelper(player, "grass_temple_upgrade", 0.0);
      joinStatsHelper(player, "grass_temple_cost", 40.0);
      joinStatsHelper(player, "tree_2x_money_grass", false);
      joinStatsHelper(player, "tree_2x_money_grass_display", "&cNot Purchased");
      joinStatsHelper(player, "tree_2x_auto_money_grass", false);
      joinStatsHelper(player, "tree_2x_auto_money_grass_display", "&cNot Purchased");
      joinStatsHelper(player, "tree_1_percent_grass_per_min", false);
      joinStatsHelper(player, "tree_1_percent_grass_per_min_display", "&cNot Purchased");
      joinStatsHelper(player, "tree_3x_money_grass", false);
      joinStatsHelper(player, "tree_3x_money_grass_display", "&cNot Purchased");
      joinStatsHelper(player, "tree_10x_manual_money_grass", false);
      joinStatsHelper(player, "tree_10x_manual_money_grass_display", "&cNot Purchased");
      joinStatsHelper(player, "tree_3x_auto_money_grass", false);
      joinStatsHelper(player, "tree_3x_auto_money_grass_display", "&cNot Purchased");
      joinStatsHelper(player, "tree_2x_rebirth_multiplier", false);
      joinStatsHelper(player, "tree_2x_rebirth_multiplier_display", "&cNot Purchased");
      joinStatsHelper(player, "tree_2x_rebirth_effect", false);
      joinStatsHelper(player, "tree_2x_rebirth_effect_display", "&cNot Purchased");
      joinStatsHelper(player, "tree_2x_xp_2", false);
      joinStatsHelper(player, "tree_2x_xp_2_display", "&cNot Purchased");
      joinStatsHelper(player, "tree_2x_xp_1", false);
      joinStatsHelper(player, "tree_2x_xp_1_display", "&cNot Purchased");
      joinStatsHelper(player, "tree_5x_level_effect", false);
      joinStatsHelper(player, "tree_5x_level_effect_display", "&cNot Purchased");
      joinStatsHelper(player, "tree_3x_rebirth_multiplier", false);
      joinStatsHelper(player, "tree_3x_rebirth_multiplier_display", "&cNot Purchased");
      joinStatsHelper(player, "tree_5x_rebirth_multiplier", false);
      joinStatsHelper(player, "tree_5x_rebirth_multiplier_display", "&cNot Purchased");
      joinStatsHelper(player, "tree_10x_luck", false);
      joinStatsHelper(player, "tree_10x_luck_display", "&cNot Purchased");
      joinStatsHelper(player, "tree_prestige", false);
      joinStatsHelper(player, "tree_prestige_display", "&cNot Purchased");
      joinStatsHelper(player, "infinite_grass_multi", 1.0);
      joinStatsHelper(player, "infinite_grass_multi_upgrade", 0.0);
      joinStatsHelper(player, "infinite_grass_multi_cost", 1.0);
      joinStatsHelper(player, "blacksmith_2x_grass_multi", 1.0);
      joinStatsHelper(player, "blacksmith_2x_grass_multi_1", false);
      joinStatsHelper(player, "blacksmith_2x_rebirth_multi", 1.0);
      joinStatsHelper(player, "blacksmith_2x_rebirth_multi_1", false);
      joinStatsHelper(player, "best_pet", 0.0);
      joinStatsHelper(player, "auto_mine", false);
      joinStatsHelper(player, "prestige", 0.0);
      joinStatsHelper(player, "pet_luck_pass", false);
      joinStatsHelper(player, "pet_strength_pass", false);
      joinStatsHelper(player, "grass_multi", 1.0);
      joinStatsHelper(player, "grass_multi_upgrade", 0.0);
      joinStatsHelper(player, "grass_multi_cost", 100.0);
      joinStatsHelper(player, "value_2", 0.0);
      joinStatsHelper(player, "value_2_upgrade", 0.0);
      joinStatsHelper(player, "value_2_cost", 100.0);
      joinStatsHelper(player, "grass_luck_2_upgrade", 0.0);
      joinStatsHelper(player, "grass_luck_2_cost", 100.0);
      joinStatsHelper(player, "common_pets", 0.0);
      joinStatsHelper(player, "uncommon_pets", 0.0);
      joinStatsHelper(player, "rare_pets", 0.0);
      joinStatsHelper(player, "epic_pets", 0.0);
      joinStatsHelper(player, "legendary_pets", 0.0);
      joinStatsHelper(player, "mythic_pets", 0.0);
      joinStatsHelper(player, "divine_pets", 0.0);
      joinStatsHelper(player, "special_pets", 0.0);
      joinStatsHelper(player, "secret_pets", 0.0);
      joinStatsHelper(player, "souls", 0.0);
      joinStatsHelper(player, "soul_multi", 1.0);
      joinStatsHelper(player, "soul_multi_upgrade", 0.0);
      joinStatsHelper(player, "soul_multi_cost", 10.0);
      joinStatsHelper(player, "boss_luck", 1.0);
      joinStatsHelper(player, "boss_luck_upgrade", 0.0);
      joinStatsHelper(player, "boss_luck_cost", 10.0);
      joinStatsHelper(player, "common_loot_tokens", 0.0);
      joinStatsHelper(player, "uncommon_loot_tokens", 0.0);
      joinStatsHelper(player, "rare_loot_tokens", 0.0);
      joinStatsHelper(player, "epic_loot_tokens", 0.0);
      joinStatsHelper(player, "legendary_loot_tokens", 0.0);
      joinStatsHelper(player, "mythic_loot_tokens", 0.0);
      joinStatsHelper(player, "divine_loot_tokens", 0.0);
      joinStatsHelper(player, "special_loot_tokens", 0.0);
      joinStatsHelper(player, "secret_loot_tokens", 0.0);
      joinStatsHelper(player, "loot_box_grass_multi", 1.0);
      joinStatsHelper(player, "soul_rebirth_multi", 1.0);
      joinStatsHelper(player, "soul_rebirth_multi_upgrade", 0.0);
      joinStatsHelper(player, "soul_rebirth_multi_cost", 100.0);
      joinStatsHelper(player, "soul_grass_multi", 1.0);
      joinStatsHelper(player, "soul_grass_multi_upgrade", 0.0);
      joinStatsHelper(player, "soul_grass_multi_cost", 100.0);
      joinStatsHelper(player, "double_drop_chance", 0.0);
      joinStatsHelper(player, "double_drop_chance_upgrade", 0.0);
      joinStatsHelper(player, "double_drop_chance_cost", 1000.0);
      joinStatsHelper(player, "pristine", 0.0);
      joinStatsHelper(player, "pristine_upgrade", 0.0);
      joinStatsHelper(player, "pristine_cost", 1000.0);
      joinStatsHelper(player, "double_souls_pass", false);
      joinStatsHelper(player, "boss_luck_pass", false);
      joinStatsHelper(player, "tree_2x_souls_1", false);
      joinStatsHelper(player, "tree_2x_souls_1_display", "&cNot Purchased");
      joinStatsHelper(player, "tree_2x_boss_luck", false);
      joinStatsHelper(player, "tree_2x_boss_luck_display", "&cNot Purchased");
      joinStatsHelper(player, "tree_2x_grass_multi_1", false);
      joinStatsHelper(player, "tree_2x_grass_multi_1_display", "&cNot Purchased");
      joinStatsHelper(player, "tree_2x_rebirth", false);
      joinStatsHelper(player, "tree_2x_rebirth_display", "&cNot Purchased");
      joinStatsHelper(player, "tree_2x_grass_multi_2", false);
      joinStatsHelper(player, "tree_2x_grass_multi_2_display", "&cNot Purchased");
      joinStatsHelper(player, "tree_1.25x_xp", false);
      joinStatsHelper(player, "tree_1.25x_xp_display", "&cNot Purchased");
      joinStatsHelper(player, "tree_2x_souls_2", false);
      joinStatsHelper(player, "tree_2x_souls_2_display", "&cNot Purchased");
      joinStatsHelper(player, "tree_prestige_2", false);
      joinStatsHelper(player, "tree_prestige_2_display", "&cNot Purchased");
      joinStatsHelper(player, "crimson_wood", 0.0);
      joinStatsHelper(player, "netherrack", 0.0);
      joinStatsHelper(player, "quartz", 0.0);
      joinStatsHelper(player, "netherite", 0.0);
      joinStatsHelper(player, "nether_blacksmith_souls_multi_1", false);
      joinStatsHelper(player, "nether_blacksmith_souls_multi_2", false);
      joinStatsHelper(player, "nether_blacksmith_souls_multi_3", false);
      joinStatsHelper(player, "nether_blacksmith_souls_multi_4", false);
      joinStatsHelper(player, "nether_blacksmith_souls_multi_5", false);
      joinStatsHelper(player, "nether_blacksmith_souls_multi", 1.0);
      joinStatsHelper(player, "nether_blacksmith_luck_multi_1", false);
      joinStatsHelper(player, "nether_blacksmith_luck_multi_2", false);
      joinStatsHelper(player, "nether_blacksmith_luck_multi_3", false);
      joinStatsHelper(player, "nether_blacksmith_luck_multi_4", false);
      joinStatsHelper(player, "nether_blacksmith_luck_multi_5", false);
      joinStatsHelper(player, "nether_blacksmith_luck_multi", 1.0);
      joinStatsHelper(player, "nether_blacksmith_material_multi_1", false);
      joinStatsHelper(player, "nether_blacksmith_material_multi_2", false);
      joinStatsHelper(player, "nether_blacksmith_material_multi_3", false);
      joinStatsHelper(player, "nether_blacksmith_material_multi_4", false);
      joinStatsHelper(player, "nether_blacksmith_material_multi_5", false);
      joinStatsHelper(player, "nether_blacksmith_material_multi", 1.0);
      joinStatsHelper(player, "nether_blacksmith_grass_multi_1", false);
      joinStatsHelper(player, "nether_blacksmith_grass_multi_2", false);
      joinStatsHelper(player, "nether_blacksmith_grass_multi", 1.0);
      joinStatsHelper(player, "nether_blacksmith_rebirth_multi_1", false);
      joinStatsHelper(player, "nether_blacksmith_rebirth_multi_2", false);
      joinStatsHelper(player, "nether_blacksmith_rebirth_multi", 1.0);
      joinStatsHelper(player, "damage", 1.0);
      joinStatsHelper(player, "health", 100.0);
      joinStatsHelper(player, "max_health", 100.0);
      joinStatsHelper(player, "combat_time", 0.0);
      joinStatsHelper(player, "best_weapon", 0.0);
      joinStatsHelper(player, "best_helmet", 0.0);
      joinStatsHelper(player, "best_chestplate", 0.0);
      joinStatsHelper(player, "best_leggings", 0.0);
      joinStatsHelper(player, "best_boots", 0.0);
      joinStatsHelper(player, "damage_multi", 1.0);
      joinStatsHelper(player, "damage_multi_upgrade", 0.0);
      joinStatsHelper(player, "damage_multi_cost", NumberFormatUtil.parse("10M"));
      joinStatsHelper(player, "2x_sell_price", 1.0);
      joinStatsHelper(player, "2x_sell_price_upgrade", 0.0);
      joinStatsHelper(player, "2x_sell_price_cost", NumberFormatUtil.parse("5B"));
      joinStatsHelper(player, "2x_mob_luck", 1.0);
      joinStatsHelper(player, "2x_mob_luck_upgrade", 0.0);
      joinStatsHelper(player, "2x_mob_luck_cost", NumberFormatUtil.parse("10B"));
      joinStatsHelper(player, "lifesteal", 1.0);
      joinStatsHelper(player, "lifesteal_upgrade", 0.0);
      joinStatsHelper(player, "lifesteal_cost", NumberFormatUtil.parse("5B"));
      joinStatsHelper(player, "infinite_grass_multi_2", 1.0);
      joinStatsHelper(player, "infinite_grass_multi_2_upgrade", 0.0);
      joinStatsHelper(player, "infinite_grass_multi_2_cost", 1.0);
      joinStatsHelper(player, "stick", 0.0);
      joinStatsHelper(player, "brick", 0.0);
      joinStatsHelper(player, "logs", 0.0);
      joinStatsHelper(player, "pebble", 0.0);
      joinStatsHelper(player, "rocks", 0.0);
      joinStatsHelper(player, "bolt", 0.0);
      joinStatsHelper(player, "hay", 0.0);
      joinStatsHelper(player, "cement", 0.0);
      joinStatsHelper(player, "factory_luck_multi", 1.0);
      joinStatsHelper(player, "factory_luck_multi_upgrade", 0.0);
      joinStatsHelper(player, "factory_grass_multi", 1.0);
      joinStatsHelper(player, "factory_grass_multi_upgrade", 0.0);
      joinStatsHelper(player, "factory_xp_multi", 1.0);
      joinStatsHelper(player, "factory_xp_multi_upgrade", 0.0);
      joinStatsHelper(player, "factory_material_multi", 1.0);
      joinStatsHelper(player, "factory_material_multi_upgrade", 0.0);
   }

   private static void joinStatsHelper(Player player, String key, double value) {
      if (!player.getPersistentDataContainer().has(new NamespacedKey(Main.getInstance(), key))) {
         player.getPersistentDataContainer().set(new NamespacedKey(Main.getInstance(), key), PersistentDataType.DOUBLE, value);
      }
   }

   private static void joinStatsHelper(Player player, String key, boolean value) {
      if (!player.getPersistentDataContainer().has(new NamespacedKey(Main.getInstance(), key))) {
         player.getPersistentDataContainer().set(new NamespacedKey(Main.getInstance(), key), PersistentDataType.BOOLEAN, value);
      }
   }

   private static void joinStatsHelper(Player player, String key, String value) {
      if (!player.getPersistentDataContainer().has(new NamespacedKey(Main.getInstance(), key))) {
         player.getPersistentDataContainer().set(new NamespacedKey(Main.getInstance(), key), PersistentDataType.STRING, value);
      }
   }
}
