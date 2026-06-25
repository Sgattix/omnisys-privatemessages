package it.omnisys.plugin.Events;

import it.omnisys.plugin.OmnisysPrivateMessages;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerLeaveEvent implements Listener {
    private OmnisysPrivateMessages plugin;

    @EventHandler
    public void onPlayerLeave(PlayerQuitEvent e) {
        plugin.getRecentMessaged().remove(e.getPlayer().getUniqueId());
    }
}
