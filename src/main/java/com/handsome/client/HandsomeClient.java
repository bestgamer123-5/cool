package com.handsome.client;

import com.handsome.client.config.ConfigManager;
import com.handsome.client.event.EventBus;
import com.handsome.client.gui.ClickGuiScreen;
import com.handsome.client.hud.HudManager;
import com.handsome.client.module.ModuleManager;
import com.handsome.client.render.Theme;
import net.fabricmc.api.ClientModInitializer;

/** Main Legacy Fabric client entry point for Handsome Client. */
public final class HandsomeClient implements ClientModInitializer {
    public static final String MOD_ID = "handsomeclient";
    public static final String NAME = "Handsome Client";
    public static final String VERSION = "1.0.0";
    public static final int CLICK_GUI_KEY = 54; // Right Shift in LWJGL 2
    private static HandsomeClient instance;
    private final EventBus eventBus = new EventBus();
    private final ModuleManager moduleManager = new ModuleManager();
    private final ConfigManager configManager = new ConfigManager(moduleManager);
    private final HudManager hudManager = new HudManager();
    private ClickGuiScreen clickGui;

    @Override public void onInitializeClient() {
        instance = this;
        Theme.init();
        moduleManager.bootstrap();
        hudManager.bootstrap(moduleManager);
        clickGui = new ClickGuiScreen(moduleManager, configManager);
        configManager.loadGlobal();
        eventBus.subscribe(moduleManager);
        System.out.println(NAME + " " + VERSION + " initialized with " + moduleManager.getModules().size() + " modules.");
    }
    public static HandsomeClient get() { return instance; }
    public EventBus events() { return eventBus; }
    public ModuleManager modules() { return moduleManager; }
    public ConfigManager configs() { return configManager; }
    public HudManager hud() { return hudManager; }
    public ClickGuiScreen clickGui() { return clickGui; }
}
