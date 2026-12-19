package net.dungeonsgo.simGrass.commands;

import dev.triumphteam.gui.builder.gui.TypedGuiBuilder;
import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.components.GuiType;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.dungeonsgo.simGrass.Main;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public class PetsCommand implements CommandExecutor {
   private static final MiniMessage miniMessage = MiniMessage.miniMessage();

   public PetsCommand() {
   }

   public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
      if (sender instanceof Player player) {
         Gui gui = ((TypedGuiBuilder)Gui.gui().type(GuiType.HOPPER).title(Component.text("Pets"))).create();
         gui.setDefaultClickAction(event1 -> event1.setCancelled(true));
         ItemStack fillerItemStack = ItemStack.of(Material.GRAY_STAINED_GLASS_PANE);
         ItemMeta data = fillerItemStack.getItemMeta();
         data.setHideTooltip(true);
         fillerItemStack.setItemMeta(data);
         GuiItem filler = ItemBuilder.from(fillerItemStack).asGuiItem();
         gui.getFiller().fill(filler);
         String activeArrow = "<white> \u25b6 ";
         String inactiveArrow = "<dark_gray> \u25b6 ";
         double bestPet = (Double)player.getPersistentDataContainer()
            .getOrDefault(new NamespacedKey(Main.getInstance(), "best_pet"), PersistentDataType.DOUBLE, 0.0);
         GuiItem petItem = ((ItemBuilder)((ItemBuilder)((ItemBuilder)ItemBuilder.from(Material.WOLF_SPAWN_EGG)
                     .name(miniMessage.deserialize("<!italic><green>Pets!")))
                  .lore(new Component[]{miniMessage.deserialize("")}))
               .lore(
                  new Component[]{
                     miniMessage.deserialize(""),
                     miniMessage.deserialize("<!italic>" + (bestPet == 0.0 ? activeArrow : inactiveArrow) + "<gray>No Pet"),
                     miniMessage.deserialize("<!italic>" + (bestPet == 1.0 ? activeArrow : inactiveArrow) + "<white>Common"),
                     miniMessage.deserialize("<!italic>" + (bestPet == 2.0 ? activeArrow : inactiveArrow) + "<green>Uncommon"),
                     miniMessage.deserialize("<!italic>" + (bestPet == 3.0 ? activeArrow : inactiveArrow) + "<blue>Rare"),
                     miniMessage.deserialize("<!italic>" + (bestPet == 4.0 ? activeArrow : inactiveArrow) + "<dark_purple>Epic"),
                     miniMessage.deserialize("<!italic>" + (bestPet == 5.0 ? activeArrow : inactiveArrow) + "<gold>Legendary"),
                     miniMessage.deserialize("<!italic>" + (bestPet == 6.0 ? activeArrow : inactiveArrow) + "<light_purple>Mythic"),
                     miniMessage.deserialize("<!italic>" + (bestPet == 7.0 ? activeArrow : inactiveArrow) + "<aqua>Divine"),
                     miniMessage.deserialize("<!italic>" + (bestPet == 8.0 ? activeArrow : inactiveArrow) + "<red>Special"),
                     miniMessage.deserialize("<!italic>" + (bestPet == 9.0 ? activeArrow : inactiveArrow) + "<gold>Golden <white>Common"),
                     miniMessage.deserialize("<!italic>" + (bestPet == 10.0 ? activeArrow : inactiveArrow) + "<gold>Golden <green>Uncommon"),
                     miniMessage.deserialize("<!italic>" + (bestPet == 11.0 ? activeArrow : inactiveArrow) + "<gold>Golden <blue>Rare"),
                     miniMessage.deserialize("<!italic>" + (bestPet == 12.0 ? activeArrow : inactiveArrow) + "<gold>Golden <dark_purple>Epic"),
                     miniMessage.deserialize("<!italic>" + (bestPet == 13.0 ? activeArrow : inactiveArrow) + "<gold>Golden <gold>Legendary"),
                     miniMessage.deserialize("<!italic>" + (bestPet == 14.0 ? activeArrow : inactiveArrow) + "<gold>Golden <light_purple>Mythic"),
                     miniMessage.deserialize("<!italic>" + (bestPet == 15.0 ? activeArrow : inactiveArrow) + "<gold>Golden <aqua>Divine"),
                     miniMessage.deserialize("<!italic>" + (bestPet == 16.0 ? activeArrow : inactiveArrow) + "<gold>Golden <red>Special"),
                     miniMessage.deserialize("<!italic>" + (bestPet != 17.0 && bestPet != 18.0 ? inactiveArrow : activeArrow) + "Secret"),
                     miniMessage.deserialize("<!italic>" + (bestPet == 19.0 ? activeArrow : inactiveArrow) + "<rainbow>Grass Pet</rainbow>")
                  }
               ))
            .asGuiItem();
         GuiItem petIndexItem = ((ItemBuilder)((ItemBuilder)((ItemBuilder)ItemBuilder.from(Material.BOOK)
                     .name(miniMessage.deserialize("<!italic><green>Pet Index!")))
                  .lore(new Component[]{miniMessage.deserialize("")}))
               .lore(
                  new Component[]{
                     miniMessage.deserialize(""),
                     miniMessage.deserialize("<!italic><white>Common <dark_gray>- <white>1/10k"),
                     miniMessage.deserialize("<!italic><green>Uncommon <dark_gray>- <white>1/100k"),
                     miniMessage.deserialize("<!italic><blue>Rare <dark_gray>- <white>1/250k"),
                     miniMessage.deserialize("<!italic><dark_purple>Epic <dark_gray>- <white>1/500k"),
                     miniMessage.deserialize("<!italic><gold>Legendary <dark_gray>- <white>1/1m"),
                     miniMessage.deserialize("<!italic><light_purple>Mythic <dark_gray>- <white>1/2.5m"),
                     miniMessage.deserialize("<!italic><aqua>Divine <dark_gray>- <white>1/5m"),
                     miniMessage.deserialize("<!italic><red>Special <dark_gray>- <white>1/10m")
                  }
               ))
            .asGuiItem();
         gui.setItem(1, petItem);
         gui.setItem(3, petIndexItem);
         gui.open(player);
         return true;
      } else {
         return true;
      }
   }
}
