package net.dungeonsgo.simGrass;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.Map.Entry;
import net.dungeonsgo.simGrass.util.NumberFormatUtil;
import net.dungeonsgo.simGrass.util.WorldGuardUtil;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.title.TitlePart;
import net.kyori.adventure.title.Title.Times;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.model.user.User;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.scheduler.BukkitRunnable;

public class Field implements Listener {
   private static final MiniMessage miniMessage = MiniMessage.miniMessage();
   private static final Random random = new Random();
   private static final Main plugin = Main.getInstance();
   private static final NamespacedKey IS_ON_COOLDOWN_KEY = new NamespacedKey(plugin, "is_on_cooldown");
   private static final NamespacedKey BREAK_COOLDOWN_KEY = new NamespacedKey(plugin, "break_cooldown");
   private static final NamespacedKey GRASS_KEY = new NamespacedKey(plugin, "grass");
   private static final NamespacedKey XP_KEY = new NamespacedKey(plugin, "xp");
   private static final NamespacedKey VALUE_KEY = new NamespacedKey(plugin, "value");
   private static final NamespacedKey VALUE_2_KEY = new NamespacedKey(plugin, "value_2");
   private static final NamespacedKey MULTI_KEY = new NamespacedKey(plugin, "multi");
   private static final NamespacedKey LIFETIME_GRASS_KEY = new NamespacedKey(plugin, "lifetime_grass");
   private static final NamespacedKey GRASS_BROKEN_KEY = new NamespacedKey(plugin, "grass_broken");
   private static final NamespacedKey AUTO_MINE_KEY = new NamespacedKey(plugin, "auto_mine");
   private static final NamespacedKey LUCK_KEY = new NamespacedKey(plugin, "luck");
   private static final NamespacedKey BEST_PET_KEY = new NamespacedKey(plugin, "best_pet");
   private static final NamespacedKey PET_LUCK_PASS_KEY = new NamespacedKey(plugin, "pet_luck_pass");
   private static final Map<String, Double> RANK_MULTIPLIERS = Map.of(
      "sg.rank.godly", 8.0, "sg.rank.mystic", 6.0, "sg.rank.legend", 5.0, "sg.rank.svp", 4.0, "sg.rank.mvp", 3.0, "sg.rank.vip", 2.0
   );
   private static final Set<String> OVERWORLD_FIELDS = Set.of("field", "desert_field", "parkour_field");
   private static final Set<String> NETHER_FIELDS = Set.of("nether_field");
   private static final Set<String> TOXIC_FIELDS = Set.of("toxic_field");
   private static final Set<String> FACTORY_FIELDS = Set.of(
      "stick_field", "brick_field", "oak_field", "pebble_field", "stone_field", "bolt_field", "hay_field", "cement_field"
   );
   private static final Set<String> FACTORY_STICK_FIELD = Set.of("stick_field");
   private static final Set<String> FACTORY_BRICK_FIELD = Set.of("brick_field");
   private static final Set<String> FACTORY_OAK_FIELD = Set.of("oak_field");
   private static final Set<String> FACTORY_PEBBLE_FIELD = Set.of("pebble_field");
   private static final Set<String> FACTORY_STONE_FIELD = Set.of("stone_field");
   private static final Set<String> FACTORY_BOLT_FIELD = Set.of("bolt_field");
   private static final Set<String> FACTORY_HAY_FIELD = Set.of("hay_field");
   private static final Set<String> FACTORY_CEMENT_FIELD = Set.of("cement_field");
   private static final Set<String> ALL_FIELDS = Set.of(
      "field",
      "desert_field",
      "parkour_field",
      "nether_field",
      "toxic_field",
      "stick_field",
      "brick_field",
      "oak_field",
      "pebble_field",
      "stone_field",
      "bolt_field",
      "hay_field",
      "cement_field"
   );
   private static final List<Field.MaterialDrop> MATERIAL_DROPS = List.of(
      new Field.MaterialDrop("wood", 0.0075, "Wood", "<red>", Sound.BLOCK_WOOD_BREAK, OVERWORLD_FIELDS),
      new Field.MaterialDrop("stone", 0.00375, "Stone", "<dark_gray>", Sound.BLOCK_STONE_BREAK, OVERWORLD_FIELDS),
      new Field.MaterialDrop("iron", 5.0E-4, "Iron", "", Sound.BLOCK_IRON_BREAK, OVERWORLD_FIELDS),
      new Field.MaterialDrop("gold", 1.0E-4, "Gold", "<gold>", Sound.BLOCK_METAL_BREAK, OVERWORLD_FIELDS),
      new Field.MaterialDrop("crimson_wood", 7.5E-4, "Crimson Wood", "<red>", Sound.BLOCK_STEM_BREAK, NETHER_FIELDS),
      new Field.MaterialDrop("netherrack", 3.75E-4, "Netherrack", "<dark_red>", Sound.BLOCK_NETHERRACK_BREAK, NETHER_FIELDS),
      new Field.MaterialDrop("quartz", 5.0E-5, "Quartz", "", Sound.BLOCK_CALCITE_BREAK, NETHER_FIELDS),
      new Field.MaterialDrop("netherite", 1.0E-5, "Netherite", "<dark_gray>", Sound.BLOCK_NETHERITE_BLOCK_BREAK, NETHER_FIELDS),
      new Field.MaterialDrop("stick", 1.0E-7, "Stick", "<dark_red>", Sound.BLOCK_PISTON_EXTEND, FACTORY_STICK_FIELD),
      new Field.MaterialDrop("brick", 2.5E-8, "Brick", "<red>", Sound.BLOCK_PISTON_EXTEND, FACTORY_BRICK_FIELD),
      new Field.MaterialDrop("logs", 5.0E-10, "Logs", "<dark_red>", Sound.BLOCK_PISTON_EXTEND, FACTORY_OAK_FIELD),
      new Field.MaterialDrop("pebble", 1.0E-10, "Pebble", "<gray>", Sound.BLOCK_PISTON_EXTEND, FACTORY_PEBBLE_FIELD),
      new Field.MaterialDrop("rocks", 2.5E-11, "Rocks", "<dark_gray>", Sound.BLOCK_PISTON_EXTEND, FACTORY_STONE_FIELD),
      new Field.MaterialDrop("bolt", 5.0E-12, "Bolt", "<white>", Sound.BLOCK_PISTON_EXTEND, FACTORY_BOLT_FIELD),
      new Field.MaterialDrop("hay", 1.0E-12, "Hay", "<yellow>", Sound.BLOCK_PISTON_EXTEND, FACTORY_HAY_FIELD),
      new Field.MaterialDrop("cement", 2.5E-13, "Cement", "<dark_aqua>", Sound.BLOCK_PISTON_EXTEND, FACTORY_CEMENT_FIELD)
   );
   private static final List<Field.PetRarity> PET_RARITIES = List.of(
      new Field.PetRarity("Common", "<white>", 1.0E-4, 1),
      new Field.PetRarity("Uncommon", "<green>", 1.0E-5, 2),
      new Field.PetRarity("Rare", "<blue>", 4.0E-6, 3),
      new Field.PetRarity("Epic", "<dark_purple>", 2.0E-6, 4),
      new Field.PetRarity("Legendary", "<gold>", 1.0E-6, 5),
      new Field.PetRarity("Mythic", "<light_purple>", 4.0E-7, 6),
      new Field.PetRarity("Divine", "<aqua>", 2.0E-7, 7),
      new Field.PetRarity("Special", "<red>", 1.0E-7, 8),
      new Field.PetRarity("Secret", "<dark_red>", 1.0E-9, 18)
   );

