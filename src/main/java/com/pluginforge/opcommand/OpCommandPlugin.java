package com.pluginforge.opcommand;

import org.bukkit.plugin.java.JavaPlugin;

public final class OpCommandPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("OpCommand v1.0 enabled.");
        getCommand("op").setExecutor(new OpCommand());

    }

    @Override
    public void onDisable() {
        getLogger().info("OpCommand disabled.");
    }
}
