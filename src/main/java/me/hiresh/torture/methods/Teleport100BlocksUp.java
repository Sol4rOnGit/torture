package me.hiresh.torture.methods;

import org.bukkit.Location;
import org.bukkit.entity.Player;

public class Teleport100BlocksUp {

    public static void TeleportPlayer100BlocksUp(Player player){
        Location currentLocation = player.getLocation();

        currentLocation.setY(currentLocation.getY() + 100.0);

        player.teleport(currentLocation);

        player.sendMessage("Enjoy the view");
    }
}
