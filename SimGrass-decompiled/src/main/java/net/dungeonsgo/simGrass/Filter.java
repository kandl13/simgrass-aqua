package net.dungeonsgo.simGrass;

import io.papermc.paper.event.player.AsyncChatEvent;
import java.util.regex.Pattern;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class Filter implements Listener {
   private static final Pattern SLUR_PATTERN = Pattern.compile(
      "(?i)\\b(n[i1!][gq][gq]er|r[e3]tard(ed|s|ing)?|fag(got)?|chink|spic|kike|gook|dyke|tranny|crip|slant|beaner)\\b"
   );

   public Filter() {
   }

   @EventHandler
   public void onChatEvent(AsyncChatEvent event) {
      String message = event.message().toString().toLowerCase();
      if (SLUR_PATTERN.matcher(message).find()) {
         Player player = event.getPlayer();
         player.sendMessage("\u00a7cYour message contains a banned slur and was not sent.");
         event.setCancelled(true);
      }
   }
}
