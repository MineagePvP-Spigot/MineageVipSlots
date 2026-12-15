package dev.debuffpvp.mineagevipslots;

import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerLoginEvent;
import org.bukkit.permissions.Permissible;
import org.bukkit.plugin.java.JavaPlugin;

public final class MineageVipSlotsPlugin extends JavaPlugin implements Listener {
    private static final String JOIN_PERMISSION = "mineagevipslots.join";

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerLogin(PlayerLoginEvent event) {
        if (canAdmit(event.getResult(), event.getPlayer())) {
            event.allow();
        }
    }

    static boolean canAdmit(PlayerLoginEvent.Result result, Permissible player) {
        return result == PlayerLoginEvent.Result.KICK_FULL
                && (player.isOp() || player.hasPermission(JOIN_PERMISSION));
    }
}
