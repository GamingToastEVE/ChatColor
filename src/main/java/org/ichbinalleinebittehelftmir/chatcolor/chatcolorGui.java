package org.ichbinalleinebittehelftmir.chatcolor;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Arrays;

public class chatcolorGui implements Listener {
    private final Inventory inv;
    private final ChatColorSaveStuff saveStuff;

    public chatcolorGui(ChatColorSaveStuff saveStuff) {
        this.saveStuff = saveStuff;
        inv = Bukkit.createInventory(null, 9, "Choose Chatcolor");

        initializeItems();
    }

    public void initializeItems() {
        inv.setItem(0, createGuiItem(Material.ORANGE_CONCRETE, ChatColor.GOLD + "ORANGE"));
        inv.setItem(2, createGuiItem(Material.PURPLE_CONCRETE, ChatColor.DARK_PURPLE + "PURPLE"));
        inv.setItem(4, createGuiItem(Material.LIGHT_BLUE_CONCRETE, ChatColor.AQUA + "AQUA"));
        inv.setItem(6, createGuiItem(Material.YELLOW_CONCRETE, ChatColor.YELLOW + "YELLOW"));
        inv.setItem(8, createGuiItem(Material.PINK_CONCRETE, ChatColor.LIGHT_PURPLE + "PINK"));
    }

    protected ItemStack createGuiItem(final Material material, final String name, final String... lore) {
        final ItemStack item = new ItemStack(material, 1);
        final ItemMeta meta = item.getItemMeta();

        // Set the name of the item
        meta.setDisplayName(name);

        // Set the lore of the item
        meta.setLore(Arrays.asList(lore));

        item.setItemMeta(meta);

        return item;
    }

    public void openInventory(final HumanEntity ent) {
        ent.openInventory(inv);
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent e) {
        try {
            if (!e.getClickedInventory().equals(inv)) return;
        }catch (Exception ex) {
            System.out.println(ex);
        }


        e.setCancelled(true);

        final ItemStack clickedItem = e.getCurrentItem();

        System.out.println(clickedItem.getItemMeta().getDisplayName());

        String name = null;
        String color = null;

        switch (clickedItem.getItemMeta().getDisplayName()) {
            case "§6ORANGE":
                name = "ORANGE";
                color = "GOLD";
                break;
            case "§5PURPLE":
                name = "PURPLE";
                color = "DARK_PURPLE";
                break;
            case "§bAQUA":
                name = "AQUA";
                color = "AQUA";
                break;
            case "§eYELLOW":
                name = "YELLOW";
                color = "YELLOW";
                break;
            case "§dPINK":
                name = "PINK";
                color = "LIGHT_PURPLE";
                break;
            default:
                break;
        }

        // verify current item is not null
        if (clickedItem == null || clickedItem.getType().isAir()) return;

        final Player p = (Player) e.getWhoClicked();

        ChatColor color1 = this.saveStuff.getColor(p);
        if (color1 == ChatColor.valueOf(color)) {
            this.saveStuff.setColor(p, "GRAY");
            color = "GRAY";
            name = "GRAY";
        } else {
            this.saveStuff.setColor(p, color);
        }

        // Using slots click is a best option for your inventory click's
        p.sendMessage(ChatColor.GRAY + "ChatColor: You changed your Chatcolor to " + ChatColor.valueOf(color) + name + "!");
        p.closeInventory();
    }

    // Cancel dragging in our inventory
    @EventHandler
    public void onInventoryDrag(InventoryDragEvent e) {
        if (e.getInventory().equals(inv)) {
            e.setCancelled(true);
        }
    }
}
