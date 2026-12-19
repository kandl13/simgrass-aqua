package net.dungeonsgo.simGrass.commands;

import java.util.Random;
import net.dungeonsgo.simGrass.Main;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;

public class WorldEventCommand implements CommandExecutor {
   private static final Random random = new Random();
   private static final MiniMessage miniMessage = MiniMessage.miniMessage();
   private static String event = "none";

   public WorldEventCommand() {
   }

   public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
      if (!(sender instanceof ConsoleCommandSender)) {
         sender.sendMessage("You must be a console to use this command!");
         return false;
      } else {
         sender.sendMessage("World event command is currently disabled.");
         FileConfiguration config = Main.getInstance().getConfig();
         if (args[0].equalsIgnoreCase("start")) {
            int randomInt = random.nextInt(3);
            if (randomInt == 0) {
               for (Player player : Main.getInstance().getServer().getOnlinePlayers()) {
                  player.playSound(player.getLocation(), Sound.BLOCK_BEACON_ACTIVATE, 1.0F, 1.0F);
                  player.sendActionBar(miniMessage.deserialize(""));
                  player.sendMessage(miniMessage.deserialize("<green><bold>EVENT!<reset> <gray>A <green>2x Grass Event <gray>has started for 15 minutes!"));
                  player.sendMessage(miniMessage.deserialize(""));
               }

               config.set("event", "2x-grass");
               Main.getInstance().saveConfig();
               event = "2x-grass";
            } else if (randomInt == 1) {
               for (Player player : Main.getInstance().getServer().getOnlinePlayers()) {
                  player.playSound(player.getLocation(), Sound.BLOCK_BEACON_ACTIVATE, 1.0F, 1.0F);
                  player.sendActionBar(miniMessage.deserialize(""));
                  player.sendMessage(miniMessage.deserialize("<green><bold>EVENT!<reset> <gray>A <red>2x Rebirth Event <gray>has started for 15 minutes!"));
                  player.sendMessage(miniMessage.deserialize(""));
               }

               config.set("event", "2x-rebirth");
               Main.getInstance().saveConfig();
               event = "2x-rebirth";
            } else {
               for (Player player : Main.getInstance().getServer().getOnlinePlayers()) {
                  player.playSound(player.getLocation(), Sound.BLOCK_BEACON_ACTIVATE, 1.0F, 1.0F);
                  player.sendActionBar(miniMessage.deserialize(""));
                  player.sendMessage(miniMessage.deserialize("<green><bold>EVENT!<reset> <gray>A <dark_gray>2x Soul Event <gray>has started for 15 minutes!"));
                  player.sendMessage(miniMessage.deserialize(""));
               }

               config.set("event", "2x-soul");
               Main.getInstance().saveConfig();
               event = "2x-soul";
            }
         } else if (args[0].equalsIgnoreCase("end")) {
            if (config.getString("event").equalsIgnoreCase("2x-grass")) {
               for (Player player : Main.getInstance().getServer().getOnlinePlayers()) {
                  player.playSound(player.getLocation(), Sound.BLOCK_BEACON_DEACTIVATE, 1.0F, 1.0F);
                  player.sendActionBar(miniMessage.deserialize(""));
                  player.sendMessage(miniMessage.deserialize("<green><bold>EVENT ENDED!<reset> <gray>The <green>2x Grass Event <gray>has ended."));
                  player.sendMessage(miniMessage.deserialize(""));
               }
            } else if (config.getString("event").equalsIgnoreCase("2x-rebirth")) {
               for (Player player : Main.getInstance().getServer().getOnlinePlayers()) {
                  player.playSound(player.getLocation(), Sound.BLOCK_BEACON_DEACTIVATE, 1.0F, 1.0F);
                  player.sendActionBar(miniMessage.deserialize(""));
                  player.sendMessage(miniMessage.deserialize("<green><bold>EVENT ENDED!<reset> <gray>The <red>2x Rebirth Event <gray>has ended."));
                  player.sendMessage(miniMessage.deserialize(""));
               }
            } else if (config.getString("event").equalsIgnoreCase("2x-soul")) {
               for (Player player : Main.getInstance().getServer().getOnlinePlayers()) {
                  player.playSound(player.getLocation(), Sound.BLOCK_BEACON_DEACTIVATE, 1.0F, 1.0F);
                  player.sendActionBar(miniMessage.deserialize(""));
                  player.sendMessage(miniMessage.deserialize("<green><bold>EVENT ENDED!<reset> <gray>The <dark_gray>2x Soul Event <gray>has ended."));
                  player.sendMessage(miniMessage.deserialize(""));
               }
            }

            config.set("event", "none");
            Main.getInstance().saveConfig();
            event = "none";
         } else {
            sender.sendMessage(miniMessage.deserialize("<red>Invalid world event command."));
         }

         return true;
      }
   }

   public static String getEvent() {
      return event;
   }

   public static void setEventOnLoad() {
      event = Main.getInstance().getConfig().getString("event");
   }
}
