package net.dungeonsgo.simGrass.util;

import java.util.HashMap;
import java.util.Map;

public class ColorUtils {
   private static final Map<Character, String> LEGACY_TO_MINIMESSAGE = new HashMap<>();

   public ColorUtils() {
   }

   public static String legacyToMiniMessage(String input) {
      if (input != null && !input.isEmpty()) {
         StringBuilder builder = new StringBuilder();
         char[] chars = input.toCharArray();

         for (int i = 0; i < chars.length; i++) {
            if (chars[i] == '&' && i + 1 < chars.length) {
               char code = Character.toLowerCase(chars[i + 1]);
               String mini = LEGACY_TO_MINIMESSAGE.get(code);
               if (mini != null) {
                  builder.append("<").append(mini).append(">");
                  i++;
                  continue;
               }
            }

            builder.append(chars[i]);
         }

         return builder.toString();
      } else {
         return "";
      }
   }

   static {
      LEGACY_TO_MINIMESSAGE.put('0', "black");
      LEGACY_TO_MINIMESSAGE.put('1', "dark_blue");
      LEGACY_TO_MINIMESSAGE.put('2', "dark_green");
      LEGACY_TO_MINIMESSAGE.put('3', "dark_aqua");
      LEGACY_TO_MINIMESSAGE.put('4', "dark_red");
      LEGACY_TO_MINIMESSAGE.put('5', "dark_purple");
      LEGACY_TO_MINIMESSAGE.put('6', "gold");
      LEGACY_TO_MINIMESSAGE.put('7', "gray");
      LEGACY_TO_MINIMESSAGE.put('8', "dark_gray");
      LEGACY_TO_MINIMESSAGE.put('9', "blue");
      LEGACY_TO_MINIMESSAGE.put('a', "green");
      LEGACY_TO_MINIMESSAGE.put('b', "aqua");
      LEGACY_TO_MINIMESSAGE.put('c', "red");
      LEGACY_TO_MINIMESSAGE.put('d', "light_purple");
      LEGACY_TO_MINIMESSAGE.put('e', "yellow");
      LEGACY_TO_MINIMESSAGE.put('f', "white");
      LEGACY_TO_MINIMESSAGE.put('k', "obfuscated");
      LEGACY_TO_MINIMESSAGE.put('l', "bold");
      LEGACY_TO_MINIMESSAGE.put('m', "strikethrough");
      LEGACY_TO_MINIMESSAGE.put('n', "underlined");
      LEGACY_TO_MINIMESSAGE.put('o', "italic");
      LEGACY_TO_MINIMESSAGE.put('r', "reset");
   }
}
