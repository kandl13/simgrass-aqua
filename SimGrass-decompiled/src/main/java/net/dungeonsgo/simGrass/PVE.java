package net.dungeonsgo.simGrass;

import java.text.DecimalFormat;
import java.time.Duration;
import net.dungeonsgo.simGrass.util.NumberFormatUtil;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.title.TitlePart;
import net.kyori.adventure.title.Title.Times;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntitySpawnEvent;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

public class PVE implements Listener {
   private static final DecimalFormat format = new DecimalFormat("0");
   private static final DecimalFormat dropFormat = new DecimalFormat("0.#");
   private static final MiniMessage miniMessage = MiniMessage.miniMessage();

   public PVE() {
   }

   @EventHandler
   public void entitySpawnEvent(EntitySpawnEvent event) {
      Entity entity = event.getEntity();
      Bukkit.getScheduler().runTaskLater(Main.getInstance(), () -> {
         this.registerEntity(entity, "Toxic Undead", 10.0, 5.0, "toxic_undead", "white", 50.0, 1.0, 10.0, 100.0);
         this.registerEntity(entity, "Toxic Crawler", 50.0, 25.0, "toxic_crawler", "green", 100.0, 2.0, 5.0, 240.0);
         this.registerEntity(entity, "Toxic Brute", 100.0, 50.0, "toxic_brute", "blue", 250.0, 3.0, 2.5, 560.0);
         this.registerEntity(entity, "Toxic Stalker", 250.0, 100.0, "toxic_stalker", "dark_purple", 500.0, 4.0, 1.0, 1600.0);
         this.registerEntity(entity, "Toxic Soldier", 500.0, 250.0, "toxic_soldier", "gold", 1000.0, 5.0, 0.75, 2400.0);
         this.registerEntity(entity, "Toxic Abomination", 1000.0, 500.0, "toxic_abomination", "light_purple", 2500.0, 6.0, 0.5, 4000.0);
         this.registerEntity(entity, "Toxic Overlord", 2500.0, 1000.0, "toxic_overlord", "aqua", 5000.0, 7.0, 0.25, 8800.0);
         this.registerEntity(entity, "Toxic King", 5000.0, 2500.0, "toxic_king", "red", 10000.0, 8.0, 0.1, 24000.0);
      }, 1L);
   }

   private void registerEntity(
      Entity entity, String spawnNameID, double health, double damage, String id, String color, double souls, double lootTier, double dropChance, double grass
   ) {
      if (entity.getCustomName() != null) {
         String nameID = entity.getCustomName();
         NamespacedKey healthKey = new NamespacedKey(Main.getInstance(), "health");
         NamespacedKey maxHealthKey = new NamespacedKey(Main.getInstance(), "max_health");
         NamespacedKey damageKey = new NamespacedKey(Main.getInstance(), "damage");
         NamespacedKey idKey = new NamespacedKey(Main.getInstance(), "id");
         NamespacedKey nameKey = new NamespacedKey(Main.getInstance(), "name");
         NamespacedKey colorKey = new NamespacedKey(Main.getInstance(), "color");
         NamespacedKey soulsDroppedKey = new NamespacedKey(Main.getInstance(), "souls_dropped");
         NamespacedKey lootTierKey = new NamespacedKey(Main.getInstance(), "loot_tier");
         NamespacedKey dropChanceKey = new NamespacedKey(Main.getInstance(), "drop_chance");
         NamespacedKey grassDroppedKey = new NamespacedKey(Main.getInstance(), "grass_dropped");
         if (nameID.contains(spawnNameID)) {
            entity.getPersistentDataContainer().set(idKey, PersistentDataType.STRING, id);
            entity.getPersistentDataContainer().set(healthKey, PersistentDataType.DOUBLE, health);
            entity.getPersistentDataContainer().set(damageKey, PersistentDataType.DOUBLE, damage);
            entity.getPersistentDataContainer().set(maxHealthKey, PersistentDataType.DOUBLE, health);
            entity.getPersistentDataContainer().set(nameKey, PersistentDataType.STRING, spawnNameID);
            entity.getPersistentDataContainer().set(colorKey, PersistentDataType.STRING, color);
            entity.getPersistentDataContainer().set(soulsDroppedKey, PersistentDataType.DOUBLE, souls);
            entity.getPersistentDataContainer().set(lootTierKey, PersistentDataType.DOUBLE, lootTier);
            entity.getPersistentDataContainer().set(dropChanceKey, PersistentDataType.DOUBLE, dropChance);
            entity.getPersistentDataContainer().set(grassDroppedKey, PersistentDataType.DOUBLE, grass);
            entity.customName(
               miniMessage.deserialize(
                  "<"
                     + color
                     + ">"
                     + spawnNameID
                     + " <dark_gray>| <red>"
                     + format.format(health)
                     + "<gray>/<red>"
                     + format.format(health)
                     + "\u2764 <dark_red>"
                     + format.format(damage)
                     + "\ud83d\udde1"
               )
            );
         }
      }
   }

