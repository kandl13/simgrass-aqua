package net.dungeonsgo.simGrass;

import dev.triumphteam.gui.builder.gui.ChestGuiBuilder;
import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import java.util.List;
import java.util.Set;
import net.dungeonsgo.simGrass.util.WorldGuardUtil;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.raidstone.wgevents.events.RegionEnteredEvent;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.util.Vector;

public class Areas implements Listener {
   private static final MiniMessage miniMessage = MiniMessage.miniMessage();
   private static final List<Areas.AreaRequirement> AREA_REQUIREMENTS = List.of(
      new Areas.AreaRequirement("rebirth_island", 1.0, 0.0, 0.0),
      new Areas.AreaRequirement("blacksmith_island", 1000000.0, 0.0, 0.0),
      new Areas.AreaRequirement("desert_island", 1.0E9, 75.0, 0.0),
      new Areas.AreaRequirement("automation_island", 1.0E7, 25.0, 0.0),
      new Areas.AreaRequirement("parkour_island", 5.0E12, 500.0, 0.0),
      new Areas.AreaRequirement("pve_practice_island", 0.0, 1000.0, 0.0),
      new Areas.AreaRequirement("soul_tree_island", 0.0, 1500.0, 0.0),
      new Areas.AreaRequirement("hell_forger_island", 0.0, 2000.0, 0.0),
      new Areas.AreaRequirement("nether", 0.0, 0.0, 1.0),
      new Areas.AreaRequirement("toxic_wasteland", 0.0, 0.0, 2.0),
      new Areas.AreaRequirement("brick_island", 0.0, 7500.0, 0.0),
      new Areas.AreaRequirement("wood_field", 0.0, 10000.0, 0.0),
      new Areas.AreaRequirement("pebble_island", 0.0, 12500.0, 0.0),
      new Areas.AreaRequirement("stone_island", 0.0, 15000.0, 0.0),
      new Areas.AreaRequirement("bolt_island", 0.0, 17500.0, 0.0),
      new Areas.AreaRequirement("hay_island", 0.0, 20000.0, 0.0),
      new Areas.AreaRequirement("cement_island", 0.0, 22500.0, 0.0)
   );
   private static final List<Areas.TeleportDestination> TELEPORT_DESTINATIONS = List.of(
      new Areas.TeleportDestination(
         "<!italic><green>The Overworld",
         Material.GRASS_BLOCK,
         List.of(miniMessage.deserialize(""), miniMessage.deserialize("<!italic><yellow>Click to enter!")),
         new Location(Bukkit.getWorld("world"), 0.5, 0.0, 0.5, 0.0F, 0.0F),
         0.0
      ),
      new Areas.TeleportDestination(
         "<!italic><red>The Nether",
         Material.NETHERRACK,
         List.of(
            miniMessage.deserialize(""),
            miniMessage.deserialize("<!italic><red><bold>REQUIREMENTS"),
            miniMessage.deserialize("<!italic><yellow>Prestige <white>1"),
            miniMessage.deserialize(""),
            miniMessage.deserialize("<!italic><yellow>Click to enter!")
         ),
         new Location(Bukkit.getWorld("world"), 1000.5, 0.0, 1000.5, 0.0F, 0.0F),
         1.0
      ),
      new Areas.TeleportDestination(
         "<!italic><dark_green>The Toxic Wasteland",
         Material.SLIME_BLOCK,
         List.of(
            miniMessage.deserialize(""),
            miniMessage.deserialize("<!italic><red><bold>REQUIREMENTS"),
            miniMessage.deserialize("<!italic><yellow>Prestige <white>2"),
            miniMessage.deserialize(""),
            miniMessage.deserialize("<!italic><yellow>Click to enter!")
         ),
         new Location(Bukkit.getWorld("world"), 500.5, 150.0, 500.5, 0.0F, 0.0F),
         2.0
      ),
      new Areas.TeleportDestination(
         "<!italic><gold>The Factory",
         Material.COPPER_GRATE,
         List.of(
            miniMessage.deserialize(""),
            miniMessage.deserialize("<!italic><red><bold>REQUIREMENTS"),
            miniMessage.deserialize("<!italic><yellow>Prestige <white>3"),
            miniMessage.deserialize(""),
            miniMessage.deserialize("<!italic><yellow>Click to enter!")
         ),
         new Location(Bukkit.getWorld("world"), 1500.5, 100.0, 1500.5, 0.0F, 0.0F),
         3.0
      )
   );

