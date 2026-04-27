package me.hiresh.torture.methods;

import org.bukkit.Sound;
import org.bukkit.entity.Player;

public class PlayAudio {

    public static void playAudioToPlayer(Player player){
        if (player == null) return;

        player.getWorld().playSound(player.getLocation(), Sound.ENTITY_ENDERMAN_SCREAM, 1, 1);
    }
}
