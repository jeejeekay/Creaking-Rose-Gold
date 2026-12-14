package net.igobyjake.creakingrosegold;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

// Client only: the "Config" button in the Mods list opens NeoForge's built-in settings screen
// (config/ModConfigs + lang creakingrosegold.configuration.*).
@Mod(value = creakingrosegold.MOD_ID, dist = Dist.CLIENT)
public class creakingrosegoldclient {
    public creakingrosegoldclient(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }
}
