package net.dungeonsgo.simGrass.commands;

import dev.triumphteam.gui.builder.gui.ChestGuiBuilder;
import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import java.util.ArrayList;
import java.util.List;
import net.dungeonsgo.simGrass.Main;
import net.dungeonsgo.simGrass.util.ColorUtils;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.model.user.User;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public class CreditShopCommand implements CommandExecutor {
   private static final MiniMessage miniMessage = MiniMessage.miniMessage();
   private static final LuckPerms luckPerms = LuckPermsProvider.get();
   private static final List<CreditShopCommand.RankInfo> RANKS = List.of(
      new CreditShopCommand.RankInfo(
         "vip",
         "VIP",
         "green",
         Material.LIME_CANDLE,
         500,
         List.of("2x Grass Multi", "2x Rebirth Multi", "2x Money Grass Multi", "2x Luck Multi", "2x Soul Multi", "/glow Command", "/sit Command")
      ),
      new CreditShopCommand.RankInfo(
         "mvp",
         "MVP",
         "aqua",
         Material.LIGHT_BLUE_CANDLE,
         1000,
         List.of(
            "3x Grass Multi", "3x Rebirth Multi", "3x Money Grass Multi", "3x Luck Multi", "3x Soul Multi", "/warp Command", "/glow Command", "/sit Command"
         )
      ),
      new CreditShopCommand.RankInfo(
         "svp",
         "SVP",
         "dark_aqua",
         Material.CYAN_CANDLE,
         2000,
         List.of(
            "4x Grass Multi",
            "4x Rebirth Multi",
            "4x Money Grass Multi",
            "4x Luck Multi",
            "4x Soul Multi",
            "/warp Command",
            "/glow Command",
            "/sit Command",
            "/fly Command"
         )
      ),
      new CreditShopCommand.RankInfo(
         "legend",
         "LEGEND",
         "yellow",
         Material.YELLOW_CANDLE,
         4000,
         List.of(
            "5x Grass Multi",
            "5x Rebirth Multi",
            "5x Money Grass Multi",
            "5x Luck Multi",
            "5x Soul Multi",
            "/warp Command",
            "/glow Command",
            "/sit Command",
            "/fly Command",
            "/hat Command",
            "Chat Color Codes"
         )
      ),
      new CreditShopCommand.RankInfo(
         "mystic",
         "MYSTIC",
         "dark_purple",
         Material.PURPLE_CANDLE,
         8000,
         List.of(
            "6x Grass Multi",
            "6x Rebirth Multi",
            "6x Money Grass Multi",
            "6x Luck Multi",
            "6x Soul Multi",
            "/warp Command",
            "/glow Command",
            "/sit Command",
            "/fly Command",
            "/hat Command",
            "Chat Color Codes"
         )
      ),
      new CreditShopCommand.RankInfo(
         "godly",
         "GODLY",
         "gold",
         Material.ORANGE_CANDLE,
         16000,
         List.of(
            "8x Grass Multi",
            "8x Rebirth Multi",
            "8x Money Grass Multi",
            "8x Luck Multi",
            "8x Soul Multi",
            "/warp Command",
            "/glow Command",
            "/sit Command",
            "/fly Command",
            "/hat Command",
            "Chat Color Codes",
            "/booster Command"
         )
      )
   );
   private static final List<CreditShopCommand.PassInfo> PASSES = List.of(
      new CreditShopCommand.PassInfo("pet_luck_pass", "Pet Luck Pass", "Gives you <white>2x <yellow>Pet Luck<gray>!", Material.WOLF_SPAWN_EGG, 500),
      new CreditShopCommand.PassInfo("pet_strength_pass", "Pet Strength Pass", "Your pets give <white>2x <aqua>Multiplier<gray>!", Material.IRON_BLOCK, 1000),
      new CreditShopCommand.PassInfo("boss_luck_pass", "Boss Luck Pass", "Gives you <white>2x <yellow>Boss Luck<gray>!", Material.DIAMOND, 750),
      new CreditShopCommand.PassInfo("mob_luck_pass", "Mob Luck Pass", "Gives you <white>2x <yellow>Mob Luck<gray>!", Material.GOLD_INGOT, 750),
      new CreditShopCommand.PassInfo("double_souls_pass", "Double Souls Pass", "Gives you <white>2x <dark_gray>Souls<gray>!", Material.SOUL_LANTERN, 750)
   );

   public CreditShopCommand() {
   }

   public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
      if (sender instanceof Player player) {
         Gui gui = ((ChestGuiBuilder)((ChestGuiBuilder)Gui.gui().rows(3)).title(Component.text("Credit Shop"))).create();
         gui.setDefaultClickAction(event1 -> event1.setCancelled(true));
         ItemStack fillerItemStack = ItemStack.of(Material.GRAY_STAINED_GLASS_PANE);
         ItemMeta data = fillerItemStack.getItemMeta();
         data.setHideTooltip(true);
         fillerItemStack.setItemMeta(data);
         GuiItem filler = ItemBuilder.from(fillerItemStack).asGuiItem();
         gui.getFiller().fill(filler);
         GuiItem ranksItem = ((ItemBuilder)((ItemBuilder)ItemBuilder.from(Material.EMERALD).name(miniMessage.deserialize("<!italic><green>Ranks")))
               .lore(
                  new Component[]{
                     miniMessage.deserialize(""),
                     miniMessage.deserialize("<!italic><gray>Buy ranks for cool perks!"),
                     miniMessage.deserialize(""),
                     miniMessage.deserialize("<!italic><yellow>Click to open!")
                  }
               ))
            .asGuiItem();
         ranksItem.setAction(event -> {
            event.setCancelled(true);
            openRankShop((Player)event.getWhoClicked());
         });
         GuiItem passesItem = ((ItemBuilder)((ItemBuilder)ItemBuilder.from(Material.DIAMOND).name(miniMessage.deserialize("<!italic><green>Passes")))
               .lore(
                  new Component[]{
                     miniMessage.deserialize(""),
                     miniMessage.deserialize("<!italic><gray>Buy passes for OP perks!"),
                     miniMessage.deserialize(""),
                     miniMessage.deserialize("<!italic><yellow>Click to open!")
                  }
               ))
            .asGuiItem();
         passesItem.setAction(event -> {
            event.setCancelled(true);
            openPassShop((Player)event.getWhoClicked());
         });
         gui.setItem(11, ranksItem);
         gui.setItem(15, passesItem);
         gui.open(player);
         return true;
      } else {
         return false;
      }
   }

   public static void openRankShop(Player player) {
      Gui gui = ((ChestGuiBuilder)((ChestGuiBuilder)Gui.gui().rows(3)).title(Component.text("Rank Shop"))).create();
      gui.setDefaultClickAction(event1 -> event1.setCancelled(true));
      ItemStack fillerItemStack = ItemStack.of(Material.GRAY_STAINED_GLASS_PANE);
      ItemMeta data = fillerItemStack.getItemMeta();
      data.setHideTooltip(true);
      fillerItemStack.setItemMeta(data);
      gui.getFiller().fill(ItemBuilder.from(fillerItemStack).asGuiItem());
      String currentRank = luckPerms.getUserManager().getUser(player.getUniqueId()).getPrimaryGroup();
      int[] slots = new int[]{10, 11, 12, 14, 15, 16};

      for (int i = 0; i < RANKS.size(); i++) {
         if (i < slots.length) {
            gui.setItem(slots[i], createRankItem(player, RANKS.get(i), currentRank));
         }
      }

      player.playSound(player, Sound.UI_BUTTON_CLICK, 1.0F, 1.0F);
      gui.open(player);
   }

   private static GuiItem createRankItem(Player player, CreditShopCommand.RankInfo rank, String currentRank) {
      int rankWeight = getRankWeight(rank.id());
      int currentWeight = getRankWeight(currentRank);
      int finalCost = rank.baseCost();
      if (currentWeight > 0 && currentWeight < rankWeight) {
         finalCost -= RANKS.get(currentWeight - 1).baseCost();
      }

      ItemBuilder builder = (ItemBuilder)ItemBuilder.from(rank.material()).glow();
      builder.name(miniMessage.deserialize("<!italic><" + rank.color() + "><bold>" + rank.displayName() + "</bold> Rank"));
      List<Component> lore = new ArrayList<>();
      lore.add(miniMessage.deserialize(""));

      for (String perk : rank.perks()) {
         lore.add(miniMessage.deserialize("<!italic><dark_gray> - <white>" + perk));
      }

      lore.add(miniMessage.deserialize(""));
      if (currentWeight >= rankWeight) {
         lore.add(miniMessage.deserialize("<!italic><dark_gray> - <red>You already have this rank or higher!"));
      } else if (finalCost < rank.baseCost()) {
         lore.add(
            miniMessage.deserialize(
               "<!italic><dark_gray> - <gray><strikethrough>"
                  + String.format("%,d", rank.baseCost())
                  + "</strikethrough></gray> <white>"
                  + String.format("%,d", finalCost)
                  + " Credits"
            )
         );
      } else {
         lore.add(miniMessage.deserialize("<!italic><dark_gray> - <white>" + String.format("%,d", finalCost) + " Credits"));
      }

      lore.add(miniMessage.deserialize(""));
      lore.add(miniMessage.deserialize("<!italic><yellow>Click to buy!"));
      builder.lore(lore);
      int finalCostToPay = finalCost;
      return builder.asGuiItem(
         event -> {
            Player p = (Player)event.getWhoClicked();
            String pRank = luckPerms.getUserManager().getUser(p.getUniqueId()).getPrimaryGroup();
            int pWeight = getRankWeight(pRank);
            if (pWeight >= rankWeight) {
               p.sendActionBar(miniMessage.deserialize("<red>You already have this rank or higher!"));
               p.playSound(p, Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
            } else {
               NamespacedKey creditKey = new NamespacedKey(Main.getInstance(), "credit");
               double credit = (Double)p.getPersistentDataContainer().getOrDefault(creditKey, PersistentDataType.DOUBLE, 0.0);
               if (credit < finalCostToPay) {
                  p.sendActionBar(miniMessage.deserialize("<red>You do not have enough credits!"));
                  p.playSound(p, Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
               } else {
                  p.getPersistentDataContainer().set(creditKey, PersistentDataType.DOUBLE, credit - finalCostToPay);
                  User user = luckPerms.getUserManager().getUser(p.getUniqueId());
                  Bukkit.broadcast(
                     miniMessage.deserialize(
                        "<green>"
                           + ColorUtils.legacyToMiniMessage(user.getCachedData().getMetaData().getPrefix())
                           + p.getName()
                           + " <gray>has bought the <bold><"
                           + rank.color()
                           + ">"
                           + rank.displayName()
                           + "</"
                           + rank.color()
                           + "></bold> rank!"
                     )
                  );
                  Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + p.getName() + " parent set " + rank.id());
                  p.sendMessage(
                     miniMessage.deserialize(
                        "<green>You have bought the <bold><" + rank.color() + ">" + rank.displayName() + "</" + rank.color() + "></bold> rank!"
                     )
                  );

                  for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
                     onlinePlayer.playSound(onlinePlayer, Sound.ENTITY_PLAYER_LEVELUP, 1.0F, 1.0F);
                  }

                  p.closeInventory();
               }
            }
         }
      );
   }

   private static int getRankWeight(String rankId) {
      for (int i = 0; i < RANKS.size(); i++) {
         if (RANKS.get(i).id().equalsIgnoreCase(rankId)) {
            return i + 1;
         }
      }

      return 0;
   }

   private static void openPassShop(Player player) {
      Gui gui = ((ChestGuiBuilder)((ChestGuiBuilder)Gui.gui().rows(3)).title(Component.text("Pass Shop"))).create();
      gui.setDefaultClickAction(event1 -> event1.setCancelled(true));
      ItemStack fillerItemStack = ItemStack.of(Material.GRAY_STAINED_GLASS_PANE);
      ItemMeta data = fillerItemStack.getItemMeta();
      data.setHideTooltip(true);
      fillerItemStack.setItemMeta(data);
      gui.getFiller().fill(ItemBuilder.from(fillerItemStack).asGuiItem());
      int[] slots = new int[]{11, 12, 13, 14, 15};

      for (int i = 0; i < PASSES.size(); i++) {
         if (i < slots.length) {
            gui.setItem(slots[i], createPassItem(player, PASSES.get(i)));
         }
      }

      player.playSound(player, Sound.UI_BUTTON_CLICK, 1.0F, 1.0F);
      gui.open(player);
   }

   private static GuiItem createPassItem(Player player, CreditShopCommand.PassInfo pass) {
      NamespacedKey passKey = new NamespacedKey(Main.getInstance(), pass.id());
      boolean hasPass = (Boolean)player.getPersistentDataContainer().getOrDefault(passKey, PersistentDataType.BOOLEAN, false);
      ItemBuilder builder = ItemBuilder.from(pass.material());
      builder.name(miniMessage.deserialize("<!italic><green>" + pass.displayName()));
      List<Component> lore = new ArrayList<>();
      lore.add(miniMessage.deserialize(""));
      lore.add(miniMessage.deserialize("<!italic><gray>" + pass.description()));
      lore.add(miniMessage.deserialize(""));
      lore.add(miniMessage.deserialize("<!italic><dark_gray> - <white>" + String.format("%,d", pass.cost()) + " Credits"));
      lore.add(miniMessage.deserialize(""));
      lore.add(miniMessage.deserialize(hasPass ? "<!italic><red>You have already bought this!" : "<!italic><yellow>Click to buy!"));
      builder.lore(lore);
      return builder.asGuiItem(event -> {
         Player p = (Player)event.getWhoClicked();
         if (hasPass) {
            p.sendActionBar(miniMessage.deserialize("<red>You already own this pass!"));
            p.playSound(p.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
         } else {
            NamespacedKey creditKey = new NamespacedKey(Main.getInstance(), "credit");
            double credit = (Double)p.getPersistentDataContainer().getOrDefault(creditKey, PersistentDataType.DOUBLE, 0.0);
            if (credit < pass.cost()) {
               p.sendActionBar(miniMessage.deserialize("<red>You do not have enough credits!"));
               p.playSound(p.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
            } else {
               p.getPersistentDataContainer().set(passKey, PersistentDataType.BOOLEAN, true);
               p.getPersistentDataContainer().set(creditKey, PersistentDataType.DOUBLE, credit - pass.cost());
               p.sendMessage(miniMessage.deserialize("<green>You have bought the " + pass.displayName() + "!"));
               p.playSound(p.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0F, 1.0F);
               p.closeInventory();
            }
         }
      });
   }

   private record PassInfo(String id, String displayName, String description, Material material, int cost) {
   }

   private record RankInfo(String id, String displayName, String color, Material material, int baseCost, List<String> perks) {
   }
}
