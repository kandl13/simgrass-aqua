package net.dungeonsgo.simGrass.commands;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class GlowCommand implements CommandExecutor {
   private static final MiniMessage miniMessage = MiniMessage.miniMessage();

   public GlowCommand() {
   }

   public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
      if (sender instanceof Player player) {
         player.setGlowing(!player.isGlowing());
         if (player.isGlowing()) {
            player.sendActionBar(miniMessage.deserialize("<green>You are now glowing!"));
         } else {
            player.sendActionBar(miniMessage.deserialize("<red>You are no longer glowing!"));
         }

         return true;
      } else {
         return true;
      }
   }
}
