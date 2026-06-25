package it.omnisys.plugin.Commands;

import it.omnisys.plugin.OmnisysPrivateMessages;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class MessageCMD implements CommandExecutor {

    private OmnisysPrivateMessages plugin;

    public MessageCMD (OmnisysPrivateMessages main) { this.plugin = main; }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if(sender instanceof Player) {
            Player p = (Player) sender;

            if(args.length >= 2) {

                if(Bukkit.getPlayerExact(args[0]) != null) {
                    Player target = Bukkit.getPlayerExact(args[0]);

                    if(p.getName() == target.getName()) {
                        p.sendMessage(ChatColor.RED + "Non puoi messaggiare te stesso!");
                    } else {
                        StringBuilder builder = new StringBuilder();

                        for (int i = 1; i < args.length; i++) {
                            builder.append(args[i]).append(" ");
                        }

                        p.sendMessage(ChatColor.GRAY + "[Tu » " + target.getName() + "] " + ChatColor.YELLOW + "» " + ChatColor.WHITE + builder);
                        target.sendMessage(ChatColor.GRAY + "[" + target.getName() + "» Tu] " + ChatColor.YELLOW + "» " + ChatColor.WHITE + builder);

                        plugin.getRecentMessaged().put(p.getUniqueId(), target.getUniqueId());
                    }
                } else {
                    p.sendMessage(ChatColor.RED + "Giocatore non trovato!");
                }

            } else {
                p.sendMessage(ChatColor.RED + "Utilizzo errato! Usa: /msg <player> <messaggio>");
            }


        } else {
            System.out.println(ChatColor.RED + "Non puoi farlo da console!");
        }



        return true;
    }
}
