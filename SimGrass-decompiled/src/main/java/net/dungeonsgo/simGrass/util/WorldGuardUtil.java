package net.dungeonsgo.simGrass.util;

import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.bukkit.Location;
import org.bukkit.World;

public class WorldGuardUtil {
   private WorldGuardUtil() {
   }

   public static Set<ProtectedRegion> getRegionsAt(Location location) {
      if (location == null) {
         return Collections.emptySet();
      } else {
         World world = location.getWorld();
         if (world == null) {
            return Collections.emptySet();
         } else {
            RegionManager regionManager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt(world));
            if (regionManager == null) {
               return Collections.emptySet();
            } else {
               BlockVector3 pt = BlockVector3.at(location.getBlockX(), location.getBlockY(), location.getBlockZ());
               ApplicableRegionSet applicable = regionManager.getApplicableRegions(pt);
               Set<ProtectedRegion> regions = new HashSet<>();

               for (ProtectedRegion region : applicable) {
                  regions.add(region);
               }

               return regions;
            }
         }
      }
   }

   public static Set<String> getRegionIdsAt(Location location) {
      Set<ProtectedRegion> regions = getRegionsAt(location);
      if (regions.isEmpty()) {
         return Collections.emptySet();
      } else {
         Set<String> ids = new HashSet<>(regions.size());

         for (ProtectedRegion region : regions) {
            ids.add(region.getId());
         }

         return ids;
      }
   }
}
