package org.ichbinalleinebittehelftmir.chatcolor;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.ChatColor;

import java.util.ArrayList;
import java.util.Collection;

public class ChatEventListener implements Listener {

    private final ChatColorSaveStuff saveStuff;

    public ChatEventListener(ChatColorSaveStuff saveStuff) {
        this.saveStuff = saveStuff;
    }

    @EventHandler
    public void onAsyncPlayerChatEvent(AsyncPlayerChatEvent event) {
        String msg = event.getMessage();
        Player player = event.getPlayer();
        ChatColor color = this.saveStuff.getColor(player);
        event.setMessage(color + msg);
        if (getPlayerGroup(event.getPlayer(), possibleGroups()) == null){
            event.setFormat(ChatColor.GRAY + "Player || " + player.getName() + ": " + color + msg);
        }else{
            switch (getPlayerGroup(event.getPlayer(), possibleGroups())) {
                case "Admin":
                    event.setFormat(ChatColor.RED + "Admin || " + player.getName() + ": " + color + msg);
                    break;
                case "SrModerator":
                    event.setFormat(ChatColor.RED + "SrMod || " + player.getName() + ": " + color + msg);
                    break;
                case "SrContent":
                    event.setFormat(ChatColor.RED + "SrContent || " + player.getName() + ": " + color + msg);
                    break;
                case "SrDeveloper":
                    event.setFormat(ChatColor.RED + "SrDev || " + player.getName() + ": " + color + msg);
                    break;
                case "SrBuilder":
                    event.setFormat(ChatColor.RED + "SrBuilder || " + player.getName() + ": " + color + msg);
                    break;
                case "Moderator":
                    event.setFormat(ChatColor.RED + "Moderator || " + player.getName() + ": " + color + msg);
                    break;
                case "Developer":
                    event.setFormat(ChatColor.RED + "Developer || " + player.getName() + ": " + color + msg);
                    break;
                case "Supporter":
                    event.setFormat(ChatColor.RED + "Supporter || " + player.getName() + ": " + color + msg);
                    break;
                case "Content":
                    event.setFormat(ChatColor.RED + "Content || " + player.getName() + ": " + color + msg);
                    break;
                case "Builder":
                    event.setFormat(ChatColor.RED + "Builder || " + player.getName() + ": " + color + msg);
                    break;
                case "Deluxe":
                    event.setFormat(ChatColor.RED + "Deluxe || " + player.getName() + ": " + color + msg);
                    break;
                case "Supreme":
                    event.setFormat(ChatColor.RED + "Supreme || " + player.getName() + ": " + color + msg);
                    break;
                case "King":
                    event.setFormat(ChatColor.RED + "King || " + player.getName() + ": " + color + msg);
                    break;
                case "Ultra":
                    event.setFormat(ChatColor.RED + "Ultra || " + player.getName() + ": " + color + msg);
                    break;
                case "Legend":
                    event.setFormat(ChatColor.AQUA + "Legend || " + player.getName() + ": " + color + msg);
                    break;
                case "Premium":
                    event.setFormat(ChatColor.GOLD + "Premium || " + player.getName() + ": " + color + msg);
                    break;
                default:
                    System.out.println("default");
                    event.setFormat(ChatColor.GRAY + "Player || " + player.getName() + ": " + color + msg);
                    break;
            }
        }
    }

    public static String getPlayerGroup(Player player, Collection<String> possibleGroups) {
        for (String group : possibleGroups) {
            if (player.hasPermission("group." + group)) {
                return group;
            }
        }
        return null;
    }

    public ArrayList<String> possibleGroups() {
        ArrayList<String> possibleGroups = new ArrayList<String>();
        possibleGroups.add("Admin");
        possibleGroups.add("SrModerator");
        possibleGroups.add("SrContent");
        possibleGroups.add("SrDeveloper");
        possibleGroups.add("SrBuilder");
        possibleGroups.add("Moderator");
        possibleGroups.add("Developer");
        possibleGroups.add("Supporter");
        possibleGroups.add("Content");
        possibleGroups.add("Builder");
        possibleGroups.add("Deluxe");
        possibleGroups.add("Supreme");
        possibleGroups.add("King");
        possibleGroups.add("Ultra");
        possibleGroups.add("Legend");
        possibleGroups.add("Premium");
        possibleGroups.add("Player");
        return possibleGroups;
    }
}
