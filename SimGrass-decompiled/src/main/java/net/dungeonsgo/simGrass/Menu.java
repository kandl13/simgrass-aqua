package net.dungeonsgo.simGrass;

import dev.triumphteam.gui.builder.gui.ChestGuiBuilder;
import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public class Menu implements Listener {
   private static final MiniMessage miniMessage = MiniMessage.miniMessage();
   private static final Menu.LootItemData[] WEAPON_DATA = new Menu.LootItemData[]{
      new Menu.LootItemData(1, Material.WOODEN_SWORD, "<white>", "Damage", 5, false),
      new Menu.LootItemData(2, Material.STONE_SWORD, "<green>", "Damage", 10, false),
      new Menu.LootItemData(3, Material.IRON_SWORD, "<blue>", "Damage", 25, false),
      new Menu.LootItemData(4, Material.GOLDEN_SWORD, "<dark_purple>", "Damage", 50, false),
      new Menu.LootItemData(5, Material.DIAMOND_SWORD, "<gold>", "Damage", 100, false),
      new Menu.LootItemData(6, Material.DIAMOND_SWORD, "<light_purple>", "Damage", 250, true),
      new Menu.LootItemData(7, Material.NETHERITE_SWORD, "<aqua>", "Damage", 500, false),
      new Menu.LootItemData(8, Material.NETHERITE_SWORD, "<red>", "Damage", 1000, true)
   };
   private static final Menu.LootItemData[] HELMET_DATA = new Menu.LootItemData[]{
      new Menu.LootItemData(1, Material.LEATHER_HELMET, "<white>", "Health", 50, false),
      new Menu.LootItemData(2, Material.CHAINMAIL_HELMET, "<green>", "Health", 100, false),
      new Menu.LootItemData(3, Material.IRON_HELMET, "<blue>", "Health", 250, false),
      new Menu.LootItemData(4, Material.GOLDEN_HELMET, "<dark_purple>", "Health", 500, false),
      new Menu.LootItemData(5, Material.DIAMOND_HELMET, "<gold>", "Health", 1000, false),
      new Menu.LootItemData(6, Material.DIAMOND_HELMET, "<light_purple>", "Health", 2500, true),
      new Menu.LootItemData(7, Material.NETHERITE_HELMET, "<aqua>", "Health", 5000, false),
      new Menu.LootItemData(8, Material.NETHERITE_HELMET, "<red>", "Health", 10000, true)
   };
   private static final Menu.LootItemData[] CHESTPLATE_DATA = new Menu.LootItemData[]{
      new Menu.LootItemData(1, Material.LEATHER_CHESTPLATE, "<white>", "Health", 50, false),
      new Menu.LootItemData(2, Material.CHAINMAIL_CHESTPLATE, "<green>", "Health", 100, false),
      new Menu.LootItemData(3, Material.IRON_CHESTPLATE, "<blue>", "Health", 250, false),
      new Menu.LootItemData(4, Material.GOLDEN_CHESTPLATE, "<dark_purple>", "Health", 500, false),
      new Menu.LootItemData(5, Material.DIAMOND_CHESTPLATE, "<gold>", "Health", 1000, false),
      new Menu.LootItemData(6, Material.DIAMOND_CHESTPLATE, "<light_purple>", "Health", 2500, true),
      new Menu.LootItemData(7, Material.NETHERITE_CHESTPLATE, "<aqua>", "Health", 5000, false),
      new Menu.LootItemData(8, Material.NETHERITE_CHESTPLATE, "<red>", "Health", 10000, true)
   };
   private static final Menu.LootItemData[] LEGGINGS_DATA = new Menu.LootItemData[]{
      new Menu.LootItemData(1, Material.LEATHER_LEGGINGS, "<white>", "Health", 50, false),
      new Menu.LootItemData(2, Material.CHAINMAIL_LEGGINGS, "<green>", "Health", 100, false),
      new Menu.LootItemData(3, Material.IRON_LEGGINGS, "<blue>", "Health", 250, false),
      new Menu.LootItemData(4, Material.GOLDEN_LEGGINGS, "<dark_purple>", "Health", 500, false),
      new Menu.LootItemData(5, Material.DIAMOND_LEGGINGS, "<gold>", "Health", 1000, false),
      new Menu.LootItemData(6, Material.DIAMOND_LEGGINGS, "<light_purple>", "Health", 2500, true),
      new Menu.LootItemData(7, Material.NETHERITE_LEGGINGS, "<aqua>", "Health", 5000, false),
      new Menu.LootItemData(8, Material.NETHERITE_LEGGINGS, "<red>", "Health", 10000, true)
   };
   private static final Menu.LootItemData[] BOOTS_DATA = new Menu.LootItemData[]{
      new Menu.LootItemData(1, Material.LEATHER_BOOTS, "<white>", "Health", 50, false),
      new Menu.LootItemData(2, Material.CHAINMAIL_BOOTS, "<green>", "Health", 100, false),
      new Menu.LootItemData(3, Material.IRON_BOOTS, "<blue>", "Health", 250, false),
      new Menu.LootItemData(4, Material.GOLDEN_BOOTS, "<dark_purple>", "Health", 500, false),
      new Menu.LootItemData(5, Material.DIAMOND_BOOTS, "<gold>", "Health", 1000, false),
      new Menu.LootItemData(6, Material.DIAMOND_BOOTS, "<light_purple>", "Health", 2500, true),
      new Menu.LootItemData(7, Material.NETHERITE_BOOTS, "<aqua>", "Health", 5000, false),
      new Menu.LootItemData(8, Material.NETHERITE_BOOTS, "<red>", "Health", 10000, true)
   };
   private static final String[] RARITY_NAMES = new String[]{"COMMON", "UNCOMMON", "RARE", "EPIC", "LEGENDARY", "MYTHIC", "DIVINE", "SPECIAL"};

   public Menu() {
   }

   private static GuiItem createLootItem(double tier, String itemType, Menu.LootItemData[] itemData) {
      if (tier == 0.0) {
         return ((ItemBuilder)ItemBuilder.from(Material.BARRIER).name(miniMessage.deserialize("<!italic><red>No " + itemType))).asGuiItem();
      } else {
         int tierIndex = (int)tier - 1;
         if (tierIndex >= 0 && tierIndex < itemData.length) {
            Menu.LootItemData data = itemData[tierIndex];
            String rarity = RARITY_NAMES[tierIndex];
            String statIcon = data.statType().equals("Damage") ? "\ud83d\udde1" : "\u2764";
            String color = data.color();
            ItemBuilder itemBuilder = (ItemBuilder)((ItemBuilder)((ItemBuilder)ItemBuilder.from(data.material())
                     .name(miniMessage.deserialize("<!italic>" + color + "Tier " + data.tier() + " " + itemType)))
                  .lore(
                     new Component[]{
                        miniMessage.deserialize(""),
                        miniMessage.deserialize("<!italic><gray>" + data.statType() + ": <red>+" + data.statValue() + statIcon),
                        miniMessage.deserialize(""),
                        miniMessage.deserialize("<!italic>" + color + "<bold>" + rarity + " " + itemType.toUpperCase())
                     }
                  ))
               .flags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES});
            if (data.glow()) {
               itemBuilder.glow();
            }

            return itemBuilder.asGuiItem();
         } else {
            throw new IllegalStateException("Unexpected tier: " + (int)tier);
         }
      }
   }

   @EventHandler
   public void playerSwitchHandSlotsEvent(PlayerSwapHandItemsEvent event) {
      event.setCancelled(true);
      Gui gui = ((ChestGuiBuilder)((ChestGuiBuilder)Gui.gui().rows(3)).title(Component.text("Menu"))).create();
      gui.setDefaultClickAction(event1 -> event1.setCancelled(true));
      ItemStack fillerItemStack = ItemStack.of(Material.GRAY_STAINED_GLASS_PANE);
      ItemMeta data = fillerItemStack.getItemMeta();
      data.setHideTooltip(true);
      fillerItemStack.setItemMeta(data);
      gui.getFiller().fill(ItemBuilder.from(fillerItemStack).asGuiItem());
      NamespacedKey bestWeaponKey = new NamespacedKey(Main.getInstance(), "best_weapon");
      NamespacedKey bestHelmetKey = new NamespacedKey(Main.getInstance(), "best_helmet");
      NamespacedKey bestChestplateKey = new NamespacedKey(Main.getInstance(), "best_chestplate");
      NamespacedKey bestLeggingsKey = new NamespacedKey(Main.getInstance(), "best_leggings");
      NamespacedKey bestBootsKey = new NamespacedKey(Main.getInstance(), "best_boots");
      double bestWeapon = (Double)event.getPlayer().getPersistentDataContainer().getOrDefault(bestWeaponKey, PersistentDataType.DOUBLE, 0.0);
      double bestHelmet = (Double)event.getPlayer().getPersistentDataContainer().getOrDefault(bestHelmetKey, PersistentDataType.DOUBLE, 0.0);
      double bestChestplate = (Double)event.getPlayer().getPersistentDataContainer().getOrDefault(bestChestplateKey, PersistentDataType.DOUBLE, 0.0);
      double bestLeggings = (Double)event.getPlayer().getPersistentDataContainer().getOrDefault(bestLeggingsKey, PersistentDataType.DOUBLE, 0.0);
      double bestBoots = (Double)event.getPlayer().getPersistentDataContainer().getOrDefault(bestBootsKey, PersistentDataType.DOUBLE, 0.0);
      GuiItem bestWeaponItem = createLootItem(bestWeapon, "Weapon", WEAPON_DATA);
      GuiItem bestHelmetItem = createLootItem(bestHelmet, "Helmet", HELMET_DATA);
      GuiItem bestChestplateItem = createLootItem(bestChestplate, "Chestplate", CHESTPLATE_DATA);
      GuiItem bestLeggingsItem = createLootItem(bestLeggings, "Leggings", LEGGINGS_DATA);
      GuiItem bestBootsItem = createLootItem(bestBoots, "Boots", BOOTS_DATA);
      gui.setItem(10, bestWeaponItem);
      gui.setItem(13, bestHelmetItem);
      gui.setItem(14, bestChestplateItem);
      gui.setItem(15, bestLeggingsItem);
      gui.setItem(16, bestBootsItem);
      gui.open(event.getPlayer());
   }

   private record LootItemData(int tier, Material material, String color, String statType, int statValue, boolean glow) {
   }
}
