package net.dungeonsgo.simGrass.util;

import java.text.DecimalFormat;

public class NumberFormatUtil {
   private static final String[] SUFFIXES = new String[]{
      "",
      "K",
      "M",
      "B",
      "T",
      "Qa",
      "Qi",
      "Sx",
      "Sp",
      "Oc",
      "No",
      "Dc",
      "Ud",
      "Dd",
      "Td",
      "Qad",
      "Qid",
      "Sxd",
      "Spd",
      "Ocd",
      "Nod",
      "Vg",
      "Uvg",
      "Dvg",
      "Tvg",
      "Qavg",
      "Qivg",
      "Sxvg",
      "Spvg",
      "Ocvg",
      "Novg",
      "Tg",
      "Utg",
      "Dtg",
      "Ttg",
      "Qatg",
      "Qitg",
      "Sxtg",
      "Sptg",
      "Octg",
      "Notg",
      "Qag",
      "Uqag",
      "Dqag",
      "Tqag",
      "Qaqag",
      "Qiqag",
      "Sxqag",
      "Spqag",
      "Ocqag",
      "Noqag",
      "Qig",
      "Uqig",
      "Dqig",
      "Tqig",
      "Qaqig",
      "Qiqig",
      "Sxqig",
      "Spqig",
      "Ocqig",
      "Noqig",
      "Sxg",
      "Usxg",
      "Dsxg",
      "Tsxg",
      "Qasxg",
      "Qisxg",
      "Sxxg",
      "Spxg",
      "Ocxg",
      "Noxg",
      "Spg",
      "Uspg",
      "Dspg",
      "Tspg",
      "Qaspg",
      "Qispg",
      "Sxspg",
      "Spspg",
      "Ocspg",
      "Nospg",
      "Og",
      "Uog",
      "Dog",
      "Tog",
      "Qaog",
      "Qiog",
      "Sxog",
      "Spog",
      "Ocog",
      "Noog",
      "Ng",
      "Ung",
      "Dng",
      "Tng",
      "Qang",
      "Qing",
      "Sxng",
      "Spng",
      "Ocng",
      "Nong",
      "Ce"
   };
   private static final DecimalFormat SHORT_FORMAT = new DecimalFormat("0.##");

   private NumberFormatUtil() {
   }

   public static double parse(String input) {
      if (input != null && !input.isEmpty()) {
         input = input.toUpperCase().replace(",", "");
         String suffix = "";

         for (int i = SUFFIXES.length - 1; i > 0; i--) {
            if (input.endsWith(SUFFIXES[i].toUpperCase())) {
               suffix = SUFFIXES[i];
               break;
            }
         }

         try {
            if (suffix.isEmpty()) {
               return Double.parseDouble(input);
            } else {
               String numericPart = input.substring(0, input.length() - suffix.length());
               double baseValue = Double.parseDouble(numericPart);
               int exponent = 0;

               for (int ix = 0; ix < SUFFIXES.length; ix++) {
                  if (SUFFIXES[ix].equalsIgnoreCase(suffix)) {
                     exponent = ix;
                     break;
                  }
               }

               return baseValue * Math.pow(1000.0, exponent);
            }
         } catch (NumberFormatException var7) {
            return 0.0;
         }
      } else {
         return 0.0;
      }
   }

   public static String format(double value) {
      if (!Double.isNaN(value) && !Double.isInfinite(value)) {
         boolean negative = value < 0.0;
         value = Math.abs(value);
         if (value < 1000.0) {
            return (negative ? "-" : "") + SHORT_FORMAT.format(value);
         } else {
            int exp = (int)(Math.log10(value) / 3.0);
            if (exp >= SUFFIXES.length) {
               exp = SUFFIXES.length - 1;
            }

            double scaled = value / Math.pow(1000.0, exp);
            String formatted = String.format("%.2f", scaled);
            return negative ? "-" + formatted + SUFFIXES[exp] : formatted + SUFFIXES[exp];
         }
      } else {
         return String.valueOf(value);
      }
   }
}
