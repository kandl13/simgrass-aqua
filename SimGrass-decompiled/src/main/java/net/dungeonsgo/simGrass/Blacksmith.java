package net.dungeonsgo.simGrass;

import dev.triumphteam.gui.builder.gui.ChestGuiBuilder;
import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.dungeonsgo.simGrass.util.NumberFormatUtil;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

public class Blacksmith implements Listener {
   private static final MiniMessage miniMessage = MiniMessage.miniMessage();
   private static final DecimalFormat decimalFormat = new DecimalFormat("#.##");
   private static final Map<Integer, Integer> upgradeTreeSlots = Map.ofEntries(
      Map.entry(1, 0),
      Map.entry(2, 9),
      Map.entry(3, 18),
      Map.entry(4, 27),
      Map.entry(5, 36),
      Map.entry(6, 37),
      Map.entry(7, 38),
      Map.entry(8, 29),
      Map.entry(9, 20),
      Map.entry(10, 11),
      Map.entry(11, 2),
      Map.entry(12, 3),
      Map.entry(13, 4),
      Map.entry(14, 13),
      Map.entry(15, 22),
      Map.entry(16, 31),
      Map.entry(17, 40),
      Map.entry(18, 41),
      Map.entry(19, 42),
      Map.entry(20, 33),
      Map.entry(21, 24),
      Map.entry(22, 15),
      Map.entry(23, 6),
      Map.entry(24, 7),
      Map.entry(25, 8),
      Map.entry(26, 17),
      Map.entry(27, 26),
      Map.entry(28, 35),
      Map.entry(29, 44)
   );
   private static final Map<Integer, Map<String, Double>> upgradeCost = new HashMap<>();
   private static final int MAX_UPGRADE_LEVEL = 29;
   private static final Map<String, String> resourceColors = Map.of(
      "stick",
      "<dark_red>",
      "brick",
      "<red>",
      "logs",
      "<dark_red>",
      "pebble",
      "<gray>",
      "rocks",
      "<dark_gray>",
      "bolt",
      "<white>",
      "hay",
      "<yellow>",
      "cement",
      "<dark_aqua>"
   );

   public Blacksmith() {
   }

   private static void setUpgradeCost(
      int i,
      double stickPrice,
      double brickPrice,
      double logsPrice,
      double pebblePrice,
      double rocksPrice,
      double boltPrice,
      double hayPrice,
      double cementPrice
   ) {
      Map<String, Double> materials = new HashMap<>();
      materials.put("stick", stickPrice);
      materials.put("brick", brickPrice);
      materials.put("logs", logsPrice);
      materials.put("pebble", pebblePrice);
      materials.put("rocks", rocksPrice);
      materials.put("bolt", boltPrice);
      materials.put("hay", hayPrice);
      materials.put("cement", cementPrice);
      upgradeCost.put(i, materials);
   }

