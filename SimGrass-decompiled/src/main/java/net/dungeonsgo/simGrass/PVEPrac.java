package net.dungeonsgo.simGrass;

import de.oliver.fancyholograms.api.FancyHologramsPlugin;
import de.oliver.fancyholograms.api.HologramManager;
import de.oliver.fancyholograms.api.hologram.Hologram;
import dev.triumphteam.gui.builder.gui.ChestGuiBuilder;
import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import java.text.DecimalFormat;
import java.time.Duration;
import java.util.Collection;
import java.util.Optional;
import java.util.Random;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.trait.SkinTrait;
import net.dungeonsgo.simGrass.util.NumberFormatUtil;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.title.TitlePart;
import net.kyori.adventure.title.Title.Times;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.entity.Interaction;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.scheduler.BukkitRunnable;

public class PVEPrac implements Listener {
   private static final MiniMessage miniMessage = MiniMessage.miniMessage();
   private static final DecimalFormat formatOne = new DecimalFormat("#.#");
   private static final DecimalFormat formatWhole = new DecimalFormat("#");
   private static final Random random = new Random();
   private static double hits = 0.0;

   public PVEPrac() {
   }

   @EventHandler
   public void onRightClickNPC(PlayerInteractAtEntityEvent event) {
      if (event.getRightClicked() instanceof LivingEntity victim) {
         if (victim.getScoreboardTags().contains("CITIZENS_NPC")) {
            if (event.getHand().equals(EquipmentSlot.HAND)) {
               if (victim.getName().equals("grass_mob")) {
                  Player attacker = event.getPlayer();
                  final PersistentDataContainer pdc = attacker.getPersistentDataContainer();
                  final NamespacedKey isOnCooldownKey = new NamespacedKey(Main.getInstance(), "is_on_cooldown");
                  boolean isOnCooldown = (Boolean)pdc.getOrDefault(isOnCooldownKey, PersistentDataType.BOOLEAN, false);
                  if (!isOnCooldown) {
                     pdc.set(isOnCooldownKey, PersistentDataType.BOOLEAN, true);
                     (new BukkitRunnable() {
                        public void run() {
                           pdc.set(isOnCooldownKey, PersistentDataType.BOOLEAN, false);
                        }
                     }).runTaskLater(Main.getInstance(), 4L);
                     hits++;
                     victim.damage(0.1);
                     victim.setNoDamageTicks(0);
                     attacker.swingMainHand();
                     NamespacedKey soulsKey = new NamespacedKey(Main.getInstance(), "souls");
                     NamespacedKey soulMultiplierKey = new NamespacedKey(Main.getInstance(), "soul_multi");
                     double souls = (Double)attacker.getPersistentDataContainer().getOrDefault(soulsKey, PersistentDataType.DOUBLE, 0.0);
                     double soulMultiplier = (Double)attacker.getPersistentDataContainer().getOrDefault(soulMultiplierKey, PersistentDataType.DOUBLE, 1.0);
                     double soulsToBeAdded = 1.0 * soulMultiplier;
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

                     boolean doubleSoulsPass = (Boolean)pdc.getOrDefault(
                        new NamespacedKey(Main.getInstance(), "double_souls_pass"), PersistentDataType.BOOLEAN, false
                     );
                     if (doubleSoulsPass) {
                        soulsToBeAdded *= 2.0;
                     }

                     String worldEvent = Main.getInstance().getConfig().getString("event");
                     double eventMulti = 1.0;
                     if (worldEvent.equalsIgnoreCase("2x-soul")) {
                        eventMulti = 2.0;
                     }

                     boolean tree2xSouls1 = (Boolean)pdc.getOrDefault(
                        new NamespacedKey(Main.getInstance(), "tree_2x_souls_1"), PersistentDataType.BOOLEAN, false
                     );
                     boolean tree2xSouls2 = (Boolean)pdc.getOrDefault(
                        new NamespacedKey(Main.getInstance(), "tree_2x_souls_2"), PersistentDataType.BOOLEAN, false
                     );
                     if (tree2xSouls1) {
                        soulsToBeAdded *= 2.0;
                     }

                     if (tree2xSouls2) {
                        soulsToBeAdded *= 2.0;
                     }

                     soulsToBeAdded *= eventMulti;
                     attacker.sendTitlePart(TitlePart.TIMES, Times.times(Duration.ofMillis(0L), Duration.ofMillis(1000L), Duration.ofMillis(500L)));
                     attacker.sendTitlePart(TitlePart.TITLE, miniMessage.deserialize("<dark_gray>+" + NumberFormatUtil.format(soulsToBeAdded) + "S"));
                     souls += soulsToBeAdded;
                     this.giveTokens(attacker);
                     attacker.getPersistentDataContainer().set(soulsKey, PersistentDataType.DOUBLE, souls);
                     HologramManager manager = FancyHologramsPlugin.get().getHologramManager();
                     Optional<Hologram> optionalHolo = manager.getHologram("T_pve_info");
                     if (optionalHolo.isPresent()) {
                        Hologram holo = optionalHolo.get();
                        holo.forceUpdate();
                        holo.queueUpdate();
                     }

                     if (hits % 1000.0 == 0.0) {
                        Collection<? extends Player> online = Bukkit.getOnlinePlayers();
                        if (online.isEmpty()) {
                           return;
                        }

                        String randomPlayer = online.stream().skip(random.nextInt(online.size())).findFirst().get().getName();
                        NPC npc = CitizensAPI.getNPCRegistry().getById(16);
                        if (npc == null) {
                           return;
                        }

                        SkinTrait skin = (SkinTrait)npc.getOrAddTrait(SkinTrait.class);
                        skin.setSkinName(randomPlayer, true);
                        if (npc.isSpawned()) {
                           npc.despawn();
                           npc.spawn(npc.getStoredLocation());
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @EventHandler
   public void cancelGlobalDamage(EntityDamageByEntityEvent event) {
      if (event.getEntity() instanceof LivingEntity victim) {
         if (event.getDamager() instanceof Player) {
            if (victim.getScoreboardTags().contains("CITIZENS_NPC")) {
               event.setCancelled(true);
            }
         }
      }
   }

   @EventHandler
   public void entityDamageByEntityEvent(EntityDamageByEntityEvent event) {
      if (event.getDamager() instanceof LivingEntity attacker) {
         if (event.getEntity() instanceof LivingEntity victim) {
            event.setDamage(0.0);
         }
      }
   }

   @EventHandler
   public void entityDamageEvent(EntityDamageEvent event) {
      if (!event.getEntity().getScoreboardTags().contains("CITIZENS_NPC")) {
         if (event.getCause() != DamageCause.ENTITY_ATTACK) {
            event.setCancelled(true);
         }
      }
   }

   @EventHandler
   public void playerInteractEvent(PlayerInteractAtEntityEvent event) {
      if (event.getHand().equals(EquipmentSlot.HAND)) {
         if (event.getRightClicked() instanceof Interaction interaction) {
            if (interaction.getScoreboardTags().contains("token_menu")) {
               event.setCancelled(true);
               Player player = event.getPlayer();
               this.makeGui(player);
            }
         }
      }
   }

   private void makeGui(Player player) {
      Gui gui = ((ChestGuiBuilder)((ChestGuiBuilder)Gui.gui().rows(5)).title(Component.text("Tokens"))).create();
      gui.setDefaultClickAction(event1 -> event1.setCancelled(true));
      ItemStack fillerItemStack = ItemStack.of(Material.GRAY_STAINED_GLASS_PANE);
      ItemMeta data = fillerItemStack.getItemMeta();
      data.setHideTooltip(true);
      fillerItemStack.setItemMeta(data);
      gui.getFiller().fill(ItemBuilder.from(fillerItemStack).asGuiItem());
      gui.setItem(10, this.makeGuiItem(player, Material.LIGHT_GRAY_DYE, "white", "Common", 100.0, 9));
      gui.setItem(11, this.makeGuiItem(player, Material.LIME_DYE, "green", "Uncommon", 250.0, 10));
      gui.setItem(12, this.makeGuiItem(player, Material.BLUE_DYE, "blue", "Rare", 500.0, 11));
      gui.setItem(14, this.makeGuiItem(player, Material.PURPLE_DYE, "dark_purple", "Epic", 1000.0, 12));
      gui.setItem(15, this.makeGuiItem(player, Material.ORANGE_DYE, "gold", "Legendary", 2500.0, 13));
      gui.setItem(16, this.makeGuiItem(player, Material.PINK_DYE, "light_purple", "Mythic", 5000.0, 14));
      gui.setItem(30, this.makeGuiItem(player, Material.LIGHT_BLUE_DYE, "aqua", "Divine", 10000.0, 15));
      gui.setItem(31, this.makeGuiItem(player, Material.RED_DYE, "red", "Special", 25000.0, 16));
      gui.setItem(32, this.makeGuiItem(player, Material.GRAY_DYE, "dark_gray", "Secret", 50000.0, 17));
      gui.open(player);
   }

   private void giveTokens(Player player) {
      PersistentDataContainer pdc = player.getPersistentDataContainer();
      double luck = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "boss_luck"), PersistentDataType.DOUBLE, 1.0);
      double doubleDropChance = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "double_drop_chance"), PersistentDataType.DOUBLE, 0.0) / 100.0;
      double pristineChance = (Double)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "pristine"), PersistentDataType.DOUBLE, 0.0) / 100.0;
      boolean bossLuckPass = (Boolean)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "boss_luck_pass"), PersistentDataType.BOOLEAN, false);
      if (bossLuckPass) {
         luck *= 2.0;
      }

      boolean tree2xBossLuck = (Boolean)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "tree_2x_boss_luck"), PersistentDataType.BOOLEAN, false);
      if (tree2xBossLuck) {
         luck *= 2.0;
      }

      record Token(NamespacedKey key, double chance, String name, String color) {
      }

      Token[] tokens = new Token[]{
         new Token(new NamespacedKey(Main.getInstance(), "common_loot_tokens"), 1.0E-4, "Common Token", "white"),
         new Token(new NamespacedKey(Main.getInstance(), "uncommon_loot_tokens"), 4.0E-5, "Uncommon Token", "green"),
         new Token(new NamespacedKey(Main.getInstance(), "rare_loot_tokens"), 2.0E-5, "Rare Token", "blue"),
         new Token(new NamespacedKey(Main.getInstance(), "epic_loot_tokens"), 1.0E-5, "Epic Token", "dark_purple"),
         new Token(new NamespacedKey(Main.getInstance(), "legendary_loot_tokens"), 4.0E-6, "Legendary Token", "gold"),
         new Token(new NamespacedKey(Main.getInstance(), "mythic_loot_tokens"), 2.0E-6, "Mythic Token", "light_purple"),
         new Token(new NamespacedKey(Main.getInstance(), "divine_loot_tokens"), 1.0E-6, "Divine Token", "aqua"),
         new Token(new NamespacedKey(Main.getInstance(), "special_loot_tokens"), 4.0E-7, "Special Token", "red"),
         new Token(new NamespacedKey(Main.getInstance(), "secret_loot_tokens"), 2.0E-7, "Secret Token", "dark_gray")
      };

      for (int i = 0; i < tokens.length; i++) {
         Token token = tokens[i];
         double chance = token.chance * luck;
         if (Math.random() < chance) {
            double amount = 1.0;
            boolean pristineProc = false;
            boolean doubleDropProc = false;
            if (Math.random() < pristineChance) {
               pristineProc = true;
               if (i == tokens.length - 1) {
                  amount *= 2.0;
               } else {
                  token = tokens[i + 1];
                  amount = 1.0;
               }
            }

            if (Math.random() < doubleDropChance) {
               doubleDropProc = true;
               amount *= 2.0;
            }

            double current = (Double)pdc.getOrDefault(token.key, PersistentDataType.DOUBLE, 0.0);
            pdc.set(token.key, PersistentDataType.DOUBLE, current + amount);
            player.sendMessage(
               miniMessage.deserialize("<dark_gray><bold>TOKEN DROP!<reset> <gray>You got a <" + token.color.toLowerCase() + ">" + token.name + "<gray>!")
            );
            player.playSound(player, Sound.ENTITY_ITEM_PICKUP, 1.0F, 1.0F);
            if (pristineProc) {
               player.sendMessage(miniMessage.deserialize("<yellow><bold>PRISTINE PROC!<reset> Your token was upgraded!"));
            }

            if (doubleDropProc) {
               player.sendMessage(miniMessage.deserialize("<yellow><bold>DOUBLE DROP!<reset> You received twice as many tokens!"));
            }
         }
      }
   }

   private GuiItem makeGuiItem(Player player, Material material, String color, String rarity, double soulAmount, int petId) {
      NamespacedKey tokenKey = new NamespacedKey(Main.getInstance(), rarity.toLowerCase() + "_loot_tokens");
      double openTokenAmount = (Double)player.getPersistentDataContainer().getOrDefault(tokenKey, PersistentDataType.DOUBLE, 0.0);
      GuiItem item = ((ItemBuilder)((ItemBuilder)ItemBuilder.from(material).name(miniMessage.deserialize("<!italic><" + color + ">" + rarity + " Loot Token")))
            .lore(
               new Component[]{
                  miniMessage.deserialize(""),
                  miniMessage.deserialize("<!italic><yellow><bold>LOOT POOL"),
                  miniMessage.deserialize("<!italic><dark_gray> - <gray>95% <white>+" + formatWhole.format(soulAmount) + " <dark_gray>Souls"),
                  miniMessage.deserialize(
                     "<!italic><dark_gray> - <gray>4% <white>Permanent +" + formatOne.format(soulAmount / 100.0) + " <white>Loot Box Grass Multi"
                  ),
                  miniMessage.deserialize("<!italic><dark_gray> - <gray>1% <gold>Golden <" + color + ">" + rarity + " Pet"),
                  miniMessage.deserialize(""),
                  miniMessage.deserialize("<!italic><white>You have " + formatWhole.format(openTokenAmount) + " <" + color + ">" + rarity + " Loot Tokens")
               }
            ))
         .asGuiItem();
      item.setAction(
         event -> {
            event.setCancelled(true);
            Player playerWhoClicked = (Player)event.getWhoClicked();
            PersistentDataContainer pdc = playerWhoClicked.getPersistentDataContainer();
            double tokenAmount = (Double)pdc.getOrDefault(tokenKey, PersistentDataType.DOUBLE, 0.0);
            if (tokenAmount >= 1.0) {
               NamespacedKey soulsKey = new NamespacedKey(Main.getInstance(), "souls");
               NamespacedKey soulMultiplierKey = new NamespacedKey(Main.getInstance(), "soul_multi");
               NamespacedKey lootBoxGrassMultiKey = new NamespacedKey(Main.getInstance(), "loot_box_grass_multi");
               NamespacedKey goldenPetsKey = new NamespacedKey(Main.getInstance(), rarity.toLowerCase() + "_golden_pets");
               NamespacedKey bestPetKey = new NamespacedKey(Main.getInstance(), "best_pet");
               double souls = (Double)pdc.getOrDefault(soulsKey, PersistentDataType.DOUBLE, 0.0);
               double soulMultiplier = (Double)pdc.getOrDefault(soulMultiplierKey, PersistentDataType.DOUBLE, 1.0);
               double lootBoxGrassMulti = (Double)pdc.getOrDefault(lootBoxGrassMultiKey, PersistentDataType.DOUBLE, 1.0);
               double goldenPets = (Double)pdc.getOrDefault(goldenPetsKey, PersistentDataType.DOUBLE, 0.0);
               double bestPet = (Double)pdc.getOrDefault(bestPetKey, PersistentDataType.DOUBLE, 0.0);
               boolean tree2xSouls1 = (Boolean)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "tree_2x_souls_1"), PersistentDataType.BOOLEAN, false);
               boolean tree2xSouls2 = (Boolean)pdc.getOrDefault(new NamespacedKey(Main.getInstance(), "tree_2x_souls_2"), PersistentDataType.BOOLEAN, false);
               if (tree2xSouls1) {
                  soulMultiplier *= 2.0;
               }

               if (tree2xSouls2) {
                  soulMultiplier *= 2.0;
               }

               double netherBlacksmithSoulsMulti = (Double)pdc.getOrDefault(
                  new NamespacedKey(Main.getInstance(), "nether_blacksmith_souls_multi"), PersistentDataType.DOUBLE, 1.0
               );
               soulMultiplier *= netherBlacksmithSoulsMulti;
               String worldEvent = Main.getInstance().getConfig().getString("event");
               double eventMulti = 1.0;
               if (worldEvent.equalsIgnoreCase("2x-soul")) {
                  eventMulti = 2.0;
               }

               soulMultiplier *= eventMulti;
               double lootBoxGrassMultiToIncreaseBy = soulAmount / 100.0;
               pdc.set(tokenKey, PersistentDataType.DOUBLE, tokenAmount - 1.0);
               player.playSound(player, Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0F, 1.0F);
               int roll = random.nextInt(1, 101);
               if (roll <= 95) {
                  souls += soulAmount * soulMultiplier;
                  player.sendMessage(
                     miniMessage.deserialize(
                        "<dark_gray><bold>TOKEN USE!<reset> <gray>You used a <"
                           + color
                           + ">"
                           + rarity
                           + " Loot Token <gray>and recieved <dark_gray>"
                           + NumberFormatUtil.format(soulAmount * soulMultiplier)
                           + " Souls<gray>! <dark_gray>(<gray>95%<dark_gray>)"
                     )
                  );
               } else if (roll <= 99) {
                  lootBoxGrassMulti += lootBoxGrassMultiToIncreaseBy;
                  player.sendMessage(
                     miniMessage.deserialize(
                        "<dark_gray><bold>TOKEN USE!<reset> <gray>You used a <"
                           + color
                           + ">"
                           + rarity
                           + " Loot Token <gray>and recieved <dark_gray>+"
                           + formatOne.format(lootBoxGrassMultiToIncreaseBy)
                           + " LB Grass Multi<gray>! <dark_gray>(<gray>4% chance<dark_gray>)"
                     )
                  );
                  HologramManager manager = FancyHologramsPlugin.get().getHologramManager();
                  Optional<Hologram> optionalHolo = manager.getHologram("T_pve_info");
                  if (optionalHolo.isPresent()) {
                     Hologram holo = optionalHolo.get();
                     holo.forceUpdate();
                     holo.queueUpdate();
                  }
               } else if (roll <= 100) {
                  if (bestPet < petId) {
                     bestPet = petId;
                  }

                  goldenPets++;
                  player.sendMessage(
                     miniMessage.deserialize(
                        "<dark_gray><bold>TOKEN USE!<reset> <gray>You used a <"
                           + color
                           + ">"
                           + rarity
                           + " Loot Token <gray>and recieved <gold>Golden <"
                           + color
                           + ">"
                           + rarity
                           + " Pet<gray>! <dark_gray>(<gray>1% chance<dark_gray>)"
                     )
                  );
               }

               player.getPersistentDataContainer().set(soulsKey, PersistentDataType.DOUBLE, souls);
               player.getPersistentDataContainer().set(lootBoxGrassMultiKey, PersistentDataType.DOUBLE, lootBoxGrassMulti);
               player.getPersistentDataContainer().set(goldenPetsKey, PersistentDataType.DOUBLE, goldenPets);
               player.getPersistentDataContainer().set(bestPetKey, PersistentDataType.DOUBLE, bestPet);
            } else {
               player.sendActionBar(
                  miniMessage.deserialize("<dark_gray><bold>TOKEN USE!<reset> <gray>You don't have any <" + color + ">" + rarity + " Loot Tokens!")
               );
               player.playSound(player, Sound.ENTITY_VILLAGER_NO, 1.0F, 1.0F);
            }

            this.makeGui(player);
         }
      );
      return item;
   }
}
