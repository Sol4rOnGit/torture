package me.hiresh.torture.methods;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Random;

public class RandomlyClearInventory {
    private static Random RANDOM = new Random();

    public static void RandomlyRemoveInventorySlot(Player player){
        int randomSlot =  RANDOM.nextInt(9);

        ItemStack item = player.getInventory().getItem(randomSlot);

        if (item != null && item.getType() != Material.AIR){
            player.getInventory().setItem(randomSlot, null);
            player.sendMessage("§7One of your items vanished into thin air...");
        }
    }

    //This one's a bit diabolical
    public static void RandomlyClearInventory(Player player){
        player.getInventory().clear();
    }
}
