package net.dungeonsgo.simGrass.commands;

import dev.triumphteam.gui.builder.gui.ChestGuiBuilder;
import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import java.text.DecimalFormat;
import net.dungeonsgo.simGrass.Main;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.util.Vector;

public class MilestoneCommand implements CommandExecutor {
   private static final MiniMessage miniMessage = MiniMessage.miniMessage();
   private static final DecimalFormat df = new DecimalFormat("0");

   public MilestoneCommand() {
   }

   public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
      if (sender instanceof Player player) {
         this.openMilestoneGui(player);
      }

      return true;
   }

   public void openMilestoneGui(Player player) {
      Gui gui = ((ChestGuiBuilder)((ChestGuiBuilder)Gui.gui().rows(3)).title(Component.text("Milestones"))).create();
      gui.setDefaultClickAction(event1 -> event1.setCancelled(true));
      ItemStack fillerItemStack = ItemStack.of(Material.GRAY_STAINED_GLASS_PANE);
      ItemMeta data = fillerItemStack.getItemMeta();
      data.setHideTooltip(true);
      fillerItemStack.setItemMeta(data);
      GuiItem filler = ItemBuilder.from(fillerItemStack).asGuiItem();
      gui.getFiller().fill(filler);
      NamespacedKey creditKey = new NamespacedKey(Main.getInstance(), "credit");
      double credit = (Double)player.getPersistentDataContainer().getOrDefault(creditKey, PersistentDataType.DOUBLE, 0.0);
      NamespacedKey grassMilestoneKey = new NamespacedKey(Main.getInstance(), "grass_broken_milestone");
      NamespacedKey grassBrokenKey = new NamespacedKey(Main.getInstance(), "grass_broken");
      NamespacedKey grassRequiredKey = new NamespacedKey(Main.getInstance(), "grass_broken_required");
      double grassMilestone = (Double)player.getPersistentDataContainer().getOrDefault(grassMilestoneKey, PersistentDataType.DOUBLE, 0.0);
      double grassBroken = (Double)player.getPersistentDataContainer().getOrDefault(grassBrokenKey, PersistentDataType.DOUBLE, 0.0);
      double grassRequired = (Double)player.getPersistentDataContainer().getOrDefault(grassRequiredKey, PersistentDataType.DOUBLE, 10000.0);
      GuiItem grassItem;
      if (grassBroken >= grassRequired) {
         grassItem = ((ItemBuilder)((ItemBuilder)((ItemBuilder)ItemBuilder.from(Material.LIME_STAINED_GLASS_PANE)
                     .name(miniMessage.deserialize("<!italic><green>Grass Milestone " + df.format(grassMilestone))))
                  .lore(
                     new Component[]{
                        miniMessage.deserialize(""),
                        miniMessage.deserialize(
                           "<!italic><yellow>Your progress: <white>" + df.format(grassBroken) + "<gray>/<white>" + df.format(grassRequired)
                        ),
                        miniMessage.deserialize(""),
                        miniMessage.deserialize("<!italic><yellow>Click to claim <white>1 Credit<yellow>!")
                     }
                  ))
               .glow())
            .asGuiItem();
      } else {
         grassItem = ((ItemBuilder)((ItemBuilder)ItemBuilder.from(Material.LIME_STAINED_GLASS_PANE)
                  .name(miniMessage.deserialize("<!italic><green>Grass Milestone " + df.format(grassMilestone))))
               .lore(
                  new Component[]{
                     miniMessage.deserialize(""),
                     miniMessage.deserialize("<!italic><yellow>Your progress: <white>" + df.format(grassBroken) + "<gray>/<white>" + df.format(grassRequired))
                  }
               ))
            .asGuiItem();
      }

      grassItem.setAction(
         event -> {
            if (grassBroken >= grassRequired) {
               player.playSound(player.getLocation(), Sound.ENTITY_FIREWORK_ROCKET_TWINKLE, 0.7F, 2.0F);
               player.sendMessage(
                  miniMessage.deserialize(
                     "<gold><bold>MILESTONE CLAIMED!</bold> <gray>You have claimed <green>Grass Milestone " + df.format(grassMilestone + 1.0) + "<gray>!"
                  )
               );
               player.getPersistentDataContainer().set(grassMilestoneKey, PersistentDataType.DOUBLE, grassMilestone + 1.0);
               player.getPersistentDataContainer().set(grassBrokenKey, PersistentDataType.DOUBLE, grassBroken - grassRequired);
               player.spawnParticle(Particle.FIREWORK, player.getLocation().add(new Vector(0.0, 1.5, 0.0)), 50, 0.0, 0.0, 0.0, 0.2);
               player.getPersistentDataContainer().set(creditKey, PersistentDataType.DOUBLE, credit + 1.0);
               this.openMilestoneGui(player);
            } else {
               player.sendActionBar(miniMessage.deserialize("<red>You do not meet the requirements to claim this milestone!"));
               player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
            }
         }
      );
      NamespacedKey hoursPlayedMilestoneKey = new NamespacedKey(Main.getInstance(), "hours_played_milestone");
      NamespacedKey hoursPlayedKey = new NamespacedKey(Main.getInstance(), "hours_played");
      NamespacedKey hoursPlayedRequiredKey = new NamespacedKey(Main.getInstance(), "hours_played_required");
      double hoursPlayedMilestone = (Double)player.getPersistentDataContainer().getOrDefault(hoursPlayedMilestoneKey, PersistentDataType.DOUBLE, 0.0);
      double hoursPlayed = (Double)player.getPersistentDataContainer().getOrDefault(hoursPlayedKey, PersistentDataType.DOUBLE, 0.0);
      double hoursPlayedRequired = (Double)player.getPersistentDataContainer().getOrDefault(hoursPlayedRequiredKey, PersistentDataType.DOUBLE, 1.0);
      if (hoursPlayedRequired == 0.0) {
         hoursPlayedRequired = 1.0;
      }

      GuiItem playTimeItem;
      if (hoursPlayed >= hoursPlayedRequired) {
         playTimeItem = ((ItemBuilder)((ItemBuilder)((ItemBuilder)ItemBuilder.from(Material.YELLOW_STAINED_GLASS_PANE)
                     .name(miniMessage.deserialize("<!italic><yellow>Playtime Milestone " + df.format(hoursPlayedMilestone))))
                  .lore(
                     new Component[]{
                        miniMessage.deserialize(""),
                        miniMessage.deserialize(
                           "<!italic><yellow>Your progress: <white>" + df.format(hoursPlayed) + "<gray>/<white>" + df.format(hoursPlayedRequired)
                        ),
                        miniMessage.deserialize(""),
                        miniMessage.deserialize("<!italic><yellow>Click to claim <white>1 Credit<yellow>!")
                     }
                  ))
               .glow())
            .asGuiItem();
      } else {
         playTimeItem = ((ItemBuilder)((ItemBuilder)ItemBuilder.from(Material.YELLOW_STAINED_GLASS_PANE)
                  .name(miniMessage.deserialize("<!italic><yellow>Playtime Milestone " + df.format(hoursPlayedMilestone))))
               .lore(
                  new Component[]{
                     miniMessage.deserialize(""),
                     miniMessage.deserialize(
                        "<!italic><yellow>Your progress: <white>" + df.format(hoursPlayed) + "<gray>/<white>" + df.format(hoursPlayedRequired)
                     )
                  }
               ))
            .asGuiItem();
      }

      double finalHoursPlayedRequired = hoursPlayedRequired;
      playTimeItem.setAction(
         event -> {
            if (hoursPlayed >= finalHoursPlayedRequired) {
               player.playSound(player.getLocation(), Sound.ENTITY_FIREWORK_ROCKET_TWINKLE, 0.7F, 2.0F);
               player.sendMessage(
                  miniMessage.deserialize(
                     "<gold><bold>MILESTONE CLAIMED!</bold> <gray>You have claimed <yellow>Playtime Milestone "
                        + df.format(hoursPlayedMilestone + 1.0)
                        + "<gray>!"
                  )
               );
               player.getPersistentDataContainer().set(hoursPlayedMilestoneKey, PersistentDataType.DOUBLE, hoursPlayedMilestone + 1.0);
               player.getPersistentDataContainer().set(hoursPlayedRequiredKey, PersistentDataType.DOUBLE, finalHoursPlayedRequired + 1.0);
               player.spawnParticle(Particle.FIREWORK, player.getLocation().add(new Vector(0.0, 1.5, 0.0)), 50, 0.0, 0.0, 0.0, 0.2);
               player.getPersistentDataContainer().set(creditKey, PersistentDataType.DOUBLE, credit + 1.0);
               this.openMilestoneGui(player);
            } else {
               player.sendActionBar(miniMessage.deserialize("<red>You do not meet the requirements to claim this milestone!"));
               player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
            }
         }
      );
      NamespacedKey levelMilestoneKey = new NamespacedKey(Main.getInstance(), "level_milestone");
      new NamespacedKey(Main.getInstance(), "level");
      NamespacedKey levelRequiredKey = new NamespacedKey(Main.getInstance(), "level_required");
      NamespacedKey levelCreditsGivenKey = new NamespacedKey(Main.getInstance(), "level_credits_given");
      double levelMilestone = (Double)player.getPersistentDataContainer().getOrDefault(levelMilestoneKey, PersistentDataType.DOUBLE, 0.0);
      double level = player.getLevel();
      double levelRequired = (Double)player.getPersistentDataContainer().getOrDefault(levelRequiredKey, PersistentDataType.DOUBLE, 100.0);
      double levelCreditsGiven = (Double)player.getPersistentDataContainer().getOrDefault(levelCreditsGivenKey, PersistentDataType.DOUBLE, 100.0);
      GuiItem levelItem;
      if (level >= levelRequired) {
         levelItem = ((ItemBuilder)((ItemBuilder)((ItemBuilder)ItemBuilder.from(Material.RED_STAINED_GLASS_PANE)
                     .name(miniMessage.deserialize("<!italic><red>Level Milestone " + df.format(levelMilestone))))
                  .lore(
                     new Component[]{
                        miniMessage.deserialize(""),
                        miniMessage.deserialize("<!italic><yellow>Your progress: <white>" + df.format(level) + "<gray>/<white>" + df.format(levelRequired)),
                        miniMessage.deserialize(""),
                        miniMessage.deserialize("<!italic><yellow>Click to claim <white>" + df.format(Math.min(levelCreditsGiven, 25.0)) + " Credits<yellow>!")
                     }
                  ))
               .glow())
            .asGuiItem();
      } else {
         levelItem = ((ItemBuilder)((ItemBuilder)ItemBuilder.from(Material.RED_STAINED_GLASS_PANE)
                  .name(miniMessage.deserialize("<!italic><red>Level Milestone " + df.format(levelMilestone))))
               .lore(
                  new Component[]{
                     miniMessage.deserialize(""),
                     miniMessage.deserialize("<!italic><yellow>Your progress: <white>" + df.format(level) + "<gray>/<white>" + df.format(levelRequired))
                  }
               ))
            .asGuiItem();
      }

      levelItem.setAction(
         event -> {
            if (level >= levelRequired) {
               player.playSound(player.getLocation(), Sound.ENTITY_FIREWORK_ROCKET_TWINKLE, 0.7F, 2.0F);
               player.sendMessage(
                  miniMessage.deserialize(
                     "<gold><bold>MILESTONE CLAIMED!</bold> <gray>You have claimed <red>Level Milestone " + df.format(levelMilestone + 1.0) + "<gray>!"
                  )
               );
               player.getPersistentDataContainer().set(levelMilestoneKey, PersistentDataType.DOUBLE, levelMilestone + 1.0);
               player.getPersistentDataContainer().set(levelCreditsGivenKey, PersistentDataType.DOUBLE, levelCreditsGiven + 10.0);
               player.getPersistentDataContainer().set(levelRequiredKey, PersistentDataType.DOUBLE, levelRequired + 100.0);
               player.spawnParticle(Particle.FIREWORK, player.getLocation().add(new Vector(0.0, 1.5, 0.0)), 50, 0.0, 0.0, 0.0, 0.2);
               player.getPersistentDataContainer().set(creditKey, PersistentDataType.DOUBLE, credit + Math.min(levelCreditsGiven, 25.0));
               this.openMilestoneGui(player);
            } else {
               player.sendActionBar(miniMessage.deserialize("<red>You do not meet the requirements to claim this milestone!"));
               player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 1.0F, 1.0F);
            }
         }
      );
      gui.setItem(11, grassItem);
      gui.setItem(13, playTimeItem);
      gui.setItem(15, levelItem);
      gui.open(player);
   }
}