   @EventHandler
   private void entityDamageByEntityEvent(EntityDamageByEntityEvent event) {
      if (event.getDamager() instanceof LivingEntity attacker) {
         if (event.getEntity() instanceof LivingEntity victim) {
            if (!(attacker instanceof Player) || !(victim instanceof Player)) {
               if (victim.getNoDamageTicks() <= 10) {
                  NamespacedKey attackerDamageKey = new NamespacedKey(Main.getInstance(), "damage");
                  NamespacedKey attackerHealthKey = new NamespacedKey(Main.getInstance(), "health");
                  NamespacedKey victimHealthKey = new NamespacedKey(Main.getInstance(), "health");
                  double attackerDamage = (Double)attacker.getPersistentDataContainer().getOrDefault(attackerDamageKey, PersistentDataType.DOUBLE, 0.0);
                  double victimHealth = (Double)victim.getPersistentDataContainer().getOrDefault(victimHealthKey, PersistentDataType.DOUBLE, 0.0);
                  victimHealth -= attackerDamage;
                  victim.getPersistentDataContainer().set(victimHealthKey, PersistentDataType.DOUBLE, victimHealth);
                  if (victim instanceof Player player) {
                     double health = (Double)player.getPersistentDataContainer()
                        .getOrDefault(new NamespacedKey(Main.getInstance(), "health"), PersistentDataType.DOUBLE, 100.0);
                     double maxHealth = (Double)player.getPersistentDataContainer()
                        .getOrDefault(new NamespacedKey(Main.getInstance(), "max_health"), PersistentDataType.DOUBLE, 100.0);
                     NamespacedKey combatTimeKey = new NamespacedKey(Main.getInstance(), "combat_time");
                     player.getPersistentDataContainer().set(combatTimeKey, PersistentDataType.DOUBLE, 5.0);
                     if (victimHealth <= 0.0) {
                        victim.getPersistentDataContainer().set(victimHealthKey, PersistentDataType.DOUBLE, maxHealth);
                        victim.teleport(new Location(Bukkit.getWorld("world"), 500.5, 150.0, 500.5, 0.0F, 0.0F));
                        ((Player)victim).playSound(victim.getLocation(), Sound.ENTITY_ZOMBIE_ATTACK_IRON_DOOR, 10.0F, 2.0F);
                        victim.sendMessage(miniMessage.deserialize("<red>You have died!"));
                        player.setHealth(20.0);
                     } else {
                        double progress = health / maxHealth;
                        if (progress > 1.0) {
                           progress = 1.0;
                        }

                        player.setHealth(progress * 20.0);
                        player.setFoodLevel(20);
                        double damage = (Double)player.getPersistentDataContainer()
                           .getOrDefault(new NamespacedKey(Main.getInstance(), "damage"), PersistentDataType.DOUBLE, 1.0);
                        player.sendActionBar(
                           MiniMessage.miniMessage()
                              .deserialize(
                                 "<red>"
                                    + format.format(health)
                                    + "<gray>/<red>"
                                    + format.format(maxHealth)
                                    + "\u2764 <gray>| <dark_red>"
                                    + format.format(damage)
                                    + "\ud83d\udde1"
                              )
                        );
                     }
                  } else {
                     boolean attackerHasLifesteal = (Double)attacker.getPersistentDataContainer()
                           .getOrDefault(new NamespacedKey(Main.getInstance(), "lifesteal"), PersistentDataType.DOUBLE, 1.0)
                        == 2.0;
                     if (attackerHasLifesteal) {
                        double attackerHealth = (Double)attacker.getPersistentDataContainer().getOrDefault(attackerHealthKey, PersistentDataType.DOUBLE, 100.0);
                        double maxHealth = (Double)attacker.getPersistentDataContainer()
                           .getOrDefault(new NamespacedKey(Main.getInstance(), "max_health"), PersistentDataType.DOUBLE, 100.0);
                        attackerHealth = Math.min(maxHealth, attackerHealth + attackerDamage);
                        attacker.sendActionBar(
                           MiniMessage.miniMessage()
                              .deserialize(
                                 "<red>"
                                    + format.format(attackerHealth)
                                    + "<gray>/<red>"
                                    + format.format(maxHealth)
                                    + "\u2764 <gray>| <dark_red>"
                                    + format.format(attackerDamage)
                                    + "\ud83d\udde1"
                              )
                        );
                        attacker.getPersistentDataContainer().set(attackerHealthKey, PersistentDataType.DOUBLE, attackerHealth);
                        attacker.setHealth(attackerHealth / maxHealth * 20.0);
                     }

                     NamespacedKey maxHealthKey = new NamespacedKey(Main.getInstance(), "max_health");
                     NamespacedKey damageKey = new NamespacedKey(Main.getInstance(), "damage");
                     NamespacedKey nameKey = new NamespacedKey(Main.getInstance(), "name");
                     NamespacedKey colorKey = new NamespacedKey(Main.getInstance(), "color");
                     double maxHealth = (Double)victim.getPersistentDataContainer().getOrDefault(maxHealthKey, PersistentDataType.DOUBLE, 0.0);
                     double damage = (Double)victim.getPersistentDataContainer().getOrDefault(damageKey, PersistentDataType.DOUBLE, 0.0);
                     String name = (String)victim.getPersistentDataContainer().getOrDefault(nameKey, PersistentDataType.STRING, "");
                     String color = (String)victim.getPersistentDataContainer().getOrDefault(colorKey, PersistentDataType.STRING, "");
                     victim.customName(
                        miniMessage.deserialize(
                           "<"
                              + color
                              + "> "
                              + name
                              + " <dark_gray>| <red>"
                              + format.format(victimHealth)
                              + "<gray>/<red>"
                              + format.format(maxHealth)
                              + "\u2764 <dark_red>"
                              + format.format(damage)
                              + "\ud83d\udde1"
                        )
                     );
                     if (victimHealth <= 0.0) {
                        victim.customName(
                           miniMessage.deserialize(
                              "<"
                                 + color
                                 + "> "
                                 + name
                                 + " <dark_gray>| <red>0<gray>/<red>"
                                 + format.format(maxHealth)
                                 + "\u2764 <dark_red>"
                                 + format.format(damage)
                                 + "\ud83d\udde1"
                           )
                        );
                        Bukkit.getScheduler().runTaskLater(Main.getInstance(), () -> victim.setHealth(0.0), 1L);
                     }
                  }
               }
            }
         }
      }
   }