   public Field() {
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public static void blockBreak(BlockBreakEvent event) {
      if (event.getPlayer().getGameMode().equals(GameMode.SURVIVAL)) {
         event.setCancelled(true);
         boolean isAutoMining = (Boolean)event.getPlayer().getPersistentDataContainer().getOrDefault(AUTO_MINE_KEY, PersistentDataType.BOOLEAN, false);
         if (isAutoMining) {
            event.getPlayer().sendActionBar(miniMessage.deserialize("<red>You are currently auto mining!"));
            event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.ENTITY_VILLAGER_NO, 1.0F, 1.0F);
         } else {
            simulateBreak(event.getPlayer(), event.getBlock().getLocation(), false);
         }
      }
   }

   public static void simulateBreak(Player player, Location location, boolean isAutoMine) {
      Set<String> regions = WorldGuardUtil.getRegionIdsAt(location);
      if (!regions.isEmpty() && regions.stream().anyMatch(ALL_FIELDS::contains)) {
         final PersistentDataContainer pdc = player.getPersistentDataContainer();
         boolean isOnCooldown = (Boolean)pdc.getOrDefault(IS_ON_COOLDOWN_KEY, PersistentDataType.BOOLEAN, false);
         double cooldown = (Double)pdc.getOrDefault(BREAK_COOLDOWN_KEY, PersistentDataType.DOUBLE, 0.0);
         if (!isOnCooldown) {
            pdc.set(IS_ON_COOLDOWN_KEY, PersistentDataType.BOOLEAN, true);
            (new BukkitRunnable() {
               public void run() {
                  pdc.set(Field.IS_ON_COOLDOWN_KEY, PersistentDataType.BOOLEAN, false);
               }
            }).runTaskLater(plugin, (long)cooldown + (isAutoMine ? 0 : 1));
            double grass = (Double)pdc.getOrDefault(GRASS_KEY, PersistentDataType.DOUBLE, 0.0);
            double xp = (Double)pdc.getOrDefault(XP_KEY, PersistentDataType.DOUBLE, 0.0);
            double value = (Double)pdc.getOrDefault(VALUE_KEY, PersistentDataType.DOUBLE, 0.0);
            double value2 = (Double)pdc.getOrDefault(VALUE_2_KEY, PersistentDataType.DOUBLE, 0.0);
            double multi = (Double)pdc.getOrDefault(MULTI_KEY, PersistentDataType.DOUBLE, 0.0);
            double lifetimeGrass = (Double)pdc.getOrDefault(LIFETIME_GRASS_KEY, PersistentDataType.DOUBLE, 0.0);
            double grassBroken = (Double)pdc.getOrDefault(GRASS_BROKEN_KEY, PersistentDataType.DOUBLE, 0.0);
            pdc.set(GRASS_BROKEN_KEY, PersistentDataType.DOUBLE, ++grassBroken);
            double regionMultiplier = getRegionMultiplier(regions);
            multi *= regionMultiplier;
            double xpMulti = Math.min(5.0, getRegionMultiplier(regions));
            double grassAmount = (value + value2) * multi;
            pdc.set(GRASS_KEY, PersistentDataType.DOUBLE, grass + grassAmount);
            pdc.set(LIFETIME_GRASS_KEY, PersistentDataType.DOUBLE, lifetimeGrass + grassAmount);
            xpMulti *= getXpMultiplier(pdc);
            pdc.set(XP_KEY, PersistentDataType.DOUBLE, xp + xpMulti);
            player.sendTitlePart(TitlePart.TIMES, Times.times(Duration.ofMillis(0L), Duration.ofMillis(1000L), Duration.ofMillis(500L)));
            player.sendTitlePart(TitlePart.TITLE, miniMessage.deserialize("<green>+" + NumberFormatUtil.format(grassAmount)));
            player.sendTitlePart(TitlePart.SUBTITLE, miniMessage.deserialize("<dark_purple>+" + NumberFormatUtil.format(xpMulti) + "XP"));
            player.playSound(player, Sound.ENTITY_EXPERIENCE_ORB_PICKUP, SoundCategory.VOICE, 0.5F, random.nextFloat(0.5F, 1.5F));
            giveMaterials(player, regions);
            givePets(player);
         }
      }
   }

