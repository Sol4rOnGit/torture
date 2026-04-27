package me.hiresh.torture.methods;

import org.bukkit.entity.Player;

public class LightningStrike {

    public static void StrikePlayer(Player player){
        if (player == null) return;

        player.getWorld().strikeLightning(player.getLocation());
    }
}
