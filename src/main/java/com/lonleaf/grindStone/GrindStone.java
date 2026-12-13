package com.lonleaf.grindStone;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.ProtocolManager;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.events.PacketEvent;
import com.lonleaf.grindStone.Listeners.InventoryClickListener;
import org.bukkit.Bukkit;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;

public final class GrindStone extends JavaPlugin {

    private final File dataFolder = getDataFolder();
    public static String regex,isCREATIVE;


    @Override
    public void onEnable() {
        // Plugin startup logic
        if (!dataFolder.exists()) {
            dataFolder.mkdirs();
        }
        this.saveDefaultConfig();
        // 读取配置值
        loadConfig();
        Bukkit.getPluginManager().registerEvents(new InventoryClickListener(), this);
    }

    private void loadConfig() {
        reloadConfig();
        this.saveDefaultConfig();
         regex = getConfig().getString("inLoreCheck");
         isCREATIVE = getConfig().getString("isGamemodeCREATIVE");
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
