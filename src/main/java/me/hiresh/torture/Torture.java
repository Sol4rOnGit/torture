package me.hiresh.torture;

import me.hiresh.torture.methods.*;
import org.bukkit.Bukkit;
import org.bukkit.Server;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitScheduler;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

public final class Torture extends JavaPlugin {
    private final Random RANDOM = new Random();

    private boolean enabled = true;

    private List<String> tortureList = new ArrayList<String>();

    public void AppendToTortureList(String username){
        if (!tortureList.contains(username)){
            tortureList.add(username);
        }
    }

    public void RemoveFromTortureList(String username){
        tortureList.remove(username);
    }

    private long delaytick = 60L * 60;
    private long intervaltick = 180L * 60;

    public void setDelaytick(long delaytick) {  this.delaytick = delaytick * 60; }
    public void setIntervaltick(long intervaltick) { this.intervaltick = intervaltick * 60; }

    @Override
    public void onEnable() {
        Objects.requireNonNull(getCommand("torture")).setExecutor(new TortureCommands(this));

        BukkitScheduler scheduler = Bukkit.getServer().getScheduler();

        scheduler.runTaskTimer(this, this::TorturePlayers, delaytick, intervaltick);
    }

    @Override
    public void onDisable() {

    }

    public void TorturePlayers(){
        int cursor = RANDOM.nextInt(6);

        for (Player player : Bukkit.getOnlinePlayers()) {
            if (!tortureList.contains(player.getName())) continue;

            switch (cursor) {
                case 0: LightningStrike.StrikePlayer(player); break;
                case 1: PlayAudio.playAudioToPlayer(player); break;
                case 2: SpawnTNT.SummonTNTOnPlayer(player); break;
                case 3: SpawnWarden.SummonWardenOnPlayer(player); break;
                case 4: Teleport100BlocksUp.TeleportPlayer100BlocksUp(player); break;
                case 5: RandomlyClearInventory.RandomlyRemoveInventorySlot(player); break;
            }
        }

    }

}