   public Areas() {
   }

   @EventHandler
   public void regionEnterEvent(RegionEnteredEvent event) {
      Player player = event.getPlayer();
      PersistentDataContainer pdc = player.getPersistentDataContainer();
      if (player.getGameMode() == GameMode.SURVIVAL) {
         String regionId = event.getRegion().getId();
         AREA_REQUIREMENTS.stream().filter(req -> req.regionId().equals(regionId)).findFirst().ifPresent(req -> {
            if (!req.meetsRequirements(pdc)) {
               player.playSound(player, Sound.ENTITY_VILLAGER_NO, 1.0F, 1.0F);
               event.setCancelled(true);
            }
         });
         if (regionId.equals("toxic_wasteland")) {
            if (!AREA_REQUIREMENTS.stream().filter(req -> req.regionId().equals("toxic_wasteland")).findFirst().get().meetsRequirements(pdc)) {
               player.playSound(player, Sound.ENTITY_VILLAGER_NO, 1.0F, 1.0F);
               event.setCancelled(true);
               return;
            }

            player.setFlying(false);
            player.setAllowFlight(false);
         }

         if (regionId.equals("toxic_field")) {
            NamespacedKey bestHelmetKey = new NamespacedKey(Main.getInstance(), "best_helmet");
            NamespacedKey bestChestplateKey = new NamespacedKey(Main.getInstance(), "best_chestplate");
            NamespacedKey bestLeggingsKey = new NamespacedKey(Main.getInstance(), "best_leggings");
            NamespacedKey bestBootsKey = new NamespacedKey(Main.getInstance(), "best_boots");
            NamespacedKey bestWeaponKey = new NamespacedKey(Main.getInstance(), "best_weapon");
            double bestHelmet = (Double)pdc.getOrDefault(bestHelmetKey, PersistentDataType.DOUBLE, 1.0);
            double bestChestplate = (Double)pdc.getOrDefault(bestChestplateKey, PersistentDataType.DOUBLE, 1.0);
            double bestLeggings = (Double)pdc.getOrDefault(bestLeggingsKey, PersistentDataType.DOUBLE, 1.0);
            double bestBoots = (Double)pdc.getOrDefault(bestBootsKey, PersistentDataType.DOUBLE, 1.0);
            double bestWeapon = (Double)pdc.getOrDefault(bestWeaponKey, PersistentDataType.DOUBLE, 1.0);
            boolean allMaxed = bestHelmet == 8.0 && bestChestplate == 8.0 && bestLeggings == 8.0 && bestBoots == 8.0 && bestWeapon == 8.0;
            if (!allMaxed) {
               player.playSound(player, Sound.ENTITY_VILLAGER_NO, 1.0F, 1.0F);
               event.setCancelled(true);
               return;
            }

            player.setFlying(false);
            player.setAllowFlight(false);
         }

         if (regionId.equals("overworld_to_nether")) {
            Areas.AreaRequirement netherReq = AREA_REQUIREMENTS.stream().filter(req -> req.regionId().equals("nether")).findFirst().get();
            if (!netherReq.meetsRequirements(pdc)) {
               player.playSound(player, Sound.ENTITY_VILLAGER_NO, 1.0F, 1.0F);
               event.setCancelled(true);
            } else {
               player.teleport(new Location(Bukkit.getWorld("world"), 1000.5, 0.0, 1000.5, 0.0F, 0.0F));
               player.playSound(player, Sound.ENTITY_ENDERMAN_TELEPORT, 1.0F, 1.0F);
               event.setCancelled(true);
            }
         }

         if (regionId.equals("prestige_3")) {
            player.teleport(new Location(Bukkit.getWorld("world"), 750.5, 300.0, 750.5, 0.0F, 0.0F));
            player.playSound(player, Sound.ENTITY_WITHER_SPAWN, 1.0F, 1.0F);
            event.setCancelled(true);
         }
      }
   }

