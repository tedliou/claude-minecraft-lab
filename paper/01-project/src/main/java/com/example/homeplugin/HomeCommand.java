package com.example.homeplugin;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent;

/**
 * /home：傳送回玩家自己的重生點（床或重生錨）；沒有有效的重生點時，回到主世界的出生點。
 */
final class HomeCommand implements BasicCommand {

    @Override
    public void execute(CommandSourceStack source, String[] args) {
        if (!(source.getExecutor() instanceof Player player)) {
            source.getSender().sendMessage(Component.text("只有玩家可以使用 /home。", NamedTextColor.RED));
            return;
        }

        // getRespawnLocation() 會檢查床或重生錨是否仍然有效，無效時回傳 null
        Location respawn = player.getRespawnLocation();
        boolean hasRespawn = respawn != null;
        Location target = hasRespawn ? respawn : Bukkit.getWorlds().getFirst().getSpawnLocation();

        player.teleportAsync(target, PlayerTeleportEvent.TeleportCause.COMMAND).thenAccept(success -> {
            if (!success) {
                player.sendMessage(Component.text("傳送失敗。", NamedTextColor.RED));
            } else if (hasRespawn) {
                player.sendMessage(Component.text("已傳送回你的重生點。", NamedTextColor.GREEN));
            } else {
                player.sendMessage(Component.text("你沒有重生點，已傳送回世界出生點。", NamedTextColor.YELLOW));
            }
        });
    }

    @Override
    public String permission() {
        return null;
    }
}
