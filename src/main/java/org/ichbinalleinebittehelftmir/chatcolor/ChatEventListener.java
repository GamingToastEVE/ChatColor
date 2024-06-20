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
            event.setFormat(ChatColor.GREEN + "Player || " + player.getName() + ": " + ChatColor.GRAY + msg);
        }else{
            switch (getPlayerGroup(event.getPlayer(), possibleGroups())) {
                case "admin":
                    event.setFormat(ChatColor.DARK_RED + "Admin || " + player.getName() + ": " + color + msg);
                    break;
                case "srmoderator":
                    event.setFormat(ChatColor.DARK_PURPLE + "SrModerator || " + player.getName() + ": " + color + msg);
                    break;
                case "srcontent":
                    event.setFormat(ChatColor.GOLD + "SrContent || " + player.getName() + ": " + color + msg);
                    break;
                case "srdeveloper":
                    event.setFormat(ChatColor.AQUA + "SrDeveloper || " + player.getName() + ": " + color + msg);
                    break;
                case "srbuilder":
                    event.setFormat(ChatColor.DARK_GREEN + "SrBuilder || " + player.getName() + ": " + color + msg);
                    break;
                case "moderator":
                    event.setFormat(ChatColor.DARK_PURPLE + "Moderator || " + player.getName() + ": " + color + msg);
                    break;
                case "developer":
                    event.setFormat(ChatColor.AQUA + "Developer || " + player.getName() + ": " + color + msg);
                    break;
                case "supporter":
                    event.setFormat(ChatColor.DARK_BLUE + "Supporter || " + player.getName() + ": " + color + msg);
                    break;
                case "content":
                    event.setFormat(ChatColor.GOLD + "Content || " + player.getName() + ": " + color + msg);
                    break;
                case "builder":
                    event.setFormat(ChatColor.DARK_GREEN + "Builder || " + player.getName() + ": " + color + msg);
                    break;
                case "deluxe":
                    event.setFormat(ChatColor.YELLOW + "Deluxe || " + player.getName() + ": " + color + msg);
                    break;
                case "supreme":
                    event.setFormat(ChatColor.AQUA + "Supreme || " + player.getName() + ": " + color + msg);
                    break;
                case "king":
                    event.setFormat(ChatColor.GOLD + "King || " + player.getName() + ": " + color + msg);
                    break;
                case "hero":
                    event.setFormat(ChatColor.GRAY + "Hero || " + player.getName() + ": " + color + msg);
                    break;
                case "ultra":
                    event.setFormat(ChatColor.RED + "Ultra || " + player.getName() + ": " + color + msg);
                    break;
                case "legend":
                    event.setFormat(ChatColor.AQUA + "Legend || " + player.getName() + ": " + color + msg);
                    break;
                case "premium":
                    event.setFormat(ChatColor.LIGHT_PURPLE + "Premium || " + player.getName() + ": " + color + msg);
                    break;
                default:
                    System.out.println("default");
                    event.setFormat(ChatColor.GREEN + "Player || " + player.getName() + ": " + color + msg);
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
        possibleGroups.add("admin");
        possibleGroups.add("srmoderator");
        possibleGroups.add("srcontent");
        possibleGroups.add("srdeveloper");
        possibleGroups.add("srbuilder");
        possibleGroups.add("moderator");
        possibleGroups.add("developer");
        possibleGroups.add("supporter");
        possibleGroups.add("content");
        possibleGroups.add("builder");
        possibleGroups.add("deluxe");
        possibleGroups.add("supreme");
        possibleGroups.add("king");
        possibleGroups.add("ultra");
        possibleGroups.add("legend");
        possibleGroups.add("premium");
        possibleGroups.add("player");
        return possibleGroups;
    }
}
