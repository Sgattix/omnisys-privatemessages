package it.omnisys.plugin.Commands;

import it.omnisys.plugin.OmnisysPrivateMessages;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.UUID;

public class ReplyCMD implements CommandExecutor {

    private OmnisysPrivateMessages plugin;

    public ReplyCMD (OmnisysPrivateMessages main) { this.plugin = main; }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if(sender instanceof Player) {
            Player p = (Player) sender;


            if(args.length >= 1) {
                if(plugin.getRecentMessaged().containsKey(p.getUniqueId())) {
                    UUID uuid = plugin.getRecentMessaged().get(p.getUniqueId());

                    if(Bukkit.getPlayer(uuid) != null) {
                        Player target = Bukkit.getPlayer(uuid);

                        StringBuilder builder = new StringBuilder();

                        for (int i = 0; i < args.length; i++) {
                            builder.append(args[i]).append(" ");
                        }

                        p.sendMessage(ChatColor.GRAY + "[Tu » " + target.getName() + "] " + ChatColor.YELLOW + "» " + ChatColor.WHITE + builder);
                        target.sendMessage(ChatColor.GRAY + "[" + target.getName() + "» Tu] " + ChatColor.YELLOW + "» " + ChatColor.WHITE + builder);

                    } else {
                        p.sendMessage(ChatColor.RED + "La persona che hai messaggiato è andata offline");
                    }
                } else {
                    p.sendMessage(ChatColor.RED + "Non hai ancora messaggiato nessuno!");
                }
            } else {
                p.sendMessage(ChatColor.RED + "Utilizzo errato! Usa: /reply <message>");
            }
        }


        return true;
    }
}
