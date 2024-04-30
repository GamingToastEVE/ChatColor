package org.ichbinalleinebittehelftmir.chatcolor;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.ChatColor;

public class ChatEventListener implements Listener {

    private final ChatColorSaveStuff saveStuff;

    public ChatEventListener(ChatColorSaveStuff saveStuff) {
        this.saveStuff = saveStuff;
    }

    @EventHandler
    public void onAsyncPlayerChatEvent(AsyncPlayerChatEvent event) {
        String message = event.getMessage();
        Player player = event.getPlayer();
        ChatColor color = this.saveStuff.getColor(player);
        event.setMessage(color + message);
    }
}
