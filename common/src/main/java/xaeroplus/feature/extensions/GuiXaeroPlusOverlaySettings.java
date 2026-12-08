package xaeroplus.feature.extensions;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import xaero.lib.client.gui.GuiSettings;
import xaero.lib.client.gui.ScreenBase;
import xaero.map.gui.ScreenSwitchSettingEntry;
import xaeroplus.settings.SettingLocation;
import xaeroplus.settings.Settings;

public class GuiXaeroPlusOverlaySettings extends GuiSettings {
    public GuiXaeroPlusOverlaySettings(Screen parent, Screen escapeScreen) {
        super(Component.translatable("xaeroplus.gui.overlay_settings"), parent, escapeScreen);
        this.entries = Settings.REGISTRY.getXaeroSettingEntries(SettingLocation.OVERLAYS);
        this.canSkipWorldRender = true;
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor guiGraphics) {
        if (this.escape instanceof ScreenBase) {
            this.renderEscapeScreen();
        }
        super.extractBackground(guiGraphics);
    }

    public static ScreenSwitchSettingEntry getScreenSwitchSettingEntry(Screen parent) {
        return new ScreenSwitchSettingEntry(
            "xaeroplus.gui.overlay_settings",
            GuiXaeroPlusOverlaySettings::new,
            null,
            true
        );
    }
}
