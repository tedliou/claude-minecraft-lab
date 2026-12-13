package com.example.homeplugin;

import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

public final class HomePlugin extends JavaPlugin {

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command,
                             @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("只有玩家可以使用 /home。");
            return true;
        }

        // getRespawnLocation() 會檢查床或重生錨是否仍有效，無效時回傳 null
        Location target = player.getRespawnLocation();
        boolean hasRespawn = target != null;
        if (!hasRespawn) {
            target = player.getWorld().getSpawnLocation();
        }

        String message = hasRespawn ? "已傳送回你的重生點。" : "你沒有重生點，已傳送回世界出生點。";
        player.teleportAsync(target, PlayerTeleportEvent.TeleportCause.COMMAND)
                .thenAccept(success -> player.sendMessage(success ? message : "傳送失敗。"));
        return true;
    }
}
