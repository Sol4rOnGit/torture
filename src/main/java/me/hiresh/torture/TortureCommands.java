package me.hiresh.torture;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NonNull;

public class TortureCommands implements CommandExecutor {
    private final Torture plugin;

    public TortureCommands(Torture plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NonNull CommandSender sender, @NonNull Command command, @NonNull String label, String[] args){
        if (args.length == 0){
            sender.sendMessage("Usage: /torture add [username] or /torture setdifficulty <easy/medium/hard> or /torture setDelay [timeInSeconds]");
            return true;
        }

        String subcommand = args[0].toLowerCase();

        switch (subcommand){
            case "setdelay":
                if(args.length < 2){
                    sender.sendMessage("Usage: /torture setDelay [timeInSeconds]");
                    return false;
                }

                try {
                    int time = Integer.parseInt(args[1]);
                    plugin.setIntervaltick(time);
                    sender.sendMessage("Interval set to: " + time);
                    return true;
                } catch (NumberFormatException e) {
                    sender.sendMessage("Invalid number: " + args[1]);
                    return false;
                }

            case "add":
                if(args.length < 2){
                    sender.sendMessage("Usage: /torture add [username]");
                }

                Player targetPlayer = Bukkit.getPlayer(args[1]);

                if (targetPlayer == null){
                    sender.sendMessage("Player not found");
                    return false;
                }

                plugin.AppendToTortureList(targetPlayer.getName());
                sender.sendMessage("§a" + targetPlayer.getName() + " has been added to the torture list.");

                return true;

            case "remove":
                if(args.length < 2){
                    sender.sendMessage("Usage: /torture remove [username]");
                }

                Player targetPlayer2 = Bukkit.getPlayer(args[1]);
                if (targetPlayer2 == null){
                    sender.sendMessage("Player not found");
                    return false;
                }

                plugin.RemoveFromTortureList(targetPlayer2.getName());
                sender.sendMessage("§a" + targetPlayer2.getName() + " has been removed to the torture list.");

            case "setdifficulty":
                if(args.length < 2){
                    sender.sendMessage("Usage: /torture setdifficulty <easy/medium/hard>");
                    return false;
                }

                String phase = args[1];

                if (phase.equals("easy")) {
                    plugin.setIntervaltick(360L * 60);
                    return true;
                } else if (phase.equals("medium")) {
                    plugin.setIntervaltick(180L * 60);
                    return true;
                } else if (phase.equals("hard")) {
                    plugin.setIntervaltick(180L);
                    return true;
                } else {
                    sender.sendMessage("Invalid phase: " + phase);
                    return false;
                }

            default:
                sender.sendMessage("Usage: /torture <add/remove> [username] or /torture setDelay [timeInSeconds]");
                return false;
        }
    }
}
