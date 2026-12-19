package net.dungeonsgo.simGrass;

import de.oliver.fancyholograms.api.FancyHologramsPlugin;
import de.oliver.fancyholograms.api.HologramManager;
import de.oliver.fancyholograms.api.hologram.Hologram;
import dev.triumphteam.gui.builder.gui.TypedGuiBuilder;
import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.components.GuiType;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import java.util.List;
import java.util.Set;
import net.dungeonsgo.simGrass.util.ColorUtils;
import net.dungeonsgo.simGrass.util.NumberFormatUtil;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.model.user.User;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.Statistic;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public class Prestige implements Listener {
   private static final MiniMessage miniMessage = MiniMessage.miniMessage();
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
      "wood",
      "stone",
      "iron",
      "gold",
      "blacksmith_material_multi",
      "blacksmith_xp_multi",
      "blacksmith_luck_multi",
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
      "grass_multi",
      "grass_multi_upgrade",
      "grass_multi_cost",
      "value_2_upgrade",
      "value_2_cost",
      "grass_luck_2_upgrade",
      "grass_luck_2_cost",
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
      "cement"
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

   public Prestige() {
   }

   @EventHandler
   public void onInteractEvent(PlayerInteractEntityEvent event) {
      Set<String> tags = event.getRightClicked().getScoreboardTags();
      if (tags.contains("CITIZENS_NPC")) {
         event.setCancelled(true);
         if (event.getHand().equals(EquipmentSlot.HAND)) {
            if (event.getRightClicked().getName().equalsIgnoreCase("prestige")) {
               this.openPrestigeGui(event.getPlayer());
            }

            if (event.getRightClicked().getName().equalsIgnoreCase("prestige-2")) {
               this.openPrestige2Gui(event.getPlayer());
            }

            if (event.getRightClicked().getName().equalsIgnoreCase("prestige-3")) {
               this.openPrestige3Gui(event.getPlayer());
            }
         }
      }
   }

   private void openPrestigeGui(Player player) {
      Gui gui = ((TypedGuiBuilder)Gui.gui().type(GuiType.DISPENSER).title(Component.text("Prestige"))).create();
      gui.setDefaultClickAction(event1 -> event1.setCancelled(true));
      ItemStack fillerItemStack = ItemStack.of(Material.GRAY_STAINED_GLASS_PANE);
      ItemMeta data = fillerItemStack.getItemMeta();
      data.setHideTooltip(true);
      fillerItemStack.setItemMeta(data);
      GuiItem filler = ItemBuilder.from(fillerItemStack).asGuiItem();
      gui.getFiller().fill(filler);
      NamespacedKey treePrestigeKey = new NamespacedKey(Main.getInstance(), "tree_prestige");
      NamespacedKey levelKey = new NamespacedKey(Main.getInstance(), "level");
      NamespacedKey grassKey = new NamespacedKey(Main.getInstance(), "grass");
      NamespacedKey rebirthKey = new NamespacedKey(Main.getInstance(), "rebirth");
      NamespacedKey goldKey = new NamespacedKey(Main.getInstance(), "gold");
      NamespacedKey ironKey = new NamespacedKey(Main.getInstance(), "iron");
      NamespacedKey stoneKey = new NamespacedKey(Main.getInstance(), "stone");
      NamespacedKey woodKey = new NamespacedKey(Main.getInstance(), "wood");
      double level = (Double)player.getPersistentDataContainer().getOrDefault(levelKey, PersistentDataType.DOUBLE, 1.0);
      double grass = (Double)player.getPersistentDataContainer().getOrDefault(grassKey, PersistentDataType.DOUBLE, 0.0);
      double rebirth = (Double)player.getPersistentDataContainer().getOrDefault(rebirthKey, PersistentDataType.DOUBLE, 0.0);
      double gold = (Double)player.getPersistentDataContainer().getOrDefault(goldKey, PersistentDataType.DOUBLE, 0.0);
      double iron = (Double)player.getPersistentDataContainer().getOrDefault(ironKey, PersistentDataType.DOUBLE, 0.0);
      double stone = (Double)player.getPersistentDataContainer().getOrDefault(stoneKey, PersistentDataType.DOUBLE, 0.0);
      double wood = (Double)player.getPersistentDataContainer().getOrDefault(woodKey, PersistentDataType.DOUBLE, 0.0);
      double playTimeInHours = player.getStatistic(Statistic.PLAY_ONE_MINUTE) / 72000.0;
      boolean hasTreePrestige = (Boolean)player.getPersistentDataContainer().getOrDefault(treePrestigeKey, PersistentDataType.BOOLEAN, false);
      boolean hasLevel = level >= 750.0;
      boolean hasRebirth = rebirth >= NumberFormatUtil.parse("1Sx");
      boolean hasGrass = grass >= NumberFormatUtil.parse("100Qi");
      boolean hasGold = gold >= NumberFormatUtil.parse("10K");
      boolean hasIron = iron >= NumberFormatUtil.parse("25K");
      boolean hasStone = stone >= NumberFormatUtil.parse("50K");
      boolean hasWood = wood >= NumberFormatUtil.parse("100K");
      boolean hasPlaytime = playTimeInHours >= 4.0;
      String yesString = "<green>\u2714";
      String noString = "<red>\u274c";
      GuiItem prestigeItem = ((ItemBuilder)((ItemBuilder)ItemBuilder.from(Material.EMERALD).name(miniMessage.deserialize("<!italic><green>Prestige!")))
            .lore(
               new Component[]{
                  miniMessage.deserialize(""),
                  miniMessage.deserialize("<!italic><red><bold>WARNING:"),
                  miniMessage.deserialize("<!italic><red>This will reset your stats!"),
                  miniMessage.deserialize(""),
                  miniMessage.deserialize("<!italic><yellow><bold>REQUIREMENTS"),
                  miniMessage.deserialize("<!italic>" + (hasLevel ? yesString : noString) + " <light_purple>750 Levels"),
                  miniMessage.deserialize("<!italic>" + (hasRebirth ? yesString : noString) + " <red>1Sx Rebirths"),
                  miniMessage.deserialize("<!italic>" + (hasGrass ? yesString : noString) + " <green>100Qi Grass"),
                  miniMessage.deserialize("<!italic>" + (hasGold ? yesString : noString) + " <gray>10K <gold>Gold"),
                  miniMessage.deserialize("<!italic>" + (hasIron ? yesString : noString) + " <gray>25K <white>Iron"),
                  miniMessage.deserialize("<!italic>" + (hasStone ? yesString : noString) + " <gray>50K <gray>Stone"),
                  miniMessage.deserialize("<!italic>" + (hasWood ? yesString : noString) + " <gray>100K <red>Wood"),
                  miniMessage.deserialize("<!italic>" + (hasPlaytime ? yesString : noString) + " <yellow>4 Hours Playtime"),
                  miniMessage.deserialize("<!italic>" + (hasTreePrestige ? yesString : noString) + " <green>Tree Prestige"),
                  miniMessage.deserialize(""),
                  miniMessage.deserialize("<!italic><yellow>Click to Prestige!")
               }
            ))
         .asGuiItem();
      prestigeItem.setAction(
         event -> {
            Player clickedPlayer = (Player)event.getWhoClicked();
            NamespacedKey prestigeKey = new NamespacedKey(Main.getInstance(), "prestige");
            double prestige = (Double)clickedPlayer.getPersistentDataContainer().getOrDefault(prestigeKey, PersistentDataType.DOUBLE, 0.0);
            if (prestige == 0.0) {
               User user = LuckPermsProvider.get().getUserManager().getUser(clickedPlayer.getUniqueId());
               String prefix = ColorUtils.legacyToMiniMessage(user.getCachedData().getMetaData().getPrefix());
               if (hasTreePrestige && hasLevel && hasRebirth && hasGrass && hasGold && hasIron && hasStone && hasWood && hasPlaytime) {
                  clickedPlayer.getPersistentDataContainer().set(prestigeKey, PersistentDataType.DOUBLE, 1.0);

                  for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
                     onlinePlayer.sendMessage(miniMessage.deserialize(""));
                     onlinePlayer.sendMessage(
                        miniMessage.deserialize(
                           " <dark_gray>| " + prefix + clickedPlayer.getName() + " <gray>has obtained <yellow><bold>PRESTIGE</bold> <white>1<gray>!"
                        )
                     );
                     onlinePlayer.sendMessage(miniMessage.deserialize(""));
                     onlinePlayer.playSound(onlinePlayer, Sound.BLOCK_BEACON_ACTIVATE, 1.0F, 1.0F);
                  }

                  for (String key : DOUBLE_KEYS) {
                     clickedPlayer.getPersistentDataContainer().remove(new NamespacedKey(Main.getInstance(), key));
                  }

                  for (String key : BOOLEAN_KEYS) {
                     clickedPlayer.getPersistentDataContainer().remove(new NamespacedKey(Main.getInstance(), key));
                  }

                  for (String key : STRING_KEYS) {
                     clickedPlayer.getPersistentDataContainer().remove(new NamespacedKey(Main.getInstance(), key));
                  }

                  HologramManager manager = FancyHologramsPlugin.get().getHologramManager();

                  for (Hologram holo : manager.getHolograms()) {
                     holo.forceUpdate();
                     holo.queueUpdate();
                  }

                  JoinLeave.setStatsOnJoin(player);
                  clickedPlayer.teleport(new Location(Bukkit.getWorld("world"), 0.5, 0.0, 0.5, 0.0F, 0.0F));
               }
            } else {
               event.getWhoClicked().sendActionBar(miniMessage.deserialize("<red>You have already bought this prestige!"));
               clickedPlayer.playSound(clickedPlayer, Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
            }
         }
      );
      gui.setItem(4, prestigeItem);
      gui.open(player);
   }

   private void openPrestige2Gui(Player player) {
      Gui gui = ((TypedGuiBuilder)Gui.gui().type(GuiType.DISPENSER).title(Component.text("Prestige 2"))).create();
      gui.setDefaultClickAction(event1 -> event1.setCancelled(true));
      ItemStack fillerItemStack = ItemStack.of(Material.GRAY_STAINED_GLASS_PANE);
      ItemMeta data = fillerItemStack.getItemMeta();
      data.setHideTooltip(true);
      fillerItemStack.setItemMeta(data);
      GuiItem filler = ItemBuilder.from(fillerItemStack).asGuiItem();
      gui.getFiller().fill(filler);
      NamespacedKey levelKey = new NamespacedKey(Main.getInstance(), "level");
      NamespacedKey grassKey = new NamespacedKey(Main.getInstance(), "grass");
      NamespacedKey rebirthKey = new NamespacedKey(Main.getInstance(), "rebirth");
      NamespacedKey netheriteKey = new NamespacedKey(Main.getInstance(), "netherite");
      NamespacedKey quartzKey = new NamespacedKey(Main.getInstance(), "quartz");
      NamespacedKey netherrackKey = new NamespacedKey(Main.getInstance(), "netherrack");
      NamespacedKey crimsonWoodKey = new NamespacedKey(Main.getInstance(), "crimson_wood");
      double level = (Double)player.getPersistentDataContainer().getOrDefault(levelKey, PersistentDataType.DOUBLE, 1.0);
      double grass = (Double)player.getPersistentDataContainer().getOrDefault(grassKey, PersistentDataType.DOUBLE, 0.0);
      double rebirth = (Double)player.getPersistentDataContainer().getOrDefault(rebirthKey, PersistentDataType.DOUBLE, 0.0);
      double netherite = (Double)player.getPersistentDataContainer().getOrDefault(netheriteKey, PersistentDataType.DOUBLE, 0.0);
      double quartz = (Double)player.getPersistentDataContainer().getOrDefault(quartzKey, PersistentDataType.DOUBLE, 0.0);
      double netherrack = (Double)player.getPersistentDataContainer().getOrDefault(netherrackKey, PersistentDataType.DOUBLE, 0.0);
      double crimsonWood = (Double)player.getPersistentDataContainer().getOrDefault(crimsonWoodKey, PersistentDataType.DOUBLE, 0.0);
      double playTimeInHours = player.getStatistic(Statistic.PLAY_ONE_MINUTE) / 72000.0;
      boolean hasLevel = level >= 2500.0;
      boolean hasRebirth = rebirth >= NumberFormatUtil.parse("50Dd");
      boolean hasGrass = grass >= NumberFormatUtil.parse("50Ud");
      boolean hasGold = netherite >= NumberFormatUtil.parse("100K");
      boolean hasIron = quartz >= NumberFormatUtil.parse("250K");
      boolean hasStone = netherrack >= NumberFormatUtil.parse("500K");
      boolean hasWood = crimsonWood >= NumberFormatUtil.parse("1M");
      boolean hasPlaytime = playTimeInHours >= 12.0;
      String yesString = "<green>\u2714";
      String noString = "<red>\u274c";
      GuiItem prestigeItem = ((ItemBuilder)((ItemBuilder)ItemBuilder.from(Material.EMERALD).name(miniMessage.deserialize("<!italic><green>Prestige!")))
            .lore(
               new Component[]{
                  miniMessage.deserialize(""),
                  miniMessage.deserialize("<!italic><red><bold>WARNING:"),
                  miniMessage.deserialize("<!italic><red>This will reset your stats!"),
                  miniMessage.deserialize(""),
                  miniMessage.deserialize("<!italic><yellow><bold>REQUIREMENTS"),
                  miniMessage.deserialize("<!italic>" + (hasLevel ? yesString : noString) + " <light_purple>2,500 Levels"),
                  miniMessage.deserialize("<!italic>" + (hasRebirth ? yesString : noString) + " <red>50Dd Rebirths"),
                  miniMessage.deserialize("<!italic>" + (hasGrass ? yesString : noString) + " <green>50Ud Grass"),
                  miniMessage.deserialize("<!italic>" + (hasGold ? yesString : noString) + " <gray>100K <dark_gray>Netherite"),
                  miniMessage.deserialize("<!italic>" + (hasIron ? yesString : noString) + " <gray>250K <white>Quartz"),
                  miniMessage.deserialize("<!italic>" + (hasStone ? yesString : noString) + " <gray>500K <dark_red>Netherrack"),
                  miniMessage.deserialize("<!italic>" + (hasWood ? yesString : noString) + " <gray>1M <red>Crimson Wood"),
                  miniMessage.deserialize("<!italic>" + (hasPlaytime ? yesString : noString) + " <yellow>12 Hours Playtime"),
                  miniMessage.deserialize(""),
                  miniMessage.deserialize("<!italic><yellow>Click to Prestige!")
               }
            ))
         .asGuiItem();
      prestigeItem.setAction(
         event -> {
            Player clickedPlayer = (Player)event.getWhoClicked();
            NamespacedKey prestigeKey = new NamespacedKey(Main.getInstance(), "prestige");
            double prestige = (Double)clickedPlayer.getPersistentDataContainer().getOrDefault(prestigeKey, PersistentDataType.DOUBLE, 0.0);
            if (prestige == 1.0) {
               User user = LuckPermsProvider.get().getUserManager().getUser(clickedPlayer.getUniqueId());
               String prefix = ColorUtils.legacyToMiniMessage(user.getCachedData().getMetaData().getPrefix());
               if (hasLevel && hasRebirth && hasGrass && hasGold && hasIron && hasStone && hasWood && hasPlaytime) {
                  clickedPlayer.getPersistentDataContainer().set(prestigeKey, PersistentDataType.DOUBLE, 2.0);

                  for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
                     onlinePlayer.sendMessage(miniMessage.deserialize(""));
                     onlinePlayer.sendMessage(
                        miniMessage.deserialize(
                           " <dark_gray>| " + prefix + clickedPlayer.getName() + " <gray>has obtained <yellow><bold>PRESTIGE</bold> <white>2<gray>!"
                        )
                     );
                     onlinePlayer.sendMessage(miniMessage.deserialize(""));
                     onlinePlayer.playSound(onlinePlayer, Sound.BLOCK_BEACON_ACTIVATE, 1.0F, 1.0F);
                  }

                  for (String key : DOUBLE_KEYS) {
                     clickedPlayer.getPersistentDataContainer().remove(new NamespacedKey(Main.getInstance(), key));
                  }

                  for (String key : BOOLEAN_KEYS) {
                     clickedPlayer.getPersistentDataContainer().remove(new NamespacedKey(Main.getInstance(), key));
                  }

                  for (String key : STRING_KEYS) {
                     clickedPlayer.getPersistentDataContainer().remove(new NamespacedKey(Main.getInstance(), key));
                  }

                  HologramManager manager = FancyHologramsPlugin.get().getHologramManager();

                  for (Hologram holo : manager.getHolograms()) {
                     holo.forceUpdate();
                     holo.queueUpdate();
                  }

                  JoinLeave.setStatsOnJoin(player);
                  clickedPlayer.teleport(new Location(Bukkit.getWorld("world"), 0.5, 0.0, 0.5, 0.0F, 0.0F));
               }
            } else {
               event.getWhoClicked().sendActionBar(miniMessage.deserialize("<red>You have already bought this prestige!"));
               clickedPlayer.playSound(clickedPlayer, Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
            }
         }
      );
      gui.setItem(4, prestigeItem);
      gui.open(player);
   }

   private void openPrestige3Gui(Player player) {
      Gui gui = ((TypedGuiBuilder)Gui.gui().type(GuiType.DISPENSER).title(Component.text("Prestige 3"))).create();
      gui.setDefaultClickAction(event1 -> event1.setCancelled(true));
      ItemStack fillerItemStack = ItemStack.of(Material.GRAY_STAINED_GLASS_PANE);
      ItemMeta data = fillerItemStack.getItemMeta();
      data.setHideTooltip(true);
      fillerItemStack.setItemMeta(data);
      GuiItem filler = ItemBuilder.from(fillerItemStack).asGuiItem();
      gui.getFiller().fill(filler);
      NamespacedKey levelKey = new NamespacedKey(Main.getInstance(), "level");
      NamespacedKey grassKey = new NamespacedKey(Main.getInstance(), "grass");
      NamespacedKey rebirthKey = new NamespacedKey(Main.getInstance(), "rebirth");
      NamespacedKey soulsKey = new NamespacedKey(Main.getInstance(), "souls");
      double level = (Double)player.getPersistentDataContainer().getOrDefault(levelKey, PersistentDataType.DOUBLE, 1.0);
      double grass = (Double)player.getPersistentDataContainer().getOrDefault(grassKey, PersistentDataType.DOUBLE, 0.0);
      double rebirth = (Double)player.getPersistentDataContainer().getOrDefault(rebirthKey, PersistentDataType.DOUBLE, 0.0);
      double souls = (Double)player.getPersistentDataContainer().getOrDefault(soulsKey, PersistentDataType.DOUBLE, 0.0);
      double playTimeInHours = player.getStatistic(Statistic.PLAY_ONE_MINUTE) / 72000.0;
      boolean hasLevel = level >= 5000.0;
      boolean hasRebirth = rebirth >= NumberFormatUtil.parse("50Spd");
      boolean hasGrass = grass >= NumberFormatUtil.parse("50Qad");
      boolean hasSouls = souls >= NumberFormatUtil.parse("100B");
      boolean hasPlaytime = playTimeInHours >= 18.0;
      String yesString = "<green>\u2714";
      String noString = "<red>\u274c";
      GuiItem prestigeItem = ((ItemBuilder)((ItemBuilder)ItemBuilder.from(Material.EMERALD).name(miniMessage.deserialize("<!italic><green>Prestige!")))
            .lore(
               new Component[]{
                  miniMessage.deserialize(""),
                  miniMessage.deserialize("<!italic><red><bold>WARNING:"),
                  miniMessage.deserialize("<!italic><red>This will reset your stats!"),
                  miniMessage.deserialize(""),
                  miniMessage.deserialize("<!italic><yellow><bold>REQUIREMENTS"),
                  miniMessage.deserialize("<!italic>" + (hasLevel ? yesString : noString) + " <light_purple>5,000 Levels"),
                  miniMessage.deserialize("<!italic>" + (hasRebirth ? yesString : noString) + " <red>50Spd Rebirths"),
                  miniMessage.deserialize("<!italic>" + (hasGrass ? yesString : noString) + " <green>50Qad Grass"),
                  miniMessage.deserialize("<!italic>" + (hasSouls ? yesString : noString) + " <dark_gray>100B Souls"),
                  miniMessage.deserialize("<!italic>" + (hasPlaytime ? yesString : noString) + " <yellow>18 Hours Playtime"),
                  miniMessage.deserialize(""),
                  miniMessage.deserialize("<!italic><yellow>Click to Prestige!")
               }
            ))
         .asGuiItem();
      prestigeItem.setAction(
         event -> {
            Player clickedPlayer = (Player)event.getWhoClicked();
            NamespacedKey prestigeKey = new NamespacedKey(Main.getInstance(), "prestige");
            double prestige = (Double)clickedPlayer.getPersistentDataContainer().getOrDefault(prestigeKey, PersistentDataType.DOUBLE, 0.0);
            if (prestige == 2.0) {
               User user = LuckPermsProvider.get().getUserManager().getUser(clickedPlayer.getUniqueId());
               String prefix = ColorUtils.legacyToMiniMessage(user.getCachedData().getMetaData().getPrefix());
               if (hasLevel && hasRebirth && hasGrass && hasPlaytime) {
                  clickedPlayer.getPersistentDataContainer().set(prestigeKey, PersistentDataType.DOUBLE, 3.0);

                  for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
                     onlinePlayer.sendMessage(miniMessage.deserialize(""));
                     onlinePlayer.sendMessage(
                        miniMessage.deserialize(
                           " <dark_gray>| " + prefix + clickedPlayer.getName() + " <gray>has obtained <yellow><bold>PRESTIGE</bold> <white>3<gray>!"
                        )
                     );
                     onlinePlayer.sendMessage(miniMessage.deserialize(""));
                     onlinePlayer.playSound(onlinePlayer, Sound.BLOCK_BEACON_ACTIVATE, 1.0F, 1.0F);
                  }

                  for (String key : DOUBLE_KEYS) {
                     clickedPlayer.getPersistentDataContainer().remove(new NamespacedKey(Main.getInstance(), key));
                  }

                  for (String key : BOOLEAN_KEYS) {
                     clickedPlayer.getPersistentDataContainer().remove(new NamespacedKey(Main.getInstance(), key));
                  }

                  for (String key : STRING_KEYS) {
                     clickedPlayer.getPersistentDataContainer().remove(new NamespacedKey(Main.getInstance(), key));
                  }

                  HologramManager manager = FancyHologramsPlugin.get().getHologramManager();

                  for (Hologram holo : manager.getHolograms()) {
                     holo.forceUpdate();
                     holo.queueUpdate();
                  }

                  JoinLeave.setStatsOnJoin(player);
                  clickedPlayer.teleport(new Location(Bukkit.getWorld("world"), 0.5, 0.0, 0.5, 0.0F, 0.0F));
               }
            } else {
               event.getWhoClicked().sendActionBar(miniMessage.deserialize("<red>You have already bought this prestige!"));
               clickedPlayer.playSound(clickedPlayer, Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
            }
         }
      );
      gui.setItem(4, prestigeItem);
      gui.open(player);
   }
}
