package me.hiresh.torture.methods;

import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;

public class SpawnWarden {

    public static void SummonWardenOnPlayer(Player player){
        Location currentLocation = player.getLocation();
        player.getWorld().spawnEntity(currentLocation, EntityType.WARDEN);
    }
}