   @EventHandler
   public void onPlayerJoin(PlayerJoinEvent event) {
      Player player = event.getPlayer();
      Bukkit.getScheduler().runTaskLater(Main.getInstance(), () -> {
         if (player.isOnline()) {
            PersistentDataContainer pdc = player.getPersistentDataContainer();
            Set<String> currentRegions = WorldGuardUtil.getRegionIdsAt(player.getLocation());
            boolean inRestrictedArea = AREA_REQUIREMENTS.stream().anyMatch(req -> currentRegions.contains(req.regionId()) && !req.meetsRequirements(pdc));
            boolean inSpecialRestrictedArea = false;
            if (currentRegions.contains("toxic_wasteland")) {
               Areas.AreaRequirement toxicReq = AREA_REQUIREMENTS.stream().filter(req -> req.regionId().equals("toxic_wasteland")).findFirst().orElse(null);
               if (toxicReq != null && !toxicReq.meetsRequirements(pdc)) {
                  inSpecialRestrictedArea = true;
               }
            }

            if (currentRegions.contains("toxic_field")) {
               NamespacedKey bestHelmetKey = new NamespacedKey(Main.getInstance(), "best_helmet");
               NamespacedKey bestChestplateKey = new NamespacedKey(Main.getInstance(), "best_chestplate");
               NamespacedKey bestLeggingsKey = new NamespacedKey(Main.getInstance(), "best_leggings");
               NamespacedKey bestBootsKey = new NamespacedKey(Main.getInstance(), "best_boots");
               NamespacedKey bestWeaponKey = new NamespacedKey(Main.getInstance(), "best_weapon");
               double bestHelmet = (Double)pdc.getOrDefault(bestHelmetKey, PersistentDataType.DOUBLE, 1.0);
               double bestChestplate = (Double)pdc.getOrDefault(bestChestplateKey, PersistentDataType.DOUBLE, 1.0);
               double bestLeggings = (Double)pdc.getOrDefault(bestLeggingsKey, PersistentDataType.DOUBLE, 1.0);
               double bestBoots = (Double)pdc.getOrDefault(bestBootsKey, PersistentDataType.DOUBLE, 1.0);
               double bestWeapon = (Double)pdc.getOrDefault(bestWeaponKey, PersistentDataType.DOUBLE, 1.0);
               boolean allMaxed = bestHelmet == 8.0 && bestChestplate == 8.0 && bestLeggings == 8.0 && bestBoots == 8.0 && bestWeapon == 8.0;
               if (!allMaxed) {
                  inSpecialRestrictedArea = true;
               }
            }

            if (inRestrictedArea || inSpecialRestrictedArea) {
               Location spawnLocation = new Location(Bukkit.getWorld("world"), 0.0, 0.0, 0.0);
               player.teleport(spawnLocation);
               player.playSound(player, Sound.ENTITY_ENDERMAN_TELEPORT, 1.0F, 1.0F);
               player.sendMessage(miniMessage.deserialize("<red>You don't meet the requirements for this area! Teleported to spawn."));
            }
         }
      }, 5L);
   }

   @EventHandler
   public void commandEvent(PlayerCommandPreprocessEvent event) {
      if (event.getMessage().contains("fly") && WorldGuardUtil.getRegionIdsAt(event.getPlayer().getLocation()).contains("toxic_wasteland")) {
         event.setCancelled(true);
         event.getPlayer().sendMessage(miniMessage.deserialize("<red>You are not allowed to do that here!"));
      }
   }

   @EventHandler
   public void launchPadEvent(RegionEnteredEvent event) {
      String region = event.getRegion().getId();
      if (region.contains("launch_pad")) {
         String[] split = region.split("-");
         double launchPadStrength = Double.parseDouble(split[2]);
         String direction = split[3];
         Player player = event.getPlayer();

         assert player != null;

         if (direction.equals("up")) {
            player.setVelocity(new Vector(0.0, launchPadStrength, 0.0));
         }

         player.playSound(player.getLocation(), Sound.ENTITY_FIREWORK_ROCKET_LAUNCH, 2.0F, 2.0F);
      }
   }

   @EventHandler
   public void entityInteractEvent(PlayerInteractEntityEvent event) {
      if (event.getHand().equals(EquipmentSlot.HAND)) {
         if (event.getRightClicked().getType().equals(EntityType.INTERACTION)) {
            if (event.getRightClicked().getScoreboardTags().contains("areas")) {
               event.setCancelled(true);
               openGui(event.getPlayer());
            }
         }
      }
   }

