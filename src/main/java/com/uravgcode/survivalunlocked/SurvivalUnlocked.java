package com.uravgcode.survivalunlocked;

import com.uravgcode.survivalunlocked.manager.ModuleManager;
import com.uravgcode.survivalunlocked.update.ConfigUpdater;
import com.uravgcode.survivalunlocked.update.UpdateChecker;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.server.ServerLoadEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.nio.file.Files;
import java.util.Objects;

@NullMarked
public final class SurvivalUnlocked extends JavaPlugin implements Listener {
    private static @Nullable SurvivalUnlocked instance = null;

    private final ConfigUpdater configUpdater;
    private final ModuleManager moduleManager;

    public static SurvivalUnlocked instance() {
        return Objects.requireNonNull(instance, "plugin not initialized");
    }

    public SurvivalUnlocked() {
        configUpdater = new ConfigUpdater(this);
        moduleManager = new ModuleManager(this);
    }

    @Override
    public void onLoad() {
        instance = this;
    }

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        reload();
    }

    @EventHandler
    public void onServerLoad(ServerLoadEvent event) {
        if (event.getType() != ServerLoadEvent.LoadType.STARTUP) return;
        if (!getConfig().getBoolean("updates.check", true)) return;
        UpdateChecker.checkForUpdate(getComponentLogger());
    }

    public void reload() {
        saveDefaultConfig();
        if (!Files.exists(getDataPath().resolve("heads.yml"))) {
            saveResource("heads.yml", false);
        }

        reloadConfig();
        configUpdater.updateConfigs();
        moduleManager.reloadModules();
    }
}
