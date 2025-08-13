package com.example.notch;

import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.entity.Player;
import java.util.HashSet;
import java.util.Set;
// スキン変更API用のimportは必要に応じて追加

public class NotchPlugin extends JavaPlugin implements Listener {
    private final Set<String> usedNames = new HashSet<>();

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        String notchName = getNextNotchName();
        usedNames.add(notchName);
        // 名前変更（TabListのみ、完全な名前変更は難しい）
        player.setPlayerListName(notchName);
    // スキン変更（外部APIやライブラリで実装推奨）
    setNotchSkin(player, notchName);
    }

    private String getNextNotchName() {
        int i = 1;
        String name;
        do {
            name = String.format("Notch%03d", i);
            i++;
        } while (usedNames.contains(name));
        return name;
    }

    // スキン変更の実装（外部APIやライブラリで実装推奨）
    private void setNotchSkin(Player player, String name) {
        // ここに最新版対応のスキン変更API呼び出しを実装
        // 例: PlayerSkinChangeLib、LibsDisguises等
        // 例: PlayerSkinChangeLib.changeSkin(player, value, signature);
        // 何も実装しなければTab名のみ変更されます
    }
}
