package me.hiresh.torture.methods;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;

public class SpawnTNT {

    public static void SummonTNTOnPlayer(Player player){
        Location currentLocation = player.getLocation();
        player.getWorld().spawnEntity(currentLocation, EntityType.TNT);
    }
}
