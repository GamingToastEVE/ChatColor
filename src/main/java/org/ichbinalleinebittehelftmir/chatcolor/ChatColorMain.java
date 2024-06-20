package org.ichbinalleinebittehelftmir.chatcolor;

import org.bukkit.plugin.java.JavaPlugin;


public final class ChatColorMain extends JavaPlugin {


    @Override
    public void onEnable() {
        ChatColorSaveStuff saveStuff = new ChatColorSaveStuff(this);
        chatcolorGui chatcolorGui = new chatcolorGui(saveStuff);
        this.saveDefaultConfig();
        this.getCommand("chatcolor").setExecutor(new commandColor(this, saveStuff, chatcolorGui));
        getLogger().info("Toastis geiles Chatcolor Plugin wurde aktiviert! UWU :3");
        getServer().getPluginManager().registerEvents(new joinEventListener(saveStuff), this);
        getServer().getPluginManager().registerEvents(new ChatEventListener(saveStuff), this);
        getServer().getPluginManager().registerEvents(chatcolorGui, this);
    }

    @Override
    public void onDisable() {
        getLogger().info("onDisable is called!");
    }
}