   @EventHandler
   public void entityDeathEvent(EntityDeathEvent event) {
      if (!(event.getEntity() instanceof Player)) {
         Player attacker = event.getEntity().getKiller();
         if (attacker != null) {
            this.giveSouls(attacker, event.getEntity());
            this.giveLoot(attacker, event.getEntity());
         }
      }
   }

   private void giveSouls(Player attacker, LivingEntity victim) {
      PersistentDataContainer pdc = attacker.getPersistentDataContainer();
      NamespacedKey soulsKey = new NamespacedKey(Main.getInstance(), "souls");
      NamespacedKey soulMultiplierKey = new NamespacedKey(Main.getInstance(), "soul_multi");
      double souls = (Double)attacker.getPersistentDataContainer().getOrDefault(soulsKey, PersistentDataType.DOUBLE, 0.0);
      double soulMultiplier = (Double)attacker.getPersistentDataContainer().getOrDefault(soulMultiplierKey, PersistentDataType.DOUBLE, 1.0);
      double soulsToBeAdded = (Double)victim.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "souls_dropped"), PersistentDataType.DOUBLE, 1.0)
         * soulMultiplier;
      double netherBlacksmithSoulsMulti = (Double)pdc.getOrDefault(
         new NamespacedKey(Main.getInstance(), "nether_blacksmith_souls_multi"), PersistentDataType.DOUBLE, 1.0
      );
      soulsToBeAdded *= netherBlacksmithSoulsMulti;
      if (attacker.hasPermission("sg.rank.godly")) {
         soulsToBeAdded *= 8.0;
      } else if (attacker.hasPermission("sg.rank.mystic")) {
         soulsToBeAdded *= 6.0;
      } else if (attacker.hasPermission("sg.rank.legend")) {
         soulsToBeAdded *= 5.0;
      } else if (attacker.hasPermission("sg.rank.svp")) {
         soulsToBeAdded *= 4.0;
      } else if (attacker.hasPermission("sg.rank.mvp")) {
         soulsToBeAdded *= 3.0;
      } else if (attacker.hasPermission("sg.rank.vip")) {
         soulsToBeAdded *= 2.0;
      }

      boolean doubleSoulsPass = (Boolean)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "double_souls_pass"), PersistentDataType.BOOLEAN, false);
      if (doubleSoulsPass) {
         soulsToBeAdded *= 2.0;
      }

      String worldEvent = Main.getInstance().getConfig().getString("event");
      double eventMulti = 1.0;
      if (worldEvent.equalsIgnoreCase("2x-soul")) {
         eventMulti = 2.0;
      }

      boolean tree2xSouls1 = (Boolean)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "tree_2x_souls_1"), PersistentDataType.BOOLEAN, false);
      boolean tree2xSouls2 = (Boolean)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "tree_2x_souls_2"), PersistentDataType.BOOLEAN, false);
      if (tree2xSouls1) {
         soulsToBeAdded *= 2.0;
      }

      if (tree2xSouls2) {
         soulsToBeAdded *= 2.0;
      }

      soulsToBeAdded *= eventMulti;
      souls += soulsToBeAdded;
      attacker.sendTitlePart(TitlePart.TIMES, Times.times(Duration.ofMillis(0L), Duration.ofMillis(1000L), Duration.ofMillis(500L)));
      attacker.sendTitlePart(TitlePart.TITLE, miniMessage.deserialize("<dark_gray>+" + NumberFormatUtil.format(soulsToBeAdded) + "S"));
      pdc.set(soulsKey, PersistentDataType.DOUBLE, souls);
   }

   private void giveLoot(Player attacker, LivingEntity victim) {
      PersistentDataContainer attackerPDC = attacker.getPersistentDataContainer();
      PersistentDataContainer victimPDC = victim.getPersistentDataContainer();
      double lootTier = (Double)victimPDC.getOrDefault(new NamespacedKey(Main.getInstance(), "loot_tier"), PersistentDataType.DOUBLE, 1.0);
      double dropChance = (Double)victimPDC.getOrDefault(new NamespacedKey(Main.getInstance(), "drop_chance"), PersistentDataType.DOUBLE, 1.0);
      String color = (String)victimPDC.getOrDefault(new NamespacedKey(Main.getInstance(), "color"), PersistentDataType.STRING, "");
      double roll = Math.random() * 100.0;
      double lootRoll = Math.random() * 5.0;
      lootRoll = Math.floor(lootRoll);

      String lootType = switch ((int)lootRoll) {
         case 0 -> "weapon";
         case 1 -> "helmet";
         case 2 -> "chestplate";
         case 3 -> "leggings";
         case 4 -> "boots";
         default -> null;
      };
      double mobLuck = (Double)attackerPDC.getOrDefault(new NamespacedKey(Main.getInstance(), "2x_mob_luck"), PersistentDataType.DOUBLE, 1.0);
      dropChance *= mobLuck;
      boolean hasMobLuckPass = (Boolean)attackerPDC.getOrDefault(new NamespacedKey(Main.getInstance(), "mob_luck_pass"), PersistentDataType.BOOLEAN, false);
      if (hasMobLuckPass) {
         dropChance *= 2.0;
      }

      if (roll < dropChance) {
         if (lootType == null) {
            return;
         }

         NamespacedKey lootKey = new NamespacedKey(Main.getInstance(), "best_" + lootType);
         double bestLoot = (Double)attackerPDC.getOrDefault(lootKey, PersistentDataType.DOUBLE, 0.0);
         if (lootTier > bestLoot) {
            attackerPDC.set(lootKey, PersistentDataType.DOUBLE, lootTier);
            attacker.sendMessage(
               miniMessage.deserialize(
                  "<gold><bold>RARE MOB DROP!<reset> <gray>You dropped a <"
                     + color
                     + ">Tier "
                     + (int)lootTier
                     + " "
                     + lootType.substring(0, 1).toUpperCase()
                     + lootType.substring(1)
                     + "<gray>! <dark_gray>(<gray>"
                     + dropFormat.format(dropChance)
                     + "%<dark_gray>)"
               )
            );
            attacker.playSound(attacker, Sound.ENTITY_ITEM_PICKUP, 1.0F, 1.0F);
         } else {
            double grassMulti = (Double)attackerPDC.getOrDefault(new NamespacedKey(Main.getInstance(), "multi"), PersistentDataType.DOUBLE, 1.0);
            double sellMulti = (Double)attackerPDC.getOrDefault(new NamespacedKey(Main.getInstance(), "2x_sell_price"), PersistentDataType.DOUBLE, 1.0);
            grassMulti *= sellMulti;
            double sellPrice = (Double)victimPDC.getOrDefault(new NamespacedKey(Main.getInstance(), "grass_dropped"), PersistentDataType.DOUBLE, 1.0);
            sellPrice *= grassMulti;
            NamespacedKey valueKey = new NamespacedKey(Main.getInstance(), "value");
            NamespacedKey value2Key = new NamespacedKey(Main.getInstance(), "value_2");
            double value = (Double)attackerPDC.getOrDefault(valueKey, PersistentDataType.DOUBLE, 1.0);
            double value2 = (Double)attackerPDC.getOrDefault(value2Key, PersistentDataType.DOUBLE, 0.0);
            double finalValue = value + value2;
            sellPrice *= finalValue;
            String formattedSellPrice = NumberFormatUtil.format(sellPrice);
            attacker.sendMessage(
               miniMessage.deserialize(
                  "<gold><bold>DUPLICATE MOB DROP!<reset> <gray>You dropped a <"
                     + color
                     + ">Tier "
                     + (int)lootTier
                     + " "
                     + lootType.substring(0, 1).toUpperCase()
                     + lootType.substring(1)
                     + "<gray> and sold it for <green>"
                     + formattedSellPrice
                     + " Grass<gray>! <dark_gray>(<gray>"
                     + dropFormat.format(dropChance)
                     + "%<dark_gray>)"
               )
            );
            attacker.playSound(attacker, Sound.ENTITY_ITEM_PICKUP, 1.0F, 1.0F);
            NamespacedKey grassKey = new NamespacedKey(Main.getInstance(), "grass");
            double grass = (Double)attackerPDC.getOrDefault(grassKey, PersistentDataType.DOUBLE, 0.0);
            attackerPDC.set(grassKey, PersistentDataType.DOUBLE, grass + sellPrice);
         }
      }

      double petChance = 1.0 * mobLuck;
      double petRoll = Math.random() * 100.0;
      NamespacedKey bestPetKey = new NamespacedKey(Main.getInstance(), "best_pet");
      double bestPet = (Double)attackerPDC.getOrDefault(bestPetKey, PersistentDataType.DOUBLE, 1.0);
      if (hasMobLuckPass) {
         petChance *= 2.0;
      }

      if (lootTier == 8.0 && petRoll < petChance && bestPet < 19.0) {
         attackerPDC.set(new NamespacedKey(Main.getInstance(), "best_pet"), PersistentDataType.DOUBLE, 19.0);
         attacker.sendMessage(
            miniMessage.deserialize(
               "<gold><bold>RARE MOB DROP!<reset> <gray>You dropped a <rainbow>Grass Pet</rainbow>! <dark_gray>(<gray>" + petChance + "%<dark_gray>)"
            )
         );
      } else {
         if (lootTier != 8.0) {
            return;
         }

         if (!(petRoll < petChance)) {
            return;
         }

         double grassMulti = (Double)attackerPDC.getOrDefault(new NamespacedKey(Main.getInstance(), "multi"), PersistentDataType.DOUBLE, 1.0);
         double sellMulti = (Double)attackerPDC.getOrDefault(new NamespacedKey(Main.getInstance(), "2x_sell_price"), PersistentDataType.DOUBLE, 1.0);
         grassMulti *= sellMulti;
         double sellPrice = (Double)victimPDC.getOrDefault(new NamespacedKey(Main.getInstance(), "grass_dropped"), PersistentDataType.DOUBLE, 1.0);
         sellPrice *= grassMulti;
         NamespacedKey valueKey = new NamespacedKey(Main.getInstance(), "value");
         NamespacedKey value2Key = new NamespacedKey(Main.getInstance(), "value_2");
         double value = (Double)attackerPDC.getOrDefault(valueKey, PersistentDataType.DOUBLE, 1.0);
         double value2 = (Double)attackerPDC.getOrDefault(value2Key, PersistentDataType.DOUBLE, 0.0);
         double finalValue = value + value2;
         sellPrice *= finalValue;
         String formattedSellPrice = NumberFormatUtil.format(sellPrice);
         attacker.sendMessage(
            miniMessage.deserialize(
               "<gold><bold>DUPLICATE MOB DROP!<reset> <gray>You dropped a <rainbow>Grass Pet</rainbow> and sold it for <green>"
                  + formattedSellPrice
                  + " Grass<gray>! <dark_gray>(<gray>"
                  + petChance
                  + "%<dark_gray>)"
            )
         );
         attacker.playSound(attacker, Sound.ENTITY_ITEM_PICKUP, 1.0F, 1.0F);
         NamespacedKey grassKey = new NamespacedKey(Main.getInstance(), "grass");
         NamespacedKey lifetimeGrassKey = new NamespacedKey(Main.getInstance(), "lifetime_grass");
         double grass = (Double)attackerPDC.getOrDefault(grassKey, PersistentDataType.DOUBLE, 0.0);
         double lifetimeGrass = (Double)attackerPDC.getOrDefault(lifetimeGrassKey, PersistentDataType.DOUBLE, 0.0);
         attackerPDC.set(grassKey, PersistentDataType.DOUBLE, grass + sellPrice);
         attackerPDC.set(lifetimeGrassKey, PersistentDataType.DOUBLE, lifetimeGrass + sellPrice);
      }
   }
}
