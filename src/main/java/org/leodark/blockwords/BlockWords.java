package org.leodark.blockwords;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.plugin.java.JavaPlugin;

public final class BlockWords extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("[BlockWords] Plugin by Leodark has been started!");
    }

    @Override
    public void onDisable() {
    }

    @EventHandler
    public void onPlayerChat(AsyncPlayerChatEvent event) {
        java.util.List<String> bannedWords = getConfig().getStringList("banned-words");

        if (bannedWords == null) return;

        String player_message = event.getMessage();
        String message = player_message.toLowerCase();

        for (String word : bannedWords) {
            if (message.contains(word.toLowerCase())) {
                event.setCancelled(true);

                String lang = getConfig().getString("lang", "en");
                String prefix = getConfig().getString("messages." + lang + ".prefix", "§c[BlockWords] ");
                String finalMessage = getConfig().getString("messages." + lang + ".warn", "Banned word!");

                event.getPlayer().sendMessage(prefix + finalMessage);
                break;
            }
        }
    }
}