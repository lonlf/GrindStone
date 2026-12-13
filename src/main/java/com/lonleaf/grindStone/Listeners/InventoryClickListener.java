package com.lonleaf.grindStone.Listeners;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.events.PacketContainer;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.lonleaf.grindStone.GrindStone.isCREATIVE;
import static com.lonleaf.grindStone.GrindStone.regex;

public class InventoryClickListener implements Listener {

    @EventHandler(priority = EventPriority.MONITOR,ignoreCancelled = true)
    public void onInventoryClick(InventoryClickEvent e) {
        Player player = (Player) e.getWhoClicked();
        ItemStack cursorItem = e.getCursor();
        int toFix = 0;
        if (cursorItem != null && cursorItem.getItemMeta() != null) {
            if (cursorItem.getItemMeta().getLore() != null) {
                List<String> loreS = cursorItem.getItemMeta().getLore();
                Pattern pattern = Pattern.compile(regex);
                for (String lore : loreS) {
                    Matcher matcher = pattern.matcher(lore);
                    if (matcher.find()) {
                        String regex2 = "(?<=§(\\d|[a-zA-Z]))(\\d+)|(?<!§)\\b\\d+\\b";
                        Pattern pattern2 = Pattern.compile(regex2);
                        Matcher matcher2 = pattern2.matcher(lore);
                        if (matcher2.find()) {
                            toFix = Integer.parseInt(matcher2.group(0));
                            break;
                        }
                    }
                }
            }
        }
        if (toFix != 0) {
            ItemStack itemToRepair = e.getCurrentItem();
            Bukkit.getLogger().info("" + toFix);
            if (itemToRepair != null && itemToRepair.getItemMeta() != null) {
                if(isArmor(itemToRepair) || isTool(itemToRepair) || isWeapon(itemToRepair)) {
                    if (itemToRepair.getItemMeta() instanceof Damageable meta) {
                        if(meta.getDamage()==0){
                            return;
                        }
                        if (player.getGameMode() == GameMode.CREATIVE){
                            player.sendMessage(isCREATIVE);
                        }
                        int toSet = meta.getDamage() - toFix;
                        meta.setDamage(toSet);
                        itemToRepair.setItemMeta(meta);
                        e.setCancelled(true);
                        e.setCurrentItem(itemToRepair);
                        if (cursorItem.getAmount() > 1) {
                            cursorItem.setAmount(cursorItem.getAmount() - 1);
                        } else {
                            cursorItem.setAmount(0);
                        }
                    }
                }
            }
        }
    }

    public static boolean isTool(ItemStack item) {
        Material material = item.getType();
        return material.toString().contains("_SHOVEL") ||
                material.toString().contains("_PICKAXE") ||
                material.toString().contains("_AXE") ||
                material.toString().contains("_HOE") ||
                material == Material.FISHING_ROD;
    }

    public static boolean isWeapon(ItemStack item) {
        Material material = item.getType();
        return material.toString().contains("_SWORD") ;//||
        //material == Material.BOW ||
        //material == Material.CROSSBOW;
    }

    public static boolean isArmor(ItemStack item){
        Material material = item.getType();
        return material.toString().contains("_HELMET") ||
                material.toString().contains("_CHESTPLATE") ||
                material.toString().contains("_LEGGINGS") ||
                material.toString().contains("_BOOTS");
    }
}