   private static double getRegionMultiplier(Set<String> regions) {
      if (regions.contains("cement_field")) {
         return 5000.0;
      } else if (regions.contains("hay_field")) {
         return 2500.0;
      } else if (regions.contains("bolt_field")) {
         return 1000.0;
      } else if (regions.contains("stone_field")) {
         return 500.0;
      } else if (regions.contains("pebble_field")) {
         return 250.0;
      } else if (regions.contains("oak_field")) {
         return 100.0;
      } else if (regions.contains("brick_field")) {
         return 50.0;
      } else if (regions.contains("stick_field")) {
         return 25.0;
      } else if (regions.contains("toxic_field")) {
         return 10.0;
      } else if (regions.contains("nether_field")) {
         return 4.0;
      } else if (regions.contains("parkour_field")) {
         return 3.0;
      } else if (regions.contains("desert_field")) {
         return 2.0;
      } else {
         return regions.contains("field") ? 1.0 : 1.0;
      }
   }

   private static double getXpMultiplier(PersistentDataContainer pdc) {
      double multiplier = (Double)pdc.getOrDefault(new NamespacedKey(plugin, "blacksmith_xp_multi"), PersistentDataType.DOUBLE, 1.0);
      if ((Boolean)pdc.getOrDefault(new NamespacedKey(plugin, "tree_1.25x_xp"), PersistentDataType.BOOLEAN, false)) {
         multiplier *= 1.25;
      }

      if ((Boolean)pdc.getOrDefault(new NamespacedKey(plugin, "tree_2x_xp_1"), PersistentDataType.BOOLEAN, false)) {
         multiplier *= 2.0;
      }

      if ((Boolean)pdc.getOrDefault(new NamespacedKey(plugin, "tree_2x_xp_2"), PersistentDataType.BOOLEAN, false)) {
         multiplier *= 2.0;
      }

      return multiplier * (Double)pdc.getOrDefault(new NamespacedKey(plugin, "factory_xp_multi"), PersistentDataType.DOUBLE, 1.0);
   }

