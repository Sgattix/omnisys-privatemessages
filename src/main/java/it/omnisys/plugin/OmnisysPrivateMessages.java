package it.omnisys.plugin;

import it.omnisys.plugin.Commands.MessageCMD;
import it.omnisys.plugin.Commands.ReplyCMD;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.UUID;

import static it.omnisys.plugin.Utils.ColorUtils.color;

public final class OmnisysPrivateMessages extends JavaPlugin {

    private HashMap<UUID, UUID> recentMessaged;

    @Override
    public void onEnable() {
        // Plugin startup logic
        getServer().getConsoleSender().sendMessage(color("\n" +
                "   &b________   &r\n" +
                "   &b\\_____  \\  &b&nOmnisys&8 PrivateMessages&r\n" +
                "   &b /   |   \\   &8Running Version &b" + getDescription().getVersion() + "&r\n" +
                "   &b/    |    \\&r\n" +
                "   &b\\_______  /&r\n" +
                "   &b        \\/ &r\n" ));

        getCommand("msg").setExecutor(new MessageCMD(this));
        getCommand("reply").setExecutor(new ReplyCMD(this));

        recentMessaged = new HashMap<>();
    }

    public HashMap<UUID, UUID> getRecentMessaged() { return recentMessaged; }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        getServer().getConsoleSender().sendMessage(color("\n" +
                "   &b________   &r\n" +
                "   &b\\_____  \\  &b&nOmnisys&8 PrivateMessages&r\n" +
                "   &b /   |   \\   &cDisabled [" + getDescription().getVersion() + "]&r\n" +
                "   &b/    |    \\&r\n" +
                "   &b\\_______  /&r\n" +
                "   &b        \\/ &r\n" ));
    }
}
