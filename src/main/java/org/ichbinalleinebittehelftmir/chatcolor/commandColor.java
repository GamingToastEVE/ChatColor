package org.ichbinalleinebittehelftmir.chatcolor;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Arrays;

public class commandColor implements CommandExecutor {

    private final ChatColorMain plugin;
    private final ChatColorSaveStuff saveStuff;
    private final chatcolorGui chatcolorGui;

    public commandColor(ChatColorMain plugin, ChatColorSaveStuff saveStuff, chatcolorGui chatcolorGui) {
        this.plugin = plugin;
        this.saveStuff = saveStuff;
        this.chatcolorGui = chatcolorGui;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String s, String[] strings) {
        if (sender instanceof Player) {
            Player player = (Player) sender;
            chatcolorGui.openInventory(player);
            return true;
        }
        return false;
    }
}