   private static double getRankMultiplier(Player player) {
      return RANK_MULTIPLIERS.entrySet().stream().filter(entry -> hasPermission(player, entry.getKey())).map(Entry::getValue).findFirst().orElse(1.0);
   }

   private static void giveMaterials(Player player, Set<String> regions) {
      PersistentDataContainer pdc = player.getPersistentDataContainer();
      double luck = ((Double)pdc.getOrDefault(LUCK_KEY, PersistentDataType.DOUBLE, 0.0) + 10.0) / 10.0;
      luck *= Math.min(10.0, getRegionMultiplier(regions));
      double totalLuckMultiplier = luck
         * (Double)pdc.getOrDefault(new NamespacedKey(plugin, "blacksmith_luck_multi"), PersistentDataType.DOUBLE, 1.0)
         * (Double)pdc.getOrDefault(new NamespacedKey(plugin, "nether_blacksmith_luck_multi"), PersistentDataType.DOUBLE, 1.0)
         * (pdc.getOrDefault(new NamespacedKey(plugin, "tree_10x_luck"), PersistentDataType.BOOLEAN, false) ? 10 : 1)
         * (Double)pdc.getOrDefault(new NamespacedKey(plugin, "factory_luck_multi"), PersistentDataType.DOUBLE, 1.0)
         * getRankMultiplier(player);
      double materialMultiplier = (Double)pdc.getOrDefault(new NamespacedKey(plugin, "blacksmith_material_multi"), PersistentDataType.DOUBLE, 1.0)
         * (Double)pdc.getOrDefault(new NamespacedKey(plugin, "nether_blacksmith_material_multi"), PersistentDataType.DOUBLE, 1.0)
         * (Double)pdc.getOrDefault(new NamespacedKey(plugin, "factory_material_multi"), PersistentDataType.DOUBLE, 1.0);

      for (Field.MaterialDrop drop : MATERIAL_DROPS) {
         if (drop.regions().stream().anyMatch(regions::contains)) {
            rollAndGiveMaterial(player, pdc, drop, totalLuckMultiplier, materialMultiplier, new NamespacedKey(plugin, drop.key().toLowerCase()));
         }
      }
   }

