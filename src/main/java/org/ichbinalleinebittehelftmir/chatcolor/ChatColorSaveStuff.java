package org.ichbinalleinebittehelftmir.chatcolor;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

public class ChatColorSaveStuff {
    Map<Player, String> chatcolors = new HashMap<Player, String>();

    private final ChatColorMain plugin;

    public ChatColorSaveStuff(ChatColorMain plugin){

        this.plugin = plugin;
    }

    public void setColor(Player player, String color) {
        chatcolors.put(player, color);
    }

    public ChatColor getColor(Player player) {
        String colorName = chatcolors.get(player);
        ChatColor color;
        try {
            color = ChatColor.valueOf(colorName);
        }catch (Exception e){
            System.out.println(e);
            color = ChatColor.WHITE;
        }
        return color;
    }

    public void loadColor(Player player) {
        String colorName = (String) this.plugin.getConfig().get(player.getUniqueId() + ".chatColor");
        if (colorName != null) {
            chatcolors.put(player, colorName);
        }
    }

    public void saveColor(Player player) {
        String colorName = chatcolors.get(player);
        if (colorName != null) {
            this.plugin.getConfig().set(player.getUniqueId() + ".chatColor", colorName);
            plugin.saveConfig();
        }
        chatcolors.remove(player);
    }
}
