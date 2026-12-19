package net.dungeonsgo.simGrass;

import de.oliver.fancyholograms.api.FancyHologramsPlugin;
import de.oliver.fancyholograms.api.HologramManager;
import de.oliver.fancyholograms.api.hologram.Hologram;
import java.text.DecimalFormat;
import java.util.Optional;
import net.dungeonsgo.simGrass.commands.AutoMineCommand;
import net.dungeonsgo.simGrass.commands.BuyCreditsCommand;
import net.dungeonsgo.simGrass.commands.CreditShopCommand;
import net.dungeonsgo.simGrass.commands.DiscordCommand;
import net.dungeonsgo.simGrass.commands.FakePetCommand;
import net.dungeonsgo.simGrass.commands.GlowCommand;
import net.dungeonsgo.simGrass.commands.Hide;
import net.dungeonsgo.simGrass.commands.MilestoneCommand;
import net.dungeonsgo.simGrass.commands.PetsCommand;
import net.dungeonsgo.simGrass.commands.SpawnCommand;
import net.dungeonsgo.simGrass.commands.StatCommand;
import net.dungeonsgo.simGrass.commands.StoreCommand;
import net.dungeonsgo.simGrass.commands.WarpCommand;
import net.dungeonsgo.simGrass.commands.WoolCommand;
import net.dungeonsgo.simGrass.commands.WorldEventCommand;
import net.dungeonsgo.simGrass.util.RefreshLBHolo;
import net.dungeonsgo.simGrass.util.VoidTP;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.Statistic;
import org.bukkit.attribute.Attribute;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Transformation;
import org.joml.AxisAngle4f;
import org.joml.Vector3f;

public final class Main extends JavaPlugin {
   private static Main instance;
   private static final DecimalFormat df = new DecimalFormat("0");
   BossBar bar = Bukkit.createBossBar("", BarColor.WHITE, BarStyle.SOLID, new BarFlag[0]);

   public Main() {
   }

   public void onEnable() {
      instance = this;
      this.saveDefaultConfig();

      try {
         LuckPerms e = LuckPermsProvider.get();
      } catch (IllegalStateException var5) {
         this.getLogger().warning("LuckPerms is not installed!");
         this.getServer().getPluginManager().disablePlugin(this);
      }

      if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
         new PapiExpansion().register();
      }

      this.getServer().getPluginManager().registerEvents(new JoinLeave(), this);
      this.getServer().getPluginManager().registerEvents(new Upgrade(), this);
      this.getServer().getPluginManager().registerEvents(new Field(), this);
      this.getServer().getPluginManager().registerEvents(new VoidTP(), this);
      this.getServer().getPluginManager().registerEvents(new Areas(), this);
      this.getServer().getPluginManager().registerEvents(new Blacksmith(), this);
      this.getServer().getPluginManager().registerEvents(new UpgradeTree(), this);
      this.getServer().getPluginManager().registerEvents(new Prestige(), this);
      this.getServer().getPluginManager().registerEvents(new PVEPrac(), this);
      this.getServer().getPluginManager().registerEvents(new Hide(), this);
      this.getServer().getPluginManager().registerEvents(new Filter(), this);
      this.getServer().getPluginManager().registerEvents(new Menu(), this);
      this.getServer().getPluginManager().registerEvents(new PVE(), this);
      RefreshLBHolo.refreshHolo();
      AutoAnnounce.init();
      this.getServer().getPluginCommand("stat").setExecutor(new StatCommand());
      this.getServer().getPluginCommand("discord").setExecutor(new DiscordCommand());
      this.getServer().getPluginCommand("buycredits").setExecutor(new BuyCreditsCommand());
      this.getServer().getPluginCommand("milestone").setExecutor(new MilestoneCommand());
      this.getServer().getPluginCommand("spawn").setExecutor(new SpawnCommand());
      this.getServer().getPluginCommand("creditshop").setExecutor(new CreditShopCommand());
      this.getServer().getPluginCommand("glow").setExecutor(new GlowCommand());
      this.getServer().getPluginCommand("store").setExecutor(new StoreCommand());
      this.getServer().getPluginCommand("pets").setExecutor(new PetsCommand());
      this.getServer().getPluginCommand("automine").setExecutor(new AutoMineCommand());
      this.getServer().getPluginCommand("fakepet").setExecutor(new FakePetCommand());
      this.getServer().getPluginCommand("warp").setExecutor(new WarpCommand());
      this.getServer().getPluginCommand("hide").setExecutor(new Hide());
      this.getServer().getPluginCommand("wool").setExecutor(new WoolCommand());
      this.getServer().getPluginCommand("worldevent").setExecutor(new WorldEventCommand());
      WorldEventCommand.setEventOnLoad();
      this.getServer().broadcast(MiniMessage.miniMessage().deserialize("<green><bold> | </bold>Reloaded SimGrass!"));
      JoinLeave.spawnAllPets();
      Blacksmith.initPrices();

