package com.uravgcode.survivalunlocked.module.invisibleitemframes;

import com.uravgcode.survivalunlocked.annotation.ConfigModule;
import com.uravgcode.survivalunlocked.module.PluginModule;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.ItemFrame;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.jspecify.annotations.NullMarked;

@NullMarked
@ConfigModule(path = "invisible-item-frames")
public final class InvisibleItemFramesModule extends PluginModule {

    public InvisibleItemFramesModule(JavaPlugin plugin) {
        super(plugin);
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onPlayerInteractEntity(PlayerInteractEntityEvent event) {
        if (!(event.getRightClicked() instanceof final ItemFrame frame)) return;

        final var player = event.getPlayer();
        final var handItem = player.getInventory().getItem(event.getHand());
        if (handItem.getType() != Material.SHEARS) return;

        final var frameItem = frame.getItem();
        if (frameItem.getType() == Material.AIR || !frame.isVisible()) return;

        frame.getWorld().spawnParticle(
            Particle.CRIT,
            frame.getLocation().add(0, 0.5, 0),
            5,
            0.2, 0.2, 0.2,
            0.05
        );

        frame.getWorld().playSound(
            frame.getLocation(),
            Sound.BLOCK_BEEHIVE_SHEAR,
            1, 1f
        );

        frame.setVisible(false);
        event.setCancelled(true);
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onEntityDamageByEntity(EntityDamageByEntityEvent event) {
        if (event.getEntity() instanceof final ItemFrame frame) {
            frame.setVisible(true);
        }
    }
}
