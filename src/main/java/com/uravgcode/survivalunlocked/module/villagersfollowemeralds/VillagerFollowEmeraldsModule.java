package com.uravgcode.survivalunlocked.module.villagersfollowemeralds;

import com.destroystokyo.paper.event.entity.EntityAddToWorldEvent;
import com.uravgcode.survivalunlocked.annotation.ConfigModule;
import com.uravgcode.survivalunlocked.annotation.ConfigValue;
import com.uravgcode.survivalunlocked.module.PluginModule;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import org.bukkit.craftbukkit.entity.CraftVillager;
import org.bukkit.event.EventHandler;
import org.bukkit.plugin.java.JavaPlugin;
import org.jspecify.annotations.NullMarked;

@NullMarked
@ConfigModule(path = "villagers-follow-emeralds")
public final class VillagerFollowEmeraldsModule extends PluginModule {

    @ConfigValue(path = "follow-speed")
    private double followSpeed = 0.6;

    public VillagerFollowEmeraldsModule(JavaPlugin plugin) {
        super(plugin);
    }

    @EventHandler
    public void onVillagerEntityAdd(EntityAddToWorldEvent event) {
        if (!(event.getEntity() instanceof final CraftVillager craftVillager)) return;
        final var villager = craftVillager.getHandle();

        final var attributes = villager.getAttributes();
        if (!attributes.hasAttribute(Attributes.TEMPT_RANGE)) {
            attributes.registerAttribute(Attributes.TEMPT_RANGE);
        }

        villager.getGoalSelector().addGoal(3, new TemptGoal(
            villager,
            followSpeed,
            Ingredient.of(Items.EMERALD_BLOCK),
            false
        ));
    }
}