   private static void rollAndGiveMaterial(
      Player player, PersistentDataContainer pdc, Field.MaterialDrop drop, double luck, double materialMulti, NamespacedKey key
   ) {
      double current = (Double)pdc.getOrDefault(key, PersistentDataType.DOUBLE, 0.0);
      double effectiveChance = drop.chance() * luck;
      double guaranteed = Math.floor(effectiveChance);
      double remainder = effectiveChance - guaranteed;
      double amount = guaranteed;
      if (random.nextDouble() < remainder) {
         amount = guaranteed + 1.0;
      }

      if (amount > 0.0) {
         double finalAmount = amount * materialMulti;
         current += finalAmount;
         pdc.set(key, PersistentDataType.DOUBLE, current);
         player.sendActionBar(
            miniMessage.deserialize(
               "<gold><bold>RARE DROP! <reset><gray>You found <white>"
                  + NumberFormatUtil.format(finalAmount)
                  + " "
                  + drop.color()
                  + drop.displayName()
                  + "<gray>!"
            )
         );
         player.playSound(player, drop.sound(), 1.0F, 1.0F);
      } else {
         pdc.set(key, PersistentDataType.DOUBLE, current);
      }
   }

   private static void givePets(Player player) {
      PersistentDataContainer pdc = player.getPersistentDataContainer();
      double bestPet = (Double)pdc.getOrDefault(BEST_PET_KEY, PersistentDataType.DOUBLE, 0.0);
      boolean petLuckPass = (Boolean)pdc.getOrDefault(PET_LUCK_PASS_KEY, PersistentDataType.BOOLEAN, false);
      double luckMultiplier = petLuckPass ? 2.0 : 1.0;

      for (int i = PET_RARITIES.size() - 1; i >= 0; i--) {
         Field.PetRarity rarity = PET_RARITIES.get(i);
         double adjustedChance = rarity.chance() / luckMultiplier;
         if (random.nextDouble() < adjustedChance) {
            givePetReward(player, rarity);
            if (rarity.tier() > bestPet) {
               bestPet = rarity.tier();
            }
            break;
         }
      }

      pdc.set(BEST_PET_KEY, PersistentDataType.DOUBLE, bestPet);
   }

   private static void givePetReward(Player player, Field.PetRarity rarity) {
      String rarityName = rarity.name();
      String color = rarity.color();
      String odds = getOddsDisplay(rarity.chance());
      player.sendMessage(
         miniMessage.deserialize(
            "<dark_purple><bold>PET DROP!<reset> <gray>You got a " + color + rarityName + " Pet<gray>! <dark_gray>(<gray>" + odds + "<dark_gray>)"
         )
      );
      player.playSound(player, Sound.ENTITY_ITEM_PICKUP, 1.0F, 1.0F);
   }

   private static String getOddsDisplay(double chance) {
      double denom = 1.0 / chance;
      if (denom >= 1000000.0) {
         return String.format("1/%.2fm", denom / 1000000.0);
      } else {
         return denom >= 1000.0 ? String.format("1/%.2fk", denom / 1000.0) : String.format("1/%.0f", denom);
      }
   }

   private static boolean hasPermission(Player player, String permission) {
      User user = LuckPermsProvider.get().getUserManager().getUser(player.getUniqueId());
      return user.getCachedData().getPermissionData().checkPermission(permission).asBoolean();
   }

   private record MaterialDrop(String key, double chance, String displayName, String color, Sound sound, Set<String> regions) {
   }

   private record PetRarity(String name, String color, double chance, int tier) {
   }
}
