package org.ichbinalleinebittehelftmir.chatcolor;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class joinEventListener implements Listener {
    private final ChatColorSaveStuff saveStuff;

    public joinEventListener(ChatColorSaveStuff saveStuff){this.saveStuff = saveStuff;}

    @EventHandler
    public void onPlayerJoinEvent(PlayerJoinEvent event){
        this.saveStuff.loadColor(event.getPlayer());
    }

    @EventHandler
    public void onPlayerLeaveEvent(PlayerQuitEvent event) {
        this.saveStuff.saveColor(event.getPlayer());
    }
}