   public static void openGui(Player player) {
      Gui gui = ((ChestGuiBuilder)((ChestGuiBuilder)Gui.gui().rows(3)).title(Component.text("Areas"))).create();
      gui.setDefaultClickAction(event1 -> event1.setCancelled(true));
      ItemStack fillerItemStack = ItemStack.of(Material.GRAY_STAINED_GLASS_PANE);
      ItemMeta data = fillerItemStack.getItemMeta();
      data.setHideTooltip(true);
      fillerItemStack.setItemMeta(data);
      GuiItem filler = ItemBuilder.from(fillerItemStack).asGuiItem();
      gui.getFiller().fill(filler);
      Areas.TeleportDestination overworld = TELEPORT_DESTINATIONS.get(0);
      GuiItem overworldItem = overworld.createGuiItem(miniMessage, () -> teleportToArea(player, overworld.location(), overworld.prestigeRequirement()));
      Areas.TeleportDestination nether = TELEPORT_DESTINATIONS.get(1);
      GuiItem netherItem = nether.createGuiItem(miniMessage, () -> teleportToArea(player, nether.location(), nether.prestigeRequirement()));
      Areas.TeleportDestination toxicWasteland = TELEPORT_DESTINATIONS.get(2);
      GuiItem toxicWastelandItem = toxicWasteland.createGuiItem(
         miniMessage, () -> teleportToArea(player, toxicWasteland.location(), toxicWasteland.prestigeRequirement())
      );
      Areas.TeleportDestination factory = TELEPORT_DESTINATIONS.get(3);
      GuiItem factoryItem = factory.createGuiItem(miniMessage, () -> teleportToArea(player, factory.location(), factory.prestigeRequirement()));
      gui.setItem(11, overworldItem);
      gui.setItem(12, netherItem);
      gui.setItem(14, toxicWastelandItem);
      gui.setItem(15, factoryItem);
      gui.open(player);
   }

   private static void teleportToArea(Player player, Location location, double prestigeRequirement) {
      double prestige = (Double)player.getPersistentDataContainer()
         .getOrDefault(new NamespacedKey(Main.getInstance(), "prestige"), PersistentDataType.DOUBLE, 1.0);
      if (prestige < prestigeRequirement) {
         player.playSound(player, Sound.ENTITY_VILLAGER_NO, 1.0F, 1.0F);
      } else {
         player.playSound(player, Sound.ENTITY_ENDERMAN_TELEPORT, 1.0F, 1.0F);
         player.teleport(location);
         player.closeInventory();
      }
   }

   public record AreaRequirement(String regionId, double rebirthRequirement, double levelRequirement, double prestigeRequirement) {
      public boolean meetsRequirements(PersistentDataContainer pdc) {
         if (this.rebirthRequirement > 0.0) {
            Double rebirth = (Double)pdc.get(new NamespacedKey(Main.getInstance(), "rebirth"), PersistentDataType.DOUBLE);
            if (rebirth == null || rebirth < this.rebirthRequirement) {
               return false;
            }
         }

         if (this.levelRequirement > 0.0) {
            Double level = (Double)pdc.get(new NamespacedKey(Main.getInstance(), "level"), PersistentDataType.DOUBLE);
            if (level == null || level < this.levelRequirement) {
               return false;
            }
         }

         if (this.prestigeRequirement > 0.0) {
            Double prestige = (Double)pdc.get(new NamespacedKey(Main.getInstance(), "prestige"), PersistentDataType.DOUBLE);
            if (prestige == null || prestige < this.prestigeRequirement) {
               return false;
            }
         }

         return true;
      }
   }

   public record TeleportDestination(String name, Material material, List<Component> lore, Location location, double prestigeRequirement) {
      public GuiItem createGuiItem(MiniMessage miniMessage, Runnable teleportAction) {
         return ((ItemBuilder)((ItemBuilder)ItemBuilder.from(this.material).name(miniMessage.deserialize(this.name))).lore(this.lore))
            .asGuiItem(event -> teleportAction.run());
      }
   }
}
