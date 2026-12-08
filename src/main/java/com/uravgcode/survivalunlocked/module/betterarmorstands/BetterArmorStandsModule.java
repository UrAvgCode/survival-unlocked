package com.uravgcode.survivalunlocked.module.betterarmorstands;

import com.uravgcode.survivalunlocked.annotation.ConfigModule;
import com.uravgcode.survivalunlocked.module.PluginModule;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.ArmorStand;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntitySpawnEvent;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.jspecify.annotations.NullMarked;

@NullMarked
@ConfigModule(path = "better-armor-stands")
public final class BetterArmorStandsModule extends PluginModule {
    private final NamespacedKey poseKey;

    public BetterArmorStandsModule(JavaPlugin plugin) {
        super(plugin);
        this.poseKey = new NamespacedKey(plugin, "pose");
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onArmorStandSpawn(EntitySpawnEvent event) {
        if (event.getEntity() instanceof final ArmorStand armorStand) {
            armorStand.setArms(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onArmorStandClick(PlayerInteractAtEntityEvent event) {
        if (!(event.getRightClicked() instanceof final ArmorStand armorStand)) return;
        if (!event.getPlayer().isSneaking()) return;

        final var dataContainer = armorStand.getPersistentDataContainer();
        final var pose = dataContainer.getOrDefault(poseKey, ArmorStandPose.DATA_TYPE, ArmorStandPose.DEFAULT);

        final var poses = ArmorStandPose.values();
        final var nextIndex = (pose.ordinal() + 1) % poses.length;
        final var nextPose = poses[nextIndex];

        setPose(armorStand, nextPose);
        event.setCancelled(true);
    }

    private void setPose(ArmorStand armorStand, ArmorStandPose pose) {
        armorStand.getPersistentDataContainer().set(poseKey, ArmorStandPose.DATA_TYPE, pose);
        armorStand.setBodyPose(pose.body);
        armorStand.setHeadPose(pose.head);
        armorStand.setLeftArmPose(pose.leftArm);
        armorStand.setLeftLegPose(pose.leftLeg);
        armorStand.setRightArmPose(pose.rightArm);
        armorStand.setRightLegPose(pose.rightLeg);
    }
}