   public static void initPrices() {
      setUpgradeCost(1, 100.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
      setUpgradeCost(2, 250.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
      setUpgradeCost(3, 500.0, 100.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
      setUpgradeCost(4, NumberFormatUtil.parse("1K"), 250.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
      setUpgradeCost(5, NumberFormatUtil.parse("2.5K"), 500.0, 100.0, 0.0, 0.0, 0.0, 0.0, 0.0);
      setUpgradeCost(6, NumberFormatUtil.parse("5K"), NumberFormatUtil.parse("1K"), 250.0, 0.0, 0.0, 0.0, 0.0, 0.0);
      setUpgradeCost(7, NumberFormatUtil.parse("10K"), NumberFormatUtil.parse("2.5K"), 500.0, 100.0, 0.0, 0.0, 0.0, 0.0);
      setUpgradeCost(8, NumberFormatUtil.parse("25K"), NumberFormatUtil.parse("5K"), NumberFormatUtil.parse("1K"), 250.0, 0.0, 0.0, 0.0, 0.0);
      setUpgradeCost(9, NumberFormatUtil.parse("50K"), NumberFormatUtil.parse("10K"), NumberFormatUtil.parse("2.5K"), 500.0, 100.0, 0.0, 0.0, 0.0);
      setUpgradeCost(
         10, NumberFormatUtil.parse("100K"), NumberFormatUtil.parse("25K"), NumberFormatUtil.parse("5K"), NumberFormatUtil.parse("1K"), 250.0, 0.0, 0.0, 0.0
      );
      setUpgradeCost(
         11,
         NumberFormatUtil.parse("250K"),
         NumberFormatUtil.parse("50K"),
         NumberFormatUtil.parse("10K"),
         NumberFormatUtil.parse("2.5K"),
         500.0,
         100.0,
         0.0,
         0.0
      );
      setUpgradeCost(
         12,
         NumberFormatUtil.parse("500K"),
         NumberFormatUtil.parse("100K"),
         NumberFormatUtil.parse("25K"),
         NumberFormatUtil.parse("5K"),
         NumberFormatUtil.parse("1K"),
         250.0,
         0.0,
         0.0
      );
      setUpgradeCost(
         13,
         NumberFormatUtil.parse("1M"),
         NumberFormatUtil.parse("250K"),
         NumberFormatUtil.parse("50K"),
         NumberFormatUtil.parse("10K"),
         NumberFormatUtil.parse("2.5K"),
         500.0,
         100.0,
         0.0
      );
      setUpgradeCost(
         14,
         NumberFormatUtil.parse("2.5M"),
         NumberFormatUtil.parse("500K"),
         NumberFormatUtil.parse("100K"),
         NumberFormatUtil.parse("25K"),
         NumberFormatUtil.parse("5K"),
         NumberFormatUtil.parse("1K"),
         250.0,
         0.0
      );
      setUpgradeCost(
         15,
         NumberFormatUtil.parse("5M"),
         NumberFormatUtil.parse("1M"),
         NumberFormatUtil.parse("250K"),
         NumberFormatUtil.parse("50K"),
         NumberFormatUtil.parse("10K"),
         NumberFormatUtil.parse("2.5K"),
         500.0,
         100.0
      );
      setUpgradeCost(
         16,
         NumberFormatUtil.parse("10M"),
         NumberFormatUtil.parse("2.5M"),
         NumberFormatUtil.parse("500K"),
         NumberFormatUtil.parse("100K"),
         NumberFormatUtil.parse("25K"),
         NumberFormatUtil.parse("5K"),
         NumberFormatUtil.parse("1K"),
         250.0
      );
      setUpgradeCost(
         17,
         NumberFormatUtil.parse("25M"),
         NumberFormatUtil.parse("5M"),
         NumberFormatUtil.parse("1M"),
         NumberFormatUtil.parse("250K"),
         NumberFormatUtil.parse("50K"),
         NumberFormatUtil.parse("10K"),
         NumberFormatUtil.parse("2.5K"),
         500.0
      );
      setUpgradeCost(
         18,
         NumberFormatUtil.parse("50M"),
         NumberFormatUtil.parse("10M"),
         NumberFormatUtil.parse("2.5M"),
         NumberFormatUtil.parse("500K"),
         NumberFormatUtil.parse("100K"),
         NumberFormatUtil.parse("25K"),
         NumberFormatUtil.parse("5K"),
         NumberFormatUtil.parse("1K")
      );
      setUpgradeCost(
         19,
         NumberFormatUtil.parse("100M"),
         NumberFormatUtil.parse("25M"),
         NumberFormatUtil.parse("5M"),
         NumberFormatUtil.parse("1M"),
         NumberFormatUtil.parse("250K"),
         NumberFormatUtil.parse("50K"),
         NumberFormatUtil.parse("10K"),
         NumberFormatUtil.parse("2.5K")
      );
      setUpgradeCost(
         20,
         NumberFormatUtil.parse("250M"),
         NumberFormatUtil.parse("50M"),
         NumberFormatUtil.parse("10M"),
         NumberFormatUtil.parse("2.5M"),
         NumberFormatUtil.parse("500K"),
         NumberFormatUtil.parse("100K"),
         NumberFormatUtil.parse("25K"),
         NumberFormatUtil.parse("5K")
      );
      setUpgradeCost(
         21,
         NumberFormatUtil.parse("500M"),
         NumberFormatUtil.parse("100M"),
         NumberFormatUtil.parse("25M"),
         NumberFormatUtil.parse("5M"),
         NumberFormatUtil.parse("1M"),
         NumberFormatUtil.parse("250K"),
         NumberFormatUtil.parse("50K"),
         NumberFormatUtil.parse("10K")
      );
      setUpgradeCost(
         22,
         NumberFormatUtil.parse("1B"),
         NumberFormatUtil.parse("250M"),
         NumberFormatUtil.parse("50M"),
         NumberFormatUtil.parse("10M"),
         NumberFormatUtil.parse("2.5M"),
         NumberFormatUtil.parse("500K"),
         NumberFormatUtil.parse("100K"),
         NumberFormatUtil.parse("25K")
      );
      setUpgradeCost(
         23,
         NumberFormatUtil.parse("2.5B"),
         NumberFormatUtil.parse("500M"),
         NumberFormatUtil.parse("100M"),
         NumberFormatUtil.parse("25M"),
         NumberFormatUtil.parse("5M"),
         NumberFormatUtil.parse("1M"),
         NumberFormatUtil.parse("250K"),
         NumberFormatUtil.parse("50K")
      );
      setUpgradeCost(
         24,
         NumberFormatUtil.parse("5B"),
         NumberFormatUtil.parse("1B"),
         NumberFormatUtil.parse("250M"),
         NumberFormatUtil.parse("50M"),
         NumberFormatUtil.parse("10M"),
         NumberFormatUtil.parse("2.5M"),
         NumberFormatUtil.parse("500K"),
         NumberFormatUtil.parse("100K")
      );
      setUpgradeCost(
         25,
         NumberFormatUtil.parse("10B"),
         NumberFormatUtil.parse("2.5B"),
         NumberFormatUtil.parse("500M"),
         NumberFormatUtil.parse("100M"),
         NumberFormatUtil.parse("25M"),
         NumberFormatUtil.parse("5M"),
         NumberFormatUtil.parse("1M"),
         NumberFormatUtil.parse("250K")
      );
      setUpgradeCost(
         26,
         NumberFormatUtil.parse("25B"),
         NumberFormatUtil.parse("5B"),
         NumberFormatUtil.parse("1B"),
         NumberFormatUtil.parse("250M"),
         NumberFormatUtil.parse("50M"),
         NumberFormatUtil.parse("10M"),
         NumberFormatUtil.parse("2.5M"),
         NumberFormatUtil.parse("500K")
      );
      setUpgradeCost(
         27,
         NumberFormatUtil.parse("50B"),
         NumberFormatUtil.parse("10B"),
         NumberFormatUtil.parse("2.5B"),
         NumberFormatUtil.parse("500M"),
         NumberFormatUtil.parse("100M"),
         NumberFormatUtil.parse("25M"),
         NumberFormatUtil.parse("5M"),
         NumberFormatUtil.parse("1M")
      );
      setUpgradeCost(
         28,
         NumberFormatUtil.parse("100B"),
         NumberFormatUtil.parse("25B"),
         NumberFormatUtil.parse("5B"),
         NumberFormatUtil.parse("1B"),
         NumberFormatUtil.parse("250M"),
         NumberFormatUtil.parse("50M"),
         NumberFormatUtil.parse("10M"),
         NumberFormatUtil.parse("2.5M")
      );
      setUpgradeCost(
         29,
         NumberFormatUtil.parse("250B"),
         NumberFormatUtil.parse("50B"),
         NumberFormatUtil.parse("10B"),
         NumberFormatUtil.parse("2.5B"),
         NumberFormatUtil.parse("500M"),
         NumberFormatUtil.parse("100M"),
         NumberFormatUtil.parse("25M"),
         NumberFormatUtil.parse("5M")
      );
   }

   private double getUpgradeCost(String material, int i) {
      return upgradeCost.getOrDefault(i, Map.of()).getOrDefault(material, 0.0);
   }

   @EventHandler
   public void onInteractEvent(PlayerInteractEntityEvent event) {
      Set<String> tags = event.getRightClicked().getScoreboardTags();
      if (tags.contains("CITIZENS_NPC")) {
         event.setCancelled(true);
         if (event.getHand().equals(EquipmentSlot.HAND)) {
            if (event.getRightClicked().getName().equalsIgnoreCase("blacksmith")) {
               this.openBlacksmithGui(event.getPlayer());
            }

            if (event.getRightClicked().getName().equalsIgnoreCase("nether_smith")) {
               this.openNetherBlacksmithGui(event.getPlayer());
            }

            if (event.getRightClicked().getName().equalsIgnoreCase("forge")) {
               this.openFactoryGui(event.getPlayer());
            }
         }
      }
   }

   private void openBlacksmithGui(Player player) {
      PersistentDataContainer pdc = player.getPersistentDataContainer();
      NamespacedKey woodKey = new NamespacedKey(Main.getInstance(), "wood");
      NamespacedKey stoneKey = new NamespacedKey(Main.getInstance(), "stone");
      NamespacedKey ironKey = new NamespacedKey(Main.getInstance(), "iron");
      NamespacedKey goldKey = new NamespacedKey(Main.getInstance(), "gold");
      double wood = (Double)pdc.getOrDefault(woodKey, PersistentDataType.DOUBLE, 0.0);
      double stone = (Double)pdc.getOrDefault(stoneKey, PersistentDataType.DOUBLE, 0.0);
      double iron = (Double)pdc.getOrDefault(ironKey, PersistentDataType.DOUBLE, 0.0);
      double gold = (Double)pdc.getOrDefault(goldKey, PersistentDataType.DOUBLE, 0.0);
      Gui gui = ((ChestGuiBuilder)((ChestGuiBuilder)Gui.gui().rows(3)).title(Component.text("Blacksmith"))).create();
      gui.setDefaultClickAction(event1 -> event1.setCancelled(true));
      ItemStack fillerItemStack = ItemStack.of(Material.GRAY_STAINED_GLASS_PANE);
      ItemMeta data = fillerItemStack.getItemMeta();
      data.setHideTooltip(true);
      fillerItemStack.setItemMeta(data);
      GuiItem filler = ItemBuilder.from(fillerItemStack).asGuiItem();
      gui.getFiller().fill(filler);
      GuiItem upgradeTree = ((ItemBuilder)((ItemBuilder)ItemBuilder.from(Material.OAK_SAPLING).name(miniMessage.deserialize("<!italic><green>Upgrade Tree")))
            .lore(new Component[]{miniMessage.deserialize(" "), miniMessage.deserialize("<!italic><yellow>Click to open!")}))
         .asGuiItem();
      upgradeTree.setAction(event -> this.openUpgradeTreeGui(player));
      GuiItem materialInfo = ((ItemBuilder)((ItemBuilder)((ItemBuilder)ItemBuilder.from(Material.CHEST)
                  .name(miniMessage.deserialize("<!italic><gold>Material Info")))
               .lore(
                  new Component[]{
                     miniMessage.deserialize(" "),
                     miniMessage.deserialize("<!italic><white>" + NumberFormatUtil.format(wood) + "x <red>Wood"),
                     miniMessage.deserialize("<!italic><white>" + NumberFormatUtil.format(stone) + "x <dark_gray>Stone"),
                     miniMessage.deserialize("<!italic><white>" + NumberFormatUtil.format(iron) + "x <white>Iron"),
                     miniMessage.deserialize("<!italic><white>" + NumberFormatUtil.format(gold) + "x <gold>Gold")
                  }
               ))
            .flags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES}))
         .asGuiItem();
      gui.setItem(11, upgradeTree);
      gui.setItem(15, materialInfo);
      gui.open(player);
   }

   private void openUpgradeTreeGui(Player player) {
      player.playSound(player.getLocation(), Sound.UI_BUTTON_CLICK, 1.0F, 1.0F);
      PersistentDataContainer pdc = player.getPersistentDataContainer();
      Gui gui = ((ChestGuiBuilder)((ChestGuiBuilder)Gui.gui().rows(6)).title(Component.text("Blacksmith"))).create();
      gui.setDefaultClickAction(event1 -> event1.setCancelled(true));
      ItemStack fillerStack = ItemStack.of(Material.GRAY_STAINED_GLASS_PANE);
      ItemMeta data = fillerStack.getItemMeta();
      data.setHideTooltip(true);
      fillerStack.setItemMeta(data);
      gui.getFiller().fill(ItemBuilder.from(fillerStack).asGuiItem());
      gui.setItem(
         1,
         this.createUpgrade(
            player, "blacksmith_material_multi_1", "Material Multiplier 1", "Material Multiplier", 100.0, 50.0, 25.0, 10.0, "blacksmith_material_multi"
         )
      );
      gui.setItem(
         10,
         this.createUpgrade(
            player, "blacksmith_material_multi_2", "Material Multiplier 2", "Material Multiplier", 250.0, 100.0, 50.0, 25.0, "blacksmith_material_multi"
         )
      );
      gui.setItem(
         19,
         this.createUpgrade(
            player, "blacksmith_material_multi_3", "Material Multiplier 3", "Material Multiplier", 1000.0, 500.0, 250.0, 100.0, "blacksmith_material_multi"
         )
      );
      gui.setItem(
         28,
         this.createUpgrade(
            player, "blacksmith_material_multi_4", "Material Multiplier 4", "Material Multiplier", 15000.0, 7500.0, 2500.0, 250.0, "blacksmith_material_multi"
         )
      );
      gui.setItem(
         37,
         this.createUpgrade(
            player,
            "blacksmith_material_multi_5",
            "Material Multiplier 5",
            "Material Multiplier",
            50000.0,
            25000.0,
            10000.0,
            1000.0,
            "blacksmith_material_multi"
         )
      );
      gui.setItem(5, this.createUpgrade(player, "blacksmith_xp_multi_1", "XP Multiplier 1", "XP Multiplier", 250.0, 125.0, 75.0, 10.0, "blacksmith_xp_multi"));
      gui.setItem(
         14, this.createUpgrade(player, "blacksmith_xp_multi_2", "XP Multiplier 2", "XP Multiplier", 2500.0, 1250.0, 750.0, 100.0, "blacksmith_xp_multi")
      );
      gui.setItem(
         23, this.createUpgrade(player, "blacksmith_xp_multi_3", "XP Multiplier 3", "XP Multiplier", 10000.0, 5000.0, 1500.0, 250.0, "blacksmith_xp_multi")
      );
      gui.setItem(
         7, this.createUpgrade(player, "blacksmith_luck_multi_1", "Luck Multiplier 1", "Luck Multiplier", 1000.0, 500.0, 150.0, 25.0, "blacksmith_luck_multi")
      );
      gui.setItem(
         16,
         this.createUpgrade(player, "blacksmith_luck_multi_2", "Luck Multiplier 2", "Luck Multiplier", 7500.0, 2500.0, 750.0, 100.0, "blacksmith_luck_multi")
      );
      gui.setItem(
         25,
         this.createUpgrade(player, "blacksmith_luck_multi_3", "Luck Multiplier 3", "Luck Multiplier", 25000.0, 10000.0, 2500.0, 500.0, "blacksmith_luck_multi")
      );
      gui.setItem(
         34,
         this.createUpgrade(
            player, "blacksmith_luck_multi_4", "Luck Multiplier 4", "Luck Multiplier", 75000.0, 25000.0, 7500.0, 1000.0, "blacksmith_luck_multi"
         )
      );
      gui.setItem(
         3,
         this.createUpgrade(
            player, "blacksmith_buy_max", "Buy Max", "Allows you to crouch to <gold>Buy Max <gray>of an upgrade!", 150.0, 75.0, 50.0, 15.0, "NONE"
         )
      );
      gui.setItem(
         21,
         this.createUpgrade(
            player, "blacksmith_2x_grass_multi_1", "2x Grass Multiplier", "Grass Multiplier", 500000.0, 125000.0, 25000.0, 10000.0, "blacksmith_2x_grass_multi"
         )
      );
      gui.setItem(
         30,
         this.createUpgrade(
            player,
            "blacksmith_2x_grass_rebirth_1",
            "2x Rebirth Multiplier",
            "Rebirth Multiplier",
            1000000.0,
            250000.0,
            50000.0,
            25000.0,
            "blacksmith_2x_rebirth_multi"
         )
      );
      GuiItem backButton = ((ItemBuilder)ItemBuilder.from(Material.ARROW).name(miniMessage.deserialize("<!italic><green>Back"))).asGuiItem();
      backButton.setAction(event -> {
         this.openBlacksmithGui(player);
         Player player1 = (Player)event.getWhoClicked();
         player1.playSound(player1, Sound.UI_BUTTON_CLICK, 1.0F, 1.0F);
      });
      gui.setItem(49, backButton);
      gui.open(player);
   }

   private GuiItem createUpgrade(Player player, String key, String name, String effect, double wCost, double sCost, double iCost, double gCost, String stat) {
      PersistentDataContainer pdc = player.getPersistentDataContainer();
      NamespacedKey nKey = new NamespacedKey(Main.getInstance(), key);
      boolean owned = (Boolean)pdc.getOrDefault(nKey, PersistentDataType.BOOLEAN, false);
      Material mat = owned ? Material.GREEN_STAINED_GLASS_PANE : Material.RED_STAINED_GLASS_PANE;
      String effectText = effect.contains("<") ? effect : "Increases your <gold>" + effect + "<gray> by <white>1x<gray>!";
      GuiItem item = ((ItemBuilder)((ItemBuilder)((ItemBuilder)ItemBuilder.from(mat).name(miniMessage.deserialize("<!italic><gold>" + name)))
               .lore(
                  new Component[]{
                     miniMessage.deserialize(" "),
                     miniMessage.deserialize("<!italic><yellow>Effect"),
                     miniMessage.deserialize("<!italic><gray>" + effectText),
                     miniMessage.deserialize(" "),
                     miniMessage.deserialize("<!italic><red>Cost"),
                     miniMessage.deserialize("<!italic><white>" + NumberFormatUtil.format(wCost) + "x <red>Wood"),
                     miniMessage.deserialize("<!italic><white>" + NumberFormatUtil.format(sCost) + "x <dark_gray>Stone"),
                     miniMessage.deserialize("<!italic><white>" + NumberFormatUtil.format(iCost) + "x <white>Iron"),
                     miniMessage.deserialize("<!italic><white>" + NumberFormatUtil.format(gCost) + "x <gold>Gold")
                  }
               ))
            .flags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES}))
         .asGuiItem();
      item.setAction(
         event -> {
            if ((Boolean)pdc.getOrDefault(nKey, PersistentDataType.BOOLEAN, false)) {
               player.sendActionBar(miniMessage.deserialize("<red>You already own this upgrade!"));
               player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
            } else {
               double wood = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "wood"), PersistentDataType.DOUBLE, 0.0);
               double stone = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "stone"), PersistentDataType.DOUBLE, 0.0);
               double iron = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "iron"), PersistentDataType.DOUBLE, 0.0);
               double gold = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "gold"), PersistentDataType.DOUBLE, 0.0);
               if (wood >= wCost && stone >= sCost && iron >= iCost && gold >= gCost) {
                  pdc.set(new NamespacedKey(Main.getInstance(), "wood"), PersistentDataType.DOUBLE, wood - wCost);
                  pdc.set(new NamespacedKey(Main.getInstance(), "stone"), PersistentDataType.DOUBLE, stone - sCost);
                  pdc.set(new NamespacedKey(Main.getInstance(), "iron"), PersistentDataType.DOUBLE, iron - iCost);
                  pdc.set(new NamespacedKey(Main.getInstance(), "gold"), PersistentDataType.DOUBLE, gold - gCost);
                  pdc.set(nKey, PersistentDataType.BOOLEAN, true);
                  if (!stat.equals("NONE")) {
                     pdc.set(
                        new NamespacedKey(Main.getInstance(), stat),
                        PersistentDataType.DOUBLE,
                        (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), stat), PersistentDataType.DOUBLE, 0.0) + 1.0
                     );
                  }

                  player.sendActionBar(miniMessage.deserialize("<green>Successfully bought upgrade!"));
                  player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0F, 2.0F);
                  this.openUpgradeTreeGui(player);
               } else {
                  player.sendActionBar(miniMessage.deserialize("<red>You don't have enough materials!"));
                  player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
               }
            }
         }
      );
      return item;
   }

   private GuiItem createNetherUpgrade(
      Player player, String key, String name, String effect, double cwCost, double nrCost, double qCost, double nrtCost, String stat
   ) {
      PersistentDataContainer pdc = player.getPersistentDataContainer();
      NamespacedKey nKey = new NamespacedKey(Main.getInstance(), key);
      boolean owned = (Boolean)pdc.getOrDefault(nKey, PersistentDataType.BOOLEAN, false);
      Material mat = owned ? Material.GREEN_STAINED_GLASS_PANE : Material.RED_STAINED_GLASS_PANE;
      String effectText = effect.contains("<") ? effect : "Increases your <gold>" + effect + "<gray> by <white>1x<gray>!";
      GuiItem item = ((ItemBuilder)((ItemBuilder)((ItemBuilder)ItemBuilder.from(mat).name(miniMessage.deserialize("<!italic><gold>" + name)))
               .lore(
                  new Component[]{
                     miniMessage.deserialize(" "),
                     miniMessage.deserialize("<!italic><yellow>Effect"),
                     miniMessage.deserialize("<!italic><gray>" + effectText),
                     miniMessage.deserialize(" "),
                     miniMessage.deserialize("<!italic><red>Cost"),
                     miniMessage.deserialize("<!italic><white>" + NumberFormatUtil.format(cwCost) + "x <red>Crimson Wood"),
                     miniMessage.deserialize("<!italic><white>" + NumberFormatUtil.format(nrCost) + "x <dark_red>Netherrack"),
                     miniMessage.deserialize("<!italic><white>" + NumberFormatUtil.format(qCost) + "x <white>Quartz"),
                     miniMessage.deserialize("<!italic><white>" + NumberFormatUtil.format(nrtCost) + "x <dark_gray>Netherite")
                  }
               ))
            .flags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES}))
         .asGuiItem();
      item.setAction(
         event -> {
            if ((Boolean)pdc.getOrDefault(nKey, PersistentDataType.BOOLEAN, false)) {
               player.sendActionBar(miniMessage.deserialize("<red>You already own this upgrade!"));
               player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
            } else {
               double crimsonWood = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "crimson_wood"), PersistentDataType.DOUBLE, 0.0);
               double netherrack = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "netherrack"), PersistentDataType.DOUBLE, 0.0);
               double quartz = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "quartz"), PersistentDataType.DOUBLE, 0.0);
               double netherite = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "netherite"), PersistentDataType.DOUBLE, 0.0);
               if (crimsonWood >= cwCost && netherrack >= nrCost && quartz >= qCost && netherite >= nrtCost) {
                  pdc.set(new NamespacedKey(Main.getInstance(), "crimson_wood"), PersistentDataType.DOUBLE, crimsonWood - cwCost);
                  pdc.set(new NamespacedKey(Main.getInstance(), "netherrack"), PersistentDataType.DOUBLE, netherrack - nrCost);
                  pdc.set(new NamespacedKey(Main.getInstance(), "quartz"), PersistentDataType.DOUBLE, quartz - qCost);
                  pdc.set(new NamespacedKey(Main.getInstance(), "netherite"), PersistentDataType.DOUBLE, netherite - nrtCost);
                  pdc.set(nKey, PersistentDataType.BOOLEAN, true);
                  if (!stat.equals("NONE")) {
                     pdc.set(
                        new NamespacedKey(Main.getInstance(), stat),
                        PersistentDataType.DOUBLE,
                        (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), stat), PersistentDataType.DOUBLE, 0.0) + 1.0
                     );
                  }

                  player.sendActionBar(miniMessage.deserialize("<green>Successfully bought upgrade!"));
                  player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0F, 2.0F);
                  this.openNetherUpgradeTreeGui(player);
               } else {
                  player.sendActionBar(miniMessage.deserialize("<red>You don't have enough materials!"));
                  player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
               }
            }
         }
      );
      return item;
   }

   private void openNetherBlacksmithGui(Player player) {
      PersistentDataContainer pdc = player.getPersistentDataContainer();
      NamespacedKey crimsonWoodKey = new NamespacedKey(Main.getInstance(), "crimson_wood");
      NamespacedKey netherrackKey = new NamespacedKey(Main.getInstance(), "netherrack");
      NamespacedKey quartzKey = new NamespacedKey(Main.getInstance(), "quartz");
      NamespacedKey netheriteKey = new NamespacedKey(Main.getInstance(), "netherite");
      double crimsonWood = (Double)pdc.getOrDefault(crimsonWoodKey, PersistentDataType.DOUBLE, 0.0);
      double netherrack = (Double)pdc.getOrDefault(netherrackKey, PersistentDataType.DOUBLE, 0.0);
      double quartz = (Double)pdc.getOrDefault(quartzKey, PersistentDataType.DOUBLE, 0.0);
      double netherite = (Double)pdc.getOrDefault(netheriteKey, PersistentDataType.DOUBLE, 0.0);
      Gui gui = ((ChestGuiBuilder)((ChestGuiBuilder)Gui.gui().rows(3)).title(Component.text("Hell Forger"))).create();
      gui.setDefaultClickAction(event1 -> event1.setCancelled(true));
      ItemStack fillerItemStack = ItemStack.of(Material.GRAY_STAINED_GLASS_PANE);
      ItemMeta data = fillerItemStack.getItemMeta();
      data.setHideTooltip(true);
      fillerItemStack.setItemMeta(data);
      GuiItem filler = ItemBuilder.from(fillerItemStack).asGuiItem();
      gui.getFiller().fill(filler);
      GuiItem upgradeTree = ((ItemBuilder)((ItemBuilder)ItemBuilder.from(Material.CRIMSON_FUNGUS).name(miniMessage.deserialize("<!italic><green>Upgrade Tree")))
            .lore(new Component[]{miniMessage.deserialize(" "), miniMessage.deserialize("<!italic><yellow>Click to open!")}))
         .asGuiItem();
      upgradeTree.setAction(event -> this.openNetherUpgradeTreeGui(player));
      GuiItem materialInfo = ((ItemBuilder)((ItemBuilder)((ItemBuilder)ItemBuilder.from(Material.CHEST)
                  .name(miniMessage.deserialize("<!italic><gold>Material Info")))
               .lore(
                  new Component[]{
                     miniMessage.deserialize(" "),
                     miniMessage.deserialize("<!italic><white>" + NumberFormatUtil.format(crimsonWood) + "x <red>Crimson Wood"),
                     miniMessage.deserialize("<!italic><white>" + NumberFormatUtil.format(netherrack) + "x <dark_red>Netherrack"),
                     miniMessage.deserialize("<!italic><white>" + NumberFormatUtil.format(quartz) + "x <white>Quartz"),
                     miniMessage.deserialize("<!italic><white>" + NumberFormatUtil.format(netherite) + "x <dark_gray>Netherite")
                  }
               ))
            .flags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES}))
         .asGuiItem();
      gui.setItem(11, upgradeTree);
      gui.setItem(15, materialInfo);
      gui.open(player);
   }

   private void openNetherUpgradeTreeGui(Player player) {
      player.playSound(player.getLocation(), Sound.UI_BUTTON_CLICK, 1.0F, 1.0F);
      PersistentDataContainer pdc = player.getPersistentDataContainer();
      Gui gui = ((ChestGuiBuilder)((ChestGuiBuilder)Gui.gui().rows(6)).title(Component.text("Hell Forger"))).create();
      gui.setDefaultClickAction(event1 -> event1.setCancelled(true));
      ItemStack fillerStack = ItemStack.of(Material.GRAY_STAINED_GLASS_PANE);
      ItemMeta data = fillerStack.getItemMeta();
      data.setHideTooltip(true);
      fillerStack.setItemMeta(data);
      gui.getFiller().fill(ItemBuilder.from(fillerStack).asGuiItem());
      gui.setItem(
         1,
         this.createNetherUpgrade(
            player, "nether_blacksmith_souls_multi_1", "Souls Multiplier 1", "Soul Multiplier", 2500.0, 500.0, 100.0, 25.0, "nether_blacksmith_souls_multi"
         )
      );
      gui.setItem(
         10,
         this.createNetherUpgrade(
            player, "nether_blacksmith_souls_multi_2", "Souls Multiplier 2", "Soul Multiplier", 5000.0, 1000.0, 250.0, 50.0, "nether_blacksmith_souls_multi"
         )
      );
      gui.setItem(
         19,
         this.createNetherUpgrade(
            player, "nether_blacksmith_souls_multi_3", "Souls Multiplier 3", "Soul Multiplier", 10000.0, 2500.0, 500.0, 100.0, "nether_blacksmith_souls_multi"
         )
      );
      gui.setItem(
         28,
         this.createNetherUpgrade(
            player, "nether_blacksmith_souls_multi_4", "Souls Multiplier 4", "Soul Multiplier", 25000.0, 5000.0, 1000.0, 250.0, "nether_blacksmith_souls_multi"
         )
      );
      gui.setItem(
         37,
         this.createNetherUpgrade(
            player,
            "nether_blacksmith_souls_multi_5",
            "Souls Multiplier 5",
            "Soul Multiplier",
            50000.0,
            10000.0,
            2500.0,
            500.0,
            "nether_blacksmith_souls_multi"
         )
      );
      gui.setItem(
         3,
         this.createNetherUpgrade(
            player, "nether_blacksmith_luck_multi_1", "Luck Multiplier 1", "Luck Multiplier", 2500.0, 500.0, 100.0, 25.0, "nether_blacksmith_luck_multi"
         )
      );
      gui.setItem(
         12,
         this.createNetherUpgrade(
            player, "nether_blacksmith_luck_multi_2", "Luck Multiplier 2", "Luck Multiplier", 5000.0, 1000.0, 250.0, 50.0, "nether_blacksmith_luck_multi"
         )
      );
      gui.setItem(
         21,
         this.createNetherUpgrade(
            player, "nether_blacksmith_luck_multi_3", "Luck Multiplier 3", "Luck Multiplier", 10000.0, 2500.0, 500.0, 100.0, "nether_blacksmith_luck_multi"
         )
      );
      gui.setItem(
         30,
         this.createNetherUpgrade(
            player, "nether_blacksmith_luck_multi_4", "Luck Multiplier 4", "Luck Multiplier", 25000.0, 5000.0, 1000.0, 250.0, "nether_blacksmith_luck_multi"
         )
      );
      gui.setItem(
         39,
         this.createNetherUpgrade(
            player, "nether_blacksmith_luck_multi_5", "Luck Multiplier 5", "Luck Multiplier", 50000.0, 10000.0, 2500.0, 500.0, "nether_blacksmith_luck_multi"
         )
      );
      gui.setItem(
         5,
         this.createNetherUpgrade(
            player,
            "nether_blacksmith_material_multi_1",
            "Material Multiplier 1",
            "Material Multiplier",
            2500.0,
            500.0,
            100.0,
            25.0,
            "nether_blacksmith_material_multi"
         )
      );
      gui.setItem(
         14,
         this.createNetherUpgrade(
            player,
            "nether_blacksmith_material_multi_2",
            "Material Multiplier 2",
            "Material Multiplier",
            5000.0,
            1000.0,
            250.0,
            50.0,
            "nether_blacksmith_material_multi"
         )
      );
      gui.setItem(
         23,
         this.createNetherUpgrade(
            player,
            "nether_blacksmith_material_multi_3",
            "Material Multiplier 3",
            "Material Multiplier",
            10000.0,
            2500.0,
            500.0,
            100.0,
            "nether_blacksmith_material_multi"
         )
      );
      gui.setItem(
         32,
         this.createNetherUpgrade(
            player,
            "nether_blacksmith_material_multi_4",
            "Material Multiplier 4",
            "Material Multiplier",
            25000.0,
            5000.0,
            1000.0,
            250.0,
            "nether_blacksmith_material_multi"
         )
      );
      gui.setItem(
         41,
         this.createNetherUpgrade(
            player,
            "nether_blacksmith_material_multi_5",
            "Material Multiplier 5",
            "Material Multiplier",
            50000.0,
            10000.0,
            2500.0,
            500.0,
            "nether_blacksmith_material_multi"
         )
      );
      gui.setItem(
         7,
         this.createNetherUpgrade(
            player,
            "nether_blacksmith_grass_multi_1",
            "Grass Multiplier 1",
            "Grass Multiplier",
            25000.0,
            5000.0,
            1000.0,
            250.0,
            "nether_blacksmith_grass_multi"
         )
      );
      gui.setItem(
         16,
         this.createNetherUpgrade(
            player,
            "nether_blacksmith_grass_multi_2",
            "Grass Multiplier 2",
            "Grass Multiplier",
            50000.0,
            10000.0,
            2500.0,
            500.0,
            "nether_blacksmith_grass_multi"
         )
      );
      gui.setItem(
         34,
         this.createNetherUpgrade(
            player,
            "nether_blacksmith_rebirth_multi_1",
            "Rebirth Multiplier 1",
            "Rebirth Multiplier",
            25000.0,
            5000.0,
            1000.0,
            250.0,
            "nether_blacksmith_rebirth_multi"
         )
      );
      gui.setItem(
         43,
         this.createNetherUpgrade(
            player,
            "nether_blacksmith_rebirth_multi_2",
            "Rebirth Multiplier 2",
            "Rebirth Multiplier",
            50000.0,
            10000.0,
            2500.0,
            500.0,
            "nether_blacksmith_rebirth_multi"
         )
      );
      GuiItem backButton = ((ItemBuilder)ItemBuilder.from(Material.ARROW).name(miniMessage.deserialize("<!italic><green>Back"))).asGuiItem();
      backButton.setAction(event -> {
         this.openNetherBlacksmithGui(player);
         Player player1 = (Player)event.getWhoClicked();
         player1.playSound(player1, Sound.UI_BUTTON_CLICK, 1.0F, 1.0F);
      });
      gui.setItem(49, backButton);
      gui.open(player);
   }

   private void openFactoryGui(Player player) {
      PersistentDataContainer pdc = player.getPersistentDataContainer();
      NamespacedKey stickKey = new NamespacedKey(Main.getInstance(), "stick");
      NamespacedKey brickKey = new NamespacedKey(Main.getInstance(), "brick");
      NamespacedKey logsKey = new NamespacedKey(Main.getInstance(), "logs");
      NamespacedKey pebbleKey = new NamespacedKey(Main.getInstance(), "pebble");
      NamespacedKey rocksKey = new NamespacedKey(Main.getInstance(), "rocks");
      NamespacedKey boltKey = new NamespacedKey(Main.getInstance(), "bolt");
      NamespacedKey hayKey = new NamespacedKey(Main.getInstance(), "hay");
      NamespacedKey cementKey = new NamespacedKey(Main.getInstance(), "cement");
      double stick = (Double)pdc.getOrDefault(stickKey, PersistentDataType.DOUBLE, 0.0);
      double brick = (Double)pdc.getOrDefault(brickKey, PersistentDataType.DOUBLE, 0.0);
      double logs = (Double)pdc.getOrDefault(logsKey, PersistentDataType.DOUBLE, 0.0);
      double pebble = (Double)pdc.getOrDefault(pebbleKey, PersistentDataType.DOUBLE, 0.0);
      double rocks = (Double)pdc.getOrDefault(rocksKey, PersistentDataType.DOUBLE, 0.0);
      double bolt = (Double)pdc.getOrDefault(boltKey, PersistentDataType.DOUBLE, 0.0);
      double hay = (Double)pdc.getOrDefault(hayKey, PersistentDataType.DOUBLE, 0.0);
      double cement = (Double)pdc.getOrDefault(cementKey, PersistentDataType.DOUBLE, 0.0);
      Gui gui = ((ChestGuiBuilder)((ChestGuiBuilder)Gui.gui().rows(5)).title(Component.text("Factory"))).create();
      gui.setDefaultClickAction(event1 -> event1.setCancelled(true));
      ItemStack fillerItemStack = ItemStack.of(Material.GRAY_STAINED_GLASS_PANE);
      ItemMeta data = fillerItemStack.getItemMeta();
      data.setHideTooltip(true);
      fillerItemStack.setItemMeta(data);
      GuiItem filler = ItemBuilder.from(fillerItemStack).asGuiItem();
      gui.getFiller().fill(filler);
      GuiItem luckMultiTree = ((ItemBuilder)((ItemBuilder)ItemBuilder.from(Material.GOLD_INGOT)
               .name(miniMessage.deserialize("<!italic><green>Luck Multi Upgrade Tree")))
            .lore(new Component[]{miniMessage.deserialize(" "), miniMessage.deserialize("<!italic><yellow>Click to open!")}))
         .asGuiItem();
      Map<String, NamespacedKey> resources = new LinkedHashMap<>();
      resources.put("stick", new NamespacedKey(Main.getInstance(), "stick"));
      resources.put("brick", new NamespacedKey(Main.getInstance(), "brick"));
      resources.put("logs", new NamespacedKey(Main.getInstance(), "logs"));
      resources.put("pebble", new NamespacedKey(Main.getInstance(), "pebble"));
      resources.put("rocks", new NamespacedKey(Main.getInstance(), "rocks"));
      resources.put("bolt", new NamespacedKey(Main.getInstance(), "bolt"));
      resources.put("hay", new NamespacedKey(Main.getInstance(), "hay"));
      resources.put("cement", new NamespacedKey(Main.getInstance(), "cement"));
      luckMultiTree.setAction(
         event -> {
            this.openMultiplierTree(
               player,
               "Luck Multi Upgrade Tree",
               "<yellow>Luck Multi",
               new NamespacedKey(Main.getInstance(), "factory_luck_multi"),
               new NamespacedKey(Main.getInstance(), "factory_luck_multi_upgrade"),
               1.75,
               upgradeTreeSlots,
               resources
            );
            event.setCancelled(true);
            Player player1 = (Player)event.getWhoClicked();
            player1.playSound(player1, Sound.UI_BUTTON_CLICK, 1.0F, 1.0F);
         }
      );
      GuiItem grassMultiTree = ((ItemBuilder)((ItemBuilder)ItemBuilder.from(Material.EMERALD)
               .name(miniMessage.deserialize("<!italic><green>Grass Multi Upgrade Tree")))
            .lore(new Component[]{miniMessage.deserialize(" "), miniMessage.deserialize("<!italic><yellow>Click to open!")}))
         .asGuiItem();
      grassMultiTree.setAction(
         event -> {
            this.openMultiplierTree(
               player,
               "Grass Multi Upgrade Tree",
               "<green>Grass Multi",
               new NamespacedKey(Main.getInstance(), "factory_grass_multi"),
               new NamespacedKey(Main.getInstance(), "factory_grass_multi_upgrade"),
               1.5,
               upgradeTreeSlots,
               resources
            );
            event.setCancelled(true);
            Player player1 = (Player)event.getWhoClicked();
            player1.playSound(player1, Sound.UI_BUTTON_CLICK, 1.0F, 1.0F);
         }
      );
      GuiItem xpMultiTree = ((ItemBuilder)((ItemBuilder)ItemBuilder.from(Material.EXPERIENCE_BOTTLE)
               .name(miniMessage.deserialize("<!italic><green>XP Multi Upgrade Tree")))
            .lore(new Component[]{miniMessage.deserialize(" "), miniMessage.deserialize("<!italic><yellow>Click to open!")}))
         .asGuiItem();
      xpMultiTree.setAction(
         event -> {
            this.openMultiplierTree(
               player,
               "XP Multi Upgrade Tree",
               "<light_purple>XP Multi",
               new NamespacedKey(Main.getInstance(), "factory_xp_multi"),
               new NamespacedKey(Main.getInstance(), "factory_xp_multi_upgrade"),
               1.05,
               upgradeTreeSlots,
               resources
            );
            event.setCancelled(true);
            Player player1 = (Player)event.getWhoClicked();
            player1.playSound(player1, Sound.UI_BUTTON_CLICK, 1.0F, 1.0F);
         }
      );
      GuiItem materialMultiTree = ((ItemBuilder)((ItemBuilder)ItemBuilder.from(Material.AMETHYST_SHARD)
               .name(miniMessage.deserialize("<!italic><green>Material Multi Upgrade Tree")))
            .lore(new Component[]{miniMessage.deserialize(" "), miniMessage.deserialize("<!italic><yellow>Click to open!")}))
         .asGuiItem();
      materialMultiTree.setAction(
         event -> {
            this.openMultiplierTree(
               player,
               "Material Multi Upgrade Tree",
               "<yellow>Material Multi",
               new NamespacedKey(Main.getInstance(), "factory_material_multi"),
               new NamespacedKey(Main.getInstance(), "factory_material_multi_upgrade"),
               1.75,
               upgradeTreeSlots,
               resources
            );
            event.setCancelled(true);
            Player player1 = (Player)event.getWhoClicked();
            player1.playSound(player1, Sound.UI_BUTTON_CLICK, 1.0F, 1.0F);
         }
      );
      GuiItem materialInfo = ((ItemBuilder)((ItemBuilder)((ItemBuilder)ItemBuilder.from(Material.CHEST)
                  .name(miniMessage.deserialize("<!italic><gold>Material Info")))
               .lore(
                  new Component[]{
                     miniMessage.deserialize(" "),
                     miniMessage.deserialize("<!italic><white>" + NumberFormatUtil.format(stick) + "x <dark_red>Sticks"),
                     miniMessage.deserialize("<!italic><white>" + NumberFormatUtil.format(brick) + "x <red>Bricks"),
                     miniMessage.deserialize("<!italic><white>" + NumberFormatUtil.format(logs) + "x <dark_red>Logs"),
                     miniMessage.deserialize("<!italic><white>" + NumberFormatUtil.format(pebble) + "x <gray>Pebbles"),
                     miniMessage.deserialize("<!italic><white>" + NumberFormatUtil.format(rocks) + "x <dark_gray>Rocks"),
                     miniMessage.deserialize("<!italic><white>" + NumberFormatUtil.format(bolt) + "x <white>Bolts"),
                     miniMessage.deserialize("<!italic><white>" + NumberFormatUtil.format(hay) + "x <yellow>Hay"),
                     miniMessage.deserialize("<!italic><white>" + NumberFormatUtil.format(cement) + "x <dark_aqua>Cement")
                  }
               ))
            .flags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES}))
         .asGuiItem();
      gui.setItem(10, luckMultiTree);
      gui.setItem(12, grassMultiTree);
      gui.setItem(14, xpMultiTree);
      gui.setItem(16, materialMultiTree);
      gui.setItem(31, materialInfo);
      gui.open(player);
   }

   private String capitalize(String input) {
      return input != null && !input.isEmpty() ? input.substring(0, 1).toUpperCase() + input.substring(1) : input;
   }

   private void openMultiplierTree(
      Player player,
      String treeName,
      String multiplierName,
      NamespacedKey multiplierKey,
      NamespacedKey upgradeKey,
      double baseMultiplier,
      Map<Integer, Integer> upgradeSlots,
      Map<String, NamespacedKey> resourceKeys
   ) {
      PersistentDataContainer pdc = player.getPersistentDataContainer();
      double[] multiplier = new double[]{(Double)pdc.getOrDefault(multiplierKey, PersistentDataType.DOUBLE, 1.0)};
      double[] upgradeLevel = new double[]{(Double)pdc.getOrDefault(upgradeKey, PersistentDataType.DOUBLE, 0.0)};
      Gui gui = ((ChestGuiBuilder)((ChestGuiBuilder)Gui.gui().rows(6)).title(Component.text(treeName))).create();
      gui.setDefaultClickAction(event -> event.setCancelled(true));
      ItemStack fillerItemStack = ItemStack.of(Material.GRAY_STAINED_GLASS_PANE);
      ItemMeta meta = fillerItemStack.getItemMeta();
      meta.setHideTooltip(true);
      fillerItemStack.setItemMeta(meta);
      gui.getFiller().fill(ItemBuilder.from(fillerItemStack).asGuiItem());
      GuiItem backButton = ((ItemBuilder)ItemBuilder.from(Material.ARROW).name(miniMessage.deserialize("<!italic><green>Back"))).asGuiItem();
      backButton.setAction(event -> this.openFactoryGui(player));
      gui.setItem(49, backButton);

      for (Integer key : upgradeSlots.keySet()) {
         int slot = upgradeSlots.get(key);
         List<Component> boughtLore = new ArrayList<>();
         boughtLore.add(miniMessage.deserialize(""));
         boughtLore.add(
            miniMessage.deserialize(
               "<!italic><gray>Multiplies your " + multiplierName + " <gray>by <white>" + decimalFormat.format(baseMultiplier) + "x<gray>!"
            )
         );
         boughtLore.add(miniMessage.deserialize(""));
         boughtLore.add(miniMessage.deserialize("<!italic><red><bold>COSTS"));

         for (Entry<String, NamespacedKey> e : resourceKeys.entrySet()) {
            boughtLore.add(
               miniMessage.deserialize(
                  "<!italic><white>"
                     + NumberFormatUtil.format(this.getUpgradeCost(e.getKey(), key))
                     + "x "
                     + resourceColors.get(e.getKey())
                     + this.capitalize(e.getKey())
               )
            );
         }

         boughtLore.add(miniMessage.deserialize(""));
         boughtLore.add(miniMessage.deserialize("<!italic><green><bold>UNLOCKED"));
         List<Component> buyableLore = new ArrayList<>();
         buyableLore.add(miniMessage.deserialize(""));
         buyableLore.add(
            miniMessage.deserialize(
               "<!italic><gray>Multiplies your " + multiplierName + " <gray>by <white>" + decimalFormat.format(baseMultiplier) + "x<gray>!"
            )
         );
         buyableLore.add(miniMessage.deserialize(""));
         buyableLore.add(miniMessage.deserialize("<!italic><red><bold>COSTS"));

         for (Entry<String, NamespacedKey> e : resourceKeys.entrySet()) {
            buyableLore.add(
               miniMessage.deserialize(
                  "<!italic><white>"
                     + NumberFormatUtil.format(this.getUpgradeCost(e.getKey(), (int)upgradeLevel[0] + 1))
                     + "x "
                     + resourceColors.get(e.getKey())
                     + this.capitalize(e.getKey())
               )
            );
         }

         buyableLore.add(miniMessage.deserialize(""));
         buyableLore.add(miniMessage.deserialize("<!italic><yellow><bold>BUYABLE"));
         List<Component> lockedLore = new ArrayList<>();
         lockedLore.add(miniMessage.deserialize(""));
         lockedLore.add(
            miniMessage.deserialize(
               "<!italic><gray>Multiplies your " + multiplierName + " <gray>by <white>" + decimalFormat.format(baseMultiplier) + "x<gray>!"
            )
         );
         lockedLore.add(miniMessage.deserialize(""));
         lockedLore.add(miniMessage.deserialize("<!italic><red><bold>COSTS"));

         for (Entry<String, NamespacedKey> e : resourceKeys.entrySet()) {
            lockedLore.add(
               miniMessage.deserialize(
                  "<!italic><white>"
                     + NumberFormatUtil.format(this.getUpgradeCost(e.getKey(), key))
                     + "x "
                     + resourceColors.get(e.getKey())
                     + this.capitalize(e.getKey())
               )
            );
         }

         lockedLore.add(miniMessage.deserialize(""));
         lockedLore.add(miniMessage.deserialize("<!italic><red><bold>LOCKED"));
         GuiItem boughtItem = ((ItemBuilder)((ItemBuilder)ItemBuilder.from(Material.LIME_STAINED_GLASS_PANE)
                  .name(miniMessage.deserialize("<!italic><green>Bought Upgrade!")))
               .lore(boughtLore.toArray(new Component[0])))
            .asGuiItem();
         GuiItem buyableItem = ((ItemBuilder)((ItemBuilder)ItemBuilder.from(Material.YELLOW_STAINED_GLASS_PANE)
                  .name(miniMessage.deserialize("<!italic><yellow>Buy Upgrade!")))
               .lore(buyableLore.toArray(new Component[0])))
            .asGuiItem();
         GuiItem lockedItem = ((ItemBuilder)((ItemBuilder)ItemBuilder.from(Material.RED_STAINED_GLASS_PANE)
                  .name(miniMessage.deserialize("<!italic><red>Locked Upgrade!")))
               .lore(lockedLore.toArray(new Component[0])))
            .asGuiItem();
         boughtItem.setAction(event -> {
            event.setCancelled(true);
            player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
            player.sendActionBar(miniMessage.deserialize("<red>You already have this upgrade!"));
         });
         buyableItem.setAction(event -> {
            Map<String, Double> resources = new HashMap<>();

            for (String name : resourceKeys.keySet()) {
               resources.put(name, (Double)pdc.getOrDefault(resourceKeys.get(name), PersistentDataType.DOUBLE, 0.0));
            }

            boolean canBuy = resources.entrySet().stream().allMatch(e -> e.getValue() >= this.getUpgradeCost(e.getKey(), (int)upgradeLevel[0] + 1));
            if (canBuy) {
               resources.forEach((k, v) -> {
                  double cost = this.getUpgradeCost(k, (int)upgradeLevel[0] + 1);
                  pdc.set(resourceKeys.get(k), PersistentDataType.DOUBLE, v - cost);
               });
               upgradeLevel[0]++;
               multiplier[0] *= baseMultiplier;
               pdc.set(upgradeKey, PersistentDataType.DOUBLE, upgradeLevel[0]);
               pdc.set(multiplierKey, PersistentDataType.DOUBLE, multiplier[0]);
               player.sendActionBar(miniMessage.deserialize("<green>Successfully bought upgrade!"));
               player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0F, 1.0F);
               this.openMultiplierTree(player, treeName, multiplierName, multiplierKey, upgradeKey, baseMultiplier, upgradeSlots, resourceKeys);
            } else {
               player.sendActionBar(miniMessage.deserialize("<red>Not enough resources!"));
               player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
            }
         });
         lockedItem.setAction(event -> {
            event.setCancelled(true);
            player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
            player.sendActionBar(miniMessage.deserialize("<red>You don't have this unlocked yet!"));
         });
         if (upgradeLevel[0] >= key.intValue()) {
            gui.setItem(slot, boughtItem);
         } else {
            gui.setItem(slot, lockedItem);
         }

         int nextLevel = (int)upgradeLevel[0] + 1;
         if (upgradeTreeSlots.containsKey(nextLevel)) {
            gui.setItem(upgradeTreeSlots.get(nextLevel), buyableItem);
         }
      }

      gui.open(player);
   }
}