      for (Player player : Bukkit.getOnlinePlayers()) {
         JoinLeave.setStatsOnJoin(player);
         NamespacedKey isOnCooldownKey = new NamespacedKey(getInstance(), "is_on_cooldown");
         player.getPersistentDataContainer().set(isOnCooldownKey, PersistentDataType.BOOLEAN, false);
         player.closeInventory();
         player.getAttribute(Attribute.ATTACK_SPEED).setBaseValue(100.0);
         NamespacedKey isInCombatKey = new NamespacedKey(getInstance(), "is_in_combat");
         player.getPersistentDataContainer().set(isInCombatKey, PersistentDataType.BOOLEAN, false);
      }

      (new BukkitRunnable() {
            public void run() {
               String event = WorldEventCommand.getEvent();
               BarColor color = BarColor.WHITE;
               String barTitle = "\u00a77World Event: None!";
               if (event.equalsIgnoreCase("none")) {
                  color = BarColor.WHITE;
                  barTitle = "\u00a77World Event: None!";
               } else if (event.equalsIgnoreCase("2x-grass")) {
                  color = BarColor.GREEN;
                  barTitle = "\u00a77World Event: \u00a7a2x Grass";
               } else if (event.equalsIgnoreCase("2x-rebirth")) {
                  color = BarColor.RED;
                  barTitle = "\u00a77World Event: \u00a7c2x Rebirth";
               } else if (event.equalsIgnoreCase("2x-soul")) {
                  color = BarColor.PURPLE;
                  barTitle = "\u00a77World Event: \u00a782x Soul";
               }

               Main.this.bar.setColor(color);
               Main.this.bar.setTitle(barTitle);
               Main.this.bar.setProgress(1.0);

               for (Player player : Bukkit.getOnlinePlayers()) {
                  double hours = player.getStatistic(Statistic.PLAY_ONE_MINUTE) / 72000.0;
                  player.getPersistentDataContainer().set(new NamespacedKey(Main.getInstance(), "hours_played"), PersistentDataType.DOUBLE, hours);
                  Level.updatePlayerLevel(player);
                  Multiplier.updatePlayerMultiplier(player);
                  AutoMoneyGrass.giveMoneyGrass(player);
                  HologramManager manager = FancyHologramsPlugin.get().getHologramManager();
                  Optional<Hologram> optionalHolo = manager.getHologram("T_portable_grass_clicker_info");
                  if (optionalHolo.isPresent()) {
                     Hologram holo = optionalHolo.get();
                     holo.forceUpdate();
                     holo.queueUpdate();
                  }

                  Main.this.bar.addPlayer(player);
                  NamespacedKey healthkey = new NamespacedKey(Main.getInstance(), "health");
                  NamespacedKey maxHealthKey = new NamespacedKey(Main.getInstance(), "max_health");
                  NamespacedKey combatTimeKey = new NamespacedKey(Main.getInstance(), "combat_time");
                  NamespacedKey damageKey = new NamespacedKey(Main.getInstance(), "damage");
                  NamespacedKey damageMultiKey = new NamespacedKey(Main.getInstance(), "damage_multi");
                  double health = (Double)player.getPersistentDataContainer().getOrDefault(healthkey, PersistentDataType.DOUBLE, 100.0);
                  double maxHealth = (Double)player.getPersistentDataContainer().getOrDefault(maxHealthKey, PersistentDataType.DOUBLE, 100.0);
                  double combatTime = (Double)player.getPersistentDataContainer().getOrDefault(combatTimeKey, PersistentDataType.DOUBLE, 0.0);
                  double damage = (Double)player.getPersistentDataContainer().getOrDefault(damageKey, PersistentDataType.DOUBLE, 1.0);
                  double damageMulti = (Double)player.getPersistentDataContainer().getOrDefault(damageMultiKey, PersistentDataType.DOUBLE, 1.0);
                  double healAmount = maxHealth / 10.0;
                  double bestWeapon = (Double)player.getPersistentDataContainer()
                     .getOrDefault(new NamespacedKey(Main.getInstance(), "best_weapon"), PersistentDataType.DOUBLE, 0.0);
                  double bestHelmet = (Double)player.getPersistentDataContainer()
                     .getOrDefault(new NamespacedKey(Main.getInstance(), "best_helmet"), PersistentDataType.DOUBLE, 0.0);
                  double bestChestplate = (Double)player.getPersistentDataContainer()
                     .getOrDefault(new NamespacedKey(Main.getInstance(), "best_chestplate"), PersistentDataType.DOUBLE, 0.0);
                  double bestLeggings = (Double)player.getPersistentDataContainer()
                     .getOrDefault(new NamespacedKey(Main.getInstance(), "best_leggings"), PersistentDataType.DOUBLE, 0.0);
                  double bestBoots = (Double)player.getPersistentDataContainer()
                     .getOrDefault(new NamespacedKey(Main.getInstance(), "best_boots"), PersistentDataType.DOUBLE, 0.0);
                  double weaponDamage = 0.0;
                  double helmetHealth = 0.0;
                  double chestplateHealth = 0.0;
                  double leggingsHealth = 0.0;
                  double bootsHealth = 0.0;

                  weaponDamage = switch ((int)bestWeapon) {
                     case 1 -> 5.0;
                     case 2 -> 10.0;
                     case 3 -> 25.0;
                     case 4 -> 50.0;
                     case 5 -> 100.0;
                     case 6 -> 250.0;
                     case 7 -> 500.0;
                     case 8 -> 1000.0;
                     default -> 0.0;
                  };

                  helmetHealth = switch ((int)bestHelmet) {
                     case 1 -> 50.0;
                     case 2 -> 100.0;
                     case 3 -> 250.0;
                     case 4 -> 500.0;
                     case 5 -> 1000.0;
                     case 6 -> 2500.0;
                     case 7 -> 5000.0;
                     case 8 -> 10000.0;
                     default -> 0.0;
                  };

                  chestplateHealth = switch ((int)bestChestplate) {
                     case 1 -> 50.0;
                     case 2 -> 100.0;
                     case 3 -> 250.0;
                     case 4 -> 500.0;
                     case 5 -> 1000.0;
                     case 6 -> 2500.0;
                     case 7 -> 5000.0;
                     case 8 -> 10000.0;
                     default -> 0.0;
                  };

                  leggingsHealth = switch ((int)bestLeggings) {
                     case 1 -> 50.0;
                     case 2 -> 100.0;
                     case 3 -> 255.0;
                     case 4 -> 500.0;
                     case 5 -> 1000.0;
                     case 6 -> 2500.0;
                     case 7 -> 5000.0;
                     case 8 -> 10000.0;
                     default -> 0.0;
                  };

                  bootsHealth = switch ((int)bestBoots) {
                     case 1 -> 50.0;
                     case 2 -> 100.0;
                     case 3 -> 250.0;
                     case 4 -> 500.0;
                     case 5 -> 1000.0;
                     case 6 -> 2500.0;
                     case 7 -> 5000.0;
                     case 8 -> 10000.0;
                     default -> 0.0;
                  };
                  maxHealth = 100.0 + helmetHealth + chestplateHealth + leggingsHealth + bootsHealth;
                  damage = (1.0 + weaponDamage) * damageMulti;
                  player.getPersistentDataContainer().set(damageKey, PersistentDataType.DOUBLE, damage);
                  player.getPersistentDataContainer().set(maxHealthKey, PersistentDataType.DOUBLE, maxHealth);
                  if (combatTime > 0.0) {
                     player.getPersistentDataContainer().set(combatTimeKey, PersistentDataType.DOUBLE, --combatTime);
                  }

                  if (combatTime <= 0.0 && health < maxHealth) {
                     health = Math.min(maxHealth, health + healAmount);
                     player.getPersistentDataContainer().set(healthkey, PersistentDataType.DOUBLE, health);
                     player.sendActionBar(
                        MiniMessage.miniMessage()
                           .deserialize(
                              "<red>"
                                 + Main.df.format(health)
                                 + "<gray>/<red>"
                                 + Main.df.format(maxHealth)
                                 + "\u2764 <gray>| <dark_red>"
                                 + Main.df.format(damage)
                                 + "\ud83d\udde1"
                           )
                     );
                  }

                  double displayHP = health / maxHealth;
                  if (displayHP > 1.0) {
                     displayHP = 1.0;
                  }

                  player.setHealth(displayHP * 20.0);
               }
            }
         })
         .runTaskTimer(this, 0L, 20L);
      (new BukkitRunnable() {
            public void run() {
               for (Player player : Bukkit.getOnlinePlayers()) {
                  ItemDisplay pet = JoinLeave.getPet(player);
                  if (pet != null) {
                     double bestPet = (Double)player.getPersistentDataContainer()
                        .getOrDefault(new NamespacedKey(Main.getInstance(), "best_pet"), PersistentDataType.DOUBLE, 0.0);
                     if (bestPet == 0.0) {
                        pet.setItemStack(ItemStack.of(Material.AIR, 1));
                     } else if (bestPet == 1.0 || bestPet == 9.0) {
                        pet.setItemStack(ItemStack.of(Material.WHITE_CONCRETE_POWDER, 1));
                     } else if (bestPet == 2.0 || bestPet == 10.0) {
                        pet.setItemStack(ItemStack.of(Material.LIME_CONCRETE_POWDER, 1));
                     } else if (bestPet == 3.0 || bestPet == 11.0) {
                        pet.setItemStack(ItemStack.of(Material.BLUE_CONCRETE_POWDER, 1));
                     } else if (bestPet == 4.0 || bestPet == 12.0) {
                        pet.setItemStack(ItemStack.of(Material.PURPLE_CONCRETE_POWDER, 1));
                     } else if (bestPet == 5.0 || bestPet == 13.0) {
                        pet.setItemStack(ItemStack.of(Material.ORANGE_CONCRETE_POWDER, 1));
                     } else if (bestPet == 6.0 || bestPet == 14.0) {
                        pet.setItemStack(ItemStack.of(Material.PINK_CONCRETE_POWDER, 1));
                     } else if (bestPet == 7.0 || bestPet == 15.0) {
                        pet.setItemStack(ItemStack.of(Material.LIGHT_BLUE_CONCRETE_POWDER, 1));
                     } else if (bestPet == 8.0 || bestPet == 16.0) {
                        pet.setItemStack(ItemStack.of(Material.RED_CONCRETE_POWDER, 1));
                     } else if (bestPet != 17.0 && bestPet != 18.0) {
                        pet.setItemStack(ItemStack.of(Material.GRASS_BLOCK, 1));
                     } else {
                        pet.setItemStack(ItemStack.of(Material.BLACK_CONCRETE, 1));
                     }

                     if (bestPet >= 9.0 && bestPet <= 17.0) {
                        pet.getWorld().spawnParticle(Particle.WAX_ON, pet.getLocation().subtract(0.0, 0.05, 0.0), 1, 0.0, 0.0, 0.0, 0.0);
                     }

                     pet.setInterpolationDelay(0);
                     pet.setInterpolationDuration(5);
                     pet.setTeleportDuration(5);
                     Location pLoc = player.getLocation().add(0.0, 1.0, 0.0);
                     Location petLoc = pet.getLocation();
                     double yawRad = Math.toRadians(pLoc.getYaw());
                     double backX = Math.sin(yawRad);
                     double backZ = -Math.cos(yawRad);
                     Location targetGoal = pLoc.clone().add(backX * 1.4, 0.0, backZ * 1.4).add(0.0, 0.25, 0.0);
                     double distance = petLoc.distance(targetGoal);
                     if (distance > 10.0) {
                        targetGoal.setDirection(pLoc.toVector().subtract(targetGoal.toVector()));
                        pet.teleport(targetGoal);
                     } else {
                        double followSpeed = 0.2;
                        double newX = petLoc.getX() + (targetGoal.getX() - petLoc.getX()) * followSpeed;
                        double newY = petLoc.getY() + (targetGoal.getY() - petLoc.getY()) * followSpeed;
                        double newZ = petLoc.getZ() + (targetGoal.getZ() - petLoc.getZ()) * followSpeed;
                        Location nextStep = new Location(pLoc.getWorld(), newX, newY, newZ);
                        nextStep.setDirection(pLoc.toVector().subtract(nextStep.toVector()));
                        pet.teleport(nextStep);
                     }

                     long time = System.currentTimeMillis();
                     float bob = (float)Math.sin(time / 300.0) * 0.15F;
                     float pulse = 0.5F + (float)Math.sin(time / 600.0) * 0.05F;
                     float tilt = (float)Math.toRadians(Math.sin(time / 500.0) * 5.0);
                     Transformation tr = new Transformation(
                        new Vector3f(0.0F, bob, 0.0F),
                        new AxisAngle4f(tilt, 0.0F, 0.0F, 1.0F),
                        new Vector3f(pulse, pulse, pulse).add(0.25F, 0.25F, 0.25F),
                        new AxisAngle4f(0.0F, 0.0F, 0.0F, 1.0F)
                     );
                     pet.setTransformation(tr);
                  }
               }
            }
         })
         .runTaskTimer(this, 0L, 2L);
      (new BukkitRunnable() {
            public void run() {
               for (Player player : Bukkit.getOnlinePlayers()) {
                  if ((Boolean)player.getPersistentDataContainer()
                     .getOrDefault(new NamespacedKey(Main.getInstance(), "tree_1_percent_grass_per_min"), PersistentDataType.BOOLEAN, false)) {
                     double grass = (Double)player.getPersistentDataContainer()
                        .getOrDefault(new NamespacedKey(Main.getInstance(), "grass"), PersistentDataType.DOUBLE, 0.0);
                     player.getPersistentDataContainer().set(new NamespacedKey(Main.getInstance(), "grass"), PersistentDataType.DOUBLE, grass + grass * 0.01);
                  }
               }
            }
         })
         .runTaskTimer(this, 0L, 1200L);
      (new BukkitRunnable() {
            public void run() {
               for (Player player : Bukkit.getOnlinePlayers()) {
                  boolean isAutoMining = (Boolean)player.getPersistentDataContainer()
                     .getOrDefault(new NamespacedKey(Main.getInstance(), "auto_mine"), PersistentDataType.BOOLEAN, false);
                  if (isAutoMining) {
                     Field.simulateBreak(player, player.getLocation(), true);
                  }
               }
            }
         })
         .runTaskTimer(this, 0L, 1L);
   }

   public void onDisable() {
      JoinLeave.killAllPets();
      this.bar.removeAll();

      for (Player player : Bukkit.getOnlinePlayers()) {
         this.bar.removePlayer(player);
      }
   }

   public static Main getInstance() {
      return instance;
   }
}
